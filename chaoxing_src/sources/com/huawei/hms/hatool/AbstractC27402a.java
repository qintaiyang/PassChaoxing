package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27402a {

    /* renamed from: a */
    private static C27469z0 f103175a;

    /* renamed from: a */
    private static synchronized C27469z0 m110101a() {
        try {
            if (f103175a == null) {
                f103175a = C27450q.m110380c().m110383b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f103175a;
    }

    /* renamed from: b */
    public static void m110104b(int i11, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (m110101a() == null || !C27452q1.m110407b().m110408a()) {
            return;
        }
        if (i11 == 1 || i11 == 0) {
            f103175a.m110527b(i11, str, linkedHashMap);
            return;
        }
        C27460v.m110476d("hmsSdk", "Data type no longer collects range.type: " + i11);
    }

    /* renamed from: a */
    public static void m110102a(int i11, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (m110101a() == null || !C27452q1.m110407b().m110408a()) {
            return;
        }
        if (i11 == 1 || i11 == 0) {
            f103175a.m110524a(i11, str, linkedHashMap);
            return;
        }
        C27460v.m110476d("hmsSdk", "Data type no longer collects range.type: " + i11);
    }

    /* renamed from: b */
    public static boolean m110105b() {
        return C27450q.m110380c().m110382a();
    }

    @Deprecated
    /* renamed from: a */
    public static void m110103a(Context context, String str, String str2) {
        if (m110101a() != null) {
            f103175a.m110525a(context, str, str2);
        }
    }

    /* renamed from: c */
    public static void m110106c() {
        if (m110101a() != null && C27452q1.m110407b().m110408a()) {
            f103175a.m110523a(-1);
        }
    }
}
