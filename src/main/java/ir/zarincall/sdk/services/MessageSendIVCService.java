/*
 * ZarinCall Java SDK
 * ارسال پیام صوتی تعاملی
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

/** تماس تعاملی با دریافت عدد از مخاطب و ارسال پیامک */
public final class MessageSendIVCService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Message/SendIVC";

    private MessageSendIVCService() {
    }

    /**
     * نتیجه‌ی سرویس ارسال پیام صوتی تعاملی
     *
     * @param msgId شناسه‌ی پیام صوتی
     */
    public record MessageSendIVCData(
            @JsonProperty("MsgID") String msgId) {
    }

    /**
     * تماس تعاملی با دریافت عدد از مخاطب و ارسال پیامک
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param numbers        فهرست شماره‌ی گیرندگان با صفر ابتدایی
     * @param digit          عدد تعاملی که مخاطب شماره‌گیری می‌کند
     * @param sms            متن پیامک تعاملی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendIVCData> post(
            String voiceId,
            List<String> numbers,
            int digit,
            String sms,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("VoiceId", voiceId);
        body.put("Numbers", numbers);
        body.put("Digit", digit);
        body.put("Sms", sms);

        return ZarinCallClient.send(URL, body, MessageSendIVCData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @param numbers فهرست شماره‌ی گیرندگان با صفر ابتدایی
     * @param digit   عدد تعاملی که مخاطب شماره‌گیری می‌کند
     * @param sms     متن پیامک تعاملی
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendIVCData> post(
            String voiceId,
            List<String> numbers,
            int digit,
            String sms) {
        return post(voiceId, numbers, digit, sms, ZarinCallConfig.timeoutSeconds);
    }

    /**
     * تماس تعاملی با متد GET
     *
     * <p>کلید در آدرس ارسال می‌شود و ممکن است در لاگ سرور یا پروکسی بماند؛ متد post پیشنهاد می‌شود.
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param numbers        شماره‌ی گیرنده با صفر ابتدایی
     * @param digit عدد تعاملی
     * @param sms متن پیامک
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendIVCData> get(String voiceId, String numbers, int digit, String sms, int timeoutSeconds) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("apikey", ZarinCallConfig.token);
        query.put("voiceId", voiceId);
        query.put("numbers", numbers);
        query.put("digit", digit);
        query.put("sms", sms);

        return ZarinCallClient.send("GET", URL, query, MessageSendIVCData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @param numbers شماره‌ی گیرنده با صفر ابتدایی
     * @param digit عدد تعاملی
     * @param sms متن پیامک
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendIVCData> get(String voiceId, String numbers, int digit, String sms) {
        return get(voiceId, numbers, digit, sms, ZarinCallConfig.timeoutSeconds);
    }
}
