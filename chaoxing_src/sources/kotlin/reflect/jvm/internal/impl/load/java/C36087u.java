package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.collections.C35381h0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35424v1;
import kotlin.collections.C35427w1;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36087u {

    /* renamed from: a */
    @NotNull
    public static final C36203c f134910a;

    /* renamed from: b */
    @NotNull
    public static final C36203c f134911b;

    /* renamed from: c */
    @NotNull
    public static final C36203c f134912c;

    /* renamed from: d */
    @NotNull
    public static final C36203c f134913d;

    /* renamed from: e */
    @NotNull
    public static final C36203c f134914e;

    /* renamed from: f */
    @NotNull
    public static final C36203c f134915f;

    /* renamed from: g */
    @NotNull
    public static final List<C36203c> f134916g;

    /* renamed from: h */
    @NotNull
    public static final C36203c f134917h;

    /* renamed from: i */
    @NotNull
    public static final C36203c f134918i;

    /* renamed from: j */
    @NotNull
    public static final List<C36203c> f134919j;

    /* renamed from: k */
    @NotNull
    public static final C36203c f134920k;

    /* renamed from: l */
    @NotNull
    public static final C36203c f134921l;

    /* renamed from: m */
    @NotNull
    public static final C36203c f134922m;

    /* renamed from: n */
    @NotNull
    public static final C36203c f134923n;

    /* renamed from: o */
    @NotNull
    public static final Set<C36203c> f134924o;

    /* renamed from: p */
    @NotNull
    public static final Set<C36203c> f134925p;

    /* renamed from: q */
    @NotNull
    public static final Set<C36203c> f134926q;

    /* renamed from: r */
    @NotNull
    public static final Map<C36203c, C36203c> f134927r;

    static {
        C36203c c36203c = new C36203c("org.jspecify.nullness.Nullable");
        f134910a = c36203c;
        f134911b = new C36203c("org.jspecify.nullness.NullnessUnspecified");
        C36203c c36203c2 = new C36203c("org.jspecify.nullness.NullMarked");
        f134912c = c36203c2;
        C36203c c36203c3 = new C36203c("org.jspecify.annotations.Nullable");
        f134913d = c36203c3;
        f134914e = new C36203c("org.jspecify.annotations.NullnessUnspecified");
        C36203c c36203c4 = new C36203c("org.jspecify.annotations.NullMarked");
        f134915f = c36203c4;
        List<C36203c> listM142542Q = C35381h0.m142542Q(C36042t.f134855l, new C36203c("androidx.annotation.Nullable"), new C36203c("androidx.annotation.Nullable"), new C36203c("android.annotation.Nullable"), new C36203c("com.android.annotations.Nullable"), new C36203c("org.eclipse.jdt.annotation.Nullable"), new C36203c("org.checkerframework.checker.nullness.qual.Nullable"), new C36203c("javax.annotation.Nullable"), new C36203c("javax.annotation.CheckForNull"), new C36203c("edu.umd.cs.findbugs.annotations.CheckForNull"), new C36203c("edu.umd.cs.findbugs.annotations.Nullable"), new C36203c("edu.umd.cs.findbugs.annotations.PossiblyNull"), new C36203c("io.reactivex.annotations.Nullable"), new C36203c("io.reactivex.rxjava3.annotations.Nullable"));
        f134916g = listM142542Q;
        C36203c c36203c5 = new C36203c("javax.annotation.Nonnull");
        f134917h = c36203c5;
        f134918i = new C36203c("javax.annotation.CheckForNull");
        List<C36203c> listM142542Q2 = C35381h0.m142542Q(C36042t.f134854k, new C36203c("edu.umd.cs.findbugs.annotations.NonNull"), new C36203c("androidx.annotation.NonNull"), new C36203c("androidx.annotation.NonNull"), new C36203c("android.annotation.NonNull"), new C36203c("com.android.annotations.NonNull"), new C36203c("org.eclipse.jdt.annotation.NonNull"), new C36203c("org.checkerframework.checker.nullness.qual.NonNull"), new C36203c("lombok.NonNull"), new C36203c("io.reactivex.annotations.NonNull"), new C36203c("io.reactivex.rxjava3.annotations.NonNull"));
        f134919j = listM142542Q2;
        C36203c c36203c6 = new C36203c("org.checkerframework.checker.nullness.compatqual.NullableDecl");
        f134920k = c36203c6;
        C36203c c36203c7 = new C36203c("org.checkerframework.checker.nullness.compatqual.NonNullDecl");
        f134921l = c36203c7;
        C36203c c36203c8 = new C36203c("androidx.annotation.RecentlyNullable");
        f134922m = c36203c8;
        C36203c c36203c9 = new C36203c("androidx.annotation.RecentlyNonNull");
        f134923n = c36203c9;
        f134924o = C35427w1.m143452D(C35427w1.m143452D(C35427w1.m143452D(C35427w1.m143452D(C35427w1.m143452D(C35427w1.m143452D(C35427w1.m143452D(C35427w1.m143452D(C35427w1.m143451C(C35427w1.m143452D(C35427w1.m143451C(new LinkedHashSet(), listM142542Q), c36203c5), listM142542Q2), c36203c6), c36203c7), c36203c8), c36203c9), c36203c), c36203c2), c36203c3), c36203c4);
        f134925p = C35424v1.m143446u(C36042t.f134857n, C36042t.f134858o);
        f134926q = C35424v1.m143446u(C36042t.f134856m, C36042t.f134859p);
        f134927r = C35391k1.m142631W(C35632j1.m144207a(C36042t.f134847d, C35803h.a.f134030H), C35632j1.m144207a(C36042t.f134849f, C35803h.a.f134038L), C35632j1.m144207a(C36042t.f134851h, C35803h.a.f134101y), C35632j1.m144207a(C36042t.f134852i, C35803h.a.f134042P));
    }

    @NotNull
    /* renamed from: a */
    public static final C36203c m146442a() {
        return f134923n;
    }

    @NotNull
    /* renamed from: b */
    public static final C36203c m146443b() {
        return f134922m;
    }

    @NotNull
    /* renamed from: c */
    public static final C36203c m146444c() {
        return f134921l;
    }

    @NotNull
    /* renamed from: d */
    public static final C36203c m146445d() {
        return f134920k;
    }

    @NotNull
    /* renamed from: e */
    public static final C36203c m146446e() {
        return f134918i;
    }

    @NotNull
    /* renamed from: f */
    public static final C36203c m146447f() {
        return f134917h;
    }

    @NotNull
    /* renamed from: g */
    public static final C36203c m146448g() {
        return f134913d;
    }

    @NotNull
    /* renamed from: h */
    public static final C36203c m146449h() {
        return f134914e;
    }

    @NotNull
    /* renamed from: i */
    public static final C36203c m146450i() {
        return f134915f;
    }

    @NotNull
    /* renamed from: j */
    public static final C36203c m146451j() {
        return f134910a;
    }

    @NotNull
    /* renamed from: k */
    public static final C36203c m146452k() {
        return f134911b;
    }

    @NotNull
    /* renamed from: l */
    public static final C36203c m146453l() {
        return f134912c;
    }

    @NotNull
    /* renamed from: m */
    public static final Set<C36203c> m146454m() {
        return f134926q;
    }

    @NotNull
    /* renamed from: n */
    public static final List<C36203c> m146455n() {
        return f134919j;
    }

    @NotNull
    /* renamed from: o */
    public static final List<C36203c> m146456o() {
        return f134916g;
    }

    @NotNull
    /* renamed from: p */
    public static final Set<C36203c> m146457p() {
        return f134925p;
    }
}
