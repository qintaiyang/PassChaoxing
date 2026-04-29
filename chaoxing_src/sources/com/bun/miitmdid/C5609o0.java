package com.bun.miitmdid;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.bun.miitmdid.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5609o0 {

    /* renamed from: d */
    public static BlockingQueue<Runnable> f16651d = new ArrayBlockingQueue(3);

    /* renamed from: e */
    public static ThreadFactory f16652e = new a();

    /* renamed from: a */
    public static int f16648a = 2;

    /* renamed from: c */
    public static int f16650c = 5;

    /* renamed from: b */
    public static int f16649b = 6000;

    /* renamed from: f */
    public static ThreadPoolExecutor f16653f = new ThreadPoolExecutor(f16648a, f16650c, f16649b, TimeUnit.SECONDS, f16651d, f16652e);

    /* renamed from: com.bun.miitmdid.o0$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f16654a = new AtomicInteger();

        @Override // java.util.concurrent.ThreadFactory
        public native Thread newThread(Runnable runnable);
    }

    /* renamed from: a */
    public static native void m18450a(Runnable runnable);
}
