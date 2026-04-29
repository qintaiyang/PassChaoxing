package com.baidu.mshield.p148x6.p153f.p154m;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.m.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ThreadFactoryC4607b implements ThreadFactory {

    /* renamed from: a */
    public static final AtomicInteger f12806a = new AtomicInteger(1);

    /* renamed from: b */
    public final AtomicInteger f12807b;

    /* renamed from: c */
    public String f12808c;

    /* renamed from: d */
    public int f12809d;

    public ThreadFactoryC4607b() {
        this(5);
    }

    public ThreadFactoryC4607b(int i9) {
        this.f12807b = new AtomicInteger(1);
        this.f12808c = "fin-" + f12806a.getAndIncrement() + "-thread-";
        this.f12809d = i9;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f12808c + this.f12807b.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        int i9 = this.f12809d;
        if (i9 != 5) {
            thread.setPriority(i9);
            return thread;
        }
        thread.setPriority(5);
        return thread;
    }
}
