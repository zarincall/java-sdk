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
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param Data      اطلاعات پیام صوتی
     */
    public record MessageGetData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("Data") MessageDataModel Data) implements ApiResult {
    }

    /**
     * اطلاعات یک پیام صوتی
     *
     * @param MsgID             شناسه‌ی پیام صوتی
     * @param VoiceID           شناسه‌ی فایل صوتی
     * @param Title             عنوان پیام صوتی یا کمپین
     * @param AddDate           تاریخ ثبت (میلادی)
     * @param AddDateFarsi      تاریخ ثبت (شمسی)
     * @param ScheduleDate      تاریخ تنظیم‌شده برای ارسال (میلادی)
     * @param ScheduleDateFarsi تاریخ تنظیم‌شده برای ارسال (شمسی)
     * @param RecCount          تعداد درخواست
     * @param SendStatus        وضعیت ارسال: 0، 1، 2، 3، 4، 5، 6 یا 8
     * @param SendDate          تاریخ انجام ارسال (میلادی)
     * @param SendDateFarsi     تاریخ انجام ارسال (شمسی)
     * @param RecSuccess        تعداد ارسال موفق
     * @param RecFailed         تعداد ارسال ناموفق
     * @param SendDes           شرح ارسال
     */
    public record MessageDataModel(
            @JsonProperty("MsgID") String MsgID,
            @JsonProperty("VoiceID") String VoiceID,
            @JsonProperty("Title") String Title,
            @JsonProperty("AddDate") String AddDate,
            @JsonProperty("AddDateFarsi") String AddDateFarsi,
            @JsonProperty("ScheduleDate") String ScheduleDate,
            @JsonProperty("ScheduleDateFarsi") String ScheduleDateFarsi,
            @JsonProperty("RecCount") int RecCount,
            @JsonProperty("SendStatus") int SendStatus,
            @JsonProperty("SendDate") String SendDate,
            @JsonProperty("SendDateFarsi") String SendDateFarsi,
            @JsonProperty("RecSuccess") int RecSuccess,
            @JsonProperty("RecFailed") int RecFailed,
            @JsonProperty("SendDes") String SendDes) {
    }

    /**
     * وضعیت ارسال و تعداد موفق و ناموفق یک پیام
     *
     * @param msgId          شناسه‌ی پیام صوتی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return اطلاعات پیام در Data()
     */
    public static MessageGetData post(String msgId, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("MsgID", msgId);

        return ZarinCallClient.send(URL, body, MessageGetData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param msgId شناسه‌ی پیام صوتی
     * @return اطلاعات پیام در Data()
     */
    public static MessageGetData post(String msgId) {
        return post(msgId, ZarinCallConfig.timeoutSeconds);
    }
}
