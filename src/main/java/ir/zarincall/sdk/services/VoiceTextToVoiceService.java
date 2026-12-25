/*
 * ZarinCall Java SDK
 * تبدیل متن به فایل صوتی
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

/** ساخت فایل صوتی از متن با گوینده‌ی آقا یا خانم */
public final class VoiceTextToVoiceService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Voice/TextToVoice";

    private VoiceTextToVoiceService() {
    }

    /**
     * نتیجه‌ی سرویس تبدیل متن به فایل صوتی
     *
     * @param R_Success   فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code      کد نتیجه‌ی سرویس
     * @param R_Error     عنوان خطای سرویس
     * @param R_Message   پیام سرویس یا دلیل خطا
     * @param VoiceID     شناسه‌ی فایل صوتی، وقتی saveDays بزرگ‌تر از صفر باشد
     * @param VoiceBase64 محتوای فایل صوتی به‌صورت Base64، وقتی saveDays صفر باشد
     */
    public record VoiceTextToVoiceData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("VoiceID") String VoiceID,
            @JsonProperty("VoiceBase64") String VoiceBase64) implements ApiResult {
    }

    /**
     * ساخت فایل صوتی از متن با گوینده‌ی آقا یا خانم
     *
     * @param title          عنوان فایل صوتی
     * @param gender         گوینده: آقا = 1، خانم = 2
     * @param text           متن فایل صوتی
     * @param saveDays       مدت نگه‌داری فایل به روز؛ 0 یعنی فقط تبدیل
     * @param speechType     موتور تبدیل متن به صوت: هوش مصنوعی = 1، نسل قبل = 2
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی فایل در VoiceID() یا محتوای آن در VoiceBase64()
     */
    public static VoiceTextToVoiceData post(
            String title,
            int gender,
            String text,
            int saveDays,
            int speechType,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("Title", title);
        body.put("Gender", gender);
        body.put("Text", text);
        body.put("SaveDays", saveDays);
        body.put("SpeechType", speechType);

        return ZarinCallClient.send(URL, body, VoiceTextToVoiceData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param title      عنوان فایل صوتی
     * @param gender     گوینده: آقا = 1، خانم = 2
     * @param text       متن فایل صوتی
     * @param saveDays   مدت نگه‌داری فایل به روز؛ 0 یعنی فقط تبدیل
     * @param speechType موتور تبدیل متن به صوت: هوش مصنوعی = 1، نسل قبل = 2
     * @return شناسه‌ی فایل در VoiceID() یا محتوای آن در VoiceBase64()
     */
    public static VoiceTextToVoiceData post(
            String title,
            int gender,
            String text,
            int saveDays,
            int speechType) {
        return post(title, gender, text, saveDays, speechType, ZarinCallConfig.timeoutSeconds);
    }
}
