package com.heytap.mcssdk.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.heytap.mcssdk.utils.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27126f {

    /* renamed from: a */
    private static final ExecutorService f102174a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static Handler f102175b = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static void m109208a(Runnable runnable) {
        f102174a.execute(runnable);
    }

    /* renamed from: b */
    public static void m109209b(Runnable runnable) {
        f102175b.post(runnable);
    }
}
