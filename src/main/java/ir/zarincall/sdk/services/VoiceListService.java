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
     * @param dataList فهرست فایل‌های صوتی
     */
    public record VoiceListData(
            @JsonProperty("DataList") List<VoiceDataModel> dataList) {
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

    /** مهلت پیش‌فرض این سرویس به ثانیه — سرویس سبک، از تنظیم سراسری */
    private static int defaultTimeout() {
        return ZarinCallConfig.timeoutSeconds;
    }

    /**
     * فهرست صفحه‌بندی‌شده‌ی فایل‌های صوتی حساب
     *
     * @param request        ورودی سرویس
     * @param timeoutSeconds مهلت پاسخ به ثانیه؛ پیش‌فرض این سرویس ۳۰ ثانیه
     * @return فهرست فایل‌ها در data().dataList()
     */
    public static ApiResult<VoiceListData> post(VoiceListRequest request, int timeoutSeconds) {
        return ZarinCallClient.send(URL, request, VoiceListData.class, timeoutSeconds);
    }

    /**
     * نسخه‌ی کوتاه با مهلت پیش‌فرض این سرویس
     *
     * @param request ورودی سرویس
     * @return فهرست فایل‌ها در data().dataList()
     */
    public static ApiResult<VoiceListData> post(VoiceListRequest request) {
        return post(request, defaultTimeout());
    }

    /**
     * صفحه‌ی اول فهرست، بدون فیلتر و با مهلت پیش‌فرض این سرویس
     *
     * @return فهرست فایل‌ها در data().dataList()
     */
    public static ApiResult<VoiceListData> post() {
        return post(new VoiceListRequest(1, 100));
    }
}
