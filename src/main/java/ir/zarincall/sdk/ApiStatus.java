/*
 * ZarinCall Java SDK
 * خروجی سرویس‌هایی که فیلد نتیجه ندارند
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * خروجی سرویس بدون فیلد نتیجه؛ فقط چهار فیلد وضعیت
 *
 * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
 * @param R_Code    کد نتیجه‌ی سرویس
 * @param R_Error   عنوان خطای سرویس
 * @param R_Message پیام سرویس یا دلیل خطا
 */
public record ApiStatus(
        @JsonProperty("R_Success") boolean R_Success,
        @JsonProperty("R_Code") int R_Code,
        @JsonProperty("R_Error") String R_Error,
        @JsonProperty("R_Message") String R_Message) implements ApiResult {
}
