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
     * @param voiceId     شناسه‌ی فایل صوتی، وقتی saveDays بزرگ‌تر از صفر باشد
     * @param voiceBase64 محتوای فایل صوتی به‌صورت Base64، وقتی saveDays صفر باشد
     */
    public record VoiceTextToVoiceData(
            @JsonProperty("VoiceID") String voiceId,
            @JsonProperty("VoiceBase64") String voiceBase64) {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — پردازش و تبدیل متن به صوت */
    private static int defaultTimeout() {
        return 120;
    }

    /**
     * ساخت فایل صوتی از متن با گوینده‌ی آقا یا خانم
     *
     * @param title          عنوان فایل صوتی
     * @param gender         گوینده: آقا = 1، خانم = 2
     * @param text           متن فایل صوتی
     * @param saveDays       مدت نگه‌داری فایل به روز؛ 0 یعنی فقط تبدیل
     * @param speechType     موتور تبدیل متن به صوت: هوش مصنوعی = 1، نسل قبل = 2
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۱۲۰ ثانیه، به دلیل پردازش و تبدیل متن به صوت
     * @return شناسه یا محتوای فایل صوتی در data()
     */
    public static ApiResult<VoiceTextToVoiceData> post(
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
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param title      عنوان فایل صوتی
     * @param gender     گوینده: آقا = 1، خانم = 2
     * @param text       متن فایل صوتی
     * @param saveDays   مدت نگه‌داری فایل به روز؛ 0 یعنی فقط تبدیل
     * @param speechType موتور تبدیل متن به صوت: هوش مصنوعی = 1، نسل قبل = 2
     * @return شناسه یا محتوای فایل صوتی در data()
     */
    public static ApiResult<VoiceTextToVoiceData> post(
            String title,
            int gender,
            String text,
            int saveDays,
            int speechType) {
        return post(title, gender, text, saveDays, speechType, defaultTimeout());
    }
}
