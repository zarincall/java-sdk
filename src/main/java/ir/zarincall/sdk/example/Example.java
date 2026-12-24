/*
 * ZarinCall Java SDK
 * نمونه‌ی استفاده — ارسال کد تایید تلفنی
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.example;

import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.services.MessageSendOTPService;
import ir.zarincall.sdk.services.MessageSendOTPService.MessageSendOTPData;

/** نمونه‌ی ارسال کد تایید تلفنی و خواندن نتیجه */
public class Example {

    public static void main(String[] args) {
        // شماره‌ی خودتان را وارد کنید؛ این فراخوانی تماس واقعی برقرار می‌کند
        ApiResult<MessageSendOTPData> result = MessageSendOTPService.post("482913", "09120000000");

        if (!result.success()) {
            System.out.println("ارسال انجام نشد: " + result.message() + " (code: " + result.code() + ")");
            return;
        }

        System.out.println("کد تایید ارسال شد. شناسه‌ی پیام: " + result.data().msgId());
    }
}
