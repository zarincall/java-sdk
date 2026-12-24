/*
 * ZarinCall Java SDK
 * ارسال کد تایید با پیش‌اعلان (OTP2)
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

/** پخش پیام صوتی دلخواه پیش از خواندن کد تایید */
public final class MessageSendOTP2Service {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Message/SendOTP2";

    private MessageSendOTP2Service() {
    }

    /**
     * نتیجه‌ی سرویس ارسال کد تایید با پیش‌اعلان (OTP2)
     *
     * @param msgId شناسه‌ی پیام صوتی
     */
    public record MessageSendOTP2Data(
            @JsonProperty("MsgID") String msgId) {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ZarinCallConfig.timeoutSeconds;
    }

    /**
     * پخش پیام صوتی دلخواه پیش از خواندن کد تایید
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param voiceId        شناسه‌ی فایل صوتی پیش‌اعلان
     * @param code           کد تاییدی که برای گیرنده خوانده می‌شود
     * @param number         شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendOTP2Data> post(
            String voiceId,
            String code,
            String number,
            int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("VoiceId", voiceId);
        body.put("Code", code);
        body.put("Number", number);

        return ZarinCallClient.send(URL, body, MessageSendOTP2Data.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param voiceId شناسه‌ی فایل صوتی پیش‌اعلان
     * @param code    کد تاییدی که برای گیرنده خوانده می‌شود
     * @param number  شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendOTP2Data> post(String voiceId, String code, String number) {
        return post(voiceId, code, number, defaultTimeout());
    }
}
