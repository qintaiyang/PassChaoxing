package retrofit2.adapter.rxjava;

import javax.annotation.Nullable;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.adapter.rxjava.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39521d<T> {

    /* renamed from: a */
    @Nullable
    public final C39533e0<T> f143356a;

    /* renamed from: b */
    @Nullable
    public final Throwable f143357b;

    /* renamed from: b */
    public static <T> C39521d<T> m160360b(Throwable th2) {
        if (th2 != null) {
            return new C39521d<>(null, th2);
        }
        throw new NullPointerException("error == null");
    }

    /* renamed from: e */
    public static <T> C39521d<T> m160361e(C39533e0<T> c39533e0) {
        if (c39533e0 != null) {
            return new C39521d<>(c39533e0, null);
        }
        throw new NullPointerException("response == null");
    }

    @Nullable
    /* renamed from: a */
    public Throwable m160362a() {
        return this.f143357b;
    }

    /* renamed from: c */
    public boolean m160363c() {
        return this.f143357b != null;
    }

    @Nullable
    /* renamed from: d */
    public C39533e0<T> m160364d() {
        return this.f143356a;
    }

    public String toString() {
        if (this.f143357b != null) {
            return "Result{isError=true, error=\"" + this.f143357b + "\"}";
        }
        return "Result{isError=false, response=" + this.f143356a + '}';
    }

    public C39521d(@Nullable C39533e0<T> c39533e0, @Nullable Throwable th2) {
        this.f143356a = c39533e0;
        this.f143357b = th2;
    }
}
