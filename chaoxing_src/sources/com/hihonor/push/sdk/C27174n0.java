package com.hihonor.push.sdk;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27174n0<TResult> {

    /* renamed from: a */
    public final C27140a1<TResult> f102293a = new C27140a1<>();

    /* renamed from: a */
    public void m109303a(TResult tresult) {
        C27140a1<TResult> c27140a1 = this.f102293a;
        synchronized (c27140a1.f102232a) {
            try {
                if (!c27140a1.f102233b) {
                    c27140a1.f102233b = true;
                    c27140a1.f102234c = tresult;
                    c27140a1.f102232a.notifyAll();
                    c27140a1.m109260a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m109302a(Exception exc) {
        C27140a1<TResult> c27140a1 = this.f102293a;
        synchronized (c27140a1.f102232a) {
            try {
                if (!c27140a1.f102233b) {
                    c27140a1.f102233b = true;
                    c27140a1.f102235d = exc;
                    c27140a1.f102232a.notifyAll();
                    c27140a1.m109260a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
