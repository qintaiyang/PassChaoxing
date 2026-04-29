package kotlin.collections;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35435z0<T> {

    /* renamed from: a */
    public final int f133490a;

    /* renamed from: b */
    public final T f133491b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C35435z0)) {
            return false;
        }
        C35435z0 c35435z0 = (C35435z0) obj;
        return this.f133490a == c35435z0.f133490a && C35645f0.m144267g(this.f133491b, c35435z0.f133491b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ C35435z0 m143472d(C35435z0 c35435z0, int i11, Object obj, int i12, Object obj2) {
        if ((i12 & 1) != 0) {
            i11 = c35435z0.f133490a;
        }
        if ((i12 & 2) != 0) {
            obj = c35435z0.f133491b;
        }
        return c35435z0.m143475c(i11, obj);
    }

    /* renamed from: a */
    public final int m143473a() {
        return this.f133490a;
    }

    /* renamed from: b */
    public final T m143474b() {
        return this.f133491b;
    }

    @NotNull
    /* renamed from: c */
    public final C35435z0<T> m143475c(int i11, T t11) {
        return new C35435z0<>(i11, t11);
    }

    /* renamed from: e */
    public final int m143476e() {
        return this.f133490a;
    }

    /* renamed from: f */
    public final T m143477f() {
        return this.f133491b;
    }

    public int hashCode() {
        int i11 = this.f133490a * 31;
        T t11 = this.f133491b;
        return i11 + (t11 == null ? 0 : t11.hashCode());
    }

    @NotNull
    public String toString() {
        return "IndexedValue(index=" + this.f133490a + ", value=" + this.f133491b + ')';
    }

    public C35435z0(int i11, T t11) {
        this.f133490a = i11;
        this.f133491b = t11;
    }
}
