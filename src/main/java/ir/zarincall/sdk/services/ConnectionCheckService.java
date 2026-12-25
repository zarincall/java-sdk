/*
 * ZarinCall Java SDK
 * بررسی اتصال
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import ir.zarincall.sdk.ApiStatus;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.Map;

/** بررسی در دسترس بودن سرور زرین کال */
public final class ConnectionCheckService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Connection/Check";

    private ConnectionCheckService() {
    }

    /**
     * بررسی در دسترس بودن سرور زرین کال
     *
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return متن پاسخ سرور در R_Message()
     */
    public static ApiStatus get(int timeoutSeconds) {
        return ZarinCallClient.send("GET", URL, Map.of(), ApiStatus.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @return متن پاسخ سرور در R_Message()
     */
    public static ApiStatus get() {
        return get(ZarinCallConfig.timeoutSeconds);
    }
}
