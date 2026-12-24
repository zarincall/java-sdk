/*
 * ZarinCall Java SDK
 * پایان نشست
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.LinkedHashMap;
import java.util.Map;

/** خاتمه دادن به یک نشست */
public final class ConnectionTerminateService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Connection/Terminate";

    private ConnectionTerminateService() {
    }

    /**
     * خاتمه دادن به یک نشست
     *
     * @param userId         شناسه‌ی کاربر
     * @param id             شناسه‌ی نشست
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return پایان یافتن نشست در success()
     */
    public static ApiResult<Void> post(String userId, String id, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("UserID", userId);
        body.put("ID", id);

        return ZarinCallClient.send(URL, body, Void.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param userId شناسه‌ی کاربر
     * @param id     شناسه‌ی نشست
     * @return پایان یافتن نشست در success()
     */
    public static ApiResult<Void> post(String userId, String id) {
        return post(userId, id, ZarinCallConfig.timeoutSeconds);
    }
}
