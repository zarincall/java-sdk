/*
 * ZarinCall Java SDK
 * دریافت مشخصات فایل صوتی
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

/** مشخصات یک فایل صوتی ذخیره‌شده */
public final class VoiceGetService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Voice/Get";

    private VoiceGetService() {
    }

    /**
     * نتیجه‌ی سرویس دریافت مشخصات فایل صوتی
     *
     * @param data مشخصات فایل صوتی
     */
    public record VoiceGetData(
            @JsonProperty("Data") VoiceDataModel data) {
    }

    /**
     * مشخصات یک فایل صوتی
     *
     * @param voiceId       شناسه‌ی فایل صوتی
     * @param addDate       تاریخ درج (میلادی)
     * @param addDateFarsi  تاریخ درج (شمسی)
     * @param title         عنوان فایل صوتی
     * @param duration      مدت فایل صوتی به ثانیه
     * @param voiceStatus   وضعیت فایل صوتی: 0، 2 یا 3
     * @param mediaTypeName نوع محتوای فایل
     * @param dataSize      حجم فایل به بایت
     * @param storeForEver  وضعیت ذخیره‌ی بلندمدت
     */
    public record VoiceDataModel(
            @JsonProperty("VoiceID") String voiceId,
            @JsonProperty("AddDate") String addDate,
            @JsonProperty("AddDateFarsi") String addDateFarsi,
            @JsonProperty("Title") String title,
            @JsonProperty("Duration") int duration,
            @JsonProperty("VoiceStatus") int voiceStatus,
            @JsonProperty("MediaTypeName") String mediaTypeName,
            @JsonProperty("DataSize") long dataSize,
            @JsonProperty("StoreForEver") boolean storeForEver) {
    }

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ZarinCallConfig.timeoutSeconds;
    }

    /**
     * مشخصات یک فایل صوتی ذخیره‌شده
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return مشخصات فایل در data().data()
     */
    public static ApiResult<VoiceGetData> post(String voiceId, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("VoiceID", voiceId);

        return ZarinCallClient.send(URL, body, VoiceGetData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @return مشخصات فایل در data().data()
     */
    public static ApiResult<VoiceGetData> post(String voiceId) {
        return post(voiceId, defaultTimeout());
    }
}
