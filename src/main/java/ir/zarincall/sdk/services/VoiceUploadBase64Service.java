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
import ir.zarincall.sdk.ZarinCallConfig;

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
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param VoiceID   شناسه‌ی فایل صوتی
     */
    public record VoiceUploadBase64Data(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("VoiceID") String VoiceID) implements ApiResult {
    }

    /**
     * بارگذاری فایل صوتی با محتوای Base64
     *
     * @param fileName       نام فایل همراه با پسوند
     * @param fileByteBase64 محتوای فایل به‌صورت Base64
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی فایل صوتی در VoiceID()
     */
    public static VoiceUploadBase64Data post(
            String fileName,
            String fileByteBase64,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("FileName", fileName);
        body.put("FileByteBase64", fileByteBase64);

        return ZarinCallClient.send(URL, body, VoiceUploadBase64Data.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param fileName       نام فایل همراه با پسوند
     * @param fileByteBase64 محتوای فایل به‌صورت Base64
     * @return شناسه‌ی فایل صوتی در VoiceID()
     */
    public static VoiceUploadBase64Data post(String fileName, String fileByteBase64) {
        return post(fileName, fileByteBase64, ZarinCallConfig.timeoutSeconds);
    }

    /**
     * بارگذاری فایل صوتی از روی مسیر فایل
     *
     * @param filePath       مسیر فایل صوتی روی سرور شما
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی فایل صوتی در VoiceID()
     */
    public static VoiceUploadBase64Data post(Path filePath, int timeoutSeconds) {
        return ZarinCallClient.send(URL, new FileBody(filePath), VoiceUploadBase64Data.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param filePath مسیر فایل صوتی روی سرور شما
     * @return شناسه‌ی فایل صوتی در VoiceID()
     */
    public static VoiceUploadBase64Data post(Path filePath) {
        return post(filePath, ZarinCallConfig.timeoutSeconds);
    }

    /**
     * بدنه‌ی بارگذاری از روی مسیر فایل.
     * فایل هنگام ساخت JSON در هسته خوانده می‌شود؛ پس خطای خواندن فایل هم در R_Message() برمی‌گردد.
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
