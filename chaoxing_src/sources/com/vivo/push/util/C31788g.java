package com.vivo.push.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31788g {

    /* renamed from: a */
    private static final int f121656a;

    /* renamed from: b */
    private static final int f121657b;

    /* renamed from: c */
    private static final int f121658c;

    /* renamed from: d */
    private static ExecutorService f121659d;

    /* renamed from: a */
    public static ExecutorService m128092a() {
        return f121659d;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f121656a = iAvailableProcessors;
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        f121657b = iMax;
        int i11 = (iAvailableProcessors * 2) + 1;
        f121658c = i11;
        f121659d = new ThreadPoolExecutor(iMax, i11, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactoryC31789h("COMMON_THREAD"), new ThreadPoolExecutor.DiscardPolicy());
    }
}
