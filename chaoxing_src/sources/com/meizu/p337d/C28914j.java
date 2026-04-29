package com.meizu.p337d;

import java.lang.Thread;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C28914j {

    /* renamed from: a */
    private String f108789a = null;

    /* renamed from: b */
    private Boolean f108790b = null;

    /* renamed from: c */
    private Integer f108791c = null;

    /* renamed from: d */
    private Thread.UncaughtExceptionHandler f108792d = null;

    /* renamed from: e */
    private ThreadFactory f108793e = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.d.j$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        final /* synthetic */ ThreadFactory f108794a;

        /* renamed from: b */
        final /* synthetic */ String f108795b;

        /* renamed from: c */
        final /* synthetic */ AtomicLong f108796c;

        /* renamed from: d */
        final /* synthetic */ Boolean f108797d;

        /* renamed from: e */
        final /* synthetic */ Integer f108798e;

        /* renamed from: f */
        final /* synthetic */ Thread.UncaughtExceptionHandler f108799f;

        public a(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool, Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f108794a = threadFactory;
            this.f108795b = str;
            this.f108796c = atomicLong;
            this.f108797d = bool;
            this.f108798e = num;
            this.f108799f = uncaughtExceptionHandler;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f108794a.newThread(runnable);
            String str = this.f108795b;
            if (str != null) {
                threadNewThread.setName(String.format(str, Long.valueOf(this.f108796c.getAndIncrement())));
            }
            Boolean bool = this.f108797d;
            if (bool != null) {
                threadNewThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.f108798e;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f108799f;
            if (uncaughtExceptionHandler != null) {
                threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return threadNewThread;
        }
    }

    /* renamed from: a */
    public C28914j m115568a(String str) {
        String.format(str, 0);
        this.f108789a = str;
        return this;
    }

    /* renamed from: a */
    public ThreadFactory m115569a() {
        return m115567a(this);
    }

    /* renamed from: a */
    private static ThreadFactory m115567a(C28914j c28914j) {
        String str = c28914j.f108789a;
        Boolean bool = c28914j.f108790b;
        Integer num = c28914j.f108791c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = c28914j.f108792d;
        ThreadFactory threadFactoryDefaultThreadFactory = c28914j.f108793e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        return new a(threadFactoryDefaultThreadFactory, str, str != null ? new AtomicLong(0L) : null, bool, num, uncaughtExceptionHandler);
    }
}
