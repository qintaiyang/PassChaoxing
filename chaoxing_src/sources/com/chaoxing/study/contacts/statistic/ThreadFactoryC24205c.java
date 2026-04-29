package com.chaoxing.study.contacts.statistic;

import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.statistic.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ThreadFactoryC24205c implements ThreadFactory {

    /* renamed from: b */
    public final String f91210b;

    /* renamed from: c */
    public final AtomicInteger f91211c = new AtomicInteger(0);

    /* renamed from: a */
    public final ThreadFactory f91209a = Executors.defaultThreadFactory();

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = this.f91209a.newThread(runnable);
        threadNewThread.setName(this.f91210b + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.f91211c.getAndIncrement());
        return threadNewThread;
    }

    public ThreadFactoryC24205c(final String baseName) {
        this.f91210b = baseName;
    }
}
