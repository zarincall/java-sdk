/*
 * ZarinCall Java SDK
 * دریافت مانده‌ی اعتبار
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.Map;

/** مانده‌ی اعتبار حساب بر حسب پالس */
public final class UserGetPulseService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/User/GetPulse";

    private UserGetPulseService() {
    }

    /**
     * نتیجه‌ی سرویس دریافت مانده‌ی اعتبار
     *
     * @param pulse مانده‌ی اعتبار بر حسب پالس
     */
    public record UserGetPulseData(
            @JsonProperty("Pulse") int pulse) {
    }

    /**
     * مانده‌ی اعتبار حساب بر حسب پالس
     *
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مانده‌ی اعتبار در data().pulse()
     */
    public static ApiResult<UserGetPulseData> post(int timeoutSeconds) {
        return ZarinCallClient.send(URL, Map.of(), UserGetPulseData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @return مانده‌ی اعتبار در data().pulse()
     */
    public static ApiResult<UserGetPulseData> post() {
        return post(ZarinCallConfig.timeoutSeconds);
    }
}
