/*
 * ZarinCall Java SDK
 * حذف پیام صوتی
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.LinkedHashMap;
import java.util.Map;

/** حذف یک پیام ارسالی */
public final class MessageDeleteService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Message/Delete";

    private MessageDeleteService() {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ZarinCallConfig.timeoutSeconds;
    }

    /**
     * حذف یک پیام ارسالی
     *
     * <p>این سرویس داده را از حساب شما حذف می‌کند؛ پیش از فراخوانی از درستی شناسه مطمئن شوید.
     *
     * @param msgId          شناسه‌ی پیام صوتی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return حذف شدن پیام در success()
     */
    public static ApiResult<Void> post(String msgId, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("MsgID", msgId);

        return ZarinCallClient.send(URL, body, Void.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * <p>این سرویس داده را از حساب شما حذف می‌کند؛ پیش از فراخوانی از درستی شناسه مطمئن شوید.
     *
     * @param msgId شناسه‌ی پیام صوتی
     * @return حذف شدن پیام در success()
     */
    public static ApiResult<Void> post(String msgId) {
        return post(msgId, defaultTimeout());
    }
}
