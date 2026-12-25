/*
 * ZarinCall Java SDK
 * نمونه‌ی استفاده — ارسال کد تایید تلفنی
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.example;

import ir.zarincall.sdk.services.MessageSendOTPService;
import ir.zarincall.sdk.services.MessageSendOTPService.MessageSendOTPData;

import java.util.Objects;

/** نمونه‌ی ارسال کد تایید تلفنی و خواندن نتیجه */
public class Example {

    public static void main(String[] args) {
        // شماره‌ی خودتان را وارد کنید؛ این فراخوانی تماس واقعی برقرار می‌کند
        MessageSendOTPData result = MessageSendOTPService.post("482913", "09120000000");

        if (!result.R_Success()) {
            System.out.println("ارسال انجام نشد: " + Objects.toString(result.R_Message(), result.R_Error()) + " (R_Code: " + result.R_Code() + ")");
            return;
        }

        System.out.println("کد تایید ارسال شد. شناسه‌ی پیام: " + result.MsgID());
    }
}
