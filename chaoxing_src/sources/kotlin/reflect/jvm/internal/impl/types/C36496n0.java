package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.types.C36495n;
import kotlin.reflect.jvm.internal.impl.types.checker.C36450h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSpecialTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialTypes.kt\norg/jetbrains/kotlin/types/SpecialTypesKt\n+ 2 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n102#2,2:217\n104#2,5:222\n112#2,7:228\n1549#3:219\n1620#3,2:220\n1622#3:227\n*S KotlinDebug\n*F\n+ 1 SpecialTypes.kt\norg/jetbrains/kotlin/types/SpecialTypesKt\n*L\n214#1:217,2\n214#1:222,5\n214#1:228,7\n214#1:219\n214#1:220,2\n214#1:227\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36496n0 {
    @Nullable
    /* renamed from: a */
    public static final C36429a m148960a(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
        if (abstractC36491l1Mo148888M0 instanceof C36429a) {
            return (C36429a) abstractC36491l1Mo148888M0;
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static final AbstractC36484j0 m148961b(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        C36429a c36429aM148960a = m148960a(abstractC36466d0);
        if (c36429aM148960a != null) {
            return c36429aM148960a.m148719V0();
        }
        return null;
    }

    /* renamed from: c */
    public static final boolean m148962c(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return abstractC36466d0.mo148888M0() instanceof C36495n;
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC36491l1 m148964e(@NotNull AbstractC36491l1 abstractC36491l1, boolean z11) {
        C35645f0.m144276p(abstractC36491l1, "<this>");
        C36495n c36495nM148956c = C36495n.a.m148956c(C36495n.f136116d, abstractC36491l1, z11, false, 4, null);
        if (c36495nM148956c != null) {
            return c36495nM148956c;
        }
        AbstractC36484j0 abstractC36484j0M148966g = m148966g(abstractC36491l1);
        return abstractC36484j0M148966g != null ? abstractC36484j0M148966g : abstractC36491l1.mo146400Q0(false);
    }

    /* renamed from: f */
    public static /* synthetic */ AbstractC36491l1 m148965f(AbstractC36491l1 abstractC36491l1, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return m148964e(abstractC36491l1, z11);
    }

    @NotNull
    /* renamed from: h */
    public static final AbstractC36484j0 m148967h(@NotNull AbstractC36484j0 abstractC36484j0, boolean z11) {
        C35645f0.m144276p(abstractC36484j0, "<this>");
        C36495n c36495nM148956c = C36495n.a.m148956c(C36495n.f136116d, abstractC36484j0, z11, false, 4, null);
        if (c36495nM148956c != null) {
            return c36495nM148956c;
        }
        AbstractC36484j0 abstractC36484j0M148966g = m148966g(abstractC36484j0);
        return abstractC36484j0M148966g == null ? abstractC36484j0.mo146400Q0(false) : abstractC36484j0M148966g;
    }

    /* renamed from: i */
    public static /* synthetic */ AbstractC36484j0 m148968i(AbstractC36484j0 abstractC36484j0, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return m148967h(abstractC36484j0, z11);
    }

    @NotNull
    /* renamed from: j */
    public static final AbstractC36484j0 m148969j(@NotNull AbstractC36484j0 abstractC36484j0, @NotNull AbstractC36484j0 abbreviatedType) {
        C35645f0.m144276p(abstractC36484j0, "<this>");
        C35645f0.m144276p(abbreviatedType, "abbreviatedType");
        return C36469e0.m148892a(abstractC36484j0) ? abstractC36484j0 : new C36429a(abstractC36484j0, abbreviatedType);
    }

    @NotNull
    /* renamed from: k */
    public static final C36450h m148970k(@NotNull C36450h c36450h) {
        C35645f0.m144276p(c36450h, "<this>");
        return new C36450h(c36450h.m148851S0(), c36450h.mo148013J0(), c36450h.m148853U0(), c36450h.mo148012I0(), c36450h.mo146399K0(), true);
    }

    /* renamed from: d */
    public static final IntersectionTypeConstructor m148963d(IntersectionTypeConstructor intersectionTypeConstructor) {
        AbstractC36466d0 abstractC36466d0;
        Collection<AbstractC36466d0> collectionMo145452i = intersectionTypeConstructor.mo145452i();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collectionMo145452i, 10));
        Iterator<T> it = collectionMo145452i.iterator();
        boolean z11 = false;
        while (true) {
            abstractC36466d0 = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC36466d0 abstractC36466d0M148965f = (AbstractC36466d0) it.next();
            if (C36482i1.m148927l(abstractC36466d0M148965f)) {
                abstractC36466d0M148965f = m148965f(abstractC36466d0M148965f.mo148888M0(), false, 1, null);
                z11 = true;
            }
            arrayList.add(abstractC36466d0M148965f);
        }
        if (!z11) {
            return null;
        }
        AbstractC36466d0 abstractC36466d0M148637g = intersectionTypeConstructor.m148637g();
        if (abstractC36466d0M148637g != null) {
            if (C36482i1.m148927l(abstractC36466d0M148637g)) {
                abstractC36466d0M148637g = m148965f(abstractC36466d0M148637g.mo148888M0(), false, 1, null);
            }
            abstractC36466d0 = abstractC36466d0M148637g;
        }
        return new IntersectionTypeConstructor(arrayList).m148640l(abstractC36466d0);
    }

    /* renamed from: g */
    public static final AbstractC36484j0 m148966g(AbstractC36466d0 abstractC36466d0) {
        IntersectionTypeConstructor intersectionTypeConstructor;
        IntersectionTypeConstructor intersectionTypeConstructorM148963d;
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = abstractC36466d0.mo148013J0();
        if (interfaceC36526z0Mo148013J0 instanceof IntersectionTypeConstructor) {
            intersectionTypeConstructor = (IntersectionTypeConstructor) interfaceC36526z0Mo148013J0;
        } else {
            intersectionTypeConstructor = null;
        }
        if (intersectionTypeConstructor == null || (intersectionTypeConstructorM148963d = m148963d(intersectionTypeConstructor)) == null) {
            return null;
        }
        return intersectionTypeConstructorM148963d.m148636f();
    }
}
