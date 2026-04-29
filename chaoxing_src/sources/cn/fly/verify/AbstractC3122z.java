package cn.fly.verify;

import android.os.Process;

/* renamed from: cn.fly.verify.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3122z extends Thread {

    /* renamed from: a */
    private boolean f5176a;

    /* renamed from: a */
    public abstract void mo5873a();

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f5176a) {
                Process.setThreadPriority(-19);
            }
            mo5873a();
        } catch (Throwable th) {
            C3118v.m5858a(th, "unexpected error");
        }
    }
}
