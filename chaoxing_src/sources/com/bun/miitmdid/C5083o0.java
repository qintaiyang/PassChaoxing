package com.bun.miitmdid;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.bun.miitmdid.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5083o0 {

    /* renamed from: d */
    public static BlockingQueue<Runnable> f14924d = new ArrayBlockingQueue(3);

    /* renamed from: e */
    public static ThreadFactory f14925e = new a();

    /* renamed from: a */
    public static int f14921a = 2;

    /* renamed from: c */
    public static int f14923c = 5;

    /* renamed from: b */
    public static int f14922b = 6000;

    /* renamed from: f */
    public static ThreadPoolExecutor f14926f = new ThreadPoolExecutor(f14921a, f14923c, f14922b, TimeUnit.SECONDS, f14924d, f14925e);

    /* renamed from: com.bun.miitmdid.o0$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f14927a = new AtomicInteger();

        @Override // java.util.concurrent.ThreadFactory
        public native Thread newThread(Runnable runnable);
    }

    /* renamed from: a */
    public static native void m15180a(Runnable runnable);
}
