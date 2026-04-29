package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36377o<T> {

    /* renamed from: a */
    public final T f135915a;

    /* renamed from: b */
    public final T f135916b;

    /* renamed from: c */
    public final T f135917c;

    /* renamed from: d */
    public final T f135918d;

    /* renamed from: e */
    @NotNull
    public final String f135919e;

    /* renamed from: f */
    @NotNull
    public final C36202b f135920f;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36377o)) {
            return false;
        }
        C36377o c36377o = (C36377o) obj;
        return C35645f0.m144267g(this.f135915a, c36377o.f135915a) && C35645f0.m144267g(this.f135916b, c36377o.f135916b) && C35645f0.m144267g(this.f135917c, c36377o.f135917c) && C35645f0.m144267g(this.f135918d, c36377o.f135918d) && C35645f0.m144267g(this.f135919e, c36377o.f135919e) && C35645f0.m144267g(this.f135920f, c36377o.f135920f);
    }

    public C36377o(T t11, T t12, T t13, T t14, @NotNull String filePath, @NotNull C36202b classId) {
        C35645f0.m144276p(filePath, "filePath");
        C35645f0.m144276p(classId, "classId");
        this.f135915a = t11;
        this.f135916b = t12;
        this.f135917c = t13;
        this.f135918d = t14;
        this.f135919e = filePath;
        this.f135920f = classId;
    }

    public int hashCode() {
        T t11 = this.f135915a;
        int iHashCode = (t11 == null ? 0 : t11.hashCode()) * 31;
        T t12 = this.f135916b;
        int iHashCode2 = (iHashCode + (t12 == null ? 0 : t12.hashCode())) * 31;
        T t13 = this.f135917c;
        int iHashCode3 = (iHashCode2 + (t13 == null ? 0 : t13.hashCode())) * 31;
        T t14 = this.f135918d;
        return ((((iHashCode3 + (t14 != null ? t14.hashCode() : 0)) * 31) + this.f135919e.hashCode()) * 31) + this.f135920f.hashCode();
    }

    @NotNull
    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f135915a + ", compilerVersion=" + this.f135916b + ", languageVersion=" + this.f135917c + ", expectedVersion=" + this.f135918d + ", filePath=" + this.f135919e + ", classId=" + this.f135920f + ')';
    }
}
