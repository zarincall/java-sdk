/*
 * ZarinCall Java SDK
 * دریافت محتوای فایل صوتی
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;

import java.util.LinkedHashMap;
import java.util.Map;

/** دریافت نام و محتوای Base64 فایل صوتی */
public final class VoiceDownloadService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Voice/Download";

    private VoiceDownloadService() {
    }

    /**
     * نتیجه‌ی سرویس دریافت محتوای فایل صوتی
     *
     * @param fileName       نام فایل صوتی
     * @param fileByteBase64 محتوای فایل صوتی به‌صورت Base64
     */
    public record VoiceDownloadData(
            @JsonProperty("FileName") String fileName,
            @JsonProperty("FileByteBase64") String fileByteBase64) {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — دریافت فایل حجیم */
    private static int defaultTimeout() {
        return 120;
    }

    /**
     * دریافت نام و محتوای Base64 فایل صوتی
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۱۲۰ ثانیه، به دلیل دریافت فایل حجیم
     * @return نام و محتوای فایل در data()
     */
    public static ApiResult<VoiceDownloadData> post(String voiceId, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("VoiceId", voiceId);

        return ZarinCallClient.send(URL, body, VoiceDownloadData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @return نام و محتوای فایل در data()
     */
    public static ApiResult<VoiceDownloadData> post(String voiceId) {
        return post(voiceId, defaultTimeout());
    }
}
