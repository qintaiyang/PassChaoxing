package com.baidu.mshield.p169x0.p171d.p172h;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.h.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ThreadFactoryC5087c implements ThreadFactory {

    /* renamed from: a */
    public static final AtomicInteger f14402a = new AtomicInteger(1);

    /* renamed from: b */
    public final AtomicInteger f14403b;

    /* renamed from: c */
    public String f14404c;

    /* renamed from: d */
    public int f14405d;

    public ThreadFactoryC5087c() {
        this(5);
    }

    public ThreadFactoryC5087c(int i11) {
        this.f14403b = new AtomicInteger(1);
        this.f14404c = "sec-" + f14402a.getAndIncrement() + "-thread-";
        this.f14405d = i11;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f14404c + this.f14403b.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        int i11 = this.f14405d;
        if (i11 != 5) {
            thread.setPriority(i11);
            return thread;
        }
        thread.setPriority(5);
        return thread;
    }
}
