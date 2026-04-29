package cn.fly.tools;

import cn.fly.commons.C2798x;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.tools.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2847b implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static Thread.UncaughtExceptionHandler f3696a;

    /* renamed from: b */
    private static volatile boolean f3697b;

    /* renamed from: c */
    private static AtomicBoolean f3698c = new AtomicBoolean(false);

    /* renamed from: a */
    public static synchronized void m4005a() {
        if (!f3697b && C2798x.f3232i && f3698c.compareAndSet(false, true)) {
            FlyLog.getInstance().d("reg UEH", new Object[0]);
            f3696a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new C2847b());
        }
    }

    private C2847b() {
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            FlyLog.getInstance().d("UE handled, processing...", new Object[0]);
            FlyLog.getInstance().crash(th);
        } catch (Throwable th2) {
            try {
                FlyLog.getInstance().d(th2);
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = f3696a;
                if (uncaughtExceptionHandler != null && !(uncaughtExceptionHandler instanceof C2847b)) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            } finally {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = f3696a;
                if (uncaughtExceptionHandler2 != null && !(uncaughtExceptionHandler2 instanceof C2847b)) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                }
            }
        }
    }
}
