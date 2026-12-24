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
     * @param id شناسه‌ی کاربر
     */
    public record UserSignUpData(
            @JsonProperty("ID") String id) {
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

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ZarinCallConfig.timeoutSeconds;
    }

    /**
     * ثبت‌نام کاربر زیرمجموعه‌ی کسب‌وکار
     *
     * @param request        ورودی سرویس
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return شناسه‌ی کاربر در data().id()
     */
    public static ApiResult<UserSignUpData> post(UserSignUpRequest request, int timeoutSeconds) {
        return ZarinCallClient.send(URL, request, UserSignUpData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param request ورودی سرویس
     * @return شناسه‌ی کاربر در data().id()
     */
    public static ApiResult<UserSignUpData> post(UserSignUpRequest request) {
        return post(request, defaultTimeout());
    }
}
