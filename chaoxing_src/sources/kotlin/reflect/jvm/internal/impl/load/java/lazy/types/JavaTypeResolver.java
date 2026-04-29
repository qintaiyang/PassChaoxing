package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import h60.C33559a0;
import h60.InterfaceC33563c0;
import h60.InterfaceC33567f;
import h60.InterfaceC33568g;
import h60.InterfaceC33570i;
import h60.InterfaceC33571j;
import h60.InterfaceC33583v;
import h60.InterfaceC33585x;
import h60.InterfaceC33586y;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35435z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35819d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.load.java.C36090x;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.InterfaceC36029g;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.C36522x0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import t60.C40216f;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJavaTypeResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaTypeResolver.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,321:1\n1#2:322\n19#3:323\n1549#4:324\n1620#4,3:325\n1549#4:328\n1620#4,3:329\n1549#4:332\n1620#4,3:333\n*S KotlinDebug\n*F\n+ 1 JavaTypeResolver.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeResolver\n*L\n144#1:323\n205#1:324\n205#1:325,3\n263#1:328\n263#1:329,3\n267#1:332\n267#1:333,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JavaTypeResolver {

    /* renamed from: a */
    @NotNull
    public final C36010d f134803a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC36029g f134804b;

    /* renamed from: c */
    @NotNull
    public final C36034d f134805c;

    /* renamed from: d */
    @NotNull
    public final TypeParameterUpperBoundEraser f134806d;

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeResolver(@NotNull C36010d c11, @NotNull InterfaceC36029g typeParameterResolver) {
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(typeParameterResolver, "typeParameterResolver");
        this.f134803a = c11;
        this.f134804b = typeParameterResolver;
        C36034d c36034d = new C36034d();
        this.f134805c = c36034d;
        this.f134806d = new TypeParameterUpperBoundEraser(c36034d, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: l */
    public static /* synthetic */ AbstractC36466d0 m146245l(JavaTypeResolver javaTypeResolver, InterfaceC33567f interfaceC33567f, C36031a c36031a, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return javaTypeResolver.m146256k(interfaceC33567f, c36031a, z11);
    }

    /* renamed from: n */
    public static final C40216f m146246n(InterfaceC33571j interfaceC33571j) {
        return C40218h.m163386d(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, interfaceC33571j.mo135869w());
    }

    /* renamed from: d */
    public final List<InterfaceC36437c1> m146249d(InterfaceC33571j interfaceC33571j, List<? extends InterfaceC35967y0> list, InterfaceC36526z0 interfaceC36526z0, C36031a c36031a) {
        final InterfaceC33571j interfaceC33571j2;
        final InterfaceC36526z0 interfaceC36526z02;
        final C36031a c36031a2;
        InterfaceC36437c1 interfaceC36437c1Mo146296a;
        List<? extends InterfaceC35967y0> list2 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        for (final InterfaceC35967y0 interfaceC35967y0 : list2) {
            if (TypeUtilsKt.m149017l(interfaceC35967y0, null, c36031a.mo146283c())) {
                interfaceC36437c1Mo146296a = C36482i1.m148935t(interfaceC35967y0, c36031a);
                interfaceC33571j2 = interfaceC33571j;
                interfaceC36526z02 = interfaceC36526z0;
                c36031a2 = c36031a;
            } else {
                interfaceC33571j2 = interfaceC33571j;
                interfaceC36526z02 = interfaceC36526z0;
                c36031a2 = c36031a;
                interfaceC36437c1Mo146296a = this.f134805c.mo146296a(interfaceC35967y0, c36031a2.m146289j(interfaceC33571j2.mo135866G()), this.f134806d, new LazyWrappedType(this.f134803a.m146080e(), new InterfaceC39199a<AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver$computeRawTypeArguments$1$erasedUpperBound$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // q50.InterfaceC39199a
                    @NotNull
                    public final AbstractC36466d0 invoke() {
                        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = this.this$0.f134806d;
                        InterfaceC35967y0 interfaceC35967y02 = interfaceC35967y0;
                        C36031a c36031a3 = c36031a2;
                        InterfaceC35860f interfaceC35860fMo486c = interfaceC36526z02.mo486c();
                        return typeParameterUpperBoundEraser.m148688c(interfaceC35967y02, c36031a3.m146290k(interfaceC35860fMo486c != null ? interfaceC35860fMo486c.mo145407u() : null).m146289j(interfaceC33571j2.mo135866G()));
                    }
                }));
            }
            arrayList.add(interfaceC36437c1Mo146296a);
            c36031a = c36031a2;
            interfaceC36526z0 = interfaceC36526z02;
            interfaceC33571j = interfaceC33571j2;
        }
        return arrayList;
    }

    /* renamed from: e */
    public final AbstractC36484j0 m146250e(InterfaceC33571j interfaceC33571j, C36031a c36031a, AbstractC36484j0 abstractC36484j0) {
        InterfaceC33571j interfaceC33571j2;
        C36520w0 c36520w0M149066b;
        if (abstractC36484j0 == null || (c36520w0M149066b = abstractC36484j0.mo148012I0()) == null) {
            interfaceC33571j2 = interfaceC33571j;
            c36520w0M149066b = C36522x0.m149066b(new LazyJavaAnnotations(this.f134803a, interfaceC33571j2, false, 4, null));
        } else {
            interfaceC33571j2 = interfaceC33571j;
        }
        C36520w0 c36520w0 = c36520w0M149066b;
        InterfaceC36526z0 interfaceC36526z0M146251f = m146251f(interfaceC33571j2, c36031a);
        if (interfaceC36526z0M146251f == null) {
            return null;
        }
        boolean zM146254i = m146254i(c36031a);
        return (C35645f0.m144267g(abstractC36484j0 != null ? abstractC36484j0.mo148013J0() : null, interfaceC36526z0M146251f) && !interfaceC33571j2.mo135866G() && zM146254i) ? abstractC36484j0.mo146400Q0(true) : KotlinTypeFactory.m148650l(c36520w0, interfaceC36526z0M146251f, m146248c(interfaceC33571j2, c36031a, interfaceC36526z0M146251f), zM146254i, null, 16, null);
    }

    /* renamed from: g */
    public final InterfaceC36526z0 m146252g(InterfaceC33571j interfaceC33571j) {
        C36202b c36202bM147291m = C36202b.m147291m(new C36203c(interfaceC33571j.mo135870y()));
        C35645f0.m144275o(c36202bM147291m, "topLevel(FqName(javaType.classifierQualifiedName))");
        InterfaceC36526z0 interfaceC36526z0Mo477q = this.f134803a.m146076a().m146048b().m146515d().m148500q().m145360d(c36202bM147291m, C35378g0.m142517l(0)).mo477q();
        C35645f0.m144275o(interfaceC36526z0Mo477q, "c.components.deserialize…istOf(0)).typeConstructor");
        return interfaceC36526z0Mo477q;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC36466d0 m146256k(@NotNull InterfaceC33567f arrayType, @NotNull C36031a attr, boolean z11) {
        C35645f0.m144276p(arrayType, "arrayType");
        C35645f0.m144276p(attr, "attr");
        InterfaceC33585x interfaceC33585xMo135848h = arrayType.mo135848h();
        InterfaceC33583v interfaceC33583v = interfaceC33585xMo135848h instanceof InterfaceC33583v ? (InterfaceC33583v) interfaceC33585xMo135848h : null;
        PrimitiveType type = interfaceC33583v != null ? interfaceC33583v.getType() : null;
        LazyJavaAnnotations lazyJavaAnnotations = new LazyJavaAnnotations(this.f134803a, arrayType, true);
        if (type != null) {
            AbstractC36484j0 it = this.f134803a.m146079d().mo145426s().m145211O(type);
            C35645f0.m144275o(it, "it");
            AbstractC36466d0 abstractC36466d0M149029x = TypeUtilsKt.m149029x(it, new CompositeAnnotations(it.getAnnotations(), lazyJavaAnnotations));
            C35645f0.m144274n(abstractC36466d0M149029x, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            AbstractC36484j0 abstractC36484j0 = (AbstractC36484j0) abstractC36466d0M149029x;
            return attr.m146287h() ? abstractC36484j0 : KotlinTypeFactory.m148643d(abstractC36484j0, abstractC36484j0.mo146400Q0(true));
        }
        AbstractC36466d0 abstractC36466d0M146258o = m146258o(interfaceC33585xMo135848h, C36032b.m146294b(TypeUsage.COMMON, attr.m146287h(), false, null, 6, null));
        if (attr.m146287h()) {
            AbstractC36484j0 abstractC36484j0M145228m = this.f134803a.m146079d().mo145426s().m145228m(z11 ? Variance.OUT_VARIANCE : Variance.INVARIANT, abstractC36466d0M146258o, lazyJavaAnnotations);
            C35645f0.m144275o(abstractC36484j0M145228m, "c.module.builtIns.getArr…mponentType, annotations)");
            return abstractC36484j0M145228m;
        }
        AbstractC36484j0 abstractC36484j0M145228m2 = this.f134803a.m146079d().mo145426s().m145228m(Variance.INVARIANT, abstractC36466d0M146258o, lazyJavaAnnotations);
        C35645f0.m144275o(abstractC36484j0M145228m2, "c.module.builtIns.getArr…mponentType, annotations)");
        return KotlinTypeFactory.m148643d(abstractC36484j0M145228m2, this.f134803a.m146079d().mo145426s().m145228m(Variance.OUT_VARIANCE, abstractC36466d0M146258o, lazyJavaAnnotations).mo146400Q0(true));
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC36466d0 m146258o(@Nullable InterfaceC33585x interfaceC33585x, @NotNull C36031a attr) {
        AbstractC36466d0 abstractC36466d0M146258o;
        C35645f0.m144276p(attr, "attr");
        if (interfaceC33585x instanceof InterfaceC33583v) {
            PrimitiveType type = ((InterfaceC33583v) interfaceC33585x).getType();
            AbstractC36484j0 abstractC36484j0M145213R = type != null ? this.f134803a.m146079d().mo145426s().m145213R(type) : this.f134803a.m146079d().mo145426s().m145220Z();
            C35645f0.m144275o(abstractC36484j0M145213R, "{\n                val pr…ns.unitType\n            }");
            return abstractC36484j0M145213R;
        }
        if (interfaceC33585x instanceof InterfaceC33571j) {
            return m146257m((InterfaceC33571j) interfaceC33585x, attr);
        }
        if (interfaceC33585x instanceof InterfaceC33567f) {
            return m146245l(this, (InterfaceC33567f) interfaceC33585x, attr, false, 4, null);
        }
        if (interfaceC33585x instanceof InterfaceC33563c0) {
            InterfaceC33585x interfaceC33585xMo135845q = ((InterfaceC33563c0) interfaceC33585x).mo135845q();
            if (interfaceC33585xMo135845q != null && (abstractC36466d0M146258o = m146258o(interfaceC33585xMo135845q, attr)) != null) {
                return abstractC36466d0M146258o;
            }
            AbstractC36484j0 abstractC36484j0M145240y = this.f134803a.m146079d().mo145426s().m145240y();
            C35645f0.m144275o(abstractC36484j0M145240y, "c.module.builtIns.defaultBound");
            return abstractC36484j0M145240y;
        }
        if (interfaceC33585x == null) {
            AbstractC36484j0 abstractC36484j0M145240y2 = this.f134803a.m146079d().mo145426s().m145240y();
            C35645f0.m144275o(abstractC36484j0M145240y2, "c.module.builtIns.defaultBound");
            return abstractC36484j0M145240y2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + interfaceC33585x);
    }

    /* renamed from: p */
    public final InterfaceC36437c1 m146259p(InterfaceC33585x interfaceC33585x, C36031a c36031a, InterfaceC35967y0 interfaceC35967y0) {
        InterfaceC36437c1 interfaceC36437c1M148935t;
        if (!(interfaceC33585x instanceof InterfaceC33563c0)) {
            return new C36470e1(Variance.INVARIANT, m146258o(interfaceC33585x, c36031a));
        }
        InterfaceC33563c0 interfaceC33563c0 = (InterfaceC33563c0) interfaceC33585x;
        InterfaceC33585x interfaceC33585xMo135845q = interfaceC33563c0.mo135845q();
        Variance variance = interfaceC33563c0.mo135844M() ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
        if (interfaceC33585xMo135845q == null || m146253h(variance, interfaceC35967y0)) {
            interfaceC36437c1M148935t = C36482i1.m148935t(interfaceC35967y0, c36031a);
        } else {
            InterfaceC35842c interfaceC35842cM146465a = C36090x.m146465a(this.f134803a, interfaceC33563c0);
            AbstractC36466d0 abstractC36466d0M146258o = m146258o(interfaceC33585xMo135845q, C36032b.m146294b(TypeUsage.COMMON, false, false, null, 7, null));
            if (interfaceC35842cM146465a != null) {
                abstractC36466d0M146258o = TypeUtilsKt.m149029x(abstractC36466d0M146258o, InterfaceC35844e.f134204w0.m145395a(C35411r0.m143182F4(abstractC36466d0M146258o.getAnnotations(), interfaceC35842cM146465a)));
            }
            interfaceC36437c1M148935t = TypeUtilsKt.m149011f(abstractC36466d0M146258o, variance, interfaceC35967y0);
        }
        C35645f0.m144275o(interfaceC36437c1M148935t, "{\n                val bo…          }\n            }");
        return interfaceC36437c1M148935t;
    }

    /* renamed from: b */
    public final boolean m146247b(InterfaceC33571j interfaceC33571j, InterfaceC35854d interfaceC35854d) {
        Variance varianceMo145406l;
        if (!C33559a0.m135841a((InterfaceC33585x) C35411r0.m143156A3(interfaceC33571j.mo135868r()))) {
            return false;
        }
        List<InterfaceC35967y0> parameters = C35819d.f134163a.m145330b(interfaceC35854d).mo477q().getParameters();
        C35645f0.m144275o(parameters, "JavaToKotlinClassMapper.…ypeConstructor.parameters");
        InterfaceC35967y0 interfaceC35967y0 = (InterfaceC35967y0) C35411r0.m143156A3(parameters);
        if (interfaceC35967y0 == null || (varianceMo145406l = interfaceC35967y0.mo145406l()) == null || varianceMo145406l == Variance.OUT_VARIANCE) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<InterfaceC36437c1> m146248c(InterfaceC33571j interfaceC33571j, C36031a c36031a, InterfaceC36526z0 interfaceC36526z0) {
        boolean z11;
        if (!interfaceC33571j.mo135866G()) {
            if (interfaceC33571j.mo135868r().isEmpty()) {
                List<InterfaceC35967y0> parameters = interfaceC36526z0.getParameters();
                C35645f0.m144275o(parameters, "constructor.parameters");
                if (!parameters.isEmpty()) {
                }
            }
            z11 = false;
        } else {
            z11 = true;
        }
        List<InterfaceC35967y0> parameters2 = interfaceC36526z0.getParameters();
        C35645f0.m144275o(parameters2, "constructor.parameters");
        if (z11) {
            return m146249d(interfaceC33571j, parameters2, interfaceC36526z0, c36031a);
        }
        if (parameters2.size() != interfaceC33571j.mo135868r().size()) {
            List<InterfaceC35967y0> list = parameters2;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            for (InterfaceC35967y0 interfaceC35967y0 : list) {
                ErrorTypeKind errorTypeKind = ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER;
                String strM147338b = interfaceC35967y0.getName().m147338b();
                C35645f0.m144275o(strM147338b, "p.name.asString()");
                arrayList.add(new C36470e1(C40218h.m163386d(errorTypeKind, strM147338b)));
            }
            return C35411r0.m143288a6(arrayList);
        }
        Iterable<C35435z0> iterableM143348m6 = C35411r0.m143348m6(interfaceC33571j.mo135868r());
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(iterableM143348m6, 10));
        for (C35435z0 c35435z0 : iterableM143348m6) {
            int iM143473a = c35435z0.m143473a();
            InterfaceC33585x interfaceC33585x = (InterfaceC33585x) c35435z0.m143474b();
            parameters2.size();
            InterfaceC35967y0 parameter = parameters2.get(iM143473a);
            C36031a c36031aM146294b = C36032b.m146294b(TypeUsage.COMMON, false, false, null, 7, null);
            C35645f0.m144275o(parameter, "parameter");
            arrayList2.add(m146259p(interfaceC33585x, c36031aM146294b, parameter));
        }
        return C35411r0.m143288a6(arrayList2);
    }

    /* renamed from: f */
    public final InterfaceC36526z0 m146251f(InterfaceC33571j interfaceC33571j, C36031a c36031a) {
        InterfaceC36526z0 interfaceC36526z0Mo477q;
        InterfaceC33570i interfaceC33570iMo135867n = interfaceC33571j.mo135867n();
        if (interfaceC33570iMo135867n == null) {
            return m146252g(interfaceC33571j);
        }
        if (interfaceC33570iMo135867n instanceof InterfaceC33568g) {
            InterfaceC33568g interfaceC33568g = (InterfaceC33568g) interfaceC33570iMo135867n;
            C36203c c36203cMo135856d = interfaceC33568g.mo135856d();
            if (c36203cMo135856d != null) {
                InterfaceC35854d interfaceC35854dM146255j = m146255j(interfaceC33571j, c36031a, c36203cMo135856d);
                if (interfaceC35854dM146255j == null) {
                    interfaceC35854dM146255j = this.f134803a.m146076a().m146060n().mo146241a(interfaceC33568g);
                }
                if (interfaceC35854dM146255j != null && (interfaceC36526z0Mo477q = interfaceC35854dM146255j.mo477q()) != null) {
                    return interfaceC36526z0Mo477q;
                }
                return m146252g(interfaceC33571j);
            }
            throw new AssertionError("Class type should have a FQ name: " + interfaceC33570iMo135867n);
        }
        if (interfaceC33570iMo135867n instanceof InterfaceC33586y) {
            InterfaceC35967y0 interfaceC35967y0Mo146046a = this.f134804b.mo146046a((InterfaceC33586y) interfaceC33570iMo135867n);
            if (interfaceC35967y0Mo146046a != null) {
                return interfaceC35967y0Mo146046a.mo477q();
            }
            return null;
        }
        throw new IllegalStateException("Unknown classifier kind: " + interfaceC33570iMo135867n);
    }

    /* renamed from: h */
    public final boolean m146253h(Variance variance, InterfaceC35967y0 interfaceC35967y0) {
        if (interfaceC35967y0.mo145406l() == Variance.INVARIANT || variance == interfaceC35967y0.mo145406l()) {
            return false;
        }
        return true;
    }

    /* renamed from: i */
    public final boolean m146254i(C36031a c36031a) {
        if (c36031a.m146286g() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || c36031a.m146287h() || c36031a.mo146282b() == TypeUsage.SUPERTYPE) {
            return false;
        }
        return true;
    }

    /* renamed from: j */
    public final InterfaceC35854d m146255j(InterfaceC33571j interfaceC33571j, C36031a c36031a, C36203c c36203c) {
        if (c36031a.m146287h() && C35645f0.m144267g(c36203c, C36033c.f134818a)) {
            return this.f134803a.m146076a().m146062p().m145123c();
        }
        C35819d c35819d = C35819d.f134163a;
        InterfaceC35854d interfaceC35854dM145328f = C35819d.m145328f(c35819d, c36203c, this.f134803a.m146079d().mo145426s(), null, 4, null);
        if (interfaceC35854dM145328f == null) {
            return null;
        }
        if (c35819d.m145332d(interfaceC35854dM145328f) && (c36031a.m146286g() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || c36031a.mo146282b() == TypeUsage.SUPERTYPE || m146247b(interfaceC33571j, interfaceC35854dM145328f))) {
            return c35819d.m145330b(interfaceC35854dM145328f);
        }
        return interfaceC35854dM145328f;
    }

    /* renamed from: m */
    public final AbstractC36466d0 m146257m(InterfaceC33571j interfaceC33571j, C36031a c36031a) {
        boolean z11;
        if (!c36031a.m146287h() && c36031a.mo146282b() != TypeUsage.SUPERTYPE) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean zMo135866G = interfaceC33571j.mo135866G();
        if (!zMo135866G && !z11) {
            AbstractC36484j0 abstractC36484j0M146250e = m146250e(interfaceC33571j, c36031a, null);
            if (abstractC36484j0M146250e != null) {
                return abstractC36484j0M146250e;
            }
            return m146246n(interfaceC33571j);
        }
        AbstractC36484j0 abstractC36484j0M146250e2 = m146250e(interfaceC33571j, c36031a.m146291l(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
        if (abstractC36484j0M146250e2 == null) {
            return m146246n(interfaceC33571j);
        }
        AbstractC36484j0 abstractC36484j0M146250e3 = m146250e(interfaceC33571j, c36031a.m146291l(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), abstractC36484j0M146250e2);
        if (abstractC36484j0M146250e3 == null) {
            return m146246n(interfaceC33571j);
        }
        if (zMo135866G) {
            return new RawTypeImpl(abstractC36484j0M146250e2, abstractC36484j0M146250e3);
        }
        return KotlinTypeFactory.m148643d(abstractC36484j0M146250e2, abstractC36484j0M146250e3);
    }
}
