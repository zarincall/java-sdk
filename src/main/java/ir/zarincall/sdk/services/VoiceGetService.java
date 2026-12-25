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
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param Data      مشخصات فایل صوتی
     */
    public record VoiceGetData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("Data") VoiceDataModel Data) implements ApiResult {
    }

    /**
     * مشخصات یک فایل صوتی
     *
     * @param VoiceID       شناسه‌ی فایل صوتی
     * @param AddDate       تاریخ درج (میلادی)
     * @param AddDateFarsi  تاریخ درج (شمسی)
     * @param Title         عنوان فایل صوتی
     * @param Duration      مدت فایل صوتی به ثانیه
     * @param VoiceStatus   وضعیت فایل صوتی: 0، 2 یا 3
     * @param MediaTypeName نوع محتوای فایل
     * @param DataSize      حجم فایل به بایت
     * @param StoreForEver  وضعیت ذخیره‌ی بلندمدت
     */
    public record VoiceDataModel(
            @JsonProperty("VoiceID") String VoiceID,
            @JsonProperty("AddDate") String AddDate,
            @JsonProperty("AddDateFarsi") String AddDateFarsi,
            @JsonProperty("Title") String Title,
            @JsonProperty("Duration") int Duration,
            @JsonProperty("VoiceStatus") int VoiceStatus,
            @JsonProperty("MediaTypeName") String MediaTypeName,
            @JsonProperty("DataSize") long DataSize,
            @JsonProperty("StoreForEver") boolean StoreForEver) {
    }

    /**
     * مشخصات یک فایل صوتی ذخیره‌شده
     *
     * @param voiceId        شناسه‌ی فایل صوتی
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return مشخصات فایل در Data()
     */
    public static VoiceGetData post(String voiceId, int timeoutSeconds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("VoiceID", voiceId);

        return ZarinCallClient.send(URL, body, VoiceGetData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param voiceId شناسه‌ی فایل صوتی
     * @return مشخصات فایل در Data()
     */
    public static VoiceGetData post(String voiceId) {
        return post(voiceId, ZarinCallConfig.timeoutSeconds);
    }
}
