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
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param Pulse     مانده‌ی اعتبار بر حسب پالس
     */
    public record UserGetPulseData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("Pulse") int Pulse) implements ApiResult {
    }

    /**
     * مانده‌ی اعتبار حساب بر حسب پالس
     *
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مانده‌ی اعتبار در Pulse()
     */
    public static UserGetPulseData post(int timeoutSeconds) {
        return ZarinCallClient.send(URL, Map.of(), UserGetPulseData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @return مانده‌ی اعتبار در Pulse()
     */
    public static UserGetPulseData post() {
        return post(ZarinCallConfig.timeoutSeconds);
    }
}
