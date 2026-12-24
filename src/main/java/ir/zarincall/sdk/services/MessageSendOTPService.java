/*
 * ZarinCall Java SDK
 * ارسال کد تایید تلفنی (OTP)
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

/** خواندن کد تایید برای گیرنده با تماس تلفنی */
public final class MessageSendOTPService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Message/SendOTP";

    private MessageSendOTPService() {
    }

    /**
     * نتیجه‌ی سرویس ارسال کد تایید تلفنی (OTP)
     *
     * @param msgId شناسه‌ی پیام صوتی
     */
    public record MessageSendOTPData(
            @JsonProperty("MsgID") String msgId) {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ZarinCallConfig.timeoutSeconds;
    }

    /**
     * خواندن کد تایید برای گیرنده با تماس تلفنی
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param code           کد تاییدی که برای گیرنده خوانده می‌شود
     * @param number         شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendOTPData> post(String code, String number, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("Code", code);
        body.put("Number", number);

        return ZarinCallClient.send(URL, body, MessageSendOTPData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * <p>این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند.
     *
     * @param code   کد تاییدی که برای گیرنده خوانده می‌شود
     * @param number شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی
     * @return شناسه‌ی پیام در data().msgId()
     */
    public static ApiResult<MessageSendOTPData> post(String code, String number) {
        return post(code, number, defaultTimeout());
    }
}
