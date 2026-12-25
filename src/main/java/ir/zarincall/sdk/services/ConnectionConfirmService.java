/*
 * ZarinCall Java SDK
 * تایید نشست
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.LinkedHashMap;
import java.util.Map;

/** تایید توکن موقت با کد پیامک‌شده و دریافت شناسه‌ی نشست */
public final class ConnectionConfirmService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Connection/Confirm";

    private ConnectionConfirmService() {
    }

    /**
     * نتیجه‌ی سرویس تایید نشست
     *
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param ID        شناسه‌ی نشست
     */
    public record ConnectionConfirmData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("ID") String ID) implements ApiResult {
    }

    /**
     * تایید توکن موقت با کد پیامک‌شده و دریافت شناسه‌ی نشست
     *
     * @param token          توکن موقت دریافت‌شده از سرویس Connection/New
     * @param verifyCode     کد پیامک‌شده به کاربر
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی نشست در ID()
     */
    public static ConnectionConfirmData post(String token, String verifyCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("Token", token);
        body.put("VerifyCode", verifyCode);

        return ZarinCallClient.send(URL, body, ConnectionConfirmData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param token      توکن موقت دریافت‌شده از سرویس Connection/New
     * @param verifyCode کد پیامک‌شده به کاربر
     * @return شناسه‌ی نشست در ID()
     */
    public static ConnectionConfirmData post(String token, String verifyCode) {
        return post(token, verifyCode, ZarinCallConfig.timeoutSeconds);
    }
}
