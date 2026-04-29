package cn.fly.tools;

import cn.fly.commons.C3397x;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.tools.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3446b implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static Thread.UncaughtExceptionHandler f5645a;

    /* renamed from: b */
    private static volatile boolean f5646b;

    /* renamed from: c */
    private static AtomicBoolean f5647c = new AtomicBoolean(false);

    /* renamed from: a */
    public static synchronized void m7481a() {
        if (!f5646b && C3397x.f5181i && f5647c.compareAndSet(false, true)) {
            FlyLog.getInstance().m7919d("reg UEH", new Object[0]);
            f5645a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new C3446b());
        }
    }

    private C3446b() {
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        try {
            FlyLog.getInstance().m7919d("UE handled, processing...", new Object[0]);
            FlyLog.getInstance().crash(th2);
        } catch (Throwable th3) {
            try {
                FlyLog.getInstance().m7920d(th3);
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = f5645a;
                if (uncaughtExceptionHandler != null && !(uncaughtExceptionHandler instanceof C3446b)) {
                    uncaughtExceptionHandler.uncaughtException(thread, th2);
                }
            } finally {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = f5645a;
                if (uncaughtExceptionHandler2 != null && !(uncaughtExceptionHandler2 instanceof C3446b)) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th2);
                }
            }
        }
    }
}
