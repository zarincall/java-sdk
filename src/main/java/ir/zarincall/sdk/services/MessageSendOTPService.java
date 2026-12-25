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
     * نتیجه‌ی ارسال کد تایید تلفنی
     *
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param MsgID     شناسه‌ی پیام صوتی
     */
    public record MessageSendOTPData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("MsgID") String MsgID) implements ApiResult {
    }

    /**
     * خواندن کد تایید برای گیرنده با تماس تلفنی
     *
     * @param code           کد تاییدی که برای گیرنده خوانده می‌شود
     * @param number         شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی پیام در MsgID()
     */
    public static MessageSendOTPData post(String code, String number, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("Code", code);
        body.put("Number", number);

        return ZarinCallClient.send(URL, body, MessageSendOTPData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param code   کد تاییدی که برای گیرنده خوانده می‌شود
     * @param number شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی
     * @return شناسه‌ی پیام در MsgID()
     */
    public static MessageSendOTPData post(String code, String number) {
        return post(code, number, ZarinCallConfig.timeoutSeconds);
    }
}
