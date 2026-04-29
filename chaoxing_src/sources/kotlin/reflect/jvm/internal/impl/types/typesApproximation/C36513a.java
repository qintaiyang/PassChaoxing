package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.typesApproximation.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36513a<T> {

    /* renamed from: a */
    public final T f136140a;

    /* renamed from: b */
    public final T f136141b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36513a)) {
            return false;
        }
        C36513a c36513a = (C36513a) obj;
        return C35645f0.m144267g(this.f136140a, c36513a.f136140a) && C35645f0.m144267g(this.f136141b, c36513a.f136141b);
    }

    /* renamed from: a */
    public final T m149041a() {
        return this.f136140a;
    }

    /* renamed from: b */
    public final T m149042b() {
        return this.f136141b;
    }

    /* renamed from: c */
    public final T m149043c() {
        return this.f136140a;
    }

    /* renamed from: d */
    public final T m149044d() {
        return this.f136141b;
    }

    public int hashCode() {
        T t11 = this.f136140a;
        int iHashCode = (t11 == null ? 0 : t11.hashCode()) * 31;
        T t12 = this.f136141b;
        return iHashCode + (t12 != null ? t12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ApproximationBounds(lower=" + this.f136140a + ", upper=" + this.f136141b + ')';
    }

    public C36513a(T t11, T t12) {
        this.f136140a = t11;
        this.f136141b = t12;
    }
}
