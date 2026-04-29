package f90;

import p336rx.exceptions.C6847a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f90.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5873b {

    /* renamed from: a */
    public static final String f18465a = ".errorRendering";

    /* renamed from: c */
    public String m19746c(Object obj) throws InterruptedException {
        return null;
    }

    /* renamed from: b */
    public final String m19745b(Object obj) {
        try {
            return m19746c(obj);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return obj.getClass().getName() + f18465a;
        } catch (Throwable th) {
            C6847a.m22956e(th);
            return obj.getClass().getName() + f18465a;
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m19744a(Throwable th) {
    }
}
