package cn.fly.tools;

import cn.fly.commons.C2881x;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.tools.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2930b implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static Thread.UncaughtExceptionHandler f3938a;

    /* renamed from: b */
    private static volatile boolean f3939b;

    /* renamed from: c */
    private static AtomicBoolean f3940c = new AtomicBoolean(false);

    /* renamed from: a */
    public static synchronized void m4190a() {
        if (!f3939b && C2881x.f3474i && f3940c.compareAndSet(false, true)) {
            FlyLog.getInstance().m4628d("reg UEH", new Object[0]);
            f3938a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new C2930b());
        }
    }

    private C2930b() {
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            FlyLog.getInstance().m4628d("UE handled, processing...", new Object[0]);
            FlyLog.getInstance().crash(th);
        } catch (Throwable th2) {
            try {
                FlyLog.getInstance().m4629d(th2);
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = f3938a;
                if (uncaughtExceptionHandler != null && !(uncaughtExceptionHandler instanceof C2930b)) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            } finally {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = f3938a;
                if (uncaughtExceptionHandler2 != null && !(uncaughtExceptionHandler2 instanceof C2930b)) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                }
            }
        }
    }
}
