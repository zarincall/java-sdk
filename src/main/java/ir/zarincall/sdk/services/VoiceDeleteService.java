/*
 * ZarinCall Java SDK
 * حذف فایل صوتی
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.LinkedHashMap;
import java.util.Map;

/** حذف یک فایل صوتی ذخیره‌شده */
public final class VoiceDeleteService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Voice/Delete";

    private VoiceDeleteService() {
    }

    /**
     * حذف یک فایل صوتی ذخیره‌شده
     *
     * <p>این سرویس داده را از حساب شما حذف می‌کند؛ پیش از فراخوانی از درستی شناسه مطمئن شوید.
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return حذف شدن فایل در success()
     */
    public static ApiResult<Void> post(String voiceId, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("VoiceID", voiceId);

        return ZarinCallClient.send(URL, body, Void.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * <p>این سرویس داده را از حساب شما حذف می‌کند؛ پیش از فراخوانی از درستی شناسه مطمئن شوید.
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @return حذف شدن فایل در success()
     */
    public static ApiResult<Void> post(String voiceId) {
        return post(voiceId, ZarinCallConfig.timeoutSeconds);
    }
}
