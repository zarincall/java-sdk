/*
 * ZarinCall Java SDK
 * فهرست فایل‌های صوتی
 *
 * https://www.zarincall.ir
 */

package ir.zarincall.sdk.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import ir.zarincall.sdk.ApiResult;
import ir.zarincall.sdk.ZarinCallClient;
import ir.zarincall.sdk.ZarinCallConfig;
import ir.zarincall.sdk.services.VoiceGetService.VoiceDataModel;

import java.util.List;

/** فهرست صفحه‌بندی‌شده‌ی فایل‌های صوتی حساب */
public final class VoiceListService {

    private static final String URL = "https://ws.zarincall.ir/apiv2/Voice/List";

    private VoiceListService() {
    }

    /**
     * نتیجه‌ی سرویس فهرست فایل‌های صوتی
     *
     * @param R_Success فقط وقتی true است که سرویس موفق بوده باشد
     * @param R_Code    کد نتیجه‌ی سرویس
     * @param R_Error   عنوان خطای سرویس
     * @param R_Message پیام سرویس یا دلیل خطا
     * @param DataList  فهرست فایل‌های صوتی
     */
    public record VoiceListData(
            @JsonProperty("R_Success") boolean R_Success,
            @JsonProperty("R_Code") int R_Code,
            @JsonProperty("R_Error") String R_Error,
            @JsonProperty("R_Message") String R_Message,
            @JsonProperty("DataList") List<VoiceDataModel> DataList) implements ApiResult {
    }

    /**
     * ورودی سرویس فهرست فایل‌های صوتی؛ برای فیلد اختیاری بدون مقدار، null بدهید
     *
     * @param addDateFrom فیلتر از تاریخ درج (میلادی)
     * @param addDateTo   فیلتر تا تاریخ درج (میلادی)
     * @param voiceStatus فیلتر وضعیت فایل صوتی: 0، 2 یا 3
     * @param page        شماره‌ی صفحه؛ پیش‌فرض 1
     * @param pageSize    تعداد در هر صفحه؛ پیش‌فرض 100
     * @param search      کلیدواژه‌ی جستجو
     */
    public record VoiceListRequest(
            @JsonProperty("AddDateFrom") String addDateFrom,
            @JsonProperty("AddDateTo") String addDateTo,
            @JsonProperty("VoiceStatus") Integer voiceStatus,
            @JsonProperty("Page") Integer page,
            @JsonProperty("PageSize") Integer pageSize,
            @JsonProperty("Search") String search) {

        /** اگر صفحه یا تعداد مشخص نشده باشد، مقدار پیش‌فرض سرویس قرار می‌گیرد */
        public VoiceListRequest {
            page = page == null ? 1 : page;
            pageSize = pageSize == null ? 100 : pageSize;
        }

        /**
         * فهرست بدون فیلتر
         *
         * @param page     شماره‌ی صفحه
         * @param pageSize تعداد در هر صفحه
         */
        public VoiceListRequest(int page, int pageSize) {
            this(null, null, null, page, pageSize, null);
        }
    }

    /**
     * فهرست صفحه‌بندی‌شده‌ی فایل‌های صوتی حساب
     *
     * @param request        ورودی سرویس
     * @param timeoutSeconds مقدار Timeout به ثانیه
     * @return فهرست فایل‌ها در DataList()
     */
    public static VoiceListData post(VoiceListRequest request, int timeoutSeconds) {
        return ZarinCallClient.send(URL, request, VoiceListData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مقدار Timeout سراسری
     *
     * @param request ورودی سرویس
     * @return فهرست فایل‌ها در DataList()
     */
    public static VoiceListData post(VoiceListRequest request) {
        return post(request, ZarinCallConfig.timeoutSeconds);
    }

    /**
     * صفحه‌ی اول فهرست، بدون فیلتر و با مقدار Timeout سراسری
     *
     * @return فهرست فایل‌ها در DataList()
     */
    public static VoiceListData post() {
        return post(new VoiceListRequest(1, 100));
    }
}
