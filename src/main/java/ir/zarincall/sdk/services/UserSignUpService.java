/*
 * ZarinCall Java SDK
 * ثبت‌نام کاربر
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

/** ثبت‌نام کاربر زیرمجموعه‌ی کسب‌وکار */
public final class UserSignUpService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/User/SignUp";

    private UserSignUpService() {
    }

    /**
     * نتیجه‌ی سرویس ثبت‌نام کاربر
     *
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param ID        شناسه‌ی کاربر
     */
    public record UserSignUpData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("ID") String ID) implements ApiResult {
    }

    /**
     * ورودی سرویس ثبت‌نام کاربر؛ mobile اجباری است و برای بقیه‌ی فیلدها، اگر مقدار ندارند، null بدهید
     *
     * @param mobile    شماره‌ی موبایل (اجباری)
     * @param domain    دامنه‌ی کسب‌وکار؛ از پشتیبانی زرین کال دریافت می‌شود
     * @param ownerCode کد کاربر معرف، برای کارمزد معرفی
     * @param firstName نام
     * @param lastName  نام خانوادگی
     * @param company   نام شرکت یا کسب‌وکار
     * @param email     نشانی ایمیل
     */
    public record UserSignUpRequest(
            @JsonProperty("Mobile") String mobile,
            @JsonProperty("Domain") String domain,
            @JsonProperty("OwnerCode") String ownerCode,
            @JsonProperty("FirstName") String firstName,
            @JsonProperty("LastName") String lastName,
            @JsonProperty("Company") String company,
            @JsonProperty("Email") String email) {
    }

    /**
     * ثبت‌نام کاربر زیرمجموعه‌ی کسب‌وکار
     *
     * @param request        ورودی سرویس
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return شناسه‌ی کاربر در ID()
     */
    public static UserSignUpData post(UserSignUpRequest request, int timeoutSeconds) {
        return ZarinCallClient.send(URL, request, UserSignUpData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param request ورودی سرویس
     * @return شناسه‌ی کاربر در ID()
     */
    public static UserSignUpData post(UserSignUpRequest request) {
        return post(request, ZarinCallConfig.timeoutSeconds);
    }
}
