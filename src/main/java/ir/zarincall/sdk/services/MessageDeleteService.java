/*
 * ZarinCall Java SDK
 * حذف پیام صوتی
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import ir.zarincall.sdk.ApiStatus;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.LinkedHashMap;
import java.util.Map;

/** حذف یک پیام ارسالی */
public final class MessageDeleteService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Message/Delete";

    private MessageDeleteService() {
    }

    /**
     * حذف یک پیام ارسالی
     *
     * <p>این سرویس داده را از حساب شما حذف می‌کند؛ پیش از فراخوانی از درستی شناسه مطمئن شوید.
     *
     * @param msgId          شناسه‌ی پیام صوتی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return حذف شدن پیام در R_Success()
     */
    public static ApiStatus post(String msgId, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("MsgID", msgId);

        return ZarinCallClient.send(URL, body, ApiStatus.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * <p>این سرویس داده را از حساب شما حذف می‌کند؛ پیش از فراخوانی از درستی شناسه مطمئن شوید.
     *
     * @param msgId شناسه‌ی پیام صوتی
     * @return حذف شدن پیام در R_Success()
     */
    public static ApiStatus post(String msgId) {
        return post(msgId, ZarinCallConfig.timeoutSeconds);
    }
}
