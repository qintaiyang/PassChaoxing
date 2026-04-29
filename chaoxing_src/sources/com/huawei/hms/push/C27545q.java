package com.huawei.hms.push;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27545q {

    /* renamed from: a */
    private static final Object f103586a = new Object();

    /* renamed from: b */
    private static ThreadPoolExecutor f103587b = new ThreadPoolExecutor(1, 50, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: a */
    public static ThreadPoolExecutor m110813a() {
        ThreadPoolExecutor threadPoolExecutor;
        synchronized (f103586a) {
            threadPoolExecutor = f103587b;
        }
        return threadPoolExecutor;
    }
}
