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
     * @param R_Success      فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code         کد نتیجه‌ی سرویس
     * @param R_Error        عنوان خطای سرویس
     * @param R_Message      پیام سرویس یا دلیل خطا
     * @param FileName       نام فایل صوتی
     * @param FileByteBase64 محتوای فایل صوتی به‌صورت Base64
     */
    public record VoiceDownloadData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("FileName") String FileName,
            @JsonProperty("FileByteBase64") String FileByteBase64) implements ApiResult {
    }

    /**
     * دریافت نام و محتوای Base64 فایل صوتی
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return نام فایل در FileName() و محتوای آن در FileByteBase64()
     */
    public static VoiceDownloadData post(String voiceId, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("VoiceId", voiceId);

        return ZarinCallClient.send(URL, body, VoiceDownloadData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @return نام فایل در FileName() و محتوای آن در FileByteBase64()
     */
    public static VoiceDownloadData post(String voiceId) {
        return post(voiceId, ZarinCallConfig.timeoutSeconds);
    }
}
