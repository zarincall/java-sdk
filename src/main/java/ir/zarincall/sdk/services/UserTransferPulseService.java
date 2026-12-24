/*
 * ZarinCall Java SDK
 * انتقال اعتبار به کاربر
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.LinkedHashMap;
import java.util.Map;

/** انتقال پالس از حساب کسب‌وکار به کاربر زیرمجموعه */
public final class UserTransferPulseService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/User/TransferPulse";

    private UserTransferPulseService() {
    }

    /**
     * انتقال پالس از حساب کسب‌وکار به کاربر زیرمجموعه
     *
     * <p>این سرویس اعتبار را از حساب شما منتقل می‌کند؛ پیش از فراخوانی، شناسه‌ی کاربر و مقدار پالس را بررسی کنید.
     *
     * @param userId         شناسه‌ی کاربر گیرنده‌ی اعتبار
     * @param pulseAmount    مقدار پالس برای انتقال
     * @param description    شرح انتقال
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return انجام شدن انتقال در success()
     */
    public static ApiResult<Void> post(
            String userId,
            int pulseAmount,
            String description,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("UserID", userId);
        body.put("PulseAmount", pulseAmount);
        body.put("Description", description);

        return ZarinCallClient.send(URL, body, Void.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * <p>این سرویس اعتبار را از حساب شما منتقل می‌کند؛ پیش از فراخوانی، شناسه‌ی کاربر و مقدار پالس را بررسی کنید.
     *
     * @param userId      شناسه‌ی کاربر گیرنده‌ی اعتبار
     * @param pulseAmount مقدار پالس برای انتقال
     * @param description شرح انتقال
     * @return انجام شدن انتقال در success()
     */
    public static ApiResult<Void> post(String userId, int pulseAmount, String description) {
        return post(userId, pulseAmount, description, ZarinCallConfig.timeoutSeconds);
    }
}
