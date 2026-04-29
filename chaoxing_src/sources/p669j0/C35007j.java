package p669j0;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import p001a0.AbstractC0000a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C35007j<T> {

    /* renamed from: a */
    public final C34999b<T> f132461a;

    /* renamed from: b */
    @Nullable
    public AbstractC0000a<?, ?> f132462b;

    /* renamed from: c */
    @Nullable
    public T f132463c;

    public C35007j() {
        this.f132461a = new C34999b<>();
        this.f132463c = null;
    }

    @Nullable
    /* renamed from: a */
    public T mo47a(C34999b<T> c34999b) {
        return this.f132463c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: b */
    public final T m139016b(float f11, float f12, T t11, T t12, float f13, float f14, float f15) {
        return mo47a(this.f132461a.m139005h(f11, f12, t11, t12, f13, f14, f15));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: c */
    public final void m139017c(@Nullable AbstractC0000a<?, ?> abstractC0000a) {
        this.f132462b = abstractC0000a;
    }

    /* renamed from: d */
    public final void m139018d(@Nullable T t11) {
        this.f132463c = t11;
        AbstractC0000a<?, ?> abstractC0000a = this.f132462b;
        if (abstractC0000a != null) {
            abstractC0000a.mo27k();
        }
    }

    public C35007j(@Nullable T t11) {
        this.f132461a = new C34999b<>();
        this.f132463c = t11;
    }
}
