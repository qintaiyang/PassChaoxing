package retrofit2.adapter.rxjava;

import javax.annotation.Nullable;
import retrofit2.C6807e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.adapter.rxjava.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6795d<T> {

    /* renamed from: a */
    @Nullable
    public final C6807e0<T> f20370a;

    /* renamed from: b */
    @Nullable
    public final Throwable f20371b;

    /* renamed from: b */
    public static <T> C6795d<T> m22226b(Throwable th) {
        if (th != null) {
            return new C6795d<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    /* renamed from: e */
    public static <T> C6795d<T> m22227e(C6807e0<T> c6807e0) {
        if (c6807e0 != null) {
            return new C6795d<>(c6807e0, null);
        }
        throw new NullPointerException("response == null");
    }

    @Nullable
    /* renamed from: a */
    public Throwable m22228a() {
        return this.f20371b;
    }

    /* renamed from: c */
    public boolean m22229c() {
        return this.f20371b != null;
    }

    @Nullable
    /* renamed from: d */
    public C6807e0<T> m22230d() {
        return this.f20370a;
    }

    public String toString() {
        if (this.f20371b != null) {
            return "Result{isError=true, error=\"" + this.f20371b + "\"}";
        }
        return "Result{isError=false, response=" + this.f20370a + '}';
    }

    public C6795d(@Nullable C6807e0<T> c6807e0, @Nullable Throwable th) {
        this.f20370a = c6807e0;
        this.f20371b = th;
    }
}
