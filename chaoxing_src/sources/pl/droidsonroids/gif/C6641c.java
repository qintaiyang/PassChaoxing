package pl.droidsonroids.gif;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6641c {

    /* renamed from: a */
    public volatile boolean f20032a;

    /* renamed from: a */
    public synchronized void m21855a() throws InterruptedException {
        while (!this.f20032a) {
            wait();
        }
    }

    /* renamed from: b */
    public synchronized void m21856b() {
        this.f20032a = false;
    }

    /* renamed from: c */
    public synchronized void m21857c() {
        boolean z9 = this.f20032a;
        this.f20032a = true;
        if (!z9) {
            notify();
        }
    }

    /* renamed from: d */
    public synchronized void m21858d(boolean z9) {
        try {
            if (z9) {
                m21857c();
            } else {
                m21856b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
