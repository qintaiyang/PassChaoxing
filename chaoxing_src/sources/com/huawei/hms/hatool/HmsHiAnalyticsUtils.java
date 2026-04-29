package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsHiAnalyticsUtils {
    public static void onEvent(Context context, String str, String str2) {
        AbstractC27402a.m110103a(context, str, str2);
    }

    public static void init(Context context, boolean z11, boolean z12, boolean z13, String str, String str2) {
        new C27405b(context).m110125a(z11).m110128c(z12).m110127b(z13).m110123a(0, str).m110123a(1, str).m110124a(str2).m110126a();
    }

    public static void onEvent(int i11, String str, LinkedHashMap<String, String> linkedHashMap) {
        AbstractC27402a.m110102a(i11, str, linkedHashMap);
    }

    public static void enableLog() {
        C27408c.m110144a();
    }

    public static boolean getInitFlag() {
        return AbstractC27402a.m110105b();
    }

    public static void onReport() {
        AbstractC27402a.m110106c();
    }

    public static void onStreamEvent(int i11, String str, LinkedHashMap<String, String> linkedHashMap) {
        AbstractC27402a.m110104b(i11, str, linkedHashMap);
    }
}
