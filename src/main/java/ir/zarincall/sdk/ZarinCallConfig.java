/*
 * ZarinCall Java SDK
 * تنظیمات — تنها فایلی که برای شروع کار باید ویرایش کنید
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk;

/**
 * تنظیمات سراسری SDK: کلید، مهلت پاسخ و اعتبارسنجی SSL
 *
 * <p>این SDK فقط سمت سرور اجرا می‌شود. توکن را در برنامه‌ای که به دست کاربر نهایی می‌رسد
 * (اپ Android، برنامه‌ی JavaFX یا Swing، یا هر JAR توزیع‌شده) قرار ندهید؛
 * توکن از فایل JAR یا APK قابل استخراج است.
 */
public final class ZarinCallConfig {

    private ZarinCallConfig() {
    }

    /** کلید خود را از پنل کاربری https://my.zarincall.ir بسازید */
    public static String token = System.getenv().getOrDefault("ZARINCALL_TOKEN", "YOUR_API_TOKEN");

    /**
     * مهلت سراسری پاسخ به ثانیه — پیش‌فرض سرویس‌های سبک.
     * هر سرویس پیش‌فرض خودش را دارد (سرویس‌های حجیم بیشتر) و در هر فراخوانی
     * با آرگومان timeoutSeconds قابل تغییر است.
     */
    public static int timeoutSeconds = 30;

    /**
     * اعتبارسنجی SSL — فقط اگر سرور شما خطای گواهی می‌دهد این را false کنید.
     * غیرفعال کردن آن امنیت ارتباط را از بین می‌برد.
     * این تنظیم سراسری است و برای همه‌ی سرویس‌ها به‌صورت یکسان اعمال می‌شود.
     */
    public static boolean sslVerify = true;

    // آدرس سرویس ثابت است و در فایل‌های پوشه services تعریف شده است
}
