package com.baidu.mshield.p136x0.p138d.p139h;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.h.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ThreadFactoryC4561c implements ThreadFactory {

    /* renamed from: a */
    public static final AtomicInteger f12675a = new AtomicInteger(1);

    /* renamed from: b */
    public final AtomicInteger f12676b;

    /* renamed from: c */
    public String f12677c;

    /* renamed from: d */
    public int f12678d;

    public ThreadFactoryC4561c() {
        this(5);
    }

    public ThreadFactoryC4561c(int i9) {
        this.f12676b = new AtomicInteger(1);
        this.f12677c = "sec-" + f12675a.getAndIncrement() + "-thread-";
        this.f12678d = i9;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f12677c + this.f12676b.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        int i9 = this.f12678d;
        if (i9 != 5) {
            thread.setPriority(i9);
            return thread;
        }
        thread.setPriority(5);
        return thread;
    }
}
