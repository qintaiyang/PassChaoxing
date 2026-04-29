package com.baidu.platform.comapi.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C5238f {

    /* renamed from: a */
    private static final int f15258a;

    /* renamed from: b */
    private static final int f15259b;

    /* renamed from: a */
    public static ExecutorService m16566a(String str) {
        int i11 = f15259b;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i11, i11, 60L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC5234b(str));
        try {
            threadPoolExecutor.setKeepAliveTime(60L, timeUnit);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        return threadPoolExecutor;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f15258a = iAvailableProcessors;
        f15259b = Math.min((iAvailableProcessors * 2) + 1, 8);
    }
}
