package com.efs.sdk.net.p287a;

import java.util.WeakHashMap;
import okhttp3.Call;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.net.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25708e {

    /* renamed from: a */
    private static final WeakHashMap<Call, C25709f> f98362a = new WeakHashMap<>();

    /* renamed from: a */
    public static void m105115a(Call call, C25709f c25709f) {
        f98362a.put(call, c25709f);
    }

    /* renamed from: a */
    public static C25709f m105114a(Call call) {
        return f98362a.get(call);
    }

    /* renamed from: b */
    public static void m105116b(Call call) {
        f98362a.remove(call);
    }
}
