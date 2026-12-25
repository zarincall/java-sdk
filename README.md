<div dir="rtl">

# زرین کال – SDK رسمی برای Java

## ۱. معرفی زرین کال

**زرین کال** پلتفرم تخصصی **پیام صوتی، تماس تعاملی و هوشمند و کد تایید تلفنی (OTP)** است که صدای کسب‌وکار شما را در چند ثانیه به مشتریانتان می‌رساند. با یک **وب‌سرویس RESTful**، نرم‌افزار شما مستقیماً با موبایل و تلفن ثابت تماس می‌گیرد؛ از ارسال کد تایید تا اطلاع‌رسانی گروهی و گفت‌وگوی تعاملی. با **پایداری ۹۹.۹٪**، پیام‌های مهم خود را با اطمینان به زرین کال بسپارید. همین امروز رایگان ثبت‌نام کنید و با **تماس هدیه** شروع کنید.

### ویژگی‌های کلیدی

- **کد تایید تلفنی (OTP)** روی موبایل و تلفن ثابت
- **کد تایید با پیش‌اعلان صوتی (OTP2)** برای پخش نام برند یا نکات امنیتی پیش از کد
- **پیام صوتی تکی و گروهی** برای اطلاع‌رسانی و کمپین‌های تلفنی
- **تماس تعاملی** با شماره‌گیری مخاطب و پاسخ پیامکی
- **تماس هوشمند**؛ تبدیل متن به صوت با هوش مصنوعی و برقراری تماس
- **شروع رایگان با تماس هدیه** از پنل `https://my.zarincall.ir`
- **کلید به تعداد نامحدود** و امکان **محدودیت IP برای هر کلید**
- احراز هویت استاندارد **Bearer Token** و ورودی و خروجی **JSON**
- **نمونه‌کد آماده برای زبان‌های برنامه‌نویسی** در `https://ws.zarincall.ir/code`
- **محیط تست و مدل‌های JSON** در `https://ws.zarincall.ir/test` و **OpenAPI** در `https://ws.zarincall.ir/json`
- **مستندات Postman** در `https://documenter.getpostman.com/view/15680541/TzRPjUYw`
- **پایداری ۹۹.۹٪**


## ۲. ثبت‌نام و دریافت کلید

1. **ثبت‌نام**: حساب کاربری رایگان خود را در [https://my.zarincall.ir](https://my.zarincall.ir) بسازید. حساب جدید **تماس هدیه** دارد.
2. **ساخت کلید**: وارد پنل [https://my.zarincall.ir](https://my.zarincall.ir) شوید و از منوی **وب سرویس ← کلیدها** کلید بسازید. تعداد کلیدها **نامحدود** است و برای هر کلید می‌توانید **محدودیت IP** تعیین کنید.
3. **قرار دادن کلید در SDK**: کلید را کپی کنید و در متغیر محیطی `ZARINCALL_TOKEN` (یا `ZarinCallConfig.token`) قرار دهید، سپس به بخش ۳ «شروع سریع» بروید. مانده‌ی اعتبار نیز در همان پنل [https://my.zarincall.ir](https://my.zarincall.ir) و با سرویس `User/GetPulse` دیده می‌شود.

> برای هر نرم‌افزار یک کلید مجزا بسازید و پس از تحویل پروژه کلید را حذف کنید.

## ۳. شروع سریع

پیش‌نیاز: **JDK 17 یا بالاتر** (پیشنهادی: 25 LTS)، Maven و کلیدی که در [https://my.zarincall.ir](https://my.zarincall.ir) ساخته‌اید.

**گام ۱ — دریافت و نصب SDK.** دستورهای زیر پروژه را دریافت و در مخزن محلی Maven نصب می‌کنند:

</div>

```bash
git clone https://github.com/zarincall/java-sdk.git
cd java-sdk
mvn install
```

<div dir="rtl">

سپس SDK را به `pom.xml` پروژه‌ی خود اضافه کنید:

</div>

```xml
<dependency>
    <groupId>ir.zarincall</groupId>
    <artifactId>zarincall-sdk</artifactId>
    <version>2.0.0</version>
</dependency>
```

<div dir="rtl">

به‌جای نصب، می‌توانید پوشه‌ی `src/main/java/ir/zarincall` را در پروژه‌ی خود کپی کنید و وابستگی `com.fasterxml.jackson.core:jackson-databind:2.23.1` را به آن بیفزایید.

**گام ۲ — تنظیم کلید.** در PowerShell:

</div>

```powershell
$env:ZARINCALL_TOKEN = "YOUR_API_TOKEN"
```

<div dir="rtl">

در Linux و macOS:

</div>

```bash
export ZARINCALL_TOKEN="YOUR_API_TOKEN"
```

<div dir="rtl">

**گام ۳ — اجرا.** نمونه کد زیر را داخل متد `main` قرار دهید، شماره‌ی خود را بنویسید و برنامه را اجرا کنید.

### نمونه کد شروع سریع

</div>

```java
import ir.zarincall.sdk.services.MessageSendOTPService;
import java.util.Objects;

var result = MessageSendOTPService.post("482615", "09120000000");

if (result.R_Success())
    System.out.println("تماس ثبت شد. شناسه‌ی پیام: " + result.MsgID());
else
    System.out.println("خطا: " + Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

خط `import` در ابتدای فایل قرار می‌گیرد. این نمونه یک تماس واقعی با شماره‌ی واردشده برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند. نمونه‌ی کامل در [Example.java](src/main/java/ir/zarincall/sdk/example/Example.java) آمده است.

سه تنظیم `token`، `timeoutSeconds` و `sslVerify` کنار هم در `ZarinCallConfig` قرار دارند. مقدار Timeout علاوه بر آن، در هر فراخوانی نیز قابل تغییر است:

</div>

```java
import ir.zarincall.sdk.ZarinCallConfig;

ZarinCallConfig.token = System.getenv().getOrDefault("ZARINCALL_TOKEN", "YOUR_API_TOKEN");
ZarinCallConfig.timeoutSeconds = 90;
ZarinCallConfig.sslVerify = true;
```

<div dir="rtl">

### احراز هویت

احراز هویت با استاندارد **Bearer Token** انجام می‌شود. کلید را در پنل [https://my.zarincall.ir](https://my.zarincall.ir) از منوی **وب سرویس ← کلیدها** و به تعداد نامحدود بسازید.

- کافی است `ZarinCallConfig.token` یا متغیر محیطی `ZARINCALL_TOKEN` را تنظیم کنید. SDK کلید را به‌صورت خودکار در هدر <code dir="ltr">Authorization: Bearer {token}</code> همه‌ی درخواست‌ها قرار می‌دهد و هیچ متد سرویسی پارامتر کلید ندارد.
- کلید نامعتبر یا تنظیم‌نشده با `R_Success() == false` و `R_Code() == 403` برمی‌گردد (بخش ۹).
- فاصله و خط جدید ابتدا و انتهای کلید خودکار حذف می‌شود. کلیدی که نویسه‌ی غیرمجاز داشته باشد ارسال نمی‌شود و راهنمای اصلاح آن در <code dir="ltr">R_Message()</code> می‌آید؛ مقدار کلید در این پیام نیست.
- محدودیت IP هر کلید از همان پنل قابل تنظیم است.
- کلید فقط سمت سرور نگه‌داری می‌شود و نباید در برنامه‌ای قرار بگیرد که به دست کاربر نهایی می‌رسد.

### تنظیم Timeout

مقدار سراسری `ZarinCallConfig.timeoutSeconds` برای همه‌ی سرویس‌ها ۹۰ ثانیه است و کل پاسخ را پوشش می‌دهد. در هر فراخوانی می‌توانید آن را با آرگومان آخر (`timeoutSeconds`) تغییر دهید:

</div>

```java
var result = ir.zarincall.sdk.services.MessageSendOTPService.post("482615", "09120000000", 10);
```

<div dir="rtl">

با پایان این زمان، خروجی همان ساختار با `R_Success() == false` و متن خطا در <code dir="ltr">R_Message()</code> است و هیچ استثنایی پرتاب نمی‌شود.

### اعتبارسنجی SSL

تنظیم `ZarinCallConfig.sslVerify` به‌صورت پیش‌فرض `true` است و گواهی سرور `ws.zarincall.ir` را بررسی می‌کند.

- این تنظیم سراسری است، برای همه‌ی متدها یکسان اعمال می‌شود و در هر فراخوانی قابل تغییر نیست.
- فقط اگر محیط داخلی شما خطای گواهی می‌دهد و **فقط به‌صورت موقت** آن را `false` کنید.
- راه‌حل درست، به‌روزرسانی JDK یا افزودن گواهی به `cacerts` است.

> **هشدار:** خاموش کردن اعتبارسنجی SSL امنیت ارتباط را از بین می‌برد.

## ۴. قرارداد خروجی

خروجی هر سرویس همان پاسخ وب‌سرویس زرین کال است، با همان ساختار و همان نام فیلدها در OpenAPI. چهار فیلد وضعیت در همه‌ی سرویس‌ها وجود دارد:

| فیلد | نوع | توضیح |
|---|---|---|
| `R_Success` | `boolean` | فقط در صورت موفق بودن درخواست `true` است |
| `R_Code` | `int` | کد نتیجه‌ی سرویس |
| `R_Error` | `String` | عنوان خطای سرویس |
| `R_Message` | `String` | پیام سرویس یا دلیل خطا |

فیلدهای نتیجه‌ی هر سرویس، مثل `MsgID` یا `Pulse`، کنار همین چهار فیلد می‌آیند. هر فیلد با متد هم‌نام خود خوانده می‌شود؛ مثل <code dir="ltr">result.MsgID()</code>. نوع خروجی هر سرویس یک `record` است که `ApiResult` را پیاده می‌کند؛ سرویس بدون فیلد نتیجه `ApiStatus` را برمی‌گرداند.

> **همیشه اول <code dir="ltr">R_Success()</code> را بررسی کنید، سپس فیلدهای نتیجه را بخوانید.**

الگوی استاندارد مدیریت خطا:

</div>

```java
import ir.zarincall.sdk.services.UserGetPulseService;
import java.util.Objects;

var result = UserGetPulseService.post();

if (!result.R_Success()) {
    System.out.println("خطا " + result.R_Code() + ": " + Objects.toString(result.R_Message(), result.R_Error()));
    return;
}

System.out.println("مانده‌ی اعتبار: " + result.Pulse());
```

<div dir="rtl">

هیچ متدی استثنا پرتاب نمی‌کند و به `try/catch` نیازی نیست. اگر پاسخی از سرور نرسد یا قابل خواندن نباشد، همین چهار فیلد با `R_Success = false`، `R_Code = 0` و متن خطا در `R_Message` برمی‌گردند.

## ۵. فهرست کامل وب‌سرویس‌ها

| سرویس | نام فارسی | شرح مختصر | پیاده‌سازی |
|---|---|---|---|
| `Connection/New` | ایجاد نشست | ایجاد توکن موقت برای اتصال سامانه‌ی شما به زرین کال | [ConnectionNewService.java](src/main/java/ir/zarincall/sdk/services/ConnectionNewService.java) |
| `Connection/Confirm` | تایید نشست | تایید توکن موقت با کد پیامک‌شده و دریافت شناسه‌ی نشست | [ConnectionConfirmService.java](src/main/java/ir/zarincall/sdk/services/ConnectionConfirmService.java) |
| `Connection/IsValid` | بررسی اعتبار نشست | بررسی معتبر بودن یک نشست | [ConnectionIsValidService.java](src/main/java/ir/zarincall/sdk/services/ConnectionIsValidService.java) |
| `Connection/Terminate` | پایان نشست | خاتمه دادن به یک نشست | [ConnectionTerminateService.java](src/main/java/ir/zarincall/sdk/services/ConnectionTerminateService.java) |
| `Connection/Check` | بررسی اتصال | بررسی در دسترس بودن سرور زرین کال | [ConnectionCheckService.java](src/main/java/ir/zarincall/sdk/services/ConnectionCheckService.java) |
| `Message/Send` (GET) | ارسال پیام صوتی | ارسال پیام صوتی با متد GET | [MessageSendService.java](src/main/java/ir/zarincall/sdk/services/MessageSendService.java) |
| `Message/Send` (POST) | ارسال پیام صوتی | ارسال پیام صوتی به یک یا چند گیرنده | [MessageSendService.java](src/main/java/ir/zarincall/sdk/services/MessageSendService.java) |
| `Message/SendIVC` (GET) | ارسال پیام صوتی تعاملی | تماس تعاملی با متد GET | [MessageSendIVCService.java](src/main/java/ir/zarincall/sdk/services/MessageSendIVCService.java) |
| `Message/SendIVC` (POST) | ارسال پیام صوتی تعاملی | تماس تعاملی با دریافت عدد از مخاطب و ارسال پیامک | [MessageSendIVCService.java](src/main/java/ir/zarincall/sdk/services/MessageSendIVCService.java) |
| `Message/SendSmart` | ارسال پیام صوتی هوشمند | تبدیل متن اختصاصی هر گیرنده به صوت و برقراری تماس | [MessageSendSmartService.java](src/main/java/ir/zarincall/sdk/services/MessageSendSmartService.java) |
| `Message/SendOTP` | ارسال کد تایید تلفنی (OTP) | خواندن کد تایید برای گیرنده با تماس تلفنی | [MessageSendOTPService.java](src/main/java/ir/zarincall/sdk/services/MessageSendOTPService.java) |
| `Message/SendOTP2` | ارسال کد تایید با پیش‌اعلان (OTP2) | پخش پیام صوتی دلخواه پیش از خواندن کد تایید | [MessageSendOTP2Service.java](src/main/java/ir/zarincall/sdk/services/MessageSendOTP2Service.java) |
| `Message/Delete` | حذف پیام صوتی | حذف یک پیام ارسالی | [MessageDeleteService.java](src/main/java/ir/zarincall/sdk/services/MessageDeleteService.java) |
| `Message/Get` | دریافت اطلاعات پیام صوتی | وضعیت ارسال و تعداد موفق و ناموفق یک پیام | [MessageGetService.java](src/main/java/ir/zarincall/sdk/services/MessageGetService.java) |
| `User/GetPulse` | دریافت مانده‌ی اعتبار | مانده‌ی اعتبار حساب بر حسب پالس | [UserGetPulseService.java](src/main/java/ir/zarincall/sdk/services/UserGetPulseService.java) |
| `User/TransferPulse` | انتقال اعتبار به کاربر | انتقال پالس از حساب کسب‌وکار به کاربر زیرمجموعه | [UserTransferPulseService.java](src/main/java/ir/zarincall/sdk/services/UserTransferPulseService.java) |
| `User/SignUp` | ثبت‌نام کاربر | ثبت‌نام کاربر زیرمجموعه‌ی کسب‌وکار | [UserSignUpService.java](src/main/java/ir/zarincall/sdk/services/UserSignUpService.java) |
| `Voice/UploadBase64` | بارگذاری فایل صوتی | بارگذاری فایل صوتی با محتوای Base64 | [VoiceUploadBase64Service.java](src/main/java/ir/zarincall/sdk/services/VoiceUploadBase64Service.java) |
| `Voice/Get` | دریافت مشخصات فایل صوتی | مشخصات یک فایل صوتی ذخیره‌شده | [VoiceGetService.java](src/main/java/ir/zarincall/sdk/services/VoiceGetService.java) |
| `Voice/Delete` | حذف فایل صوتی | حذف یک فایل صوتی ذخیره‌شده | [VoiceDeleteService.java](src/main/java/ir/zarincall/sdk/services/VoiceDeleteService.java) |
| `Voice/List` | فهرست فایل‌های صوتی | فهرست صفحه‌بندی‌شده‌ی فایل‌های صوتی حساب | [VoiceListService.java](src/main/java/ir/zarincall/sdk/services/VoiceListService.java) |
| `Voice/Download` | دریافت محتوای فایل صوتی | دریافت نام و محتوای Base64 فایل صوتی | [VoiceDownloadService.java](src/main/java/ir/zarincall/sdk/services/VoiceDownloadService.java) |
| `Voice/TextToVoice` | تبدیل متن به فایل صوتی | ساخت فایل صوتی از متن با گوینده‌ی آقا یا خانم | [VoiceTextToVoiceService.java](src/main/java/ir/zarincall/sdk/services/VoiceTextToVoiceService.java) |

## ۶. راهنمای هر سرویس

همه‌ی کلاس‌ها در بسته‌ی `ir.zarincall.sdk.services` قرار دارند و متد هر کدام `post` است. قطعه‌کدها را داخل یک متد قرار دهید و خط‌های `import` را به ابتدای فایل ببرید.

### ایجاد نشست — Connection/New

ایجاد توکن موقت برای اتصال سامانه‌ی شما به زرین کال.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `businessId` | `String` | بله | شناسه‌ی کسب‌وکار؛ از پشتیبانی زرین کال دریافت می‌شود | `94d26e0b-b7c1-4f83-8a59-f0137bc68e2d` |
| `userId` | `String` | بله | شناسه‌ی کاربر | `3e8b5c71-0f4a-4962-a7d3-91c6e2f80b54` |
| `mobile` | `String` | بله | شماره‌ی موبایل کاربر | `09120000000` |
| `description` | `String` | بله | شرح اتصال | `اتصال نرم‌افزار فروش` |

</div>

```java
import ir.zarincall.sdk.services.ConnectionNewService;
import java.util.Objects;

var result = ConnectionNewService.post(
    "94d26e0b-b7c1-4f83-8a59-f0137bc68e2d",
    "3e8b5c71-0f4a-4962-a7d3-91c6e2f80b54",
    "09120000000", "اتصال نرم‌افزار فروش");

if (result.R_Success())
    System.out.println(result.Token());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "Token": "5B8E10D7-42FA-4C39-B6A5-7D93E1F0C284"
}
```

<div dir="rtl">

> **نکته:** توکن موقت را نگه دارید؛ این مقدار همراه با کد پیامک‌شده به سرویس `Connection/Confirm` داده می‌شود.

### تایید نشست — Connection/Confirm

تایید توکن موقت با کد پیامک‌شده و دریافت شناسه‌ی نشست.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `token` | `String` | بله | توکن موقت دریافت‌شده از سرویس Connection/New | `5B8E10D7-42FA-4C39-B6A5-7D93E1F0C284` |
| `verifyCode` | `String` | بله | کد پیامک‌شده به کاربر | `574026` |

</div>

```java
import ir.zarincall.sdk.services.ConnectionConfirmService;
import java.util.Objects;

var result = ConnectionConfirmService.post(
    "5B8E10D7-42FA-4C39-B6A5-7D93E1F0C284",
    "574026");

if (result.R_Success())
    System.out.println(result.ID());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "ID": "c07f1a96-8d32-4e5b-b148-5a6e93d7204f"
}
```

<div dir="rtl">

> **نکته:** شناسه‌ی نشست را نگه دارید؛ سرویس‌های `Connection/IsValid` و `Connection/Terminate` به آن نیاز دارند.

### بررسی اعتبار نشست — Connection/IsValid

بررسی معتبر بودن یک نشست.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `id` | `String` | بله | شناسه‌ی نشست | `c07f1a96-8d32-4e5b-b148-5a6e93d7204f` |

</div>

```java
import ir.zarincall.sdk.services.ConnectionIsValidService;
import java.util.Objects;

var result = ConnectionIsValidService.post("c07f1a96-8d32-4e5b-b148-5a6e93d7204f");

if (result.R_Success())
    System.out.println("نشست معتبر است.");
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null
}
```

<div dir="rtl">

این سرویس فیلد نتیجه ندارد؛ نتیجه را از <code dir="ltr">R_Success()</code> بخوانید.

> **نکته:** معتبر بودن نشست با <code dir="ltr">R_Success()</code> مشخص می‌شود.

### پایان نشست — Connection/Terminate

خاتمه دادن به یک نشست.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `userId` | `String` | بله | شناسه‌ی کاربر | `3e8b5c71-0f4a-4962-a7d3-91c6e2f80b54` |
| `id` | `String` | بله | شناسه‌ی نشست | `c07f1a96-8d32-4e5b-b148-5a6e93d7204f` |

</div>

```java
import ir.zarincall.sdk.services.ConnectionTerminateService;
import java.util.Objects;

var result = ConnectionTerminateService.post(
    "3e8b5c71-0f4a-4962-a7d3-91c6e2f80b54",
    "c07f1a96-8d32-4e5b-b148-5a6e93d7204f");

if (result.R_Success())
    System.out.println("نشست خاتمه یافت.");
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null
}
```

<div dir="rtl">

این سرویس فیلد نتیجه ندارد؛ نتیجه را از <code dir="ltr">R_Success()</code> بخوانید.

### بررسی اتصال — Connection/Check

بررسی در دسترس بودن سرور زرین کال.

این سرویس پارامتر ورودی ندارد.

</div>

```java
import ir.zarincall.sdk.services.ConnectionCheckService;
import java.util.Objects;

var result = ConnectionCheckService.get();

if (result.R_Success())
    System.out.println(result.R_Message());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

پاسخ سرور فقط یک متن است که با `ok` شروع می‌شود و SDK آن را در `R_Message` می‌گذارد؛ مثل `ok-639337525814345107`.

> **نکته:** این سرویس به کلید نیاز ندارد، پس درستی کلید را نشان نمی‌دهد.

### ارسال پیام صوتی — Message/Send (GET)

ارسال پیام صوتی با متد GET.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `voiceId` | `String` | بله | شناسه‌ی فایل صوتی | `6F2C9A14-73B8-4D05-9E61-C8A7150B3D92` |
| `numbers` | `String` | بله | شماره‌ی گیرنده با صفر ابتدایی | `09120000000` |

</div>

```java
import ir.zarincall.sdk.services.MessageSendService;
import java.util.Objects;

var result = MessageSendService.get("6F2C9A14-73B8-4D05-9E61-C8A7150B3D92", "09120000000");

if (result.R_Success())
    System.out.println(result.MsgID());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "MsgID": "A41D7E30-5C96-4B28-8F17-2E90B6D4735C"
}
```

<div dir="rtl">

> **نکته:** این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند. در متد GET، کلید در آدرس ارسال می‌شود و ممکن است در لاگ سرور یا پروکسی بماند؛ نسخه‌ی POST پیشنهاد می‌شود.

### ارسال پیام صوتی — Message/Send (POST)

ارسال پیام صوتی به یک یا چند گیرنده.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `voiceId` | `String` | بله | شناسه‌ی فایل صوتی | `6F2C9A14-73B8-4D05-9E61-C8A7150B3D92` |
| `numbers` | <code dir="ltr">List&lt;String&gt;</code> | بله | فهرست شماره‌ی گیرندگان با صفر ابتدایی | <code dir="ltr">["09120000000", "02100000000"]</code> |

</div>

```java
import ir.zarincall.sdk.services.MessageSendService;

import java.util.*;

var result = MessageSendService.post(
    "6F2C9A14-73B8-4D05-9E61-C8A7150B3D92",
    List.of("09120000000", "02100000000"));

if (result.R_Success())
    System.out.println(result.MsgID());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "MsgID": "A41D7E30-5C96-4B28-8F17-2E90B6D4735C"
}
```

<div dir="rtl">

> **نکته:** این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند. `MsgID` را برای دریافت وضعیت با `Message/Get` نگه دارید.

### ارسال پیام صوتی تعاملی — Message/SendIVC (GET)

تماس تعاملی با متد GET.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `voiceId` | `String` | بله | شناسه‌ی فایل صوتی | `6F2C9A14-73B8-4D05-9E61-C8A7150B3D92` |
| `numbers` | `String` | بله | شماره‌ی گیرنده با صفر ابتدایی | `09120000000` |
| `digit` | `int` | بله | عدد تعاملی که مخاطب شماره‌گیری می‌کند | `2` |
| `sms` | `String` | خیر | متن پیامک تعاملی | `درخواست شما ثبت شد.` |

</div>

```java
import ir.zarincall.sdk.services.MessageSendIVCService;
import java.util.Objects;

var result = MessageSendIVCService.get("6F2C9A14-73B8-4D05-9E61-C8A7150B3D92", "09120000000", 2, "درخواست شما ثبت شد.");

if (result.R_Success())
    System.out.println(result.MsgID());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "MsgID": "A41D7E30-5C96-4B28-8F17-2E90B6D4735C"
}
```

<div dir="rtl">

> **نکته:** این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند. در متد GET، کلید در آدرس ارسال می‌شود و ممکن است در لاگ سرور یا پروکسی بماند؛ نسخه‌ی POST پیشنهاد می‌شود.

### ارسال پیام صوتی تعاملی — Message/SendIVC (POST)

تماس تعاملی با دریافت عدد از مخاطب و ارسال پیامک.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `voiceId` | `String` | بله | شناسه‌ی فایل صوتی | `6F2C9A14-73B8-4D05-9E61-C8A7150B3D92` |
| `numbers` | <code dir="ltr">List&lt;String&gt;</code> | بله | فهرست شماره‌ی گیرندگان با صفر ابتدایی | <code dir="ltr">["09120000000", "02100000000"]</code> |
| `digit` | `int` | بله | عدد تعاملی که مخاطب شماره‌گیری می‌کند | `5` |
| `sms` | `String` | بله | متن پیامک تعاملی | `از همراهی شما سپاسگزاریم.` |

</div>

```java
import ir.zarincall.sdk.services.MessageSendIVCService;

import java.util.*;

var result = MessageSendIVCService.post(
    "6F2C9A14-73B8-4D05-9E61-C8A7150B3D92",
    List.of("09120000000"), 5, "از همراهی شما سپاسگزاریم.");

if (result.R_Success())
    System.out.println(result.MsgID());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "MsgID": "A41D7E30-5C96-4B28-8F17-2E90B6D4735C"
}
```

<div dir="rtl">

> **نکته:** این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند. در فایل صوتی، عدد تعاملی را به مخاطب اعلام کنید.

### ارسال پیام صوتی هوشمند — Message/SendSmart

تبدیل متن اختصاصی هر گیرنده به صوت و برقراری تماس.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `data` | <code dir="ltr">List&lt;SmartModel&gt;</code> | بله | فهرست پیام‌ها؛ برای هر گیرنده یک عضو | جدول SmartModel |

عضوهای `SmartModel`:

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `text` | `String` | بله | متن پیام صوتی همین گیرنده | `نوبت شما فردا ساعت ده صبح است.` |
| `number` | `String` | بله | شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی | `09120000000` |
| `gender` | `int` | بله | گوینده: آقا = 1، خانم = 2 | `2` |
| `speechType` | `int` | بله | موتور تبدیل متن به صوت: هوش مصنوعی = 1، نسل قبل = 2 | `1` |
| `digit` | `int` | بله | عدد تعاملی که مخاطب شماره‌گیری می‌کند | `5` |
| `sms` | `String` | خیر | متن پیامک تعاملی | `از همراهی شما سپاسگزاریم.` |

</div>

```java
import ir.zarincall.sdk.services.MessageSendSmartService;
import ir.zarincall.sdk.services.MessageSendSmartService.SmartModel;
import java.util.*;

var result = MessageSendSmartService.post(List.of(
    new SmartModel("نوبت شما فردا ساعت ده صبح است.", "09120000000", 2, 1, 5),
    new SmartModel("سفارش شما آماده‌ی تحویل است.", "02100000000", 2, 1, 5)));

if (result.R_Success())
    System.out.println(result.MsgIDs());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "MsgIDs": [
    "A41D7E30-5C96-4B28-8F17-2E90B6D4735C",
    "D95B0F62-18E4-47AC-93D0-6B7F2CA8E513"
  ]
}
```

<div dir="rtl">

> **نکته:** این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند. برای ارسال پیامک تعاملی، `sms` را به‌عنوان آخرین مقدار `SmartModel` بدهید.

### ارسال کد تایید تلفنی (OTP) — Message/SendOTP

خواندن کد تایید برای گیرنده با تماس تلفنی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `code` | `String` | بله | کد تاییدی که برای گیرنده خوانده می‌شود | `482615` |
| `number` | `String` | بله | شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی | `09120000000` |

</div>

```java
import ir.zarincall.sdk.services.MessageSendOTPService;
import java.util.Objects;

var result = MessageSendOTPService.post("482615", "09120000000");

if (result.R_Success())
    System.out.println(result.MsgID());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "MsgID": "A41D7E30-5C96-4B28-8F17-2E90B6D4735C"
}
```

<div dir="rtl">

> **نکته:** این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند. کد را سمت سرور خود تولید و نگه‌داری کنید (سناریوی ۱ در بخش ۷).

### ارسال کد تایید با پیش‌اعلان (OTP2) — Message/SendOTP2

پخش پیام صوتی دلخواه پیش از خواندن کد تایید.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `voiceId` | `String` | بله | شناسه‌ی فایل صوتی پیش‌اعلان | `6F2C9A14-73B8-4D05-9E61-C8A7150B3D92` |
| `code` | `String` | بله | کد تاییدی که برای گیرنده خوانده می‌شود | `482615` |
| `number` | `String` | بله | شماره‌ی موبایل یا تلفن ثابت گیرنده با صفر ابتدایی | `09120000000` |

</div>

```java
import ir.zarincall.sdk.services.MessageSendOTP2Service;
import java.util.Objects;

var result = MessageSendOTP2Service.post(
    "6F2C9A14-73B8-4D05-9E61-C8A7150B3D92",
    "482615", "09120000000");

if (result.R_Success())
    System.out.println(result.MsgID());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "MsgID": "A41D7E30-5C96-4B28-8F17-2E90B6D4735C"
}
```

<div dir="rtl">

> **نکته:** این سرویس تماس واقعی برقرار می‌کند و اعتبار حساب شما را مصرف می‌کند. فایل پیش‌اعلان را یک بار با `Voice/UploadBase64` یا `Voice/TextToVoice` بسازید و شناسه‌ی آن را نگه دارید.

### حذف پیام صوتی — Message/Delete

حذف یک پیام ارسالی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `msgId` | `String` | بله | شناسه‌ی پیام صوتی | `A41D7E30-5C96-4B28-8F17-2E90B6D4735C` |

</div>

```java
import ir.zarincall.sdk.services.MessageDeleteService;
import java.util.Objects;

var result = MessageDeleteService.post("A41D7E30-5C96-4B28-8F17-2E90B6D4735C");

if (result.R_Success())
    System.out.println("پیام حذف شد.");
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null
}
```

<div dir="rtl">

این سرویس فیلد نتیجه ندارد؛ نتیجه را از <code dir="ltr">R_Success()</code> بخوانید.

> **نکته:** این سرویس پیام را از حساب شما حذف می‌کند؛ پیش از فراخوانی از درستی شناسه مطمئن شوید.

### دریافت اطلاعات پیام صوتی — Message/Get

وضعیت ارسال و تعداد موفق و ناموفق یک پیام.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `msgId` | `String` | بله | شناسه‌ی پیام صوتی | `A41D7E30-5C96-4B28-8F17-2E90B6D4735C` |

</div>

```java
import ir.zarincall.sdk.services.MessageGetService;
import java.util.Objects;

var result = MessageGetService.post("A41D7E30-5C96-4B28-8F17-2E90B6D4735C");

if (result.R_Success())
    System.out.println("موفق: " + result.Data().RecSuccess()
        + "، ناموفق: " + result.Data().RecFailed());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "Data": {
    "MsgID": "A41D7E30-5C96-4B28-8F17-2E90B6D4735C",
    "VoiceID": "6F2C9A14-73B8-4D05-9E61-C8A7150B3D92",
    "Title": "یادآوری نوبت",
    "AddDate": "2026-12-20T09:15:00",
    "AddDateFarsi": "1405/9/29 09:15:00",
    "ScheduleDate": "2026-12-20T09:15:00",
    "ScheduleDateFarsi": "1405/9/29 09:15:00",
    "RecCount": 250,
    "SendStatus": 3,
    "SendDate": "2026-12-20T09:16:00",
    "SendDateFarsi": "1405/9/29 09:16:00",
    "RecSuccess": 243,
    "RecFailed": 7,
    "SendDes": null
  }
}
```

<div dir="rtl">

> **نکته:** اطلاعات پیام داخل <code dir="ltr">result.Data()</code> است. `SendStatus` عدد صحیح و یکی از مقدارهای `0`، `1`، `2`، `3`، `4`، `5`، `6` و `8` است.

### دریافت مانده‌ی اعتبار — User/GetPulse

مانده‌ی اعتبار حساب بر حسب پالس.

این سرویس پارامتر ورودی ندارد.

</div>

```java
import ir.zarincall.sdk.services.UserGetPulseService;
import java.util.Objects;

var result = UserGetPulseService.post();

if (result.R_Success())
    System.out.println(result.Pulse());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "Pulse": 52400
}
```

<div dir="rtl">

> **نکته:** این سرویس تماسی برقرار نمی‌کند و برای بررسی درستی کلید نیز مناسب است (بخش ۸).

### انتقال اعتبار به کاربر — User/TransferPulse

انتقال پالس از حساب کسب‌وکار به کاربر زیرمجموعه.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `userId` | `String` | بله | شناسه‌ی کاربر گیرنده‌ی اعتبار | `3e8b5c71-0f4a-4962-a7d3-91c6e2f80b54` |
| `pulseAmount` | `int` | بله | مقدار پالس برای انتقال | `5000` |
| `description` | `String` | بله | شرح انتقال | `شارژ ماهانه‌ی شعبه` |

</div>

```java
import ir.zarincall.sdk.services.UserTransferPulseService;
import java.util.Objects;

var result = UserTransferPulseService.post(
    "3e8b5c71-0f4a-4962-a7d3-91c6e2f80b54",
    5000, "شارژ ماهانه‌ی شعبه");

if (result.R_Success())
    System.out.println("اعتبار منتقل شد.");
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null
}
```

<div dir="rtl">

این سرویس فیلد نتیجه ندارد؛ نتیجه را از <code dir="ltr">R_Success()</code> بخوانید.

> **نکته:** این سرویس اعتبار را از حساب شما منتقل می‌کند؛ پیش از فراخوانی، شناسه‌ی کاربر و مقدار پالس را بررسی کنید.

### ثبت‌نام کاربر — User/SignUp

ثبت‌نام کاربر زیرمجموعه‌ی کسب‌وکار.

پارامترها به همین ترتیب در `UserSignUpRequest` قرار می‌گیرند:

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `mobile` | `String` | بله | شماره‌ی موبایل | `09120000000` |
| `domain` | `String` | خیر | دامنه‌ی کسب‌وکار؛ از پشتیبانی زرین کال دریافت می‌شود | `دامنه‌ی دریافتی از پشتیبانی` |
| `ownerCode` | `String` | خیر | کد کاربر معرف، برای کارمزد معرفی | `کد معرف` |
| `firstName` | `String` | خیر | نام | `نام کاربر` |
| `lastName` | `String` | خیر | نام خانوادگی | `نام خانوادگی کاربر` |
| `company` | `String` | خیر | نام شرکت یا کسب‌وکار | `نام شرکت کاربر` |
| `email` | `String` | خیر | نشانی ایمیل | `نشانی ایمیل کاربر` |

</div>

```java
import ir.zarincall.sdk.services.UserSignUpService;
import ir.zarincall.sdk.services.UserSignUpService.UserSignUpRequest;
import java.util.Objects;

var result = UserSignUpService.post(new UserSignUpRequest(
    "09120000000", "دامنه‌ی دریافتی از پشتیبانی", null,
    "نام کاربر", "نام خانوادگی کاربر", null, null));

if (result.R_Success())
    System.out.println(result.ID());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "ID": "3e8b5c71-0f4a-4962-a7d3-91c6e2f80b54"
}
```

<div dir="rtl">

> **نکته:** مقدار `domain` را پیش از استفاده از پشتیبانی زرین کال دریافت کنید. برای پارامتر اختیاری بدون مقدار، `null` بدهید؛ این پارامترها ارسال نمی‌شوند.

### بارگذاری فایل صوتی — Voice/UploadBase64

بارگذاری فایل صوتی با محتوای Base64.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `fileName` | `String` | بله | نام فایل همراه با پسوند | `welcome.wav` |
| `fileByteBase64` | `String` | بله | محتوای فایل به‌صورت Base64 | رشته‌ی Base64 فایل |

</div>

```java
import ir.zarincall.sdk.services.VoiceUploadBase64Service;

import java.nio.file.Path;
import java.util.Objects;

var result = VoiceUploadBase64Service.post(Path.of("welcome.wav"));

if (result.R_Success())
    System.out.println(result.VoiceID());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "VoiceID": "6F2C9A14-73B8-4D05-9E61-C8A7150B3D92"
}
```

<div dir="rtl">

> **نکته:** برای بارگذاری از روی دیسک کافی است مسیر فایل را به <code dir="ltr">post(Path)</code> بدهید؛ SDK نام و محتوای Base64 را خودش آماده می‌کند. اگر فایل در دسترس نباشد، <code dir="ltr">R_Success()</code> برابر `false` است و دلیل در <code dir="ltr">R_Message()</code> می‌آید. اگر محتوای Base64 را از پیش دارید، از <code dir="ltr">post(fileName, fileByteBase64)</code> استفاده کنید.

### دریافت مشخصات فایل صوتی — Voice/Get

مشخصات یک فایل صوتی ذخیره‌شده.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `voiceId` | `String` | بله | شناسه‌ی فایل صوتی | `6F2C9A14-73B8-4D05-9E61-C8A7150B3D92` |

</div>

```java
import ir.zarincall.sdk.services.VoiceGetService;
import java.util.Objects;

var result = VoiceGetService.post("6F2C9A14-73B8-4D05-9E61-C8A7150B3D92");

if (result.R_Success())
    System.out.println(result.Data().Title() + ": " + result.Data().Duration());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "Data": {
    "VoiceID": "6F2C9A14-73B8-4D05-9E61-C8A7150B3D92",
    "AddDate": "2026-12-20T09:15:00",
    "AddDateFarsi": "1405/9/29 09:15:00",
    "Title": "یادآوری نوبت",
    "Duration": 18,
    "VoiceStatus": 2,
    "MediaTypeName": "audio/mpeg",
    "DataSize": 288044,
    "StoreForEver": true
  }
}
```

<div dir="rtl">

> **نکته:** مشخصات فایل داخل <code dir="ltr">result.Data()</code> است. `VoiceStatus` عدد صحیح و یکی از مقدارهای `0`، `2` و `3` است.

### حذف فایل صوتی — Voice/Delete

حذف یک فایل صوتی ذخیره‌شده.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `voiceId` | `String` | بله | شناسه‌ی فایل صوتی | `6F2C9A14-73B8-4D05-9E61-C8A7150B3D92` |

</div>

```java
import ir.zarincall.sdk.services.VoiceDeleteService;
import java.util.Objects;

var result = VoiceDeleteService.post("6F2C9A14-73B8-4D05-9E61-C8A7150B3D92");

if (result.R_Success())
    System.out.println("فایل صوتی حذف شد.");
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null
}
```

<div dir="rtl">

این سرویس فیلد نتیجه ندارد؛ نتیجه را از <code dir="ltr">R_Success()</code> بخوانید.

> **نکته:** این سرویس فایل صوتی را از حساب شما حذف می‌کند؛ پیش از فراخوانی از درستی شناسه مطمئن شوید.

### فهرست فایل‌های صوتی — Voice/List

فهرست صفحه‌بندی‌شده‌ی فایل‌های صوتی حساب.

پارامترها به همین ترتیب در `VoiceListRequest` قرار می‌گیرند:

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `addDateFrom` | `String` | خیر | فیلتر از تاریخ درج (میلادی) | `2026-12-01T00:00:00` |
| `addDateTo` | `String` | خیر | فیلتر تا تاریخ درج (میلادی) | `2026-12-20T23:59:59` |
| `voiceStatus` | `Integer` | خیر | فیلتر وضعیت فایل صوتی: 0، 2 یا 3 | `2` |
| `page` | `Integer` | خیر | شماره‌ی صفحه؛ پیش‌فرض 1 | `1` |
| `pageSize` | `Integer` | خیر | تعداد در هر صفحه؛ پیش‌فرض 100 | `20` |
| `search` | `String` | خیر | کلیدواژه‌ی جستجو | `نوبت` |

</div>

```java
import ir.zarincall.sdk.services.VoiceListService;
import ir.zarincall.sdk.services.VoiceListService.VoiceListRequest;
import java.util.Objects;

var result = VoiceListService.post(new VoiceListRequest(null, null, null, 1, 20, "نوبت"));

if (result.R_Success())
    System.out.println("تعداد: " + result.DataList().size());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "DataList": [
    {
      "VoiceID": "6F2C9A14-73B8-4D05-9E61-C8A7150B3D92",
      "AddDate": "2026-12-20T09:15:00",
      "AddDateFarsi": "1405/9/29 09:15:00",
      "Title": "یادآوری نوبت",
      "Duration": 18,
      "VoiceStatus": 2,
      "MediaTypeName": "audio/mpeg",
      "DataSize": 288044,
      "StoreForEver": true
    }
  ]
}
```

<div dir="rtl">

> **نکته:** فهرست فایل‌ها داخل <code dir="ltr">result.DataList()</code> است و مشخصات هر عضو با خروجی `Voice/Get` یکسان است. برای فهرست بدون فیلتر، <code dir="ltr">post()</code> یا <code dir="ltr">post(new VoiceListRequest(page, pageSize))</code> را فراخوانی کنید.

### دریافت محتوای فایل صوتی — Voice/Download

دریافت نام و محتوای Base64 فایل صوتی.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `voiceId` | `String` | بله | شناسه‌ی فایل صوتی | `6F2C9A14-73B8-4D05-9E61-C8A7150B3D92` |

</div>

```java
import ir.zarincall.sdk.services.VoiceDownloadService;
import java.util.Objects;

var result = VoiceDownloadService.post("6F2C9A14-73B8-4D05-9E61-C8A7150B3D92");

if (result.R_Success())
    System.out.println(result.FileName() + ": " + result.FileByteBase64().length());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "FileName": "welcome.wav",
  "FileByteBase64": "UklGRiQAAABXQVZF..."
}
```

<div dir="rtl">

> **نکته:** برای ذخیره‌ی فایل، `FileByteBase64` را با `Base64.getDecoder().decode` به بایت تبدیل کنید و نام و مسیر فایل را خود برنامه تعیین کند.

### تبدیل متن به فایل صوتی — Voice/TextToVoice

ساخت فایل صوتی از متن با گوینده‌ی آقا یا خانم.

| نام | نوع | اجباری | توضیح | نمونه‌مقدار |
|---|---|---|---|---|
| `title` | `String` | بله | عنوان فایل صوتی | `یادآوری نوبت` |
| `gender` | `int` | بله | گوینده: آقا = 1، خانم = 2 | `2` |
| `text` | `String` | بله | متن فایل صوتی | `نوبت شما فردا ساعت ده صبح است.` |
| `saveDays` | `int` | بله | مدت نگه‌داری فایل به روز؛ 0 یعنی فقط تبدیل | `7` |
| `speechType` | `int` | بله | موتور تبدیل متن به صوت: هوش مصنوعی = 1، نسل قبل = 2 | `1` |

</div>

```java
import ir.zarincall.sdk.services.VoiceTextToVoiceService;
import java.util.Objects;

var result = VoiceTextToVoiceService.post(
    "یادآوری نوبت", 2, "نوبت شما فردا ساعت ده صبح است.", 7, 1);

if (result.R_Success())
    System.out.println(result.VoiceID());
else
    System.out.println(Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

نمونه‌ی خروجی:

</div>

```json
{
  "R_Success": true,
  "R_Code": 200,
  "R_Error": null,
  "R_Message": null,
  "VoiceID": "6F2C9A14-73B8-4D05-9E61-C8A7150B3D92",
  "VoiceBase64": null
}
```

<div dir="rtl">

> **نکته:** با `saveDays` بزرگ‌تر از صفر، `VoiceID` و با `saveDays` برابر صفر، `VoiceBase64` برمی‌گردد.

## ۷. سناریوهای پرکاربرد

در هر سه سناریو ورودی پیش از ارسال بررسی می‌شود، هر مرحله یک فراخوانی دارد و پس از `R_Success() == false` برنامه پیام را نمایش می‌دهد و متوقف می‌شود.

### سناریو ۱ — ورود با کد تایید تلفنی

کد سمت برنامه تولید می‌شود، پنج دقیقه اعتبار دارد، پس از مصرف حذف می‌شود و ارسال مجدد آن تا دو دقیقه ممکن نیست.

</div>

```java
import ir.zarincall.sdk.services.MessageSendOTPService;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class OtpLogin {
    private record Otp(String code, Instant sentAt) { }
    private final ConcurrentHashMap<String, Otp> store = new ConcurrentHashMap<>();
    private final SecureRandom random = new SecureRandom();
    public String send(String number) {
        if (number == null || !number.matches("0[0-9]{10}")) return "شماره معتبر نیست.";
        Otp last = store.get(number);
        if (last != null && last.sentAt().plusSeconds(120).isAfter(Instant.now())) return "برای ارسال مجدد کمی صبر کنید.";
        Otp otp = new Otp(String.valueOf(random.nextInt(100000, 1000000)), Instant.now());
        store.put(number, otp);
        var result = MessageSendOTPService.post(otp.code(), number);
        return result.R_Success() ? "کد تایید با تماس تلفنی برای شما خوانده می‌شود." : Objects.toString(result.R_Message(), result.R_Error());
    }
    public boolean verify(String number, String input) {
        Otp otp = store.get(number);
        if (otp == null || !otp.code().equals(input)) return false;
        return store.remove(number, otp) && otp.sentAt().plusSeconds(300).isAfter(Instant.now());
    }
}
```

<div dir="rtl">

> **هشدار:** کد تایید را در پاسخ HTTP یا لاگ برنگردانید. تعداد دفعات بررسی کد را نیز برای هر شماره محدود کنید. `ConcurrentHashMap` برای تست مناسب است؛ در محیط production از Redis یا Spring Cache با زمان انقضا استفاده کنید.

### سناریو ۲ — پیام صوتی از روی متن

متن به فایل صوتی تبدیل و سپس ارسال می‌شود. `MsgID` را نگه دارید و وضعیت را بعداً، در یک درخواست جداگانه، با متد `status` دریافت کنید.

</div>

```java
import ir.zarincall.sdk.services.*;
import java.util.*;

public class VoiceMessage {
    public static String send(String text, String number) {
        if (text == null || text.isBlank()) return "متن پیام خالی است.";
        if (number == null || !number.matches("0[0-9]{10}")) return "شماره معتبر نیست.";

        var voice = VoiceTextToVoiceService.post("یادآوری نوبت", 2, text, 7, 1);
        if (!voice.R_Success()) return "خطا در ساخت صوت: " + Objects.toString(voice.R_Message(), voice.R_Error());
        if (voice.VoiceID() == null) return "شناسه‌ی فایل صوتی دریافت نشد.";

        var message = MessageSendService.post(voice.VoiceID(), List.of(number));
        if (!message.R_Success()) return "خطا در ارسال: " + Objects.toString(message.R_Message(), message.R_Error());
        return "شناسه‌ی پیام (MsgID): " + message.MsgID();
    }

    public static String status(String msgId) {
        var status = MessageGetService.post(msgId);
        if (!status.R_Success()) return "خطا در دریافت وضعیت: " + Objects.toString(status.R_Message(), status.R_Error());
        var info = status.Data();
        return "موفق: " + info.RecSuccess() + "، ناموفق: " + info.RecFailed();
    }
}
```

<div dir="rtl">

### سناریو ۳ — بررسی مانده‌ی اعتبار پیش از ارسال گروهی

حداقل اعتبار لازم را خود برنامه تعیین می‌کند و ارسال فقط در صورت کافی بودن مانده انجام می‌شود.

</div>

```java
import ir.zarincall.sdk.services.*;
import java.util.*;

public class BulkMessage {
    private static final int MINIMUM_PULSE = 1000;

    public static String send(String voiceId, List<String> numbers) {
        if (numbers.isEmpty() || !numbers.stream().allMatch(number -> number.matches("0[0-9]{10}")))
            return "فهرست گیرندگان معتبر نیست.";

        var balance = UserGetPulseService.post();
        if (!balance.R_Success()) return "خطا در دریافت اعتبار: " + Objects.toString(balance.R_Message(), balance.R_Error());
        if (balance.Pulse() < MINIMUM_PULSE) return "اعتبار کافی نیست.";

        var message = MessageSendService.post(voiceId, numbers);
        if (!message.R_Success()) return "خطا در ارسال: " + Objects.toString(message.R_Message(), message.R_Error());
        return "شناسه‌ی پیام (MsgID): " + message.MsgID();
    }
}
```

<div dir="rtl">

## ۸. بررسی اتصال و کلید

این دو گام هیچ تماسی برقرار نمی‌کنند.

**گام ۱ — مسیر شبکه.** دستور زیر را روی سرور خود اجرا کنید:

</div>

```bash
curl https://ws.zarincall.ir/apiv2/Connection/Check
```

<div dir="rtl">

پاسخ متنی که با `ok` شروع می‌شود یعنی سرور زرین کال در دسترس است. این سرویس به کلید نیاز ندارد، پس درستی کلید را نشان نمی‌دهد. همین بررسی با سرویس `Connection/Check` در خود SDK هم انجام می‌شود.

**گام ۲ — درستی کلید.** این قطعه کد برای health check در Spring Boot نیز مناسب است:

</div>

```java
import ir.zarincall.sdk.services.UserGetPulseService;
import java.util.Objects;

var result = UserGetPulseService.post();

if (result.R_Success())
    System.out.println("کلید معتبر است. مانده‌ی اعتبار: " + result.Pulse());
else
    System.out.println("خطا " + result.R_Code() + ": " + Objects.toString(result.R_Message(), result.R_Error()));
```

<div dir="rtl">

موفق بودن یعنی کلید معتبر است و مانده‌ی اعتبار در `Pulse` برمی‌گردد. کد `403` یعنی کلید نامعتبر است یا IP سرور شما مجاز نیست.

## ۹. مدیریت خطا

فقط <code dir="ltr">R_Success()</code> را بررسی کنید:

- مقدار `true` یعنی سرویس موفق بوده و فیلدهای نتیجه قابل استفاده‌اند.
- هر چیزی غیر از آن یعنی ناموفق؛ دلیل در `R_Message` یا `R_Error` و کد آن در `R_Code` است.

مقدار `R_Code() == 403` یعنی مشکل کلید یا محدودیت IP آن. پاسخ سرور با هر کد HTTP، حتی ۴۰۳، با همین ساختار برمی‌گردد.

خطاهای رایج:

| مشکل | راه‌حل |
|---|---|
| کلید تنظیم نشده است | متغیر محیطی `ZARINCALL_TOKEN` یا `ZarinCallConfig.token` را تنظیم کنید و پس از تغییر متغیر محیطی، برنامه را دوباره اجرا کنید |
| IP سرور مجاز نیست | محدودیت IP کلید را در پنل [https://my.zarincall.ir](https://my.zarincall.ir) بررسی کنید |
| مسیر خروجی سرور بسته است | دسترسی خروجی به `ws.zarincall.ir` روی پورت ۴۴۳ را باز کنید و گام ۱ بخش ۸ را اجرا کنید |
| `SSLHandshakeException` روی JDK قدیمی | JDK را به‌روزرسانی کنید یا گواهی را به `cacerts` بیفزایید؛ `sslVerify` را خاموش نکنید |

> **مهم:** فراخوانی سرویس‌ها را در حلقه‌ی بی‌نهایت قرار ندهید. تکرار خودکار (retry) برای این سرویس‌ها توصیه نمی‌شود، چون هر فراخوانی هزینه دارد.

## ۱۰. نکات امنیتی و عملیاتی

- این SDK را فقط سمت سرور (Spring Boot، Jakarta EE یا سرویس پس‌زمینه) اجرا کنید. آن را در برنامه‌ای که به دست کاربر نهایی می‌رسد (Android، JavaFX یا Swing) قرار ندهید، چون کلید از JAR یا APK قابل استخراج است.
- کلید را در `application.properties` عمومی یا گیت نگذارید؛ از متغیر محیطی یا Vault استفاده کنید.
- پس از تحویل پروژه کلید را حذف کنید و مالک پروژه کلید خودش را بسازد.
- روی فرم‌ها قفل ضد ارسال دوباره بگذارید تا یک درخواست دو بار ثبت نشود.
- ورودی کاربر را قبل از ارسال اعتبارسنجی کنید.
- متدها blocking هستند؛ در محیط reactive یا داخل event loop، آن‌ها را روی `boundedElastic` یا یک Executor جدا اجرا کنید.

## ۱۱. پشتیبانی و منابع

- وب‌سایت: [https://www.zarincall.ir](https://www.zarincall.ir)
- پنل کاربری: [https://my.zarincall.ir](https://my.zarincall.ir)
- نمونه‌کد سایر زبان‌ها: [https://ws.zarincall.ir/code](https://ws.zarincall.ir/code)
- محیط تست: [https://ws.zarincall.ir/test](https://ws.zarincall.ir/test)
- مشخصات OpenAPI: [https://ws.zarincall.ir/json](https://ws.zarincall.ir/json)
- مستندات Postman: [https://documenter.getpostman.com/view/15680541/TzRPjUYw](https://documenter.getpostman.com/view/15680541/TzRPjUYw)
- مخزن: [https://github.com/zarincall/java-sdk](https://github.com/zarincall/java-sdk)
- تعرفه‌ها: [https://www.zarincall.ir/pricing/&lrm;](https://www.zarincall.ir/pricing/)
- تلفن: `90009955`
- ایمیل: [info@zarincall.ir](mailto:info@zarincall.ir)
- نشانی: تهران، خیابان مطهری، پلاک ۲۸
- شبکه‌های اجتماعی: [تلگرام](https://t.me/zarincall)، [بله](https://ble.ir/zarincall)، [روبیکا](https://rubika.ir/zarincall)، [اینستاگرام](https://instagram.com/zarincall)، [لینکدین](https://linkedin.com/company/zarincall)

</div>
