/*
 * ZarinCall Java SDK
 * ایجاد نشست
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

/** ایجاد توکن موقت برای اتصال سامانه‌ی شما به زرین کال */
public final class ConnectionNewService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Connection/New";

    private ConnectionNewService() {
    }

    /**
     * نتیجه‌ی سرویس ایجاد نشست
     *
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param Token     توکن موقت
     */
    public record ConnectionNewData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("Token") String Token) implements ApiResult {
    }

    /**
     * ایجاد توکن موقت برای اتصال سامانه‌ی شما به زرین کال
     *
     * @param businessId     شناسه‌ی کسب‌وکار؛ از پشتیبانی زرین کال دریافت می‌شود
     * @param userId         شناسه‌ی کاربر
     * @param mobile         شماره‌ی موبایل کاربر
     * @param description    شرح اتصال
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return توکن موقت در Token()
     */
    public static ConnectionNewData post(
            String businessId,
            String userId,
            String mobile,
            String description,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("BusinessID", businessId);
        body.put("UserID", userId);
        body.put("Mobile", mobile);
        body.put("Description", description);

        return ZarinCallClient.send(URL, body, ConnectionNewData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param businessId  شناسه‌ی کسب‌وکار؛ از پشتیبانی زرین کال دریافت می‌شود
     * @param userId      شناسه‌ی کاربر
     * @param mobile      شماره‌ی موبایل کاربر
     * @param description شرح اتصال
     * @return توکن موقت در Token()
     */
    public static ConnectionNewData post(
            String businessId,
            String userId,
            String mobile,
            String description) {
        return post(businessId, userId, mobile, description, ZarinCallConfig.timeoutSeconds);
    }
}
