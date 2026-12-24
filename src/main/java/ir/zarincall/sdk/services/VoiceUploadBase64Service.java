/*
 * ZarinCall Java SDK
 * بارگذاری فایل صوتی
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;

/** بارگذاری فایل صوتی با محتوای Base64 */
public final class VoiceUploadBase64Service {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Voice/UploadBase64";

    private VoiceUploadBase64Service() {
    }

    /**
     * نتیجه‌ی سرویس بارگذاری فایل صوتی
     *
     * @param voiceId شناسه‌ی فایل صوتی
     */
    public record VoiceUploadBase64Data(
            @JsonProperty("VoiceID") String voiceId) {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — ارسال فایل حجیم */
    private static int defaultTimeout() {
        return 120;
    }

    /**
     * بارگذاری فایل صوتی با محتوای Base64
     *
     * @param fileName       نام فایل همراه با پسوند
     * @param fileByteBase64 محتوای فایل به‌صورت Base64
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۱۲۰ ثانیه، به دلیل ارسال فایل حجیم
     * @return شناسه‌ی فایل صوتی در data().voiceId()
     */
    public static ApiResult<VoiceUploadBase64Data> post(
            String fileName,
            String fileByteBase64,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("FileName", fileName);
        body.put("FileByteBase64", fileByteBase64);

        return ZarinCallClient.send(URL, body, VoiceUploadBase64Data.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param fileName       نام فایل همراه با پسوند
     * @param fileByteBase64 محتوای فایل به‌صورت Base64
     * @return شناسه‌ی فایل صوتی در data().voiceId()
     */
    public static ApiResult<VoiceUploadBase64Data> post(String fileName, String fileByteBase64) {
        return post(fileName, fileByteBase64, defaultTimeout());
    }

    /**
     * بارگذاری فایل صوتی از روی مسیر فایل
     *
     * @param filePath       مسیر فایل صوتی روی سرور شما
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۱۲۰ ثانیه، به دلیل ارسال فایل حجیم
     * @return شناسه‌ی فایل صوتی در data().voiceId()
     */
    public static ApiResult<VoiceUploadBase64Data> post(Path filePath, int timeoutSeconds) {
        return ZarinCallClient.send(URL, new FileBody(filePath), VoiceUploadBase64Data.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param filePath مسیر فایل صوتی روی سرور شما
     * @return شناسه‌ی فایل صوتی در data().voiceId()
     */
    public static ApiResult<VoiceUploadBase64Data> post(Path filePath) {
        return post(filePath, defaultTimeout());
    }

    /**
     * بدنه‌ی بارگذاری از روی مسیر فایل.
     * فایل هنگام ساخت JSON در هسته خوانده می‌شود؛ پس خطای خواندن فایل هم در message() برمی‌گردد.
     */
    private static final class FileBody {

        private final Path filePath;

        private FileBody(Path filePath) {
            this.filePath = filePath;
        }

        @JsonProperty("FileName")
        private String fileName() {
            return filePath.getFileName().toString();
        }

        @JsonProperty("FileByteBase64")
        private String fileByteBase64() throws IOException {
            return Base64.getEncoder().encodeToString(Files.readAllBytes(filePath));
        }
    }
}
