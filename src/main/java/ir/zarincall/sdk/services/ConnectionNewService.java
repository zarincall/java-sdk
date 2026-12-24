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
     * @param token توکن موقت
     */
    public record ConnectionNewData(
            @JsonProperty("Token") String token) {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ZarinCallConfig.timeoutSeconds;
    }

    /**
     * ایجاد توکن موقت برای اتصال سامانه‌ی شما به زرین کال
     *
     * @param businessId     شناسه‌ی کسب‌وکار؛ از پشتیبانی زرین کال دریافت می‌شود
     * @param userId         شناسه‌ی کاربر
     * @param mobile         شماره‌ی موبایل کاربر
     * @param description    شرح اتصال
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return توکن موقت در data().token()
     */
    public static ApiResult<ConnectionNewData> post(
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
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param businessId  شناسه‌ی کسب‌وکار؛ از پشتیبانی زرین کال دریافت می‌شود
     * @param userId      شناسه‌ی کاربر
     * @param mobile      شماره‌ی موبایل کاربر
     * @param description شرح اتصال
     * @return توکن موقت در data().token()
     */
    public static ApiResult<ConnectionNewData> post(
            String businessId,
            String userId,
            String mobile,
            String description) {
        return post(businessId, userId, mobile, description, defaultTimeout());
    }
}
