package kotlin.reflect.jvm.internal.impl.resolve;

import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import com.baidu.entity.p132pb.PoiResult;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.Pair;
import kotlin.collections.C35411r0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35907y;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35908z;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.C36433b0;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.utils.C36556f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p929rq.C39598f;
import p996uq.C40559g;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class OverridingUtil {

    /* renamed from: e */
    public static final List<ExternalOverridabilityCondition> f135612e = C35411r0.m143288a6(ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader()));

    /* renamed from: f */
    public static final OverridingUtil f135613f;

    /* renamed from: g */
    public static final InterfaceC36447e.a f135614g;

    /* renamed from: h */
    public static final /* synthetic */ boolean f135615h = false;

    /* renamed from: a */
    public final AbstractC36448f f135616a;

    /* renamed from: b */
    public final KotlinTypePreparator f135617b;

    /* renamed from: c */
    public final InterfaceC36447e.a f135618c;

    /* renamed from: d */
    public final InterfaceC39214p<AbstractC36466d0, AbstractC36466d0, Boolean> f135619d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OverrideCompatibilityInfo {

        /* renamed from: c */
        public static final OverrideCompatibilityInfo f135620c = new OverrideCompatibilityInfo(Result.OVERRIDABLE, "SUCCESS");

        /* renamed from: a */
        public final Result f135621a;

        /* renamed from: b */
        public final String f135622b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum Result {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ void m147970a(int i11) {
            String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? 3 : 2];
            if (i11 == 1 || i11 == 2) {
                objArr[0] = "debugMessage";
            } else if (i11 == 3) {
                objArr[0] = "success";
            } else if (i11 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            }
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = "success";
                    break;
            }
            if (i11 == 1) {
                objArr[2] = "incompatible";
            } else if (i11 == 2) {
                objArr[2] = "conflict";
            } else if (i11 == 3 || i11 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        public OverrideCompatibilityInfo(@NotNull Result result, @NotNull String str) {
            if (result == null) {
                m147970a(3);
            }
            if (str == null) {
                m147970a(4);
            }
            this.f135621a = result;
            this.f135622b = str;
        }

        @NotNull
        /* renamed from: b */
        public static OverrideCompatibilityInfo m147971b(@NotNull String str) {
            if (str == null) {
                m147970a(2);
            }
            return new OverrideCompatibilityInfo(Result.CONFLICT, str);
        }

        @NotNull
        /* renamed from: d */
        public static OverrideCompatibilityInfo m147972d(@NotNull String str) {
            if (str == null) {
                m147970a(1);
            }
            return new OverrideCompatibilityInfo(Result.INCOMPATIBLE, str);
        }

        @NotNull
        /* renamed from: e */
        public static OverrideCompatibilityInfo m147973e() {
            OverrideCompatibilityInfo overrideCompatibilityInfo = f135620c;
            if (overrideCompatibilityInfo == null) {
                m147970a(0);
            }
            return overrideCompatibilityInfo;
        }

        @NotNull
        /* renamed from: c */
        public Result m147974c() {
            Result result = this.f135621a;
            if (result == null) {
                m147970a(5);
            }
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$a */
    public static class C36259a implements InterfaceC36447e.a {
        /* renamed from: b */
        public static /* synthetic */ void m147975b(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e.a
        /* renamed from: a */
        public boolean mo147976a(@NotNull InterfaceC36526z0 interfaceC36526z0, @NotNull InterfaceC36526z0 interfaceC36526z02) {
            if (interfaceC36526z0 == null) {
                m147975b(0);
            }
            if (interfaceC36526z02 == null) {
                m147975b(1);
            }
            return interfaceC36526z0.equals(interfaceC36526z02);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$b */
    public static class C36260b<D> implements InterfaceC39214p<D, D, Pair<InterfaceC35834a, InterfaceC35834a>> {
        /* JADX WARN: Incorrect types in method signature: (TD;TD;)Lkotlin/Pair<Lkotlin/reflect/jvm/internal/impl/descriptors/a;Lkotlin/reflect/jvm/internal/impl/descriptors/a;>; */
        @Override // q50.InterfaceC39214p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Pair invoke(InterfaceC35834a interfaceC35834a, InterfaceC35834a interfaceC35834a2) {
            return new Pair(interfaceC35834a, interfaceC35834a2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$c */
    public static class C36261c implements InterfaceC39210l<CallableMemberDescriptor, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC35911k f135623a;

        public C36261c(InterfaceC35911k interfaceC35911k) {
            this.f135623a = interfaceC35911k;
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
            boolean z11;
            if (callableMemberDescriptor.mo468b() == this.f135623a) {
                z11 = true;
            } else {
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$e */
    public static class C36263e implements InterfaceC39210l<CallableMemberDescriptor, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC35854d f135624a;

        public C36263e(InterfaceC35854d interfaceC35854d) {
            this.f135624a = interfaceC35854d;
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
            boolean z11 = false;
            if (!C35925r.m145776g(callableMemberDescriptor.getVisibility()) && C35925r.m145777h(callableMemberDescriptor, this.f135624a, false)) {
                z11 = true;
            }
            return Boolean.valueOf(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$g */
    public static class C36265g implements InterfaceC39210l<CallableMemberDescriptor, C35487h2> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC36309h f135625a;

        /* renamed from: b */
        public final /* synthetic */ CallableMemberDescriptor f135626b;

        public C36265g(AbstractC36309h abstractC36309h, CallableMemberDescriptor callableMemberDescriptor) {
            this.f135625a = abstractC36309h;
            this.f135626b = callableMemberDescriptor;
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C35487h2 invoke(CallableMemberDescriptor callableMemberDescriptor) {
            this.f135625a.mo148147b(this.f135626b, callableMemberDescriptor);
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$h */
    public static /* synthetic */ class C36266h {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135627a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f135628b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f135629c;

        static {
            int[] iArr = new int[Modality.values().length];
            f135629c = iArr;
            try {
                iArr[Modality.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f135629c[Modality.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f135629c[Modality.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f135629c[Modality.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[OverrideCompatibilityInfo.Result.values().length];
            f135628b = iArr2;
            try {
                iArr2[OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f135628b[OverrideCompatibilityInfo.Result.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f135628b[OverrideCompatibilityInfo.Result.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[ExternalOverridabilityCondition.Result.values().length];
            f135627a = iArr3;
            try {
                iArr3[ExternalOverridabilityCondition.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f135627a[ExternalOverridabilityCondition.Result.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f135627a[ExternalOverridabilityCondition.Result.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f135627a[ExternalOverridabilityCondition.Result.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    static {
        C36259a c36259a = new C36259a();
        f135614g = c36259a;
        f135613f = new OverridingUtil(c36259a, AbstractC36448f.a.f136059a, KotlinTypePreparator.C36438a.f136049a, null);
    }

    public OverridingUtil(@NotNull InterfaceC36447e.a aVar, @NotNull AbstractC36448f abstractC36448f, @NotNull KotlinTypePreparator kotlinTypePreparator, @Nullable InterfaceC39214p<AbstractC36466d0, AbstractC36466d0, Boolean> interfaceC39214p) {
        if (aVar == null) {
            m147941a(5);
        }
        if (abstractC36448f == null) {
            m147941a(6);
        }
        if (kotlinTypePreparator == null) {
            m147941a(7);
        }
        this.f135618c = aVar;
        this.f135616a = abstractC36448f;
        this.f135617b = kotlinTypePreparator;
        this.f135619d = interfaceC39214p;
    }

    /* renamed from: A */
    public static boolean m147932A(@Nullable InterfaceC35918n0 interfaceC35918n0, @Nullable InterfaceC35918n0 interfaceC35918n02) {
        if (interfaceC35918n0 == null || interfaceC35918n02 == null) {
            return true;
        }
        return m147936H(interfaceC35918n0, interfaceC35918n02);
    }

    /* renamed from: B */
    public static boolean m147933B(@NotNull InterfaceC35834a interfaceC35834a, @NotNull InterfaceC35834a interfaceC35834a2) {
        if (interfaceC35834a == null) {
            m147941a(67);
        }
        if (interfaceC35834a2 == null) {
            m147941a(68);
        }
        AbstractC36466d0 returnType = interfaceC35834a.getReturnType();
        AbstractC36466d0 returnType2 = interfaceC35834a2.getReturnType();
        if (!m147936H(interfaceC35834a, interfaceC35834a2)) {
            return false;
        }
        TypeCheckerState typeCheckerStateM147967l = f135613f.m147967l(interfaceC35834a.getTypeParameters(), interfaceC35834a2.getTypeParameters());
        if (interfaceC35834a instanceof InterfaceC35962w) {
            return m147935G(interfaceC35834a, returnType, interfaceC35834a2, returnType2, typeCheckerStateM147967l);
        }
        if (!(interfaceC35834a instanceof InterfaceC35920o0)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC35834a.getClass());
        }
        InterfaceC35920o0 interfaceC35920o0 = (InterfaceC35920o0) interfaceC35834a;
        InterfaceC35920o0 interfaceC35920o02 = (InterfaceC35920o0) interfaceC35834a2;
        if (m147932A(interfaceC35920o0.getSetter(), interfaceC35920o02.getSetter())) {
            return (interfaceC35920o0.mo145430E() && interfaceC35920o02.mo145430E()) ? AbstractTypeChecker.f135986a.m148610k(typeCheckerStateM147967l, returnType.mo148888M0(), returnType2.mo148888M0()) : (interfaceC35920o0.mo145430E() || !interfaceC35920o02.mo145430E()) && m147935G(interfaceC35834a, returnType, interfaceC35834a2, returnType2, typeCheckerStateM147967l);
        }
        return false;
    }

    /* renamed from: C */
    public static boolean m147934C(@NotNull InterfaceC35834a interfaceC35834a, @NotNull Collection<InterfaceC35834a> collection) {
        if (interfaceC35834a == null) {
            m147941a(71);
        }
        if (collection == null) {
            m147941a(72);
        }
        Iterator<InterfaceC35834a> it = collection.iterator();
        while (it.hasNext()) {
            if (!m147933B(interfaceC35834a, it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: G */
    public static boolean m147935G(@NotNull InterfaceC35834a interfaceC35834a, @NotNull AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35834a interfaceC35834a2, @NotNull AbstractC36466d0 abstractC36466d02, @NotNull TypeCheckerState typeCheckerState) {
        if (interfaceC35834a == null) {
            m147941a(73);
        }
        if (abstractC36466d0 == null) {
            m147941a(74);
        }
        if (interfaceC35834a2 == null) {
            m147941a(75);
        }
        if (abstractC36466d02 == null) {
            m147941a(76);
        }
        if (typeCheckerState == null) {
            m147941a(77);
        }
        return AbstractTypeChecker.f135986a.m148617r(typeCheckerState, abstractC36466d0.mo148888M0(), abstractC36466d02.mo148888M0());
    }

    /* renamed from: H */
    public static boolean m147936H(@NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35919o interfaceC35919o2) {
        if (interfaceC35919o == null) {
            m147941a(69);
        }
        if (interfaceC35919o2 == null) {
            m147941a(70);
        }
        Integer numM145773d = C35925r.m145773d(interfaceC35919o.getVisibility(), interfaceC35919o2.getVisibility());
        return numM145773d == null || numM145773d.intValue() >= 0;
    }

    /* renamed from: I */
    public static boolean m147937I(@NotNull InterfaceC35835a0 interfaceC35835a0, @NotNull InterfaceC35835a0 interfaceC35835a02, boolean z11) {
        if (interfaceC35835a0 == null) {
            m147941a(57);
        }
        if (interfaceC35835a02 == null) {
            m147941a(58);
        }
        return !C35925r.m145776g(interfaceC35835a02.getVisibility()) && C35925r.m145777h(interfaceC35835a02, interfaceC35835a0, z11);
    }

    /* renamed from: J */
    public static <D extends InterfaceC35834a> boolean m147938J(@NotNull D d11, @NotNull D d12, boolean z11, boolean z12) {
        if (d11 == null) {
            m147941a(13);
        }
        if (d12 == null) {
            m147941a(14);
        }
        if (!d11.equals(d12) && DescriptorEquivalenceForOverrides.f135609a.m147927f(d11.mo145348a(), d12.mo145348a(), z11, z12)) {
            return true;
        }
        InterfaceC35834a interfaceC35834aMo145348a = d12.mo145348a();
        Iterator it = C36302d.m148085d(d11).iterator();
        while (it.hasNext()) {
            if (DescriptorEquivalenceForOverrides.f135609a.m147927f(interfaceC35834aMo145348a, (InterfaceC35834a) it.next(), z11, z12)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: K */
    public static void m147939K(@NotNull CallableMemberDescriptor callableMemberDescriptor, @Nullable InterfaceC39210l<CallableMemberDescriptor, C35487h2> interfaceC39210l) {
        AbstractC35954s abstractC35954s;
        if (callableMemberDescriptor == null) {
            m147941a(107);
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : callableMemberDescriptor.mo145349e()) {
            if (callableMemberDescriptor2.getVisibility() == C35925r.f134481g) {
                m147939K(callableMemberDescriptor2, interfaceC39210l);
            }
        }
        if (callableMemberDescriptor.getVisibility() != C35925r.f134481g) {
            return;
        }
        AbstractC35954s abstractC35954sM147948h = m147948h(callableMemberDescriptor);
        if (abstractC35954sM147948h == null) {
            if (interfaceC39210l != null) {
                interfaceC39210l.invoke(callableMemberDescriptor);
            }
            abstractC35954s = C35925r.f134479e;
        } else {
            abstractC35954s = abstractC35954sM147948h;
        }
        if (callableMemberDescriptor instanceof C35908z) {
            ((C35908z) callableMemberDescriptor).m145735Z0(abstractC35954s);
            Iterator<InterfaceC35918n0> it = ((InterfaceC35920o0) callableMemberDescriptor).mo145736z().iterator();
            while (it.hasNext()) {
                m147939K(it.next(), abstractC35954sM147948h == null ? null : interfaceC39210l);
            }
            return;
        }
        if (callableMemberDescriptor instanceof AbstractC35897o) {
            ((AbstractC35897o) callableMemberDescriptor).m145631f1(abstractC35954s);
            return;
        }
        AbstractC35907y abstractC35907y = (AbstractC35907y) callableMemberDescriptor;
        abstractC35907y.m145711K0(abstractC35954s);
        if (abstractC35954s != abstractC35907y.mo145713i0().getVisibility()) {
            abstractC35907y.m145709I0(false);
        }
    }

    @NotNull
    /* renamed from: L */
    public static <H> H m147940L(@NotNull Collection<H> collection, @NotNull InterfaceC39210l<H, InterfaceC35834a> interfaceC39210l) {
        H h11;
        if (collection == null) {
            m147941a(78);
        }
        if (interfaceC39210l == null) {
            m147941a(79);
        }
        if (collection.size() == 1) {
            H h12 = (H) C35411r0.m143175E2(collection);
            if (h12 == null) {
                m147941a(80);
            }
            return h12;
        }
        ArrayList arrayList = new ArrayList(2);
        List listM143166C3 = C35411r0.m143166C3(collection, interfaceC39210l);
        H h13 = (H) C35411r0.m143175E2(collection);
        InterfaceC35834a interfaceC35834aInvoke = interfaceC39210l.invoke(h13);
        for (H h14 : collection) {
            InterfaceC35834a interfaceC35834aInvoke2 = interfaceC39210l.invoke(h14);
            if (m147934C(interfaceC35834aInvoke2, listM143166C3)) {
                arrayList.add(h14);
            }
            if (m147933B(interfaceC35834aInvoke2, interfaceC35834aInvoke) && !m147933B(interfaceC35834aInvoke, interfaceC35834aInvoke2)) {
                h13 = h14;
            }
        }
        if (arrayList.isEmpty()) {
            if (h13 == null) {
                m147941a(81);
            }
            return h13;
        }
        if (arrayList.size() == 1) {
            H h15 = (H) C35411r0.m143175E2(arrayList);
            if (h15 == null) {
                m147941a(82);
            }
            return h15;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                h11 = null;
                break;
            }
            h11 = (H) it.next();
            if (!C36433b0.m148739b(interfaceC39210l.invoke(h11).getReturnType())) {
                break;
            }
        }
        if (h11 != null) {
            return h11;
        }
        H h16 = (H) C35411r0.m143175E2(arrayList);
        if (h16 == null) {
            m147941a(84);
        }
        return h16;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a A[FALL_THROUGH] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m147941a(int i11) {
        String str;
        int i12;
        if (i11 != 11 && i11 != 12 && i11 != 16 && i11 != 21 && i11 != 95 && i11 != 98 && i11 != 103 && i11 != 44 && i11 != 45) {
            switch (i11) {
                default:
                    switch (i11) {
                        default:
                            switch (i11) {
                                default:
                                    switch (i11) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    break;
                            }
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 11 && i11 != 12 && i11 != 16 && i11 != 21 && i11 != 95 && i11 != 98 && i11 != 103 && i11 != 44 && i11 != 45) {
            switch (i11) {
                default:
                    switch (i11) {
                        default:
                            switch (i11) {
                                default:
                                    switch (i11) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            break;
                                        default:
                                            i12 = 3;
                                            break;
                                    }
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    break;
                            }
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 44:
            case 45:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 90:
            case 91:
            case 92:
            case 95:
            case 98:
            case 103:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = C39598f.f143720f;
                break;
            case 14:
                objArr[0] = C40559g.f147957g;
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 30:
            case 40:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 31:
            case 41:
                objArr[0] = "subDescriptor";
                break;
            case 42:
                objArr[0] = "firstParameters";
                break;
            case 43:
                objArr[0] = "secondParameters";
                break;
            case 46:
                objArr[0] = "typeInSuper";
                break;
            case 47:
                objArr[0] = "typeInSub";
                break;
            case 48:
            case 51:
            case 77:
                objArr[0] = "typeCheckerState";
                break;
            case 49:
                objArr[0] = "superTypeParameter";
                break;
            case 50:
                objArr[0] = "subTypeParameter";
                break;
            case 52:
                objArr[0] = "name";
                break;
            case 53:
                objArr[0] = "membersFromSupertypes";
                break;
            case 54:
                objArr[0] = "membersFromCurrent";
                break;
            case 55:
            case 61:
            case 64:
            case 86:
            case 89:
            case 96:
                objArr[0] = InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT;
                break;
            case 56:
            case 62:
            case 66:
            case 87:
            case 106:
                objArr[0] = Constants.KEY_STRATEGY;
                break;
            case 57:
                objArr[0] = "overriding";
                break;
            case 58:
                objArr[0] = "fromSuper";
                break;
            case 59:
                objArr[0] = "fromCurrent";
                break;
            case 60:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 63:
            case 65:
                objArr[0] = "notOverridden";
                break;
            case 67:
            case 69:
            case 73:
                objArr[0] = "a";
                break;
            case 68:
            case 70:
            case 75:
                objArr[0] = "b";
                break;
            case 71:
                objArr[0] = "candidate";
                break;
            case 72:
            case 88:
            case 93:
            case 109:
                objArr[0] = "descriptors";
                break;
            case 74:
                objArr[0] = "aReturnType";
                break;
            case 76:
                objArr[0] = "bReturnType";
                break;
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
            case 85:
                objArr[0] = "overridables";
                break;
            case 79:
            case 101:
                objArr[0] = "descriptorByHandle";
                break;
            case 94:
                objArr[0] = "classModality";
                break;
            case 97:
                objArr[0] = "toFilter";
                break;
            case 99:
            case 104:
                objArr[0] = "overrider";
                break;
            case 100:
            case 105:
                objArr[0] = "extractFrom";
                break;
            case 102:
                objArr[0] = "onConflict";
                break;
            case 107:
            case 108:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i11 == 11 || i11 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i11 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i11 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i11 == 95) {
            objArr[1] = "getMinimalModality";
        } else if (i11 == 98) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i11 == 103) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i11 != 44 && i11 != 45) {
            switch (i11) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    break;
                default:
                    switch (i11) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i11) {
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i11) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                            }
                    }
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i11) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 44:
            case 45:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 90:
            case 91:
            case 92:
            case 95:
            case 98:
            case 103:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 30:
            case 31:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 40:
            case 41:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 42:
            case 43:
                objArr[2] = "createTypeCheckerState";
                break;
            case 46:
            case 47:
            case 48:
                objArr[2] = "areTypesEquivalent";
                break;
            case 49:
            case 50:
            case 51:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 57:
            case 58:
                objArr[2] = "isVisibleForOverride";
                break;
            case 59:
            case 60:
            case 61:
            case 62:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 63:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 64:
            case 65:
            case 66:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 67:
            case 68:
                objArr[2] = "isMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 71:
            case 72:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
            case 79:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 85:
            case 86:
            case 87:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 88:
            case 89:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 93:
            case 94:
                objArr[2] = "getMinimalModality";
                break;
            case 96:
            case 97:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 99:
            case 100:
            case 101:
            case 102:
            case 104:
            case 105:
            case 106:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 107:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 108:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 109:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 11 && i11 != 12 && i11 != 16 && i11 != 21 && i11 != 95 && i11 != 98 && i11 != 103 && i11 != 44 && i11 != 45) {
            switch (i11) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    break;
                default:
                    switch (i11) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                        default:
                            switch (i11) {
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    break;
                                default:
                                    switch (i11) {
                                        case 90:
                                        case 91:
                                        case 92:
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
    public static boolean m147942b(@NotNull Collection<CallableMemberDescriptor> collection) {
        if (collection == null) {
            m147941a(63);
        }
        if (collection.size() < 2) {
            return true;
        }
        return C35411r0.m143154A1(collection, new C36261c(collection.iterator().next().mo468b()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        r1.remove();
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m147943c(@NotNull InterfaceC35967y0 interfaceC35967y0, @NotNull InterfaceC35967y0 interfaceC35967y02, @NotNull TypeCheckerState typeCheckerState) {
        if (interfaceC35967y0 == null) {
            m147941a(49);
        }
        if (interfaceC35967y02 == null) {
            m147941a(50);
        }
        if (typeCheckerState == null) {
            m147941a(51);
        }
        List<AbstractC36466d0> upperBounds = interfaceC35967y0.getUpperBounds();
        ArrayList arrayList = new ArrayList(interfaceC35967y02.getUpperBounds());
        if (upperBounds.size() != arrayList.size()) {
            return false;
        }
        for (AbstractC36466d0 abstractC36466d0 : upperBounds) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (m147944d(abstractC36466d0, (AbstractC36466d0) listIterator.next(), typeCheckerState)) {
                    break;
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m147944d(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull AbstractC36466d0 abstractC36466d02, @NotNull TypeCheckerState typeCheckerState) {
        if (abstractC36466d0 == null) {
            m147941a(46);
        }
        if (abstractC36466d02 == null) {
            m147941a(47);
        }
        if (typeCheckerState == null) {
            m147941a(48);
        }
        if (C36469e0.m148892a(abstractC36466d0) && C36469e0.m148892a(abstractC36466d02)) {
            return true;
        }
        return AbstractTypeChecker.f135986a.m148610k(typeCheckerState, abstractC36466d0.mo148888M0(), abstractC36466d02.mo148888M0());
    }

    /* renamed from: f */
    public static void m147946f(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Set<CallableMemberDescriptor> set) {
        if (callableMemberDescriptor == null) {
            m147941a(17);
        }
        if (set == null) {
            m147941a(18);
        }
        if (callableMemberDescriptor.mo145351h().isReal()) {
            set.add(callableMemberDescriptor);
            return;
        }
        if (callableMemberDescriptor.mo145349e().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + callableMemberDescriptor);
        }
        Iterator<? extends CallableMemberDescriptor> it = callableMemberDescriptor.mo145349e().iterator();
        while (it.hasNext()) {
            m147946f(it.next(), set);
        }
    }

    @Nullable
    /* renamed from: h */
    public static AbstractC35954s m147948h(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m147941a(108);
        }
        Collection<? extends CallableMemberDescriptor> collectionMo145349e = callableMemberDescriptor.mo145349e();
        AbstractC35954s abstractC35954sM147959u = m147959u(collectionMo145349e);
        if (abstractC35954sM147959u == null) {
            return null;
        }
        if (callableMemberDescriptor.mo145351h() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            return abstractC35954sM147959u.mo145765f();
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : collectionMo145349e) {
            if (callableMemberDescriptor2.mo472i() != Modality.ABSTRACT && !callableMemberDescriptor2.getVisibility().equals(abstractC35954sM147959u)) {
                return null;
            }
        }
        return abstractC35954sM147959u;
    }

    @NotNull
    /* renamed from: i */
    public static OverridingUtil m147949i(@NotNull AbstractC36448f abstractC36448f, @NotNull InterfaceC36447e.a aVar) {
        if (abstractC36448f == null) {
            m147941a(3);
        }
        if (aVar == null) {
            m147941a(4);
        }
        return new OverridingUtil(aVar, abstractC36448f, KotlinTypePreparator.C36438a.f136049a, null);
    }

    /* renamed from: j */
    public static void m147950j(@NotNull Collection<CallableMemberDescriptor> collection, @NotNull InterfaceC35854d interfaceC35854d, @NotNull AbstractC36309h abstractC36309h) {
        if (collection == null) {
            m147941a(85);
        }
        if (interfaceC35854d == null) {
            m147941a(86);
        }
        if (abstractC36309h == null) {
            m147941a(87);
        }
        Collection<CallableMemberDescriptor> collectionM147958t = m147958t(interfaceC35854d, collection);
        boolean zIsEmpty = collectionM147958t.isEmpty();
        if (!zIsEmpty) {
            collection = collectionM147958t;
        }
        CallableMemberDescriptor callableMemberDescriptorMo145350f0 = ((CallableMemberDescriptor) m147940L(collection, new C36262d())).mo145350f0(interfaceC35854d, m147953n(collection, interfaceC35854d), zIsEmpty ? C35925r.f134482h : C35925r.f134481g, CallableMemberDescriptor.Kind.FAKE_OVERRIDE, false);
        abstractC36309h.mo145966d(callableMemberDescriptorMo145350f0, collection);
        abstractC36309h.mo145604a(callableMemberDescriptorMo145350f0);
    }

    /* renamed from: k */
    public static void m147951k(@NotNull InterfaceC35854d interfaceC35854d, @NotNull Collection<CallableMemberDescriptor> collection, @NotNull AbstractC36309h abstractC36309h) {
        if (interfaceC35854d == null) {
            m147941a(64);
        }
        if (collection == null) {
            m147941a(65);
        }
        if (abstractC36309h == null) {
            m147941a(66);
        }
        if (m147942b(collection)) {
            Iterator<CallableMemberDescriptor> it = collection.iterator();
            while (it.hasNext()) {
                m147950j(Collections.singleton(it.next()), interfaceC35854d, abstractC36309h);
            }
        } else {
            LinkedList linkedList = new LinkedList(collection);
            while (!linkedList.isEmpty()) {
                m147950j(m147955q(C36314m.m148239a(linkedList), linkedList, abstractC36309h), interfaceC35854d, abstractC36309h);
            }
        }
    }

    @NotNull
    /* renamed from: m */
    public static OverridingUtil m147952m(@NotNull AbstractC36448f abstractC36448f) {
        if (abstractC36448f == null) {
            m147941a(0);
        }
        return new OverridingUtil(f135614g, abstractC36448f, KotlinTypePreparator.C36438a.f136049a, null);
    }

    @NotNull
    /* renamed from: n */
    public static Modality m147953n(@NotNull Collection<CallableMemberDescriptor> collection, @NotNull InterfaceC35854d interfaceC35854d) {
        if (collection == null) {
            m147941a(88);
        }
        if (interfaceC35854d == null) {
            m147941a(89);
        }
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            int i11 = C36266h.f135629c[callableMemberDescriptor.mo472i().ordinal()];
            if (i11 == 1) {
                Modality modality = Modality.FINAL;
                if (modality == null) {
                    m147941a(90);
                }
                return modality;
            }
            if (i11 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + callableMemberDescriptor);
            }
            if (i11 == 3) {
                z12 = true;
            } else if (i11 == 4) {
                z13 = true;
            }
        }
        if (interfaceC35854d.mo479r0() && interfaceC35854d.mo472i() != Modality.ABSTRACT && interfaceC35854d.mo472i() != Modality.SEALED) {
            z11 = true;
        }
        if (z12 && !z13) {
            Modality modality2 = Modality.OPEN;
            if (modality2 == null) {
                m147941a(91);
            }
            return modality2;
        }
        if (!z12 && z13) {
            Modality modalityMo472i = z11 ? interfaceC35854d.mo472i() : Modality.ABSTRACT;
            if (modalityMo472i == null) {
                m147941a(92);
            }
            return modalityMo472i;
        }
        HashSet hashSet = new HashSet();
        Iterator<CallableMemberDescriptor> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.addAll(m147963z(it.next()));
        }
        return m147962y(m147956r(hashSet), z11, interfaceC35854d.mo472i());
    }

    @NotNull
    /* renamed from: p */
    public static <H> Collection<H> m147954p(@NotNull H h11, @NotNull Collection<H> collection, @NotNull InterfaceC39210l<H, InterfaceC35834a> interfaceC39210l, @NotNull InterfaceC39210l<H, C35487h2> interfaceC39210l2) {
        if (h11 == null) {
            m147941a(99);
        }
        if (collection == null) {
            m147941a(100);
        }
        if (interfaceC39210l == null) {
            m147941a(101);
        }
        if (interfaceC39210l2 == null) {
            m147941a(102);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(h11);
        InterfaceC35834a interfaceC35834aInvoke = interfaceC39210l.invoke(h11);
        Iterator<H> it = collection.iterator();
        while (it.hasNext()) {
            H next = it.next();
            InterfaceC35834a interfaceC35834aInvoke2 = interfaceC39210l.invoke(next);
            if (h11 == next) {
                it.remove();
            } else {
                OverrideCompatibilityInfo.Result resultM147961x = m147961x(interfaceC35834aInvoke, interfaceC35834aInvoke2);
                if (resultM147961x == OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (resultM147961x == OverrideCompatibilityInfo.Result.CONFLICT) {
                    interfaceC39210l2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: q */
    public static Collection<CallableMemberDescriptor> m147955q(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Queue<CallableMemberDescriptor> queue, @NotNull AbstractC36309h abstractC36309h) {
        if (callableMemberDescriptor == null) {
            m147941a(104);
        }
        if (queue == null) {
            m147941a(105);
        }
        if (abstractC36309h == null) {
            m147941a(106);
        }
        return m147954p(callableMemberDescriptor, queue, new C36264f(), new C36265g(abstractC36309h, callableMemberDescriptor));
    }

    @NotNull
    /* renamed from: r */
    public static <D extends InterfaceC35834a> Set<D> m147956r(@NotNull Set<D> set) {
        if (set == null) {
            m147941a(8);
        }
        return m147957s(set, !set.isEmpty() && DescriptorUtilsKt.m148128u(DescriptorUtilsKt.m148123p(set.iterator().next())), null, new C36260b());
    }

    @NotNull
    /* renamed from: s */
    public static <D> Set<D> m147957s(@NotNull Set<D> set, boolean z11, @Nullable InterfaceC39199a<?> interfaceC39199a, @NotNull InterfaceC39214p<? super D, ? super D, Pair<InterfaceC35834a, InterfaceC35834a>> interfaceC39214p) {
        if (set == null) {
            m147941a(9);
        }
        if (interfaceC39214p == null) {
            m147941a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (interfaceC39199a != null) {
                interfaceC39199a.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(obj);
                    break;
                }
                Pair<InterfaceC35834a, InterfaceC35834a> pairInvoke = interfaceC39214p.invoke(obj, (Object) it.next());
                InterfaceC35834a interfaceC35834aComponent1 = pairInvoke.component1();
                InterfaceC35834a interfaceC35834aComponent2 = pairInvoke.component2();
                if (!m147938J(interfaceC35834aComponent1, interfaceC35834aComponent2, z11, true)) {
                    if (m147938J(interfaceC35834aComponent2, interfaceC35834aComponent1, z11, true)) {
                        break;
                    }
                } else {
                    it.remove();
                }
            }
        }
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: t */
    public static Collection<CallableMemberDescriptor> m147958t(@NotNull InterfaceC35854d interfaceC35854d, @NotNull Collection<CallableMemberDescriptor> collection) {
        if (interfaceC35854d == null) {
            m147941a(96);
        }
        if (collection == null) {
            m147941a(97);
        }
        List listM143369r2 = C35411r0.m143369r2(collection, new C36263e(interfaceC35854d));
        if (listM143369r2 == null) {
            m147941a(98);
        }
        return listM143369r2;
    }

    @Nullable
    /* renamed from: u */
    public static AbstractC35954s m147959u(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        AbstractC35954s abstractC35954s;
        if (collection == null) {
            m147941a(109);
        }
        if (collection.isEmpty()) {
            return C35925r.f134486l;
        }
        Iterator<? extends CallableMemberDescriptor> it = collection.iterator();
        loop0: while (true) {
            abstractC35954s = null;
            while (it.hasNext()) {
                AbstractC35954s visibility = it.next().getVisibility();
                if (abstractC35954s != null) {
                    Integer numM145773d = C35925r.m145773d(visibility, abstractC35954s);
                    if (numM145773d == null) {
                        break;
                    }
                    if (numM145773d.intValue() > 0) {
                    }
                }
                abstractC35954s = visibility;
            }
        }
        if (abstractC35954s == null) {
            return null;
        }
        Iterator<? extends CallableMemberDescriptor> it2 = collection.iterator();
        while (it2.hasNext()) {
            Integer numM145773d2 = C35925r.m145773d(abstractC35954s, it2.next().getVisibility());
            if (numM145773d2 == null || numM145773d2.intValue() < 0) {
                return null;
            }
        }
        return abstractC35954s;
    }

    @Nullable
    /* renamed from: w */
    public static OverrideCompatibilityInfo m147960w(@NotNull InterfaceC35834a interfaceC35834a, @NotNull InterfaceC35834a interfaceC35834a2) {
        boolean z11;
        if (interfaceC35834a == null) {
            m147941a(40);
        }
        if (interfaceC35834a2 == null) {
            m147941a(41);
        }
        boolean z12 = interfaceC35834a instanceof InterfaceC35962w;
        if ((z12 && !(interfaceC35834a2 instanceof InterfaceC35962w)) || (((z11 = interfaceC35834a instanceof InterfaceC35920o0)) && !(interfaceC35834a2 instanceof InterfaceC35920o0))) {
            return OverrideCompatibilityInfo.m147972d("Member kind mismatch");
        }
        if (!z12 && !z11) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC35834a);
        }
        if (!interfaceC35834a.getName().equals(interfaceC35834a2.getName())) {
            return OverrideCompatibilityInfo.m147972d("Name mismatch");
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM147945e = m147945e(interfaceC35834a, interfaceC35834a2);
        if (overrideCompatibilityInfoM147945e != null) {
            return overrideCompatibilityInfoM147945e;
        }
        return null;
    }

    @Nullable
    /* renamed from: x */
    public static OverrideCompatibilityInfo.Result m147961x(InterfaceC35834a interfaceC35834a, InterfaceC35834a interfaceC35834a2) {
        OverridingUtil overridingUtil = f135613f;
        OverrideCompatibilityInfo.Result resultM147974c = overridingUtil.m147964D(interfaceC35834a2, interfaceC35834a, null).m147974c();
        OverrideCompatibilityInfo.Result resultM147974c2 = overridingUtil.m147964D(interfaceC35834a, interfaceC35834a2, null).m147974c();
        OverrideCompatibilityInfo.Result result = OverrideCompatibilityInfo.Result.OVERRIDABLE;
        if (resultM147974c == result && resultM147974c2 == result) {
            return result;
        }
        OverrideCompatibilityInfo.Result result2 = OverrideCompatibilityInfo.Result.CONFLICT;
        return (resultM147974c == result2 || resultM147974c2 == result2) ? result2 : OverrideCompatibilityInfo.Result.INCOMPATIBLE;
    }

    @NotNull
    /* renamed from: y */
    public static Modality m147962y(@NotNull Collection<CallableMemberDescriptor> collection, boolean z11, @NotNull Modality modality) {
        if (collection == null) {
            m147941a(93);
        }
        if (modality == null) {
            m147941a(94);
        }
        Modality modality2 = Modality.ABSTRACT;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            Modality modalityMo472i = (z11 && callableMemberDescriptor.mo472i() == Modality.ABSTRACT) ? modality : callableMemberDescriptor.mo472i();
            if (modalityMo472i.compareTo(modality2) < 0) {
                modality2 = modalityMo472i;
            }
        }
        if (modality2 == null) {
            m147941a(95);
        }
        return modality2;
    }

    @NotNull
    /* renamed from: z */
    public static Set<CallableMemberDescriptor> m147963z(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m147941a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m147946f(callableMemberDescriptor, linkedHashSet);
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: D */
    public OverrideCompatibilityInfo m147964D(@NotNull InterfaceC35834a interfaceC35834a, @NotNull InterfaceC35834a interfaceC35834a2, @Nullable InterfaceC35854d interfaceC35854d) {
        if (interfaceC35834a == null) {
            m147941a(19);
        }
        if (interfaceC35834a2 == null) {
            m147941a(20);
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM147965E = m147965E(interfaceC35834a, interfaceC35834a2, interfaceC35854d, false);
        if (overrideCompatibilityInfoM147965E == null) {
            m147941a(21);
        }
        return overrideCompatibilityInfoM147965E;
    }

    @NotNull
    /* renamed from: E */
    public OverrideCompatibilityInfo m147965E(@NotNull InterfaceC35834a interfaceC35834a, @NotNull InterfaceC35834a interfaceC35834a2, @Nullable InterfaceC35854d interfaceC35854d, boolean z11) {
        if (interfaceC35834a == null) {
            m147941a(22);
        }
        if (interfaceC35834a2 == null) {
            m147941a(23);
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM147966F = m147966F(interfaceC35834a, interfaceC35834a2, z11);
        boolean z12 = overrideCompatibilityInfoM147966F.m147974c() == OverrideCompatibilityInfo.Result.OVERRIDABLE;
        for (ExternalOverridabilityCondition externalOverridabilityCondition : f135612e) {
            if (externalOverridabilityCondition.mo145894a() != ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY && (!z12 || externalOverridabilityCondition.mo145894a() != ExternalOverridabilityCondition.Contract.SUCCESS_ONLY)) {
                int i11 = C36266h.f135627a[externalOverridabilityCondition.mo145895b(interfaceC35834a, interfaceC35834a2, interfaceC35854d).ordinal()];
                if (i11 == 1) {
                    z12 = true;
                } else {
                    if (i11 == 2) {
                        OverrideCompatibilityInfo overrideCompatibilityInfoM147971b = OverrideCompatibilityInfo.m147971b("External condition failed");
                        if (overrideCompatibilityInfoM147971b == null) {
                            m147941a(24);
                        }
                        return overrideCompatibilityInfoM147971b;
                    }
                    if (i11 == 3) {
                        OverrideCompatibilityInfo overrideCompatibilityInfoM147972d = OverrideCompatibilityInfo.m147972d("External condition");
                        if (overrideCompatibilityInfoM147972d == null) {
                            m147941a(25);
                        }
                        return overrideCompatibilityInfoM147972d;
                    }
                }
            }
        }
        if (!z12) {
            return overrideCompatibilityInfoM147966F;
        }
        for (ExternalOverridabilityCondition externalOverridabilityCondition2 : f135612e) {
            if (externalOverridabilityCondition2.mo145894a() == ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                int i12 = C36266h.f135627a[externalOverridabilityCondition2.mo145895b(interfaceC35834a, interfaceC35834a2, interfaceC35854d).ordinal()];
                if (i12 == 1) {
                    throw new IllegalStateException("Contract violation in " + externalOverridabilityCondition2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i12 == 2) {
                    OverrideCompatibilityInfo overrideCompatibilityInfoM147971b2 = OverrideCompatibilityInfo.m147971b("External condition failed");
                    if (overrideCompatibilityInfoM147971b2 == null) {
                        m147941a(27);
                    }
                    return overrideCompatibilityInfoM147971b2;
                }
                if (i12 == 3) {
                    OverrideCompatibilityInfo overrideCompatibilityInfoM147972d2 = OverrideCompatibilityInfo.m147972d("External condition");
                    if (overrideCompatibilityInfoM147972d2 == null) {
                        m147941a(28);
                    }
                    return overrideCompatibilityInfoM147972d2;
                }
            }
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM147973e = OverrideCompatibilityInfo.m147973e();
        if (overrideCompatibilityInfoM147973e == null) {
            m147941a(29);
        }
        return overrideCompatibilityInfoM147973e;
    }

    @NotNull
    /* renamed from: F */
    public OverrideCompatibilityInfo m147966F(@NotNull InterfaceC35834a interfaceC35834a, @NotNull InterfaceC35834a interfaceC35834a2, boolean z11) {
        if (interfaceC35834a == null) {
            m147941a(30);
        }
        if (interfaceC35834a2 == null) {
            m147941a(31);
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM147960w = m147960w(interfaceC35834a, interfaceC35834a2);
        if (overrideCompatibilityInfoM147960w != null) {
            return overrideCompatibilityInfoM147960w;
        }
        List<AbstractC36466d0> listM147947g = m147947g(interfaceC35834a);
        List<AbstractC36466d0> listM147947g2 = m147947g(interfaceC35834a2);
        List<InterfaceC35967y0> typeParameters = interfaceC35834a.getTypeParameters();
        List<InterfaceC35967y0> typeParameters2 = interfaceC35834a2.getTypeParameters();
        int i11 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i11 < listM147947g.size()) {
                if (!InterfaceC36447e.f136058a.mo148838a(listM147947g.get(i11), listM147947g2.get(i11))) {
                    OverrideCompatibilityInfo overrideCompatibilityInfoM147972d = OverrideCompatibilityInfo.m147972d("Type parameter number mismatch");
                    if (overrideCompatibilityInfoM147972d == null) {
                        m147941a(33);
                    }
                    return overrideCompatibilityInfoM147972d;
                }
                i11++;
            }
            OverrideCompatibilityInfo overrideCompatibilityInfoM147971b = OverrideCompatibilityInfo.m147971b("Type parameter number mismatch");
            if (overrideCompatibilityInfoM147971b == null) {
                m147941a(34);
            }
            return overrideCompatibilityInfoM147971b;
        }
        TypeCheckerState typeCheckerStateM147967l = m147967l(typeParameters, typeParameters2);
        for (int i12 = 0; i12 < typeParameters.size(); i12++) {
            if (!m147943c(typeParameters.get(i12), typeParameters2.get(i12), typeCheckerStateM147967l)) {
                OverrideCompatibilityInfo overrideCompatibilityInfoM147972d2 = OverrideCompatibilityInfo.m147972d("Type parameter bounds mismatch");
                if (overrideCompatibilityInfoM147972d2 == null) {
                    m147941a(35);
                }
                return overrideCompatibilityInfoM147972d2;
            }
        }
        while (i11 < listM147947g.size()) {
            if (!m147944d(listM147947g.get(i11), listM147947g2.get(i11), typeCheckerStateM147967l)) {
                OverrideCompatibilityInfo overrideCompatibilityInfoM147972d3 = OverrideCompatibilityInfo.m147972d("Value parameter type mismatch");
                if (overrideCompatibilityInfoM147972d3 == null) {
                    m147941a(36);
                }
                return overrideCompatibilityInfoM147972d3;
            }
            i11++;
        }
        if ((interfaceC35834a instanceof InterfaceC35962w) && (interfaceC35834a2 instanceof InterfaceC35962w) && ((InterfaceC35962w) interfaceC35834a).isSuspend() != ((InterfaceC35962w) interfaceC35834a2).isSuspend()) {
            OverrideCompatibilityInfo overrideCompatibilityInfoM147971b2 = OverrideCompatibilityInfo.m147971b("Incompatible suspendability");
            if (overrideCompatibilityInfoM147971b2 == null) {
                m147941a(37);
            }
            return overrideCompatibilityInfoM147971b2;
        }
        if (z11) {
            AbstractC36466d0 returnType = interfaceC35834a.getReturnType();
            AbstractC36466d0 returnType2 = interfaceC35834a2.getReturnType();
            if (returnType != null && returnType2 != null && ((!C36469e0.m148892a(returnType2) || !C36469e0.m148892a(returnType)) && !AbstractTypeChecker.f135986a.m148617r(typeCheckerStateM147967l, returnType2.mo148888M0(), returnType.mo148888M0()))) {
                OverrideCompatibilityInfo overrideCompatibilityInfoM147971b3 = OverrideCompatibilityInfo.m147971b("Return type mismatch");
                if (overrideCompatibilityInfoM147971b3 == null) {
                    m147941a(38);
                }
                return overrideCompatibilityInfoM147971b3;
            }
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM147973e = OverrideCompatibilityInfo.m147973e();
        if (overrideCompatibilityInfoM147973e == null) {
            m147941a(39);
        }
        return overrideCompatibilityInfoM147973e;
    }

    @NotNull
    /* renamed from: l */
    public final TypeCheckerState m147967l(@NotNull List<InterfaceC35967y0> list, @NotNull List<InterfaceC35967y0> list2) {
        if (list == null) {
            m147941a(42);
        }
        if (list2 == null) {
            m147941a(43);
        }
        if (list.isEmpty()) {
            TypeCheckerState typeCheckerStateM148166I0 = new C36310i(null, this.f135618c, this.f135616a, this.f135617b, this.f135619d).m148166I0(true, true);
            if (typeCheckerStateM148166I0 == null) {
                m147941a(44);
            }
            return typeCheckerStateM148166I0;
        }
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < list.size(); i11++) {
            map.put(list.get(i11).mo477q(), list2.get(i11).mo477q());
        }
        TypeCheckerState typeCheckerStateM148166I02 = new C36310i(map, this.f135618c, this.f135616a, this.f135617b, this.f135619d).m148166I0(true, true);
        if (typeCheckerStateM148166I02 == null) {
            m147941a(45);
        }
        return typeCheckerStateM148166I02;
    }

    /* renamed from: o */
    public final Collection<CallableMemberDescriptor> m147968o(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Collection<? extends CallableMemberDescriptor> collection, @NotNull InterfaceC35854d interfaceC35854d, @NotNull AbstractC36309h abstractC36309h) {
        if (callableMemberDescriptor == null) {
            m147941a(59);
        }
        if (collection == null) {
            m147941a(60);
        }
        if (interfaceC35854d == null) {
            m147941a(61);
        }
        if (abstractC36309h == null) {
            m147941a(62);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        C36556f c36556fM149140a = C36556f.m149140a();
        for (CallableMemberDescriptor callableMemberDescriptor2 : collection) {
            OverrideCompatibilityInfo.Result resultM147974c = m147964D(callableMemberDescriptor2, callableMemberDescriptor, interfaceC35854d).m147974c();
            boolean zM147937I = m147937I(callableMemberDescriptor, callableMemberDescriptor2, false);
            int i11 = C36266h.f135628b[resultM147974c.ordinal()];
            if (i11 == 1) {
                if (zM147937I) {
                    c36556fM149140a.add(callableMemberDescriptor2);
                }
                arrayList.add(callableMemberDescriptor2);
            } else if (i11 == 2) {
                if (zM147937I) {
                    abstractC36309h.mo148148c(callableMemberDescriptor2, callableMemberDescriptor);
                }
                arrayList.add(callableMemberDescriptor2);
            }
        }
        abstractC36309h.mo145966d(callableMemberDescriptor, c36556fM149140a);
        return arrayList;
    }

    /* renamed from: v */
    public void m147969v(@NotNull C36206f c36206f, @NotNull Collection<? extends CallableMemberDescriptor> collection, @NotNull Collection<? extends CallableMemberDescriptor> collection2, @NotNull InterfaceC35854d interfaceC35854d, @NotNull AbstractC36309h abstractC36309h) {
        if (c36206f == null) {
            m147941a(52);
        }
        if (collection == null) {
            m147941a(53);
        }
        if (collection2 == null) {
            m147941a(54);
        }
        if (interfaceC35854d == null) {
            m147941a(55);
        }
        if (abstractC36309h == null) {
            m147941a(56);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator<? extends CallableMemberDescriptor> it = collection2.iterator();
        while (it.hasNext()) {
            linkedHashSet.removeAll(m147968o(it.next(), collection, interfaceC35854d, abstractC36309h));
        }
        m147951k(interfaceC35854d, linkedHashSet, abstractC36309h);
    }

    @Nullable
    /* renamed from: e */
    public static OverrideCompatibilityInfo m147945e(InterfaceC35834a interfaceC35834a, InterfaceC35834a interfaceC35834a2) {
        boolean z11;
        boolean z12 = false;
        if (interfaceC35834a.mo145383g0() == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (interfaceC35834a2.mo145383g0() == null) {
            z12 = true;
        }
        if (z11 != z12) {
            return OverrideCompatibilityInfo.m147972d("Receiver presence mismatch");
        }
        if (interfaceC35834a.mo145382g().size() != interfaceC35834a2.mo145382g().size()) {
            return OverrideCompatibilityInfo.m147972d("Value parameter number mismatch");
        }
        return null;
    }

    /* renamed from: g */
    public static List<AbstractC36466d0> m147947g(InterfaceC35834a interfaceC35834a) {
        InterfaceC35926r0 interfaceC35926r0Mo145383g0 = interfaceC35834a.mo145383g0();
        ArrayList arrayList = new ArrayList();
        if (interfaceC35926r0Mo145383g0 != null) {
            arrayList.add(interfaceC35926r0Mo145383g0.getType());
        }
        Iterator<InterfaceC35850b1> it = interfaceC35834a.mo145382g().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$d */
    public static class C36262d implements InterfaceC39210l<CallableMemberDescriptor, InterfaceC35834a> {
        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CallableMemberDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return callableMemberDescriptor;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$f */
    public static class C36264f implements InterfaceC39210l<CallableMemberDescriptor, InterfaceC35834a> {
        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC35834a invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return callableMemberDescriptor;
        }
    }
}
