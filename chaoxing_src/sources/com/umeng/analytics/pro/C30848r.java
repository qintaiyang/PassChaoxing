package com.umeng.analytics.pro;

import com.umeng.analytics.AnalyticsConfig;
import java.lang.Thread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30848r implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f118662a;

    /* renamed from: b */
    private InterfaceC30852v f118663b;

    /* renamed from: a */
    public void m125775a(InterfaceC30852v interfaceC30852v) {
        this.f118663b = interfaceC30852v;
    }

    /* renamed from: a */
    private void m125774a(Throwable th2) {
        if (AnalyticsConfig.CATCH_EXCEPTION) {
            this.f118663b.mo125030a(th2);
        } else {
            this.f118663b.mo125030a(null);
        }
    }

    public C30848r() {
        if (Thread.getDefaultUncaughtExceptionHandler() == this) {
            return;
        }
        this.f118662a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        m125774a(th2);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f118662a;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != Thread.getDefaultUncaughtExceptionHandler()) {
            this.f118662a.uncaughtException(thread, th2);
        }
    }
}
