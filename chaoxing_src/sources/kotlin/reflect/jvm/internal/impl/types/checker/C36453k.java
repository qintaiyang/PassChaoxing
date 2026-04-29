package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36453k implements InterfaceC36452j {

    /* renamed from: c */
    @NotNull
    public final AbstractC36448f f136070c;

    /* renamed from: d */
    @NotNull
    public final KotlinTypePreparator f136071d;

    /* renamed from: e */
    @NotNull
    public final OverridingUtil f136072e;

    public C36453k(@NotNull AbstractC36448f kotlinTypeRefiner, @NotNull KotlinTypePreparator kotlinTypePreparator) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        C35645f0.m144276p(kotlinTypePreparator, "kotlinTypePreparator");
        this.f136070c = kotlinTypeRefiner;
        this.f136071d = kotlinTypePreparator;
        OverridingUtil overridingUtilM147952m = OverridingUtil.m147952m(mo148861c());
        C35645f0.m144275o(overridingUtilM147952m, "createWithTypeRefiner(kotlinTypeRefiner)");
        this.f136072e = overridingUtilM147952m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e
    /* renamed from: a */
    public boolean mo148838a(@NotNull AbstractC36466d0 a11, @NotNull AbstractC36466d0 b11) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        return m148863e(C36443a.m148765b(false, false, null, m148864f(), mo148861c(), 6, null), a11.mo148888M0(), b11.mo148888M0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36452j
    @NotNull
    /* renamed from: b */
    public OverridingUtil mo148860b() {
        return this.f136072e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36452j
    @NotNull
    /* renamed from: c */
    public AbstractC36448f mo148861c() {
        return this.f136070c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e
    /* renamed from: d */
    public boolean mo148839d(@NotNull AbstractC36466d0 subtype, @NotNull AbstractC36466d0 supertype) {
        C35645f0.m144276p(subtype, "subtype");
        C35645f0.m144276p(supertype, "supertype");
        return m148865g(C36443a.m148765b(true, false, null, m148864f(), mo148861c(), 6, null), subtype.mo148888M0(), supertype.mo148888M0());
    }

    /* renamed from: e */
    public final boolean m148863e(@NotNull TypeCheckerState typeCheckerState, @NotNull AbstractC36491l1 a11, @NotNull AbstractC36491l1 b11) {
        C35645f0.m144276p(typeCheckerState, "<this>");
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        return AbstractTypeChecker.f135986a.m148610k(typeCheckerState, a11, b11);
    }

    @NotNull
    /* renamed from: f */
    public KotlinTypePreparator m148864f() {
        return this.f136071d;
    }

    /* renamed from: g */
    public final boolean m148865g(@NotNull TypeCheckerState typeCheckerState, @NotNull AbstractC36491l1 subType, @NotNull AbstractC36491l1 superType) {
        C35645f0.m144276p(typeCheckerState, "<this>");
        C35645f0.m144276p(subType, "subType");
        C35645f0.m144276p(superType, "superType");
        return AbstractTypeChecker.m148603t(AbstractTypeChecker.f135986a, typeCheckerState, subType, superType, false, 8, null);
    }

    public /* synthetic */ C36453k(AbstractC36448f abstractC36448f, KotlinTypePreparator kotlinTypePreparator, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC36448f, (i11 & 2) != 0 ? KotlinTypePreparator.C36438a.f136049a : kotlinTypePreparator);
    }
}
