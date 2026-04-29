package com.umeng.message.proguard;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.m4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ThreadFactoryC31169m4 implements ThreadFactory {

    /* renamed from: a */
    public final AtomicInteger f120077a = new AtomicInteger();

    /* renamed from: b */
    public final String f120078b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new C31168m3(runnable, this.f120078b + " " + this.f120077a.incrementAndGet());
    }

    public ThreadFactoryC31169m4(String str) {
        this.f120078b = str;
    }
}
