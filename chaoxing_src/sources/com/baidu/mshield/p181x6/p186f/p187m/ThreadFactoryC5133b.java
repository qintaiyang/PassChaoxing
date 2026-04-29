package com.baidu.mshield.p181x6.p186f.p187m;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.m.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ThreadFactoryC5133b implements ThreadFactory {

    /* renamed from: a */
    public static final AtomicInteger f14533a = new AtomicInteger(1);

    /* renamed from: b */
    public final AtomicInteger f14534b;

    /* renamed from: c */
    public String f14535c;

    /* renamed from: d */
    public int f14536d;

    public ThreadFactoryC5133b() {
        this(5);
    }

    public ThreadFactoryC5133b(int i11) {
        this.f14534b = new AtomicInteger(1);
        this.f14535c = "fin-" + f14533a.getAndIncrement() + "-thread-";
        this.f14536d = i11;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f14535c + this.f14534b.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        int i11 = this.f14536d;
        if (i11 != 5) {
            thread.setPriority(i11);
            return thread;
        }
        thread.setPriority(5);
        return thread;
    }
}
