package com.huawei.secure.android.common.util;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.secure.android.common.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27888c {

    /* renamed from: a */
    private static Handler f105477a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static void m112892a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        f105477a.post(runnable);
    }
}
