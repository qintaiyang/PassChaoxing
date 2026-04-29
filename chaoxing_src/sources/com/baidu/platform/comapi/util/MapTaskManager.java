package com.baidu.platform.comapi.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MapTaskManager {

    /* renamed from: a */
    private static final ExecutorService f15224a = Executors.newSingleThreadExecutor(new ThreadFactoryC5234b("Single"));

    /* renamed from: b */
    private static final ExecutorService f15225b = Executors.newFixedThreadPool(4, new ThreadFactoryC5234b("FixedPool"));

    /* renamed from: c */
    private static final Handler f15226c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    private static final ExecutorService f15227d = C5238f.m16566a("DefaultPool");

    public static ExecutorService getDefaultThreadPool() {
        return f15227d;
    }

    public static ExecutorService getFixedThreadPool() {
        return f15225b;
    }

    public static ExecutorService getSingleThreadPool() {
        return f15224a;
    }

    public static void postToMainThread(Runnable runnable, long j11) {
        f15226c.postDelayed(runnable, j11);
    }
}
