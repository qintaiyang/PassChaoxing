package com.huawei.hms.stats;

import android.content.Context;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hms.utils.HMSBIInitializer;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HiAnalyticsOfCpUtils {

    /* renamed from: a */
    private static HiAnalyticsInstance f104990a;

    public static void onEvent(Context context, String str, String str2) {
        if (m112474a(context) != null) {
            f104990a.onEvent(context, str, str2);
        }
    }

    /* renamed from: a */
    private static HiAnalyticsInstance m112474a(Context context) {
        HiAnalyticsInstance analyticsInstance = HMSBIInitializer.getInstance(context).getAnalyticsInstance();
        f104990a = analyticsInstance;
        return analyticsInstance;
    }

    public static void onEvent(Context context, int i11, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (m112474a(context) != null) {
            f104990a.onEvent(i11, str, linkedHashMap);
        }
    }

    public static void onReport(Context context, int i11) {
        if (m112474a(context) != null) {
            f104990a.onReport(i11);
        }
    }

    public static void onStreamEvent(Context context, int i11, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (m112474a(context) != null) {
            f104990a.onStreamEvent(i11, str, linkedHashMap);
        }
    }
}
