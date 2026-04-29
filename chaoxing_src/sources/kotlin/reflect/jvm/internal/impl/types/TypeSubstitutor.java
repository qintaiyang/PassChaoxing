package kotlin.reflect.jvm.internal.impl.types;

import com.google.gson.internal.bind.TypeAdapters;
import com.umeng.analytics.pro.C30836f;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.C35847h;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import kotlin.reflect.jvm.internal.impl.utils.C36554d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import t60.C40216f;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TypeSubstitutor {

    /* renamed from: b */
    public static final TypeSubstitutor f136032b = m148701g(AbstractC36473f1.f136091b);

    /* renamed from: c */
    public static final /* synthetic */ boolean f136033c = false;

    /* renamed from: a */
    @NotNull
    public final AbstractC36473f1 f136034a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum VarianceConflictType {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor$a */
    public static class C36427a implements InterfaceC39210l<C36203c, Boolean> {
        /* renamed from: a */
        private static /* synthetic */ void m148716a(int i11) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(@NotNull C36203c c36203c) {
            if (c36203c == null) {
                m148716a(0);
            }
            return Boolean.valueOf(!c36203c.equals(C35803h.a.f134043Q));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SubstitutionException extends Exception {
        public SubstitutionException(String str) {
            super(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor$b */
    public static /* synthetic */ class C36428b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f136035a;

        static {
            int[] iArr = new int[VarianceConflictType.values().length];
            f136035a = iArr;
            try {
                iArr[VarianceConflictType.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f136035a[VarianceConflictType.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f136035a[VarianceConflictType.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TypeSubstitutor(@NotNull AbstractC36473f1 abstractC36473f1) {
        if (abstractC36473f1 == null) {
            m148695a(7);
        }
        this.f136034a = abstractC36473f1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m148695a(int i11) {
        String str;
        int i12;
        if (i11 != 1 && i11 != 2 && i11 != 8 && i11 != 34 && i11 != 37) {
            switch (i11) {
                default:
                    switch (i11) {
                        default:
                            switch (i11) {
                                default:
                                    switch (i11) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 1 && i11 != 2 && i11 != 8 && i11 != 34 && i11 != 37) {
            switch (i11) {
                default:
                    switch (i11) {
                        default:
                            switch (i11) {
                                default:
                                    switch (i11) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            i12 = 3;
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = TypeAdapters.C2690526.f101425f;
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = C30836f.f118331X;
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i11 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i11 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i11 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i11 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i11 != 37) {
            switch (i11) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i11) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i11) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i11) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                            }
                    }
            }
        }
        switch (i11) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2 && i11 != 8 && i11 != 34 && i11 != 37) {
            switch (i11) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i11) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i11) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i11) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                            }
                    }
            }
        }
        throw new IllegalStateException(str2);
    }

    /* renamed from: b */
    public static void m148696b(int i11, InterfaceC36437c1 interfaceC36437c1, AbstractC36473f1 abstractC36473f1) {
        if (i11 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + m148705o(interfaceC36437c1) + "; substitution: " + m148705o(abstractC36473f1));
    }

    @NotNull
    /* renamed from: c */
    public static Variance m148697c(@NotNull Variance variance, @NotNull InterfaceC36437c1 interfaceC36437c1) {
        if (variance == null) {
            m148695a(35);
        }
        if (interfaceC36437c1 == null) {
            m148695a(36);
        }
        if (!interfaceC36437c1.mo148663b()) {
            return m148698d(variance, interfaceC36437c1.mo148664c());
        }
        Variance variance2 = Variance.OUT_VARIANCE;
        if (variance2 == null) {
            m148695a(37);
        }
        return variance2;
    }

    @NotNull
    /* renamed from: d */
    public static Variance m148698d(@NotNull Variance variance, @NotNull Variance variance2) {
        if (variance == null) {
            m148695a(38);
        }
        if (variance2 == null) {
            m148695a(39);
        }
        Variance variance3 = Variance.INVARIANT;
        if (variance == variance3) {
            if (variance2 == null) {
                m148695a(40);
            }
            return variance2;
        }
        if (variance2 == variance3) {
            if (variance == null) {
                m148695a(41);
            }
            return variance;
        }
        if (variance == variance2) {
            if (variance2 == null) {
                m148695a(42);
            }
            return variance2;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + variance + "' and projection kind '" + variance2 + "' cannot be combined");
    }

    /* renamed from: e */
    public static VarianceConflictType m148699e(Variance variance, Variance variance2) {
        Variance variance3 = Variance.IN_VARIANCE;
        return (variance == variance3 && variance2 == Variance.OUT_VARIANCE) ? VarianceConflictType.OUT_IN_IN_POSITION : (variance == Variance.OUT_VARIANCE && variance2 == variance3) ? VarianceConflictType.IN_IN_OUT_POSITION : VarianceConflictType.NO_CONFLICT;
    }

    @NotNull
    /* renamed from: f */
    public static TypeSubstitutor m148700f(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148695a(6);
        }
        return m148701g(AbstractC36431a1.m148728i(abstractC36466d0.mo148013J0(), abstractC36466d0.mo148011H0()));
    }

    @NotNull
    /* renamed from: g */
    public static TypeSubstitutor m148701g(@NotNull AbstractC36473f1 abstractC36473f1) {
        if (abstractC36473f1 == null) {
            m148695a(0);
        }
        return new TypeSubstitutor(abstractC36473f1);
    }

    @NotNull
    /* renamed from: h */
    public static TypeSubstitutor m148702h(@NotNull AbstractC36473f1 abstractC36473f1, @NotNull AbstractC36473f1 abstractC36473f12) {
        if (abstractC36473f1 == null) {
            m148695a(3);
        }
        if (abstractC36473f12 == null) {
            m148695a(4);
        }
        return m148701g(C36505s.m148991i(abstractC36473f1, abstractC36473f12));
    }

    @NotNull
    /* renamed from: i */
    public static InterfaceC35844e m148703i(@NotNull InterfaceC35844e interfaceC35844e) {
        if (interfaceC35844e == null) {
            m148695a(33);
        }
        return !interfaceC35844e.mo145391f0(C35803h.a.f134043Q) ? interfaceC35844e : new C35847h(interfaceC35844e, new C36427a());
    }

    @NotNull
    /* renamed from: l */
    public static InterfaceC36437c1 m148704l(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC36437c1 interfaceC36437c1, @Nullable InterfaceC35967y0 interfaceC35967y0, @NotNull InterfaceC36437c1 interfaceC36437c12) {
        if (abstractC36466d0 == null) {
            m148695a(26);
        }
        if (interfaceC36437c1 == null) {
            m148695a(27);
        }
        if (interfaceC36437c12 == null) {
            m148695a(28);
        }
        if (!abstractC36466d0.getAnnotations().mo145391f0(C35803h.a.f134043Q)) {
            if (interfaceC36437c1 == null) {
                m148695a(29);
            }
            return interfaceC36437c1;
        }
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = interfaceC36437c1.getType().mo148013J0();
        if (!(interfaceC36526z0Mo148013J0 instanceof NewCapturedTypeConstructor)) {
            return interfaceC36437c1;
        }
        InterfaceC36437c1 projection = ((NewCapturedTypeConstructor) interfaceC36526z0Mo148013J0).getProjection();
        Variance varianceMo148664c = projection.mo148664c();
        VarianceConflictType varianceConflictTypeM148699e = m148699e(interfaceC36437c12.mo148664c(), varianceMo148664c);
        VarianceConflictType varianceConflictType = VarianceConflictType.OUT_IN_IN_POSITION;
        return varianceConflictTypeM148699e == varianceConflictType ? new C36470e1(projection.getType()) : (interfaceC35967y0 != null && m148699e(interfaceC35967y0.mo145406l(), varianceMo148664c) == varianceConflictType) ? new C36470e1(projection.getType()) : interfaceC36437c1;
    }

    @NotNull
    /* renamed from: j */
    public AbstractC36473f1 m148706j() {
        AbstractC36473f1 abstractC36473f1 = this.f136034a;
        if (abstractC36473f1 == null) {
            m148695a(8);
        }
        return abstractC36473f1;
    }

    /* renamed from: k */
    public boolean m148707k() {
        return this.f136034a.mo146263f();
    }

    @NotNull
    /* renamed from: m */
    public TypeSubstitutor m148708m() {
        AbstractC36473f1 abstractC36473f1 = this.f136034a;
        return ((abstractC36473f1 instanceof C36436c0) && abstractC36473f1.mo148010b()) ? new TypeSubstitutor(new C36436c0(((C36436c0) this.f136034a).m148750j(), ((C36436c0) this.f136034a).m148749i(), false)) : this;
    }

    @NotNull
    /* renamed from: n */
    public AbstractC36466d0 m148709n(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull Variance variance) {
        if (abstractC36466d0 == null) {
            m148695a(9);
        }
        if (variance == null) {
            m148695a(10);
        }
        if (m148707k()) {
            if (abstractC36466d0 == null) {
                m148695a(11);
            }
            return abstractC36466d0;
        }
        try {
            AbstractC36466d0 type = m148715u(new C36470e1(variance, abstractC36466d0), null, 0).getType();
            if (type == null) {
                m148695a(12);
            }
            return type;
        } catch (SubstitutionException e11) {
            C40216f c40216fM163386d = C40218h.m163386d(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, e11.getMessage());
            if (c40216fM163386d == null) {
                m148695a(13);
            }
            return c40216fM163386d;
        }
    }

    @Nullable
    /* renamed from: p */
    public AbstractC36466d0 m148710p(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull Variance variance) {
        if (abstractC36466d0 == null) {
            m148695a(14);
        }
        if (variance == null) {
            m148695a(15);
        }
        InterfaceC36437c1 interfaceC36437c1M148711q = m148711q(new C36470e1(variance, m148706j().mo148898g(abstractC36466d0, variance)));
        if (interfaceC36437c1M148711q == null) {
            return null;
        }
        return interfaceC36437c1M148711q.getType();
    }

    @Nullable
    /* renamed from: q */
    public InterfaceC36437c1 m148711q(@NotNull InterfaceC36437c1 interfaceC36437c1) {
        if (interfaceC36437c1 == null) {
            m148695a(16);
        }
        InterfaceC36437c1 interfaceC36437c1M148714t = m148714t(interfaceC36437c1);
        return (this.f136034a.mo148736a() || this.f136034a.mo148010b()) ? CapturedTypeApproximationKt.m149034c(interfaceC36437c1M148714t, this.f136034a.mo148010b()) : interfaceC36437c1M148714t;
    }

    /* renamed from: s */
    public final List<InterfaceC36437c1> m148713s(List<InterfaceC35967y0> list, List<InterfaceC36437c1> list2, int i11) throws SubstitutionException {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z11 = false;
        for (int i12 = 0; i12 < list.size(); i12++) {
            InterfaceC35967y0 interfaceC35967y0 = list.get(i12);
            InterfaceC36437c1 interfaceC36437c1 = list2.get(i12);
            InterfaceC36437c1 interfaceC36437c1M148715u = m148715u(interfaceC36437c1, interfaceC35967y0, i11 + 1);
            int i13 = C36428b.f136035a[m148699e(interfaceC35967y0.mo145406l(), interfaceC36437c1M148715u.mo148664c()).ordinal()];
            if (i13 == 1 || i13 == 2) {
                interfaceC36437c1M148715u = C36482i1.m148934s(interfaceC35967y0);
            } else if (i13 == 3) {
                Variance varianceMo145406l = interfaceC35967y0.mo145406l();
                Variance variance = Variance.INVARIANT;
                if (varianceMo145406l != variance && !interfaceC36437c1M148715u.mo148663b()) {
                    interfaceC36437c1M148715u = new C36470e1(variance, interfaceC36437c1M148715u.getType());
                }
            }
            if (interfaceC36437c1M148715u != interfaceC36437c1) {
                z11 = true;
            }
            arrayList.add(interfaceC36437c1M148715u);
        }
        return !z11 ? list2 : arrayList;
    }

    @Nullable
    /* renamed from: t */
    public InterfaceC36437c1 m148714t(@NotNull InterfaceC36437c1 interfaceC36437c1) {
        if (interfaceC36437c1 == null) {
            m148695a(17);
        }
        if (m148707k()) {
            return interfaceC36437c1;
        }
        try {
            return m148715u(interfaceC36437c1, null, 0);
        } catch (SubstitutionException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: u */
    public final InterfaceC36437c1 m148715u(@NotNull InterfaceC36437c1 interfaceC36437c1, @Nullable InterfaceC35967y0 interfaceC35967y0, int i11) throws SubstitutionException {
        if (interfaceC36437c1 == null) {
            m148695a(18);
        }
        m148696b(i11, interfaceC36437c1, this.f136034a);
        if (!interfaceC36437c1.mo148663b()) {
            AbstractC36466d0 type = interfaceC36437c1.getType();
            if (type instanceof InterfaceC36485j1) {
                InterfaceC36485j1 interfaceC36485j1 = (InterfaceC36485j1) type;
                AbstractC36491l1 abstractC36491l1Mo148726p = interfaceC36485j1.mo148726p();
                AbstractC36466d0 abstractC36466d0Mo148727p0 = interfaceC36485j1.mo148727p0();
                InterfaceC36437c1 interfaceC36437c1M148715u = m148715u(new C36470e1(interfaceC36437c1.mo148664c(), abstractC36491l1Mo148726p), interfaceC35967y0, i11 + 1);
                return interfaceC36437c1M148715u.mo148663b() ? interfaceC36437c1M148715u : new C36470e1(interfaceC36437c1M148715u.mo148664c(), C36488k1.m148948d(interfaceC36437c1M148715u.getType().mo148888M0(), m148710p(abstractC36466d0Mo148727p0, interfaceC36437c1.mo148664c())));
            }
            if (!C36515u.m149049a(type) && !(type.mo148888M0() instanceof InterfaceC36481i0)) {
                InterfaceC36437c1 interfaceC36437c1Mo146262e = this.f136034a.mo146262e(type);
                InterfaceC36437c1 interfaceC36437c1M148704l = interfaceC36437c1Mo146262e != null ? m148704l(type, interfaceC36437c1Mo146262e, interfaceC35967y0, interfaceC36437c1) : null;
                Variance varianceMo148664c = interfaceC36437c1.mo148664c();
                if (interfaceC36437c1M148704l == null && C36433b0.m148739b(type) && !C36524y0.m149070b(type)) {
                    AbstractC36523y abstractC36523yM148738a = C36433b0.m148738a(type);
                    int i12 = i11 + 1;
                    InterfaceC36437c1 interfaceC36437c1M148715u2 = m148715u(new C36470e1(varianceMo148664c, abstractC36523yM148738a.m149067R0()), interfaceC35967y0, i12);
                    InterfaceC36437c1 interfaceC36437c1M148715u3 = m148715u(new C36470e1(varianceMo148664c, abstractC36523yM148738a.m149068S0()), interfaceC35967y0, i12);
                    Variance varianceMo148664c2 = interfaceC36437c1M148715u2.mo148664c();
                    if (interfaceC36437c1M148715u2.getType() != abstractC36523yM148738a.m149067R0() || interfaceC36437c1M148715u3.getType() != abstractC36523yM148738a.m149068S0()) {
                        return new C36470e1(varianceMo148664c2, KotlinTypeFactory.m148643d(C36476g1.m148901a(interfaceC36437c1M148715u2.getType()), C36476g1.m148901a(interfaceC36437c1M148715u3.getType())));
                    }
                } else if (!AbstractC35802g.m145185n0(type) && !C36469e0.m148892a(type)) {
                    if (interfaceC36437c1M148704l != null) {
                        VarianceConflictType varianceConflictTypeM148699e = m148699e(varianceMo148664c, interfaceC36437c1M148704l.mo148664c());
                        if (!CapturedTypeConstructorKt.m148007d(type)) {
                            int i13 = C36428b.f136035a[varianceConflictTypeM148699e.ordinal()];
                            if (i13 == 1) {
                                throw new SubstitutionException("Out-projection in in-position");
                            }
                            if (i13 == 2) {
                                return new C36470e1(Variance.OUT_VARIANCE, type.mo148013J0().mo145453s().m145206I());
                            }
                        }
                        InterfaceC36489l interfaceC36489lM149069a = C36524y0.m149069a(type);
                        if (interfaceC36437c1M148704l.mo148663b()) {
                            return interfaceC36437c1M148704l;
                        }
                        AbstractC36466d0 abstractC36466d0Mo146407q0 = interfaceC36489lM149069a != null ? interfaceC36489lM149069a.mo146407q0(interfaceC36437c1M148704l.getType()) : C36482i1.m148932q(interfaceC36437c1M148704l.getType(), type.mo146399K0());
                        if (!type.getAnnotations().isEmpty()) {
                            abstractC36466d0Mo146407q0 = TypeUtilsKt.m149029x(abstractC36466d0Mo146407q0, new CompositeAnnotations(abstractC36466d0Mo146407q0.getAnnotations(), m148703i(this.f136034a.mo148897d(type.getAnnotations()))));
                        }
                        if (varianceConflictTypeM148699e == VarianceConflictType.NO_CONFLICT) {
                            varianceMo148664c = m148698d(varianceMo148664c, interfaceC36437c1M148704l.mo148664c());
                        }
                        return new C36470e1(varianceMo148664c, abstractC36466d0Mo146407q0);
                    }
                    interfaceC36437c1 = m148712r(interfaceC36437c1, i11);
                    if (interfaceC36437c1 == null) {
                        m148695a(25);
                    }
                }
            }
        }
        return interfaceC36437c1;
    }

    /* renamed from: o */
    public static String m148705o(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th2) {
            if (!C36554d.m149130a(th2)) {
                return "[Exception while computing toString(): " + th2 + "]";
            }
            throw th2;
        }
    }

    /* renamed from: r */
    public final InterfaceC36437c1 m148712r(InterfaceC36437c1 interfaceC36437c1, int i11) throws SubstitutionException {
        AbstractC36466d0 abstractC36466d0M148710p;
        AbstractC36466d0 type = interfaceC36437c1.getType();
        Variance varianceMo148664c = interfaceC36437c1.mo148664c();
        if (type.mo148013J0().mo486c() instanceof InterfaceC35967y0) {
            return interfaceC36437c1;
        }
        AbstractC36484j0 abstractC36484j0M148961b = C36496n0.m148961b(type);
        if (abstractC36484j0M148961b != null) {
            abstractC36466d0M148710p = m148708m().m148710p(abstractC36484j0M148961b, Variance.INVARIANT);
        } else {
            abstractC36466d0M148710p = null;
        }
        AbstractC36466d0 abstractC36466d0M148902b = C36476g1.m148902b(type, m148713s(type.mo148013J0().getParameters(), type.mo148011H0(), i11), this.f136034a.mo148897d(type.getAnnotations()));
        if ((abstractC36466d0M148902b instanceof AbstractC36484j0) && (abstractC36466d0M148710p instanceof AbstractC36484j0)) {
            abstractC36466d0M148902b = C36496n0.m148969j((AbstractC36484j0) abstractC36466d0M148902b, (AbstractC36484j0) abstractC36466d0M148710p);
        }
        return new C36470e1(varianceMo148664c, abstractC36466d0M148902b);
    }
}
