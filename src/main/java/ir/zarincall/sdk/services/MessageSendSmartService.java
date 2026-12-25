/*
 * ZarinCall Java SDK
 * ارسال پیام صوتی هوشمند
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** تبدیل متن اختصاصی هر گیرنده به صوت و برقراری تماس */
public final class MessageSendSmartService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Message/SendSmart";

    private MessageSendSmartService() {
    }

    /**
     * نتیجه‌ی سرویس ارسال پیام صوتی هوشمند
     *
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param MsgIDs    شناسه‌های پیام صوتی
     */
    public record MessageSendSmartData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("MsgIDs") List<String> MsgIDs) implements ApiResult {
    }

    /**
     * پیام صوتی هوشمند برای یک گیرنده
     *
     * @param text       متن پیام صوتی همین گیرنده
     * @param number     شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی
     * @param gender     گوینده: آقا = 1، خانم = 2
     * @param speechType موتور تبدیل متن به صوت: هوش مصنوعی = 1، نسل قبل = 2
     * @param digit      عدد تعاملی که مخاطب شماره‌گیری می‌کند (اجباری)
     * @param sms        متن پیامک تعاملی (اختیاری)
     */
    public record SmartModel(
            @JsonProperty("Text") String text,
            @JsonProperty("Number") String number,
            @JsonProperty("Gender") int gender,
            @JsonProperty("SpeechType") int speechType,
            @JsonProperty("Digit") int digit,
            @JsonProperty("Sms") String sms) {

        /**
         * پیام صوتی هوشمند بدون پیامک تعاملی
         *
         * @param text       متن پیام صوتی همین گیرنده
         * @param number     شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی
         * @param gender     گوینده: آقا = 1، خانم = 2
         * @param speechType موتور تبدیل متن به صوت: هوش مصنوعی = 1، نسل قبل = 2
         * @param digit      عدد تعاملی که مخاطب شماره‌گیری می‌کند (اجباری)
         */
        public SmartModel(String text, String number, int gender, int speechType, int digit) {
            this(text, number, gender, speechType, digit, null);
        }
    }

    /**
     * تبدیل متن اختصاصی هر گیرنده به صوت و برقراری تماس
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param data           فهرست پیام‌ها؛ برای هر گیرنده یک عضو
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی پیام‌ها در MsgIDs()
     */
    public static MessageSendSmartData post(List<SmartModel> data, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("Data", data);

        return ZarinCallClient.send(URL, body, MessageSendSmartData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param data فهرست پیام‌ها؛ برای هر گیرنده یک عضو
     * @return شناسه‌ی پیام‌ها در MsgIDs()
     */
    public static MessageSendSmartData post(List<SmartModel> data) {
        return post(data, ZarinCallConfig.timeoutSeconds);
    }
}
