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
     * @param id شناسه‌ی نشست
     */
    public record ConnectionConfirmData(
            @JsonProperty("ID") String id) {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ZarinCallConfig.timeoutSeconds;
    }

    /**
     * تایید توکن موقت با کد پیامک‌شده و دریافت شناسه‌ی نشست
     *
     * @param token          توکن موقت دریافت‌شده از سرویس Connection/New
     * @param verifyCode     کد پیامک‌شده به کاربر
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return شناسه‌ی نشست در data().id()
     */
    public static ApiResult<ConnectionConfirmData> post(String token, String verifyCode, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("Token", token);
        body.put("VerifyCode", verifyCode);

        return ZarinCallClient.send(URL, body, ConnectionConfirmData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param token      توکن موقت دریافت‌شده از سرویس Connection/New
     * @param verifyCode کد پیامک‌شده به کاربر
     * @return شناسه‌ی نشست در data().id()
     */
    public static ApiResult<ConnectionConfirmData> post(String token, String verifyCode) {
        return post(token, verifyCode, defaultTimeout());
    }
}
