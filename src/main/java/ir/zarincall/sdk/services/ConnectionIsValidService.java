/*
 * ZarinCall Java SDK
 * بررسی اعتبار نشست
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.LinkedHashMap;
import java.util.Map;

/** بررسی معتبر بودن یک نشست */
public final class ConnectionIsValidService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Connection/IsValid";

    private ConnectionIsValidService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ZarinCallConfig.timeoutSeconds;
    }

    /**
     * بررسی معتبر بودن یک نشست
     *
     * @param id             شناسه‌ی نشست
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return معتبر بودن نشست در success()
     */
    public static ApiResult<Void> post(String id, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("ID", id);

        return ZarinCallClient.send(URL, body, Void.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param id شناسه‌ی نشست
     * @return معتبر بودن نشست در success()
     */
    public static ApiResult<Void> post(String id) {
        return post(id, defaultTimeout());
    }
}
