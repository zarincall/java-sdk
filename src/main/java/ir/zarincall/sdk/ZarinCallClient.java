/*
 * ZarinCall Java SDK
 * هسته — تنها فایلی که درخواست HTTP ارسال می‌کند
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.time.Duration;
import java.util.List;

/** هسته‌ی ارسال درخواست؛ همه‌ی سرویس‌ها از متد send همین کلاس استفاده می‌کنند */
public final class ZarinCallClient {

    // هیچ timeout ثابتی اینجا نیست؛ مهلت فقط از سرویس می‌آید و روی HttpRequest.timeout اعمال می‌شود
    private static final HttpClient HTTP = HttpClient.newHttpClient();

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            .setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL);

    /** چهار فیلد وضعیت پاسخ؛ بقیه‌ی فیلدها نتیجه‌ی سرویس هستند */
    private static final List<String> STATUS_FIELDS =
            List.of("R_Success", "R_Code", "R_Error", "R_Message");

    /** پیام پیش‌فرض خطا وقتی سرویس پیامی نداده باشد */
    private static final String DEFAULT_MESSAGE = "درخواست ناموفق بود.";

    /** پیام کلیدی که قابل قرار گرفتن در هدر نیست؛ مقدار کلید در پیام نمی‌آید */
    private static final String INVALID_TOKEN_MESSAGE =
            "کلید قالب درستی ندارد؛ آن را دوباره از پنل https://my.zarincall.ir کپی کنید.";

    /** نمونه‌ی بدون اعتبارسنجی SSL — فقط یک بار و فقط اگر sslVerify خاموش باشد ساخته می‌شود */
    private static volatile HttpClient insecureHttp;

    private ZarinCallClient() {
    }

    /**
     * ارسال درخواست به وب‌سرویس‌های زرین کال
     *
     * @param <T>      نوع نتیجه‌ی سرویس
     * @param url      آدرس کامل و ثابت سرویس
     * @param body     بدنه‌ی درخواست
     * @param dataType نوع نتیجه‌ی سرویس (فیلدهای پاسخ به‌جز R_*)
     * @param timeout  مهلت پاسخ به ثانیه — از سرویس می‌آید (پیش‌فرض همان سرویس یا مقدار کاربر)
     * @return نتیجه‌ی فراخوانی؛ در هر شرایطی یک ApiResult کامل
     */
    public static <T> ApiResult<T> send(String url, Object body, Class<T> dataType, int timeout) {
        // ۱) نمونه‌ی خروجی — قبل از try ساخته می‌شود و در هر شرایطی همین برگردانده می‌شود
        ApiResult<T> result = ApiResult.fail(DEFAULT_MESSAGE);

        try {
            // ۲) ارتباط با سرور
            String json = MAPPER.writeValueAsString(body);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(timeout))
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .header("Authorization", "Bearer " + token())
                    .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                    .build();

            HttpResponse<String> response = client().send(
                    request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

            // پاسخ سرور، با هر کد HTTP، به قالب استاندارد تبدیل می‌شود
            // JSON نامعتبر یا خارج از قالب → استثنا → catch
            JsonNode root = MAPPER.readTree(response.body());

            if (root == null || !root.has("R_Success")) {
                throw new IllegalStateException("پاسخ سرور قالب استاندارد ندارد.");
            }

            boolean success = root.path("R_Success").asBoolean(false);
            int code = root.path("R_Code").asInt(0);
            String message = root.path("R_Message").asText("");

            // اگر پیام خالی بود، متن خطای سرویس جای آن می‌نشیند
            if (message.isBlank()) {
                message = root.path("R_Error").asText("");
            }

            // کاربر هرگز نباید خطای بی‌پیام ببیند
            if (message.isBlank()) {
                message = success ? null : DEFAULT_MESSAGE;
            }

            // هر فیلدی به‌جز چهار فیلد وضعیت، نتیجه‌ی سرویس است
            ObjectNode fields = ((ObjectNode) root).remove(STATUS_FIELDS);
            T data = success && !fields.isEmpty()
                    ? MAPPER.treeToValue(fields, dataType)
                    : null;

            // پر کردن result — آخرین دستور داخل try
            result = new ApiResult<>(success, code, message, data);

        } catch (Exception e) {
            // ۳) هر خطایی (اتصال، مهلت پاسخ، قطع شدن، JSON نامعتبر) — فقط message پر می‌شود
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            String text = e.getMessage();
            result = result.withMessage(
                    text == null || text.isBlank() ? e.getClass().getSimpleName() : text);
        }

        // ۴) تنها نقطه‌ی بازگشت
        return result;
    }

    /**
     * نسخه‌ی کوتاه با مهلت سراسری ZarinCallConfig.timeoutSeconds
     *
     * @param <T>      نوع نتیجه‌ی سرویس
     * @param url      آدرس کامل و ثابت سرویس
     * @param body     بدنه‌ی درخواست
     * @param dataType نوع نتیجه‌ی سرویس (فیلدهای پاسخ به‌جز R_*)
     * @return نتیجه‌ی فراخوانی؛ در هر شرایطی یک ApiResult کامل
     */
    public static <T> ApiResult<T> send(String url, Object body, Class<T> dataType) {
        return send(url, body, dataType, ZarinCallConfig.timeoutSeconds);
    }

    /**
     * کلید آماده‌ی ارسال: فاصله و خط جدید ابتدا و انتهای آن حذف می‌شود.
     * کلید با نویسه‌ی غیرمجاز پیش از ساخت هدر رد می‌شود، چون متن خطای جاوا مقدار هدر را در بر دارد.
     */
    private static String token() {
        String token = ZarinCallConfig.token == null ? "" : ZarinCallConfig.token.strip();

        if (!token.matches("[ -~]*")) {
            throw new IllegalStateException(INVALID_TOKEN_MESSAGE);
        }
        return token;
    }

    /**
     * در حالت عادی همان نمونه‌ی مشترک HTTP برگردانده می‌شود.
     * اگر sslVerify خاموش باشد، یک HttpClient با SSLContext بدون اعتبارسنجی
     * به‌صورت lazy و فقط یک بار ساخته می‌شود.
     *
     * هشدار: خاموش کردن sslVerify امنیت ارتباط را از بین می‌برد و فقط برای
     * محیط‌های داخلی با گواهی مشکل‌دار است. این متد تنها جایی است که
     * ZarinCallConfig.sslVerify خوانده می‌شود.
     */
    private static HttpClient client() {
        if (ZarinCallConfig.sslVerify) {
            return HTTP;
        }

        HttpClient local = insecureHttp;
        if (local == null) {
            synchronized (ZarinCallClient.class) {
                local = insecureHttp;
                if (local == null) {
                    local = buildInsecureClient();
                    insecureHttp = local;
                }
            }
        }
        return local;
    }

    /** ساخت HttpClient با TrustManager ای که هر گواهی را می‌پذیرد */
    private static HttpClient buildInsecureClient() {
        try {
            TrustManager[] trustAll = {
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                    public void checkClientTrusted(X509Certificate[] certs, String authType) { }
                    public void checkServerTrusted(X509Certificate[] certs, String authType) { }
                }
            };

            SSLContext context = SSLContext.getInstance("TLS");
            context.init(null, trustAll, new SecureRandom());

            return HttpClient.newBuilder().sslContext(context).build();
        } catch (GeneralSecurityException e) {
            // اگر ساخت SSLContext ممکن نبود، به نمونه‌ی امن برمی‌گردیم تا SDK استثنا ندهد
            return HTTP;
        }
    }
}
