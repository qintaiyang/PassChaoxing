package cn.fly.verify;

import android.os.Process;

/* renamed from: cn.fly.verify.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3638z extends Thread {

    /* renamed from: a */
    private boolean f6883a;

    /* renamed from: a */
    public abstract void mo9164a();

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f6883a) {
                Process.setThreadPriority(-19);
            }
            mo9164a();
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "unexpected error");
        }
    }
}
