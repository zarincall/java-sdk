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
import ir.zarincall.sdk.ZarinCallConfig;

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

    /**
     * دریافت نام و محتوای Base64 فایل صوتی
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نام و محتوای فایل در data()
     */
    public static ApiResult<VoiceDownloadData> post(String voiceId, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("VoiceId", voiceId);

        return ZarinCallClient.send(URL, body, VoiceDownloadData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @return نام و محتوای فایل در data()
     */
    public static ApiResult<VoiceDownloadData> post(String voiceId) {
        return post(voiceId, ZarinCallConfig.timeoutSeconds);
    }
}
