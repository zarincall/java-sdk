/*
 * ZarinCall Java SDK
 * دریافت اطلاعات پیام صوتی
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;

import java.util.LinkedHashMap;
import java.util.Map;

/** وضعیت ارسال و تعداد موفق و ناموفق یک پیام */
public final class MessageGetService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Message/Get";

    private MessageGetService() {
    }

    /**
     * نتیجه‌ی سرویس دریافت اطلاعات پیام صوتی
     *
     * @param data اطلاعات پیام صوتی
     */
    public record MessageGetData(
            @JsonProperty("Data") MessageDataModel data) {
    }

    /**
     * اطلاعات یک پیام صوتی
     *
     * @param msgId             شناسه‌ی پیام صوتی
     * @param voiceId           شناسه‌ی فایل صوتی
     * @param title             عنوان پیام صوتی یا کمپین
     * @param addDate           تاریخ ثبت (میلادی)
     * @param addDateFarsi      تاریخ ثبت (شمسی)
     * @param scheduleDate      تاریخ تنظیم‌شده برای ارسال (میلادی)
     * @param scheduleDateFarsi تاریخ تنظیم‌شده برای ارسال (شمسی)
     * @param recCount          تعداد درخواست
     * @param sendStatus        وضعیت ارسال: 0، 1، 2، 3، 4، 5، 6 یا 8
     * @param sendDate          تاریخ انجام ارسال (میلادی)
     * @param sendDateFarsi     تاریخ انجام ارسال (شمسی)
     * @param recSuccess        تعداد ارسال موفق
     * @param recFailed         تعداد ارسال ناموفق
     * @param sendDes           شرح ارسال
     */
    public record MessageDataModel(
            @JsonProperty("MsgID") String msgId,
            @JsonProperty("VoiceID") String voiceId,
            @JsonProperty("Title") String title,
            @JsonProperty("AddDate") String addDate,
            @JsonProperty("AddDateFarsi") String addDateFarsi,
            @JsonProperty("ScheduleDate") String scheduleDate,
            @JsonProperty("ScheduleDateFarsi") String scheduleDateFarsi,
            @JsonProperty("RecCount") int recCount,
            @JsonProperty("SendStatus") int sendStatus,
            @JsonProperty("SendDate") String sendDate,
            @JsonProperty("SendDateFarsi") String sendDateFarsi,
            @JsonProperty("RecSuccess") int recSuccess,
            @JsonProperty("RecFailed") int recFailed,
            @JsonProperty("SendDes") String sendDes) {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ZarinCallConfig.timeoutSeconds;
    }

    /**
     * وضعیت ارسال و تعداد موفق و ناموفق یک پیام
     *
     * @param msgId          شناسه‌ی پیام صوتی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return اطلاعات پیام در data().data()
     */
    public static ApiResult<MessageGetData> post(String msgId, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("MsgID", msgId);

        return ZarinCallClient.send(URL, body, MessageGetData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param msgId شناسه‌ی پیام صوتی
     * @return اطلاعات پیام در data().data()
     */
    public static ApiResult<MessageGetData> post(String msgId) {
        return post(msgId, defaultTimeout());
    }
}
