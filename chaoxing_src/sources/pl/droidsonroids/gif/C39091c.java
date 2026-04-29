package pl.droidsonroids.gif;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39091c {

    /* renamed from: a */
    public volatile boolean f142160a;

    /* renamed from: a */
    public synchronized void m159119a() throws InterruptedException {
        while (!this.f142160a) {
            wait();
        }
    }

    /* renamed from: b */
    public synchronized void m159120b() {
        this.f142160a = false;
    }

    /* renamed from: c */
    public synchronized void m159121c() {
        boolean z11 = this.f142160a;
        this.f142160a = true;
        if (!z11) {
            notify();
        }
    }

    /* renamed from: d */
    public synchronized void m159122d(boolean z11) {
        try {
            if (z11) {
                m159121c();
            } else {
                m159120b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
