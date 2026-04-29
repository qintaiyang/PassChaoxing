package f90;

import p933rx.exceptions.C39630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f90.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC33014b {

    /* renamed from: a */
    public static final String f127148a = ".errorRendering";

    /* renamed from: c */
    public String m134127c(Object obj) throws InterruptedException {
        return null;
    }

    /* renamed from: b */
    public final String m134126b(Object obj) {
        try {
            return m134127c(obj);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return obj.getClass().getName() + f127148a;
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            return obj.getClass().getName() + f127148a;
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m134125a(Throwable th2) {
    }
}
