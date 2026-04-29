package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35799f;
import kotlin.reflect.jvm.internal.impl.builtins.C35804i;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35922p0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import kotlin.reflect.jvm.internal.impl.resolve.C36306e;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36521x;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.C36457o;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ndescriptorBasedTypeSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 descriptorBasedTypeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/DescriptorBasedTypeSignatureMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36102d {
    @NotNull
    /* renamed from: a */
    public static final String m146562a(@NotNull InterfaceC35854d klass, @NotNull InterfaceC36123w<?> typeMappingConfiguration) {
        C35645f0.m144276p(klass, "klass");
        C35645f0.m144276p(typeMappingConfiguration, "typeMappingConfiguration");
        String strMo146681d = typeMappingConfiguration.mo146681d(klass);
        if (strMo146681d != null) {
            return strMo146681d;
        }
        InterfaceC35911k interfaceC35911kMo468b = klass.mo468b();
        C35645f0.m144275o(interfaceC35911kMo468b, "klass.containingDeclaration");
        String strM147340d = C36208h.m147344b(klass.getName()).m147340d();
        C35645f0.m144275o(strM147340d, "safeIdentifier(klass.name).identifier");
        if (interfaceC35911kMo468b instanceof InterfaceC35864g0) {
            C36203c c36203cMo145436d = ((InterfaceC35864g0) interfaceC35911kMo468b).mo145436d();
            if (c36203cMo145436d.m147305d()) {
                return strM147340d;
            }
            StringBuilder sb2 = new StringBuilder();
            String strM147303b = c36203cMo145436d.m147303b();
            C35645f0.m144275o(strM147303b, "fqName.asString()");
            sb2.append(C36670g0.m149946y2(strM147303b, '.', '/', false, 4, null));
            sb2.append('/');
            sb2.append(strM147340d);
            return sb2.toString();
        }
        InterfaceC35854d interfaceC35854d = interfaceC35911kMo468b instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35911kMo468b : null;
        if (interfaceC35854d == null) {
            throw new IllegalArgumentException("Unexpected container: " + interfaceC35911kMo468b + " for " + klass);
        }
        String strMo146679b = typeMappingConfiguration.mo146679b(interfaceC35854d);
        if (strMo146679b == null) {
            strMo146679b = m146562a(interfaceC35854d, typeMappingConfiguration);
        }
        return strMo146679b + '$' + strM147340d;
    }

    /* renamed from: b */
    public static /* synthetic */ String m146563b(InterfaceC35854d interfaceC35854d, InterfaceC36123w interfaceC36123w, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC36123w = C36124x.f135052a;
        }
        return m146562a(interfaceC35854d, interfaceC36123w);
    }

    /* renamed from: c */
    public static final boolean m146564c(@NotNull InterfaceC35834a descriptor) {
        C35645f0.m144276p(descriptor, "descriptor");
        if (descriptor instanceof InterfaceC35909j) {
            return true;
        }
        AbstractC36466d0 returnType = descriptor.getReturnType();
        C35645f0.m144273m(returnType);
        if (!AbstractC35802g.m145162C0(returnType)) {
            return false;
        }
        AbstractC36466d0 returnType2 = descriptor.getReturnType();
        C35645f0.m144273m(returnType2);
        return (C36482i1.m148927l(returnType2) || (descriptor instanceof InterfaceC35922p0)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v31, types: [T, java.lang.Object] */
    @NotNull
    /* renamed from: d */
    public static final <T> T m146565d(@NotNull AbstractC36466d0 kotlinType, @NotNull InterfaceC36112l<T> factory, @NotNull C36125y mode, @NotNull InterfaceC36123w<? extends T> typeMappingConfiguration, @Nullable C36109i<T> c36109i, @NotNull InterfaceC39215q<? super AbstractC36466d0, ? super T, ? super C36125y, C35487h2> writeGenericType) {
        T tMo146678a;
        AbstractC36466d0 abstractC36466d0;
        Object objM146565d;
        C35645f0.m144276p(kotlinType, "kotlinType");
        C35645f0.m144276p(factory, "factory");
        C35645f0.m144276p(mode, "mode");
        C35645f0.m144276p(typeMappingConfiguration, "typeMappingConfiguration");
        C35645f0.m144276p(writeGenericType, "writeGenericType");
        AbstractC36466d0 abstractC36466d0Mo146680c = typeMappingConfiguration.mo146680c(kotlinType);
        if (abstractC36466d0Mo146680c != null) {
            return (T) m146565d(abstractC36466d0Mo146680c, factory, mode, typeMappingConfiguration, c36109i, writeGenericType);
        }
        if (C35799f.m145148q(kotlinType)) {
            return (T) m146565d(C35804i.m145259a(kotlinType), factory, mode, typeMappingConfiguration, c36109i, writeGenericType);
        }
        C36457o c36457o = C36457o.f136075a;
        Object objM146693b = C36126z.m146693b(c36457o, kotlinType, factory, mode);
        if (objM146693b != null) {
            ?? r82 = (Object) C36126z.m146692a(factory, objM146693b, mode.m146688d());
            writeGenericType.invoke(kotlinType, r82, mode);
            return r82;
        }
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = kotlinType.mo148013J0();
        if (interfaceC36526z0Mo148013J0 instanceof IntersectionTypeConstructor) {
            IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) interfaceC36526z0Mo148013J0;
            AbstractC36466d0 abstractC36466d0M148637g = intersectionTypeConstructor.m148637g();
            if (abstractC36466d0M148637g == null) {
                abstractC36466d0M148637g = typeMappingConfiguration.mo146683f(intersectionTypeConstructor.mo145452i());
            }
            return (T) m146565d(TypeUtilsKt.m149030y(abstractC36466d0M148637g), factory, mode, typeMappingConfiguration, c36109i, writeGenericType);
        }
        InterfaceC35860f interfaceC35860fMo486c = interfaceC36526z0Mo148013J0.mo486c();
        if (interfaceC35860fMo486c == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (C40218h.m163387m(interfaceC35860fMo486c)) {
            T t11 = (T) factory.mo146650f("error/NonExistentClass");
            typeMappingConfiguration.mo146682e(kotlinType, (InterfaceC35854d) interfaceC35860fMo486c);
            if (c36109i != 0) {
                c36109i.m146617c(t11);
            }
            return t11;
        }
        boolean z11 = interfaceC35860fMo486c instanceof InterfaceC35854d;
        if (z11 && AbstractC35802g.m145172c0(kotlinType)) {
            if (kotlinType.mo148011H0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            InterfaceC36437c1 interfaceC36437c1 = kotlinType.mo148011H0().get(0);
            AbstractC36466d0 type = interfaceC36437c1.getType();
            C35645f0.m144275o(type, "memberProjection.type");
            if (interfaceC36437c1.mo148664c() == Variance.IN_VARIANCE) {
                objM146565d = factory.mo146650f("java/lang/Object");
                if (c36109i != 0) {
                    c36109i.m146616b();
                    c36109i.m146617c(objM146565d);
                    c36109i.m146615a();
                }
            } else {
                if (c36109i != 0) {
                    c36109i.m146616b();
                }
                Variance varianceMo148664c = interfaceC36437c1.mo148664c();
                C35645f0.m144275o(varianceMo148664c, "memberProjection.projectionKind");
                objM146565d = m146565d(type, factory, mode.m146690f(varianceMo148664c, true), typeMappingConfiguration, c36109i, writeGenericType);
                if (c36109i != 0) {
                    c36109i.m146615a();
                }
            }
            return (T) factory.mo146645a('[' + factory.mo146649e(objM146565d));
        }
        if (!z11) {
            if (!(interfaceC35860fMo486c instanceof InterfaceC35967y0)) {
                if ((interfaceC35860fMo486c instanceof InterfaceC35965x0) && mode.m146686b()) {
                    return (T) m146565d(((InterfaceC35965x0) interfaceC35860fMo486c).mo145856a0(), factory, mode, typeMappingConfiguration, c36109i, writeGenericType);
                }
                throw new UnsupportedOperationException("Unknown type " + kotlinType);
            }
            AbstractC36466d0 abstractC36466d0M149015j = TypeUtilsKt.m149015j((InterfaceC35967y0) interfaceC35860fMo486c);
            if (kotlinType.mo146399K0()) {
                abstractC36466d0M149015j = TypeUtilsKt.m149028w(abstractC36466d0M149015j);
            }
            T t12 = (T) m146565d(abstractC36466d0M149015j, factory, mode, typeMappingConfiguration, null, FunctionsKt.m149103b());
            if (c36109i != 0) {
                C36206f name = interfaceC35860fMo486c.getName();
                C35645f0.m144275o(name, "descriptor.getName()");
                c36109i.m146619e(name, t12);
            }
            return t12;
        }
        if (C36306e.m148135b(interfaceC35860fMo486c) && !mode.m146687c() && (abstractC36466d0 = (AbstractC36466d0) C36521x.m149063a(c36457o, kotlinType)) != null) {
            return (T) m146565d(abstractC36466d0, factory, mode.m146691g(), typeMappingConfiguration, c36109i, writeGenericType);
        }
        if (mode.m146689e() && AbstractC35802g.m145183l0((InterfaceC35854d) interfaceC35860fMo486c)) {
            tMo146678a = (Object) factory.mo146646b();
        } else {
            InterfaceC35854d interfaceC35854d = (InterfaceC35854d) interfaceC35860fMo486c;
            InterfaceC35854d interfaceC35854dMo145348a = interfaceC35854d.mo145348a();
            C35645f0.m144275o(interfaceC35854dMo145348a, "descriptor.original");
            tMo146678a = typeMappingConfiguration.mo146678a(interfaceC35854dMo145348a);
            if (tMo146678a == null) {
                if (interfaceC35854d.mo470h() == ClassKind.ENUM_ENTRY) {
                    InterfaceC35911k interfaceC35911kMo468b = interfaceC35854d.mo468b();
                    C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC35854d = (InterfaceC35854d) interfaceC35911kMo468b;
                }
                InterfaceC35854d interfaceC35854dMo145348a2 = interfaceC35854d.mo145348a();
                C35645f0.m144275o(interfaceC35854dMo145348a2, "enumClassIfEnumEntry.original");
                tMo146678a = (Object) factory.mo146650f(m146562a(interfaceC35854dMo145348a2, typeMappingConfiguration));
            }
        }
        writeGenericType.invoke(kotlinType, tMo146678a, mode);
        return tMo146678a;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m146566e(AbstractC36466d0 abstractC36466d0, InterfaceC36112l interfaceC36112l, C36125y c36125y, InterfaceC36123w interfaceC36123w, C36109i c36109i, InterfaceC39215q interfaceC39215q, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            interfaceC39215q = FunctionsKt.m149103b();
        }
        return m146565d(abstractC36466d0, interfaceC36112l, c36125y, interfaceC36123w, c36109i, interfaceC39215q);
    }
}
