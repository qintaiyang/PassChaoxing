package com.meizu.p343g;

import java.lang.Thread;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.g.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C28934d {

    /* renamed from: a */
    private String f108875a = null;

    /* renamed from: b */
    private Boolean f108876b = null;

    /* renamed from: c */
    private Integer f108877c = null;

    /* renamed from: d */
    private Thread.UncaughtExceptionHandler f108878d = null;

    /* renamed from: e */
    private ThreadFactory f108879e = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.g.d$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        final /* synthetic */ ThreadFactory f108880a;

        /* renamed from: b */
        final /* synthetic */ String f108881b;

        /* renamed from: c */
        final /* synthetic */ AtomicLong f108882c;

        /* renamed from: d */
        final /* synthetic */ Boolean f108883d;

        /* renamed from: e */
        final /* synthetic */ Integer f108884e;

        /* renamed from: f */
        final /* synthetic */ Thread.UncaughtExceptionHandler f108885f;

        public a(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool, Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f108880a = threadFactory;
            this.f108881b = str;
            this.f108882c = atomicLong;
            this.f108883d = bool;
            this.f108884e = num;
            this.f108885f = uncaughtExceptionHandler;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f108880a.newThread(runnable);
            String str = this.f108881b;
            if (str != null) {
                threadNewThread.setName(String.format(str, Long.valueOf(this.f108882c.getAndIncrement())));
            }
            Boolean bool = this.f108883d;
            if (bool != null) {
                threadNewThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.f108884e;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f108885f;
            if (uncaughtExceptionHandler != null) {
                threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return threadNewThread;
        }
    }

    /* renamed from: a */
    public C28934d m115678a(Integer num) {
        this.f108877c = num;
        return this;
    }

    /* renamed from: a */
    public C28934d m115679a(String str) {
        String.format(str, 0);
        this.f108875a = str;
        return this;
    }

    /* renamed from: a */
    public ThreadFactory m115680a() {
        return m115677a(this);
    }

    /* renamed from: a */
    private static ThreadFactory m115677a(C28934d c28934d) {
        String str = c28934d.f108875a;
        Boolean bool = c28934d.f108876b;
        Integer num = c28934d.f108877c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = c28934d.f108878d;
        ThreadFactory threadFactoryDefaultThreadFactory = c28934d.f108879e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        return new a(threadFactoryDefaultThreadFactory, str, str != null ? new AtomicLong(0L) : null, bool, num, uncaughtExceptionHandler);
    }
}
