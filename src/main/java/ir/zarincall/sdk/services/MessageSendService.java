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

    /** مهلت پیش‌فرض این سرویس به ثانیه — ارسال گروهی و پردازش فهرست گیرندگان */
    private static int defaultTimeout() {
        return 120;
    }

    /**
     * ارسال پیام صوتی به یک یا چند گیرنده
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param numbers        فهرست شماره‌ی گیرندگان با صفر ابتدایی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۱۲۰ ثانیه، به دلیل ارسال گروهی و پردازش فهرست گیرندگان
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendData> post(String voiceId, List<String> numbers, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("VoiceId", voiceId);
        body.put("Numbers", numbers);

        return ZarinCallClient.send(URL, body, MessageSendData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @param numbers فهرست شماره‌ی گیرندگان با صفر ابتدایی
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendData> post(String voiceId, List<String> numbers) {
        return post(voiceId, numbers, defaultTimeout());
    }
}
