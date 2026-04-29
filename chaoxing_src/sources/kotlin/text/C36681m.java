package kotlin.text;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36681m {

    /* renamed from: a */
    @NotNull
    public final String f136517a;

    /* renamed from: b */
    @NotNull
    public final C41568l f136518b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36681m)) {
            return false;
        }
        C36681m c36681m = (C36681m) obj;
        return C35645f0.m144267g(this.f136517a, c36681m.f136517a) && C35645f0.m144267g(this.f136518b, c36681m.f136518b);
    }

    public C36681m(@NotNull String value, @NotNull C41568l range) {
        C35645f0.m144276p(value, "value");
        C35645f0.m144276p(range, "range");
        this.f136517a = value;
        this.f136518b = range;
    }

    /* renamed from: d */
    public static /* synthetic */ C36681m m150254d(C36681m c36681m, String str, C41568l c41568l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c36681m.f136517a;
        }
        if ((i11 & 2) != 0) {
            c41568l = c36681m.f136518b;
        }
        return c36681m.m150257c(str, c41568l);
    }

    @NotNull
    /* renamed from: a */
    public final String m150255a() {
        return this.f136517a;
    }

    @NotNull
    /* renamed from: b */
    public final C41568l m150256b() {
        return this.f136518b;
    }

    @NotNull
    /* renamed from: c */
    public final C36681m m150257c(@NotNull String value, @NotNull C41568l range) {
        C35645f0.m144276p(value, "value");
        C35645f0.m144276p(range, "range");
        return new C36681m(value, range);
    }

    @NotNull
    /* renamed from: e */
    public final C41568l m150258e() {
        return this.f136518b;
    }

    @NotNull
    /* renamed from: f */
    public final String m150259f() {
        return this.f136517a;
    }

    public int hashCode() {
        return (this.f136517a.hashCode() * 31) + this.f136518b.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatchGroup(value=" + this.f136517a + ", range=" + this.f136518b + ')';
    }
}
