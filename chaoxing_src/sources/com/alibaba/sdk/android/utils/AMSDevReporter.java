package com.alibaba.sdk.android.utils;

import android.content.Context;
import com.huawei.hms.hmsscankit.DetailRect;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AMSDevReporter {

    /* renamed from: a */
    private static ConcurrentHashMap<AMSSdkTypeEnum, AMSReportStatusEnum> f9459a = new ConcurrentHashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AMSReportStatusEnum {
        UNREPORTED,
        REPORTED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AMSSdkExtInfoKeyEnum {
        AMS_EXTINFO_KEY_VERSION("SdkVersion"),
        AMS_EXTINFO_KEY_PACKAGE(DetailRect.CP_PACKAGE);

        private String description;

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }

        AMSSdkExtInfoKeyEnum(String str) {
            this.description = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AMSSdkTypeEnum {
        AMS_MAN("MAN"),
        AMS_HTTPDNS("HTTPDNS"),
        AMS_MPUSH("MPUSH"),
        AMS_MAC("MAC"),
        AMS_API("API"),
        AMS_HOTFIX("HOTFIX"),
        AMS_FEEDBACK("FEEDBACK"),
        AMS_IM("IM");

        private String description;

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }

        AMSSdkTypeEnum(String str) {
            this.description = str;
        }
    }

    public static void asyncReport(Context context, AMSSdkTypeEnum aMSSdkTypeEnum) {
        C4418b.m11762a("Utils:DataTracker", "no man, do nothing");
    }

    static {
        for (AMSSdkTypeEnum aMSSdkTypeEnum : AMSSdkTypeEnum.values()) {
            f9459a.put(aMSSdkTypeEnum, AMSReportStatusEnum.REPORTED);
        }
    }

    public static void asyncReport(Context context, AMSSdkTypeEnum aMSSdkTypeEnum, Map<String, Object> map) {
        C4418b.m11762a("Utils:DataTracker", "no man, do nothing");
    }

    public static AMSReportStatusEnum getReportStatus(AMSSdkTypeEnum aMSSdkTypeEnum) {
        return f9459a.get(aMSSdkTypeEnum);
    }

    public static void setLogEnabled(boolean z11) {
        C4418b.setLogEnabled(z11);
    }
}
