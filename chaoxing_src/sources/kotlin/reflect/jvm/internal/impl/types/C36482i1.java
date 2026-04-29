package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36454l;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.utils.C36556f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import t60.C40216f;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36482i1 {

    /* renamed from: a */
    public static final AbstractC36484j0 f136096a = C40218h.m163386d(ErrorTypeKind.DONT_CARE, new String[0]);

    /* renamed from: b */
    public static final AbstractC36484j0 f136097b = C40218h.m163386d(ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);

    /* renamed from: c */
    @NotNull
    public static final AbstractC36484j0 f136098c = new a("NO_EXPECTED_TYPE");

    /* renamed from: d */
    public static final AbstractC36484j0 f136099d = new a("UNIT_EXPECTED_TYPE");

    /* renamed from: e */
    public static final /* synthetic */ boolean f136100e = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.i1$a */
    public static class a extends AbstractC36499p {

        /* renamed from: b */
        public final String f136101b;

        /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
        /* renamed from: V0 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static /* synthetic */ void m148939V0(int i11) {
            String str = (i11 == 1 || i11 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 1 || i11 == 4) ? 2 : 3];
            if (i11 == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i11 == 2) {
                objArr[0] = "delegate";
            } else if (i11 == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i11 != 4) {
                objArr[0] = "newAttributes";
            }
            if (i11 == 1) {
                objArr[1] = "toString";
            } else if (i11 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i11 == 3) {
                    objArr[2] = "refine";
                } else if (i11 != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i11 != 1 && i11 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
        @NotNull
        /* renamed from: Q0 */
        public AbstractC36484j0 mo146400Q0(boolean z11) {
            throw new IllegalStateException(this.f136101b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
        @NotNull
        /* renamed from: R0 */
        public AbstractC36484j0 mo146273P0(@NotNull C36520w0 c36520w0) {
            if (c36520w0 == null) {
                m148939V0(0);
            }
            throw new IllegalStateException(this.f136101b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
        @NotNull
        /* renamed from: S0 */
        public AbstractC36484j0 mo146402S0() {
            throw new IllegalStateException(this.f136101b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
        @NotNull
        /* renamed from: U0 */
        public AbstractC36499p mo146403U0(@NotNull AbstractC36484j0 abstractC36484j0) {
            if (abstractC36484j0 == null) {
                m148939V0(2);
            }
            throw new IllegalStateException(this.f136101b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
        @NotNull
        /* renamed from: W0, reason: merged with bridge method [inline-methods] */
        public a mo148718T0(@NotNull AbstractC36448f abstractC36448f) {
            if (abstractC36448f == null) {
                m148939V0(3);
            }
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0
        @NotNull
        public String toString() {
            String str = this.f136101b;
            if (str == null) {
                m148939V0(1);
            }
            return str;
        }

        public a(String str) {
            this.f136101b = str;
        }
    }

    @NotNull
    /* renamed from: o */
    public static AbstractC36466d0 m148930o(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148916a(1);
        }
        return m148931p(abstractC36466d0, true);
    }

    /* renamed from: w */
    public static boolean m148938w(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148916a(0);
        }
        return abstractC36466d0 == f136098c || abstractC36466d0 == f136099d;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m148916a(int i11) {
        String str;
        int i12;
        if (i11 != 4 && i11 != 9 && i11 != 11 && i11 != 15 && i11 != 17 && i11 != 19 && i11 != 26 && i11 != 35 && i11 != 48 && i11 != 53 && i11 != 6 && i11 != 7) {
            switch (i11) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 4 && i11 != 9 && i11 != 11 && i11 != 15 && i11 != 17 && i11 != 19 && i11 != 26 && i11 != 35 && i11 != 48 && i11 != 53 && i11 != 6 && i11 != 7) {
            switch (i11) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    i12 = 3;
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i11 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i11 == 11 || i11 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i11 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i11 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i11 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i11 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i11 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i11 != 53) {
            if (i11 != 6 && i11 != 7) {
                switch (i11) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i11) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 9 && i11 != 11 && i11 != 15 && i11 != 17 && i11 != 19 && i11 != 26 && i11 != 35 && i11 != 48 && i11 != 53 && i11 != 6 && i11 != 7) {
            switch (i11) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* renamed from: b */
    public static boolean m148917b(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148916a(28);
        }
        if (abstractC36466d0.mo146399K0()) {
            return true;
        }
        return C36433b0.m148739b(abstractC36466d0) && m148917b(C36433b0.m148738a(abstractC36466d0).m149068S0());
    }

    /* renamed from: c */
    public static boolean m148918c(@Nullable AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC39210l<AbstractC36491l1, Boolean> interfaceC39210l) {
        if (interfaceC39210l == null) {
            m148916a(43);
        }
        return m148919d(abstractC36466d0, interfaceC39210l, null);
    }

    /* renamed from: d */
    public static boolean m148919d(@Nullable AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC39210l<AbstractC36491l1, Boolean> interfaceC39210l, C36556f<AbstractC36466d0> c36556f) {
        if (interfaceC39210l == null) {
            m148916a(44);
        }
        if (abstractC36466d0 == null) {
            return false;
        }
        AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
        if (m148938w(abstractC36466d0)) {
            return interfaceC39210l.invoke(abstractC36491l1Mo148888M0).booleanValue();
        }
        if (c36556f != null && c36556f.contains(abstractC36466d0)) {
            return false;
        }
        if (interfaceC39210l.invoke(abstractC36491l1Mo148888M0).booleanValue()) {
            return true;
        }
        if (c36556f == null) {
            c36556f = C36556f.m149140a();
        }
        c36556f.add(abstractC36466d0);
        AbstractC36523y abstractC36523y = abstractC36491l1Mo148888M0 instanceof AbstractC36523y ? (AbstractC36523y) abstractC36491l1Mo148888M0 : null;
        if (abstractC36523y != null && (m148919d(abstractC36523y.m149067R0(), interfaceC39210l, c36556f) || m148919d(abstractC36523y.m149068S0(), interfaceC39210l, c36556f))) {
            return true;
        }
        if ((abstractC36491l1Mo148888M0 instanceof C36495n) && m148919d(((C36495n) abstractC36491l1Mo148888M0).m148954V0(), interfaceC39210l, c36556f)) {
            return true;
        }
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = abstractC36466d0.mo148013J0();
        if (interfaceC36526z0Mo148013J0 instanceof IntersectionTypeConstructor) {
            Iterator<AbstractC36466d0> it = ((IntersectionTypeConstructor) interfaceC36526z0Mo148013J0).mo145452i().iterator();
            while (it.hasNext()) {
                if (m148919d(it.next(), interfaceC39210l, c36556f)) {
                    return true;
                }
            }
            return false;
        }
        for (InterfaceC36437c1 interfaceC36437c1 : abstractC36466d0.mo148011H0()) {
            if (!interfaceC36437c1.mo148663b()) {
                if (m148919d(interfaceC36437c1.getType(), interfaceC39210l, c36556f)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    /* renamed from: e */
    public static AbstractC36466d0 m148920e(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull AbstractC36466d0 abstractC36466d02, @NotNull TypeSubstitutor typeSubstitutor) {
        if (abstractC36466d0 == null) {
            m148916a(20);
        }
        if (abstractC36466d02 == null) {
            m148916a(21);
        }
        if (typeSubstitutor == null) {
            m148916a(22);
        }
        AbstractC36466d0 abstractC36466d0M148710p = typeSubstitutor.m148710p(abstractC36466d02, Variance.INVARIANT);
        if (abstractC36466d0M148710p != null) {
            return m148932q(abstractC36466d0M148710p, abstractC36466d0.mo146399K0());
        }
        return null;
    }

    @Nullable
    /* renamed from: f */
    public static InterfaceC35854d m148921f(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148916a(30);
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
            return (InterfaceC35854d) interfaceC35860fMo486c;
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public static List<InterfaceC36437c1> m148922g(@NotNull List<InterfaceC35967y0> list) {
        if (list == null) {
            m148916a(16);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<InterfaceC35967y0> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C36470e1(it.next().mo145407u()));
        }
        List<InterfaceC36437c1> listM143288a6 = C35411r0.m143288a6(arrayList);
        if (listM143288a6 == null) {
            m148916a(17);
        }
        return listM143288a6;
    }

    @NotNull
    /* renamed from: h */
    public static List<AbstractC36466d0> m148923h(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148916a(18);
        }
        TypeSubstitutor typeSubstitutorM148700f = TypeSubstitutor.m148700f(abstractC36466d0);
        Collection<AbstractC36466d0> collectionMo145452i = abstractC36466d0.mo148013J0().mo145452i();
        ArrayList arrayList = new ArrayList(collectionMo145452i.size());
        Iterator<AbstractC36466d0> it = collectionMo145452i.iterator();
        while (it.hasNext()) {
            AbstractC36466d0 abstractC36466d0M148920e = m148920e(abstractC36466d0, it.next(), typeSubstitutorM148700f);
            if (abstractC36466d0M148920e != null) {
                arrayList.add(abstractC36466d0M148920e);
            }
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: i */
    public static InterfaceC35967y0 m148924i(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148916a(63);
        }
        if (abstractC36466d0.mo148013J0().mo486c() instanceof InterfaceC35967y0) {
            return (InterfaceC35967y0) abstractC36466d0.mo148013J0().mo486c();
        }
        return null;
    }

    /* renamed from: j */
    public static boolean m148925j(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148916a(29);
        }
        if (abstractC36466d0.mo148013J0().mo486c() instanceof InterfaceC35854d) {
            return false;
        }
        Iterator<AbstractC36466d0> it = m148923h(abstractC36466d0).iterator();
        while (it.hasNext()) {
            if (m148927l(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m148926k(@Nullable AbstractC36466d0 abstractC36466d0) {
        return abstractC36466d0 != null && abstractC36466d0.mo148013J0() == f136096a.mo148013J0();
    }

    /* renamed from: l */
    public static boolean m148927l(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148916a(27);
        }
        if (abstractC36466d0.mo146399K0()) {
            return true;
        }
        if (C36433b0.m148739b(abstractC36466d0) && m148927l(C36433b0.m148738a(abstractC36466d0).m149068S0())) {
            return true;
        }
        if (C36496n0.m148962c(abstractC36466d0)) {
            return false;
        }
        if (m148928m(abstractC36466d0)) {
            return m148925j(abstractC36466d0);
        }
        if (abstractC36466d0 instanceof AbstractC36468e) {
            InterfaceC35967y0 interfaceC35967y0M148866b = ((AbstractC36468e) abstractC36466d0).m148889S0().m148866b();
            return interfaceC35967y0M148866b == null || m148925j(interfaceC35967y0M148866b.mo145407u());
        }
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = abstractC36466d0.mo148013J0();
        if (interfaceC36526z0Mo148013J0 instanceof IntersectionTypeConstructor) {
            Iterator<AbstractC36466d0> it = interfaceC36526z0Mo148013J0.mo145452i().iterator();
            while (it.hasNext()) {
                if (m148927l(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: m */
    public static boolean m148928m(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148916a(60);
        }
        return m148924i(abstractC36466d0) != null || (abstractC36466d0.mo148013J0() instanceof InterfaceC36454l);
    }

    @NotNull
    /* renamed from: n */
    public static AbstractC36466d0 m148929n(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148916a(2);
        }
        return m148931p(abstractC36466d0, false);
    }

    @NotNull
    /* renamed from: p */
    public static AbstractC36466d0 m148931p(@NotNull AbstractC36466d0 abstractC36466d0, boolean z11) {
        if (abstractC36466d0 == null) {
            m148916a(3);
        }
        AbstractC36491l1 abstractC36491l1Mo146400Q0 = abstractC36466d0.mo148888M0().mo146400Q0(z11);
        if (abstractC36491l1Mo146400Q0 == null) {
            m148916a(4);
        }
        return abstractC36491l1Mo146400Q0;
    }

    @NotNull
    /* renamed from: q */
    public static AbstractC36466d0 m148932q(@NotNull AbstractC36466d0 abstractC36466d0, boolean z11) {
        if (abstractC36466d0 == null) {
            m148916a(8);
        }
        if (z11) {
            return m148930o(abstractC36466d0);
        }
        if (abstractC36466d0 == null) {
            m148916a(9);
        }
        return abstractC36466d0;
    }

    @NotNull
    /* renamed from: r */
    public static AbstractC36484j0 m148933r(@NotNull AbstractC36484j0 abstractC36484j0, boolean z11) {
        if (abstractC36484j0 == null) {
            m148916a(5);
        }
        if (!z11) {
            if (abstractC36484j0 == null) {
                m148916a(7);
            }
            return abstractC36484j0;
        }
        AbstractC36484j0 abstractC36484j0Mo146400Q0 = abstractC36484j0.mo146400Q0(true);
        if (abstractC36484j0Mo146400Q0 == null) {
            m148916a(6);
        }
        return abstractC36484j0Mo146400Q0;
    }

    @NotNull
    /* renamed from: s */
    public static InterfaceC36437c1 m148934s(@NotNull InterfaceC35967y0 interfaceC35967y0) {
        if (interfaceC35967y0 == null) {
            m148916a(45);
        }
        return new StarProjectionImpl(interfaceC35967y0);
    }

    @NotNull
    /* renamed from: t */
    public static InterfaceC36437c1 m148935t(@NotNull InterfaceC35967y0 interfaceC35967y0, C36519w c36519w) {
        if (interfaceC35967y0 == null) {
            m148916a(46);
        }
        return c36519w.mo146282b() == TypeUsage.SUPERTYPE ? new C36470e1(C36500p0.m148972b(interfaceC35967y0)) : new StarProjectionImpl(interfaceC35967y0);
    }

    @NotNull
    /* renamed from: v */
    public static AbstractC36484j0 m148937v(@NotNull InterfaceC36526z0 interfaceC36526z0, @NotNull MemberScope memberScope, @NotNull InterfaceC39210l<AbstractC36448f, AbstractC36484j0> interfaceC39210l) {
        if (interfaceC36526z0 == null) {
            m148916a(12);
        }
        if (memberScope == null) {
            m148916a(13);
        }
        if (interfaceC39210l == null) {
            m148916a(14);
        }
        AbstractC36484j0 abstractC36484j0M148652n = KotlinTypeFactory.m148652n(C36520w0.f136148b.m149062h(), interfaceC36526z0, m148922g(interfaceC36526z0.getParameters()), false, memberScope, interfaceC39210l);
        if (abstractC36484j0M148652n == null) {
            m148916a(15);
        }
        return abstractC36484j0M148652n;
    }

    @NotNull
    /* renamed from: u */
    public static AbstractC36484j0 m148936u(InterfaceC35860f interfaceC35860f, MemberScope memberScope, InterfaceC39210l<AbstractC36448f, AbstractC36484j0> interfaceC39210l) {
        if (C40218h.m163387m(interfaceC35860f)) {
            C40216f c40216fM163386d = C40218h.m163386d(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, interfaceC35860f.toString());
            if (c40216fM163386d == null) {
                m148916a(11);
            }
            return c40216fM163386d;
        }
        return m148937v(interfaceC35860f.mo477q(), memberScope, interfaceC39210l);
    }
}
