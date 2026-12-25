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
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param MsgID     شناسه‌ی پیام صوتی
     */
    public record MessageSendOTP2Data(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("MsgID") String MsgID) implements ApiResult {
    }

    /**
     * پخش پیام صوتی دلخواه پیش از خواندن کد تایید
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param voiceId        شناسه‌ی فایل صوتی پیش‌اعلان
     * @param code           کد تاییدی که برای گیرنده خوانده می‌شود
     * @param number         شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی پیام در MsgID()
     */
    public static MessageSendOTP2Data post(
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
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param voiceId شناسه‌ی فایل صوتی پیش‌اعلان
     * @param code    کد تاییدی که برای گیرنده خوانده می‌شود
     * @param number  شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی
     * @return شناسه‌ی پیام در MsgID()
     */
    public static MessageSendOTP2Data post(String voiceId, String code, String number) {
        return post(voiceId, code, number, ZarinCallConfig.timeoutSeconds);
    }
}
