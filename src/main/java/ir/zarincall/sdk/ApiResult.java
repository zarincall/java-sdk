/*
 * ZarinCall Java SDK
 * قرارداد خروجی همه‌ی سرویس‌ها
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk;

/**
 * فیلدهای وضعیت؛ با همان نام OpenAPI در پاسخ همه‌ی سرویس‌ها.
 * نتیجه‌ی هر سرویس این چهار فیلد و کنار آن‌ها فیلدهای خودش را دارد.
 */
public interface ApiResult {

    /** @return فقط وقتی true است که سرویس موفق بوده باشد */
    boolean R_Success();

    /** @return کد نتیجه‌ی سرویس */
    int R_Code();

    /** @return عنوان خطای سرویس */
    String R_Error();

    /** @return پیام سرویس یا دلیل خطا */
    String R_Message();
}
