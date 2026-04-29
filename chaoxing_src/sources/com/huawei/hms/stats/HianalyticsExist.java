package com.huawei.hms.stats;

import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HianalyticsExist {

    /* renamed from: a */
    private static final Object f104991a = new Object();

    /* renamed from: b */
    private static boolean f104992b;

    /* renamed from: c */
    private static boolean f104993c;

    public static boolean isHianalyticsExist() {
        synchronized (f104991a) {
            if (!f104992b) {
                try {
                    Class.forName("com.huawei.hianalytics.process.HiAnalyticsInstance");
                } catch (ClassNotFoundException unused) {
                    HMSLog.m112536i("HianalyticsExist", "In isHianalyticsExist, Failed to find class HiAnalyticsConfig.");
                }
                f104992b = true;
                HMSLog.m112536i("HianalyticsExist", "hianalytics exist: " + f104993c);
            }
        }
        return f104993c;
    }
}
