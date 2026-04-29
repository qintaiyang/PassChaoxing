package com.umeng.socialize.tracker.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.tracker.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31467c {

    /* renamed from: a */
    private static final int f120881a = 1;

    /* renamed from: b */
    private static ExecutorService f120882b = Executors.newFixedThreadPool(1);

    /* renamed from: a */
    public static void m127185a(Runnable runnable) {
        if (runnable != null) {
            f120882b.execute(runnable);
        }
    }
}
