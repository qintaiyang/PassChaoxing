package com.xiaomi.push;

import android.os.Looper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ag */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31875ag {
    /* renamed from: a */
    public static void m128607a() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
        } else {
            throw new RuntimeException("can't do this on ui thread");
        }
    }
}
