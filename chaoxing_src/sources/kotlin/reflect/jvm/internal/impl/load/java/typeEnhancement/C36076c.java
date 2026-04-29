package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.InterfaceC36008b;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36523y;
import kotlin.reflect.jvm.internal.impl.types.C36433b0;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36488k1;
import kotlin.reflect.jvm.internal.impl.types.C36496n0;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.C36522x0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36481i0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ntypeEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/JavaTypeEnhancement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,262:1\n1#2:263\n3433#3,7:264\n1726#3,3:271\n3433#3,7:274\n*S KotlinDebug\n*F\n+ 1 typeEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/JavaTypeEnhancement\n*L\n117#1:264,7\n143#1:271,3\n155#1:274,7\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36076c {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36008b f134877a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.c$a */
    public static final class a {

        /* renamed from: a */
        @Nullable
        public final AbstractC36466d0 f134878a;

        /* renamed from: b */
        public final int f134879b;

        /* renamed from: a */
        public final int m146387a() {
            return this.f134879b;
        }

        @Nullable
        /* renamed from: b */
        public final AbstractC36466d0 m146388b() {
            return this.f134878a;
        }

        public a(@Nullable AbstractC36466d0 abstractC36466d0, int i11) {
            this.f134878a = abstractC36466d0;
            this.f134879b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.c$b */
    public static final class b {

        /* renamed from: a */
        @Nullable
        public final AbstractC36484j0 f134880a;

        /* renamed from: b */
        public final int f134881b;

        /* renamed from: c */
        public final boolean f134882c;

        /* renamed from: a */
        public final boolean m146389a() {
            return this.f134882c;
        }

        /* renamed from: b */
        public final int m146390b() {
            return this.f134881b;
        }

        @Nullable
        /* renamed from: c */
        public final AbstractC36484j0 m146391c() {
            return this.f134880a;
        }

        public b(@Nullable AbstractC36484j0 abstractC36484j0, int i11, boolean z11) {
            this.f134880a = abstractC36484j0;
            this.f134881b = i11;
            this.f134882c = z11;
        }
    }

    public C36076c(@NotNull InterfaceC36008b javaResolverSettings) {
        C35645f0.m144276p(javaResolverSettings, "javaResolverSettings");
        this.f134877a = javaResolverSettings;
    }

    /* renamed from: c */
    public static /* synthetic */ b m146382c(C36076c c36076c, AbstractC36484j0 abstractC36484j0, InterfaceC39210l interfaceC39210l, int i11, TypeComponentPosition typeComponentPosition, boolean z11, boolean z12, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            z11 = false;
        }
        if ((i12 & 16) != 0) {
            z12 = false;
        }
        return c36076c.m146384b(abstractC36484j0, interfaceC39210l, i11, typeComponentPosition, z11, z12);
    }

    @Nullable
    /* renamed from: a */
    public final AbstractC36466d0 m146383a(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC39210l<? super Integer, C36077d> qualifiers, boolean z11) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        C35645f0.m144276p(qualifiers, "qualifiers");
        return m146385d(abstractC36466d0.mo148888M0(), qualifiers, 0, z11).m146388b();
    }

    /* renamed from: b */
    public final b m146384b(AbstractC36484j0 abstractC36484j0, InterfaceC39210l<? super Integer, C36077d> interfaceC39210l, int i11, TypeComponentPosition typeComponentPosition, boolean z11, boolean z12) {
        InterfaceC36526z0 interfaceC36526z0Mo148013J0;
        Boolean bool;
        a aVar;
        InterfaceC36437c1 interfaceC36437c1M148934s;
        InterfaceC39210l<? super Integer, C36077d> interfaceC39210l2 = interfaceC39210l;
        boolean zM146426a = C36083j.m146426a(typeComponentPosition);
        boolean z13 = (z12 && z11) ? false : true;
        AbstractC36466d0 abstractC36466d0 = null;
        if (!zM146426a && abstractC36484j0.mo148011H0().isEmpty()) {
            return new b(null, 1, false);
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36484j0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c == null) {
            return new b(null, 1, false);
        }
        C36077d c36077dInvoke = interfaceC39210l2.invoke(Integer.valueOf(i11));
        InterfaceC35860f interfaceC35860fM146433f = C36085l.m146433f(interfaceC35860fMo486c, c36077dInvoke, typeComponentPosition);
        Boolean boolM146435h = C36085l.m146435h(c36077dInvoke, typeComponentPosition);
        if (interfaceC35860fM146433f == null || (interfaceC36526z0Mo148013J0 = interfaceC35860fM146433f.mo477q()) == null) {
            interfaceC36526z0Mo148013J0 = abstractC36484j0.mo148013J0();
        }
        InterfaceC36526z0 interfaceC36526z0 = interfaceC36526z0Mo148013J0;
        C35645f0.m144275o(interfaceC36526z0, "enhancedClassifier?.typeConstructor ?: constructor");
        int iM146387a = i11 + 1;
        List<InterfaceC36437c1> listMo148011H0 = abstractC36484j0.mo148011H0();
        List<InterfaceC35967y0> parameters = interfaceC36526z0.getParameters();
        C35645f0.m144275o(parameters, "typeConstructor.parameters");
        List<InterfaceC35967y0> list = parameters;
        Iterator<T> it = listMo148011H0.iterator();
        Iterator<T> it2 = list.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(listMo148011H0, 10), C35384i0.m142570d0(list, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            InterfaceC35967y0 interfaceC35967y0 = (InterfaceC35967y0) it2.next();
            InterfaceC36437c1 interfaceC36437c1 = (InterfaceC36437c1) next;
            if (z13) {
                bool = boolM146435h;
                if (!interfaceC36437c1.mo148663b()) {
                    aVar = m146385d(interfaceC36437c1.getType().mo148888M0(), interfaceC39210l2, iM146387a, z12);
                } else if (interfaceC39210l2.invoke(Integer.valueOf(iM146387a)).m146395d() == NullabilityQualifier.FORCE_FLEXIBILITY) {
                    AbstractC36491l1 abstractC36491l1Mo148888M0 = interfaceC36437c1.getType().mo148888M0();
                    aVar = new a(KotlinTypeFactory.m148643d(C36433b0.m148740c(abstractC36491l1Mo148888M0).mo146400Q0(false), C36433b0.m148741d(abstractC36491l1Mo148888M0).mo146400Q0(true)), 1);
                } else {
                    aVar = new a(null, 1);
                }
            } else {
                bool = boolM146435h;
                aVar = new a(abstractC36466d0, 0);
            }
            iM146387a += aVar.m146387a();
            if (aVar.m146388b() != null) {
                AbstractC36466d0 abstractC36466d0M146388b = aVar.m146388b();
                Variance varianceMo148664c = interfaceC36437c1.mo148664c();
                C35645f0.m144275o(varianceMo148664c, "arg.projectionKind");
                interfaceC36437c1M148934s = TypeUtilsKt.m149011f(abstractC36466d0M146388b, varianceMo148664c, interfaceC35967y0);
            } else if (interfaceC35860fM146433f == null || interfaceC36437c1.mo148663b()) {
                interfaceC36437c1M148934s = interfaceC35860fM146433f != null ? C36482i1.m148934s(interfaceC35967y0) : null;
            } else {
                AbstractC36466d0 type = interfaceC36437c1.getType();
                C35645f0.m144275o(type, "arg.type");
                Variance varianceMo148664c2 = interfaceC36437c1.mo148664c();
                C35645f0.m144275o(varianceMo148664c2, "arg.projectionKind");
                interfaceC36437c1M148934s = TypeUtilsKt.m149011f(type, varianceMo148664c2, interfaceC35967y0);
            }
            arrayList.add(interfaceC36437c1M148934s);
            interfaceC39210l2 = interfaceC39210l;
            boolM146435h = bool;
            abstractC36466d0 = null;
        }
        Boolean bool2 = boolM146435h;
        int i12 = iM146387a - i11;
        if (interfaceC35860fM146433f == null && bool2 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    if (((InterfaceC36437c1) it3.next()) == null) {
                    }
                }
            }
            return new b(null, i12, false);
        }
        InterfaceC35844e annotations = abstractC36484j0.getAnnotations();
        C36075b c36075b = C36085l.f134908b;
        if (interfaceC35860fM146433f == null) {
            c36075b = null;
        }
        C36520w0 c36520w0M149066b = C36522x0.m149066b(C36085l.m146432e(C35381h0.m142544S(annotations, c36075b, bool2 != null ? C36085l.m146434g() : null)));
        List<InterfaceC36437c1> listMo148011H02 = abstractC36484j0.mo148011H0();
        Iterator it4 = arrayList.iterator();
        Iterator<T> it5 = listMo148011H02.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(C35384i0.m142570d0(arrayList, 10), C35384i0.m142570d0(listMo148011H02, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            InterfaceC36437c1 interfaceC36437c12 = (InterfaceC36437c1) it5.next();
            InterfaceC36437c1 interfaceC36437c13 = (InterfaceC36437c1) next2;
            if (interfaceC36437c13 != null) {
                interfaceC36437c12 = interfaceC36437c13;
            }
            arrayList2.add(interfaceC36437c12);
        }
        AbstractC36484j0 abstractC36484j0M148650l = KotlinTypeFactory.m148650l(c36520w0M149066b, interfaceC36526z0, arrayList2, bool2 != null ? bool2.booleanValue() : abstractC36484j0.mo146399K0(), null, 16, null);
        if (c36077dInvoke.m146393b()) {
            abstractC36484j0M148650l = m146386e(abstractC36484j0M148650l);
        }
        return new b(abstractC36484j0M148650l, i12, bool2 != null && c36077dInvoke.m146396e());
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a m146385d(AbstractC36491l1 abstractC36491l1, InterfaceC39210l<? super Integer, C36077d> interfaceC39210l, int i11, boolean z11) {
        AbstractC36466d0 abstractC36466d0M146391c;
        AbstractC36466d0 abstractC36466d0M148948d = null;
        if (C36469e0.m148892a(abstractC36491l1)) {
            return new a(null, 1);
        }
        if (!(abstractC36491l1 instanceof AbstractC36523y)) {
            if (!(abstractC36491l1 instanceof AbstractC36484j0)) {
                throw new NoWhenBranchMatchedException();
            }
            b bVarM146382c = m146382c(this, (AbstractC36484j0) abstractC36491l1, interfaceC39210l, i11, TypeComponentPosition.INFLEXIBLE, false, z11, 8, null);
            return new a(bVarM146382c.m146389a() ? C36488k1.m148948d(abstractC36491l1, bVarM146382c.m146391c()) : bVarM146382c.m146391c(), bVarM146382c.m146390b());
        }
        boolean z12 = abstractC36491l1 instanceof InterfaceC36481i0;
        AbstractC36523y abstractC36523y = (AbstractC36523y) abstractC36491l1;
        b bVarM146384b = m146384b(abstractC36523y.m149067R0(), interfaceC39210l, i11, TypeComponentPosition.FLEXIBLE_LOWER, z12, z11);
        b bVarM146384b2 = m146384b(abstractC36523y.m149068S0(), interfaceC39210l, i11, TypeComponentPosition.FLEXIBLE_UPPER, z12, z11);
        bVarM146384b.m146390b();
        bVarM146384b2.m146390b();
        if (bVarM146384b.m146391c() != null || bVarM146384b2.m146391c() != null) {
            if (bVarM146384b.m146389a() || bVarM146384b2.m146389a()) {
                AbstractC36484j0 abstractC36484j0M146391c = bVarM146384b2.m146391c();
                if (abstractC36484j0M146391c == null) {
                    abstractC36466d0M146391c = bVarM146384b.m146391c();
                    C35645f0.m144273m(abstractC36466d0M146391c);
                    abstractC36466d0M148948d = C36488k1.m148948d(abstractC36491l1, abstractC36466d0M146391c);
                } else {
                    AbstractC36484j0 abstractC36484j0M146391c2 = bVarM146384b.m146391c();
                    if (abstractC36484j0M146391c2 == null) {
                        abstractC36484j0M146391c2 = abstractC36484j0M146391c;
                    }
                    abstractC36466d0M146391c = KotlinTypeFactory.m148643d(abstractC36484j0M146391c2, abstractC36484j0M146391c);
                    if (abstractC36466d0M146391c == null) {
                    }
                    abstractC36466d0M148948d = C36488k1.m148948d(abstractC36491l1, abstractC36466d0M146391c);
                }
            } else if (z12) {
                AbstractC36484j0 abstractC36484j0M146391c3 = bVarM146384b.m146391c();
                if (abstractC36484j0M146391c3 == null) {
                    abstractC36484j0M146391c3 = abstractC36523y.m149067R0();
                }
                AbstractC36484j0 abstractC36484j0M146391c4 = bVarM146384b2.m146391c();
                if (abstractC36484j0M146391c4 == null) {
                    abstractC36484j0M146391c4 = abstractC36523y.m149068S0();
                }
                abstractC36466d0M148948d = new RawTypeImpl(abstractC36484j0M146391c3, abstractC36484j0M146391c4);
            } else {
                AbstractC36484j0 abstractC36484j0M146391c5 = bVarM146384b.m146391c();
                if (abstractC36484j0M146391c5 == null) {
                    abstractC36484j0M146391c5 = abstractC36523y.m149067R0();
                }
                AbstractC36484j0 abstractC36484j0M146391c6 = bVarM146384b2.m146391c();
                if (abstractC36484j0M146391c6 == null) {
                    abstractC36484j0M146391c6 = abstractC36523y.m149068S0();
                }
                abstractC36466d0M148948d = KotlinTypeFactory.m148643d(abstractC36484j0M146391c5, abstractC36484j0M146391c6);
            }
        }
        return new a(abstractC36466d0M148948d, bVarM146384b.m146390b());
    }

    /* renamed from: e */
    public final AbstractC36484j0 m146386e(AbstractC36484j0 abstractC36484j0) {
        return this.f134877a.mo146071a() ? C36496n0.m148967h(abstractC36484j0, true) : new C36078e(abstractC36484j0);
    }
}
