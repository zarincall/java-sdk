/*
 * ZarinCall Java SDK
 * ارسال پیام صوتی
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

/** ارسال پیام صوتی به یک یا چند گیرنده */
public final class MessageSendService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Message/Send";

    private MessageSendService() {
    }

    /**
     * نتیجه‌ی سرویس ارسال پیام صوتی
     *
     * @param msgId شناسه‌ی پیام صوتی
     */
    public record MessageSendData(
            @JsonProperty("MsgID") String msgId) {
    }

    /**
     * ارسال پیام صوتی به یک یا چند گیرنده
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param numbers        فهرست شماره‌ی گیرندگان با صفر ابتدایی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendData> post(String voiceId, List<String> numbers, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("VoiceId", voiceId);
        body.put("Numbers", numbers);

        return ZarinCallClient.send(URL, body, MessageSendData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @param numbers فهرست شماره‌ی گیرندگان با صفر ابتدایی
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendData> post(String voiceId, List<String> numbers) {
        return post(voiceId, numbers, ZarinCallConfig.timeoutSeconds);
    }

    /**
     * ارسال پیام صوتی با متد GET
     *
     * <p>کلید در آدرس ارسال می‌شود و ممکن است در لاگ سرور یا پروکسی بماند؛ متد post پیشنهاد می‌شود.
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param numbers        شماره‌ی گیرنده با صفر ابتدایی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendData> get(String voiceId, String numbers, int timeoutSeconds) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("apikey", ZarinCallConfig.token);
        query.put("voiceId", voiceId);
        query.put("numbers", numbers);

        return ZarinCallClient.send("GET", URL, query, MessageSendData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @param numbers شماره‌ی گیرنده با صفر ابتدایی
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendData> get(String voiceId, String numbers) {
        return get(voiceId, numbers, ZarinCallConfig.timeoutSeconds);
    }
}
