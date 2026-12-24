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
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.StringJoiner;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/** هسته‌ی ارسال درخواست؛ همه‌ی سرویس‌ها از متد send همین کلاس استفاده می‌کنند */
public final class ZarinCallClient {

    // مقدار Timeout در متد send کنترل می‌شود، نه اینجا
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
     * ارسال درخواست GET یا POST
     *
     * @param <T>      نوع نتیجه‌ی سرویس
     * @param method   متد HTTP
     * @param url      آدرس کامل و ثابت سرویس
     * @param input    ورودی سرویس؛ در POST بدنه‌ی JSON و در GET پارامترهای آدرس
     * @param dataType نوع نتیجه‌ی سرویس (فیلدهای پاسخ به‌جز R_*)
     * @param timeout  مقدار Timeout به ثانیه
     * @return نتیجه‌ی فراخوانی؛ در هر شرایطی یک ApiResult کامل
     */
    public static <T> ApiResult<T> send(
            String method, String url, Object input, Class<T> dataType, int timeout) {
        // ۱) نمونه‌ی خروجی — قبل از try ساخته می‌شود و در هر شرایطی همین برگردانده می‌شود
        ApiResult<T> result = ApiResult.fail(DEFAULT_MESSAGE);

        try {
            // مقدار نامعتبر پیش از ارسال رد می‌شود تا درخواستی به سرور نرسد
            if (timeout <= 0) {
                throw new IllegalArgumentException("مقدار Timeout باید بزرگ‌تر از صفر باشد.");
            }

            // ۲) ارتباط با سرور
            boolean isGet = method.equals("GET");

            HttpRequest.Builder request = HttpRequest.newBuilder()
                    .uri(URI.create(isGet ? url + toQuery(input) : url))
                    .header("Accept", "application/json")
                    .header("Authorization", "Bearer " + token());

            // درخواست GET بدنه و هدر Content-Type ندارد
            if (!isGet) {
                String json = MAPPER.writeValueAsString(input);
                request.header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8));
            }

            CompletableFuture<HttpResponse<String>> reply = client().sendAsync(
                    request.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

            // مقدار Timeout کل پاسخ را پوشش می‌دهد؛ با پایان آن، خود درخواست هم لغو می‌شود
            HttpResponse<String> response = reply.copy().completeOnTimeout(null, timeout, TimeUnit.SECONDS).get();
            if (response == null) {
                reply.cancel(true);
                throw new HttpTimeoutException("پاسخ سرور در زمان تعیین‌شده نرسید.");
            }

            // پاسخ سرور، با هر کد HTTP، به قالب استاندارد تبدیل می‌شود
            // JSON نامعتبر یا خارج از قالب → استثنا → catch
            // تنها پاسخ متنی، Connection/Check است که با ok شروع می‌شود و فیلد R_Success ندارد
            String text = response.body().strip().replace("\"", "");
            boolean isText = dataType == String.class && text.startsWith("ok");
            JsonNode root = isText
                    ? MAPPER.createObjectNode().put("R_Success", true)
                    : MAPPER.readTree(response.body());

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
            if (isText) {
                data = dataType.cast(text);
            }

            // پر کردن result — آخرین دستور داخل try
            result = new ApiResult<>(success, code, message, data);

        } catch (Exception e) {
            // ۳) هر خطایی (اتصال، Timeout، قطع شدن، JSON نامعتبر) — فقط message پر می‌شود
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            // خطای ارتباط داخل ExecutionException می‌آید
            Throwable cause = e instanceof ExecutionException && e.getCause() != null ? e.getCause() : e;
            String error = cause.getMessage();
            result = result.withMessage(
                    error == null || error.isBlank() ? cause.getClass().getSimpleName() : error);
        }

        // ۴) تنها نقطه‌ی بازگشت
        return result;
    }

    /**
     * ارسال درخواست POST
     *
     * @param <T>      نوع نتیجه‌ی سرویس
     * @param url      آدرس کامل و ثابت سرویس
     * @param body     بدنه‌ی درخواست
     * @param dataType نوع نتیجه‌ی سرویس (فیلدهای پاسخ به‌جز R_*)
     * @param timeout  مقدار Timeout به ثانیه
     * @return نتیجه‌ی فراخوانی؛ در هر شرایطی یک ApiResult کامل
     */
    public static <T> ApiResult<T> send(String url, Object body, Class<T> dataType, int timeout) {
        return send("POST", url, body, dataType, timeout);
    }

    /** تبدیل ورودی GET به query string؛ پارامتر بدون مقدار ارسال نمی‌شود */
    private static String toQuery(Object input) {
        ObjectNode fields = MAPPER.valueToTree(input);
        StringJoiner query = new StringJoiner("&", "?", "").setEmptyValue("");
        fields.fieldNames().forEachRemaining(name -> query.add(
                name + "=" + URLEncoder.encode(fields.get(name).asText(), StandardCharsets.UTF_8)));

        return query.toString();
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
