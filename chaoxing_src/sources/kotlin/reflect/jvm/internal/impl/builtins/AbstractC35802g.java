package kotlin.reflect.jvm.internal.impl.builtins;

import b60.InterfaceC2885a;
import b60.InterfaceC2886b;
import b60.InterfaceC2887c;
import com.baidu.entity.p132pb.PoiResult;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.builtins.functions.C35801a;
import kotlin.reflect.jvm.internal.impl.descriptors.C35923q;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35922p0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35924q0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36407f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36522x0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35802g {

    /* renamed from: g */
    public static final C36206f f133971g = C36206f.m147337k("<built-ins module>");

    /* renamed from: h */
    public static final /* synthetic */ boolean f133972h = false;

    /* renamed from: a */
    public ModuleDescriptorImpl f133973a;

    /* renamed from: b */
    public InterfaceC36409h<ModuleDescriptorImpl> f133974b;

    /* renamed from: c */
    public final InterfaceC36409h<e> f133975c;

    /* renamed from: d */
    public final InterfaceC36409h<Collection<InterfaceC35912k0>> f133976d;

    /* renamed from: e */
    public final InterfaceC36407f<C36206f, InterfaceC35854d> f133977e;

    /* renamed from: f */
    public final InterfaceC36414m f133978f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.g$a */
    public class a implements InterfaceC39199a<Collection<InterfaceC35912k0>> {
        public a() {
        }

        @Override // q50.InterfaceC39199a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<InterfaceC35912k0> invoke() {
            return Arrays.asList(AbstractC35802g.this.m145233r().mo145422O(C35803h.f134011v), AbstractC35802g.this.m145233r().mo145422O(C35803h.f134013x), AbstractC35802g.this.m145233r().mo145422O(C35803h.f134014y), AbstractC35802g.this.m145233r().mo145422O(C35803h.f134012w));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.g$b */
    public class b implements InterfaceC39199a<e> {
        public b() {
        }

        @Override // q50.InterfaceC39199a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e invoke() {
            EnumMap enumMap = new EnumMap(PrimitiveType.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (PrimitiveType primitiveType : PrimitiveType.values()) {
                AbstractC36484j0 abstractC36484j0M145232q = AbstractC35802g.this.m145232q(primitiveType.getTypeName().m147338b());
                AbstractC36484j0 abstractC36484j0M145232q2 = AbstractC35802g.this.m145232q(primitiveType.getArrayTypeName().m147338b());
                enumMap.put((EnumMap) primitiveType, (PrimitiveType) abstractC36484j0M145232q2);
                map.put(abstractC36484j0M145232q, abstractC36484j0M145232q2);
                map2.put(abstractC36484j0M145232q2, abstractC36484j0M145232q);
            }
            return new e(enumMap, map, map2, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.g$c */
    public class c implements InterfaceC39210l<C36206f, InterfaceC35854d> {
        public c() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC35854d invoke(C36206f c36206f) {
            InterfaceC35860f interfaceC35860fMo146093h = AbstractC35802g.this.m145234s().mo146093h(c36206f, NoLookupLocation.FROM_BUILTINS);
            if (interfaceC35860fMo146093h == null) {
                throw new AssertionError("Built-in class " + C35803h.f134011v.m147304c(c36206f) + " is not found");
            }
            if (interfaceC35860fMo146093h instanceof InterfaceC35854d) {
                return (InterfaceC35854d) interfaceC35860fMo146093h;
            }
            throw new AssertionError("Must be a class descriptor " + c36206f + ", but was " + interfaceC35860fMo146093h);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.g$d */
    public class d implements InterfaceC39199a<Void> {

        /* renamed from: a */
        public final /* synthetic */ ModuleDescriptorImpl f133982a;

        public d(ModuleDescriptorImpl moduleDescriptorImpl) {
            this.f133982a = moduleDescriptorImpl;
        }

        @Override // q50.InterfaceC39199a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void invoke() {
            if (AbstractC35802g.this.f133973a == null) {
                AbstractC35802g.this.f133973a = this.f133982a;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + AbstractC35802g.this.f133973a + " (attempting to reset to " + this.f133982a + ")");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.g$e */
    public static class e {

        /* renamed from: a */
        public final Map<PrimitiveType, AbstractC36484j0> f133984a;

        /* renamed from: b */
        public final Map<AbstractC36466d0, AbstractC36484j0> f133985b;

        /* renamed from: c */
        public final Map<AbstractC36484j0, AbstractC36484j0> f133986c;

        public /* synthetic */ e(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        /* renamed from: a */
        public static /* synthetic */ void m145246a(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i11 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public e(@NotNull Map<PrimitiveType, AbstractC36484j0> map, @NotNull Map<AbstractC36466d0, AbstractC36484j0> map2, @NotNull Map<AbstractC36484j0, AbstractC36484j0> map3) {
            if (map == null) {
                m145246a(0);
            }
            if (map2 == null) {
                m145246a(1);
            }
            if (map3 == null) {
                m145246a(2);
            }
            this.f133984a = map;
            this.f133985b = map2;
            this.f133986c = map3;
        }
    }

    public AbstractC35802g(@NotNull InterfaceC36414m interfaceC36414m) {
        if (interfaceC36414m == null) {
            m145167a(0);
        }
        this.f133978f = interfaceC36414m;
        this.f133976d = interfaceC36414m.mo148555d(new a());
        this.f133975c = interfaceC36414m.mo148555d(new b());
        this.f133977e = interfaceC36414m.mo148552a(new c());
    }

    @Nullable
    /* renamed from: A */
    public static AbstractC36466d0 m145159A(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35855d0 interfaceC35855d0) {
        C36202b c36202bM148118k;
        C36202b c36202bM145261a;
        InterfaceC35854d interfaceC35854dM145352a;
        if (abstractC36466d0 == null) {
            m145167a(71);
        }
        if (interfaceC35855d0 == null) {
            m145167a(72);
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c == null) {
            return null;
        }
        C35805j c35805j = C35805j.f134106a;
        if (!c35805j.m145262b(interfaceC35860fMo486c.getName()) || (c36202bM148118k = DescriptorUtilsKt.m148118k(interfaceC35860fMo486c)) == null || (c36202bM145261a = c35805j.m145261a(c36202bM148118k)) == null || (interfaceC35854dM145352a = FindClassInModuleKt.m145352a(interfaceC35855d0, c36202bM145261a)) == null) {
            return null;
        }
        return interfaceC35854dM145352a.mo145407u();
    }

    /* renamed from: A0 */
    public static boolean m145160A0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(InterfaceC32369r.f125233q0);
        }
        return m145180i0(abstractC36466d0, C35803h.a.f134025E0.m147311j());
    }

    /* renamed from: B0 */
    public static boolean m145161B0(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m145167a(10);
        }
        while (interfaceC35911k != null) {
            if (interfaceC35911k instanceof InterfaceC35864g0) {
                return ((InterfaceC35864g0) interfaceC35911k).mo145436d().m147310i(C35803h.f134010u);
            }
            interfaceC35911k = interfaceC35911k.mo468b();
        }
        return false;
    }

    /* renamed from: C0 */
    public static boolean m145162C0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(InterfaceC32369r.f125250w0);
        }
        return m145184m0(abstractC36466d0, C35803h.a.f134063f);
    }

    /* renamed from: D0 */
    public static boolean m145163D0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(InterfaceC32369r.f125242t0);
        }
        return m145195x0(abstractC36466d0) || m145160A0(abstractC36466d0) || m145196y0(abstractC36466d0) || m145197z0(abstractC36466d0);
    }

    @Nullable
    /* renamed from: N */
    public static PrimitiveType m145164N(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(92);
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c == null) {
            return null;
        }
        return m145165P(interfaceC35860fMo486c);
    }

    @Nullable
    /* renamed from: P */
    public static PrimitiveType m145165P(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m145167a(77);
        }
        if (C35803h.a.f134033I0.contains(interfaceC35911k.getName())) {
            return C35803h.a.f134037K0.get(C36302d.m148094m(interfaceC35911k));
        }
        return null;
    }

    @Nullable
    /* renamed from: S */
    public static PrimitiveType m145166S(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m145167a(76);
        }
        if (C35803h.a.f134031H0.contains(interfaceC35911k.getName())) {
            return C35803h.a.f134035J0.get(C36302d.m148094m(interfaceC35911k));
        }
        return null;
    }

    /* renamed from: a0 */
    public static boolean m145168a0(@NotNull InterfaceC35854d interfaceC35854d) {
        if (interfaceC35854d == null) {
            m145167a(108);
        }
        return m145175e(interfaceC35854d, C35803h.a.f134055b);
    }

    /* renamed from: b0 */
    public static boolean m145170b0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(InterfaceC32369r.f125248v0);
        }
        return m145179h0(abstractC36466d0, C35803h.a.f134055b);
    }

    /* renamed from: c0 */
    public static boolean m145172c0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(88);
        }
        return m145179h0(abstractC36466d0, C35803h.a.f134069i);
    }

    /* renamed from: d0 */
    public static boolean m145174d0(@NotNull InterfaceC35854d interfaceC35854d) {
        if (interfaceC35854d == null) {
            m145167a(89);
        }
        return m145175e(interfaceC35854d, C35803h.a.f134069i) || m145165P(interfaceC35854d) != null;
    }

    /* renamed from: e */
    public static boolean m145175e(@NotNull InterfaceC35860f interfaceC35860f, @NotNull C36204d c36204d) {
        if (interfaceC35860f == null) {
            m145167a(103);
        }
        if (c36204d == null) {
            m145167a(104);
        }
        return interfaceC35860f.getName().equals(c36204d.m147321i()) && c36204d.equals(C36302d.m148094m(interfaceC35860f));
    }

    /* renamed from: e0 */
    public static boolean m145176e0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(90);
        }
        return m145172c0(abstractC36466d0) || m145188q0(abstractC36466d0);
    }

    /* renamed from: f0 */
    public static boolean m145177f0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(110);
        }
        return m145180i0(abstractC36466d0, C35803h.a.f134071j);
    }

    /* renamed from: g0 */
    public static boolean m145178g0(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m145167a(9);
        }
        return C36302d.m148099r(interfaceC35911k, InterfaceC35794a.class, false) != null;
    }

    /* renamed from: h0 */
    public static boolean m145179h0(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull C36204d c36204d) {
        if (abstractC36466d0 == null) {
            m145167a(97);
        }
        if (c36204d == null) {
            m145167a(98);
        }
        return m145194w0(abstractC36466d0.mo148013J0(), c36204d);
    }

    /* renamed from: i0 */
    public static boolean m145180i0(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull C36204d c36204d) {
        if (abstractC36466d0 == null) {
            m145167a(134);
        }
        if (c36204d == null) {
            m145167a(135);
        }
        return m145179h0(abstractC36466d0, c36204d) && !abstractC36466d0.mo146399K0();
    }

    /* renamed from: j0 */
    public static boolean m145181j0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(141);
        }
        return m145187p0(abstractC36466d0);
    }

    /* renamed from: k0 */
    public static boolean m145182k0(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m145167a(161);
        }
        if (interfaceC35911k.mo145348a().getAnnotations().mo145391f0(C35803h.a.f134101y)) {
            return true;
        }
        if (interfaceC35911k instanceof InterfaceC35920o0) {
            InterfaceC35920o0 interfaceC35920o0 = (InterfaceC35920o0) interfaceC35911k;
            boolean zMo145430E = interfaceC35920o0.mo145430E();
            InterfaceC35922p0 getter = interfaceC35920o0.getGetter();
            InterfaceC35924q0 setter = interfaceC35920o0.getSetter();
            if (getter != null && m145182k0(getter) && (!zMo145430E || (setter != null && m145182k0(setter)))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l0 */
    public static boolean m145183l0(@NotNull InterfaceC35854d interfaceC35854d) {
        if (interfaceC35854d == null) {
            m145167a(InterfaceC32369r.f125155L0);
        }
        return m145175e(interfaceC35854d, C35803h.a.f134072j0);
    }

    /* renamed from: m0 */
    public static boolean m145184m0(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull C36204d c36204d) {
        if (abstractC36466d0 == null) {
            m145167a(105);
        }
        if (c36204d == null) {
            m145167a(106);
        }
        return !abstractC36466d0.mo146399K0() && m145179h0(abstractC36466d0, c36204d);
    }

    /* renamed from: n0 */
    public static boolean m145185n0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(InterfaceC32369r.f125245u0);
        }
        return m145186o0(abstractC36466d0) && !C36482i1.m148927l(abstractC36466d0);
    }

    /* renamed from: o0 */
    public static boolean m145186o0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(138);
        }
        return m145179h0(abstractC36466d0, C35803h.a.f134057c);
    }

    /* renamed from: p0 */
    public static boolean m145187p0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(140);
        }
        return m145170b0(abstractC36466d0) && abstractC36466d0.mo146399K0();
    }

    /* renamed from: q0 */
    public static boolean m145188q0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(91);
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        return (interfaceC35860fMo486c == null || m145165P(interfaceC35860fMo486c) == null) ? false : true;
    }

    /* renamed from: r0 */
    public static boolean m145189r0(@NotNull InterfaceC35854d interfaceC35854d) {
        if (interfaceC35854d == null) {
            m145167a(96);
        }
        return m145166S(interfaceC35854d) != null;
    }

    /* renamed from: s0 */
    public static boolean m145190s0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(94);
        }
        return !abstractC36466d0.mo146399K0() && m145191t0(abstractC36466d0);
    }

    /* renamed from: t0 */
    public static boolean m145191t0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(95);
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        return (interfaceC35860fMo486c instanceof InterfaceC35854d) && m145189r0((InterfaceC35854d) interfaceC35860fMo486c);
    }

    /* renamed from: u0 */
    public static boolean m145192u0(@NotNull InterfaceC35854d interfaceC35854d) {
        if (interfaceC35854d == null) {
            m145167a(107);
        }
        return m145175e(interfaceC35854d, C35803h.a.f134055b) || m145175e(interfaceC35854d, C35803h.a.f134057c);
    }

    /* renamed from: v0 */
    public static boolean m145193v0(@Nullable AbstractC36466d0 abstractC36466d0) {
        return abstractC36466d0 != null && m145184m0(abstractC36466d0, C35803h.a.f134067h);
    }

    /* renamed from: w0 */
    public static boolean m145194w0(@NotNull InterfaceC36526z0 interfaceC36526z0, @NotNull C36204d c36204d) {
        if (interfaceC36526z0 == null) {
            m145167a(101);
        }
        if (c36204d == null) {
            m145167a(102);
        }
        InterfaceC35860f interfaceC35860fMo486c = interfaceC36526z0.mo486c();
        return (interfaceC35860fMo486c instanceof InterfaceC35854d) && m145175e(interfaceC35860fMo486c, c36204d);
    }

    /* renamed from: x0 */
    public static boolean m145195x0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(128);
        }
        return m145180i0(abstractC36466d0, C35803h.a.f134023D0.m147311j());
    }

    /* renamed from: y0 */
    public static boolean m145196y0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(130);
        }
        return m145180i0(abstractC36466d0, C35803h.a.f134027F0.m147311j());
    }

    /* renamed from: z0 */
    public static boolean m145197z0(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m145167a(131);
        }
        return m145180i0(abstractC36466d0, C35803h.a.f134029G0.m147311j());
    }

    @NotNull
    /* renamed from: B */
    public AbstractC36484j0 m145198B() {
        AbstractC36484j0 abstractC36484j0M145213R = m145213R(PrimitiveType.FLOAT);
        if (abstractC36484j0M145213R == null) {
            m145167a(60);
        }
        return abstractC36484j0M145213R;
    }

    @NotNull
    /* renamed from: D */
    public AbstractC36484j0 m145200D() {
        AbstractC36484j0 abstractC36484j0M145213R = m145213R(PrimitiveType.INT);
        if (abstractC36484j0M145213R == null) {
            m145167a(58);
        }
        return abstractC36484j0M145213R;
    }

    @NotNull
    /* renamed from: E */
    public InterfaceC35854d m145201E() {
        InterfaceC35854d interfaceC35854dM145230o = m145230o(C35803h.a.f134072j0.m147324l());
        if (interfaceC35854dM145230o == null) {
            m145167a(21);
        }
        return interfaceC35854dM145230o;
    }

    /* renamed from: E0 */
    public void m145202E0(@NotNull ModuleDescriptorImpl moduleDescriptorImpl) {
        if (moduleDescriptorImpl == null) {
            m145167a(1);
        }
        this.f133978f.mo148560i(new d(moduleDescriptorImpl));
    }

    @NotNull
    /* renamed from: F */
    public AbstractC36484j0 m145203F() {
        AbstractC36484j0 abstractC36484j0M145213R = m145213R(PrimitiveType.LONG);
        if (abstractC36484j0M145213R == null) {
            m145167a(59);
        }
        return abstractC36484j0M145213R;
    }

    @NotNull
    /* renamed from: G */
    public InterfaceC35854d m145204G() {
        return m145231p("Nothing");
    }

    @NotNull
    /* renamed from: K */
    public InterfaceC35854d m145208K() {
        return m145231p("Number");
    }

    @NotNull
    /* renamed from: M */
    public InterfaceC2887c mo145210M() {
        InterfaceC2887c.b bVar = InterfaceC2887c.b.f2885a;
        if (bVar == null) {
            m145167a(4);
        }
        return bVar;
    }

    @NotNull
    /* renamed from: O */
    public AbstractC36484j0 m145211O(@NotNull PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m145167a(73);
        }
        AbstractC36484j0 abstractC36484j0 = this.f133975c.invoke().f133984a.get(primitiveType);
        if (abstractC36484j0 == null) {
            m145167a(74);
        }
        return abstractC36484j0;
    }

    @NotNull
    /* renamed from: Q */
    public final InterfaceC35854d m145212Q(@NotNull PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m145167a(16);
        }
        return m145231p(primitiveType.getTypeName().m147338b());
    }

    @NotNull
    /* renamed from: R */
    public AbstractC36484j0 m145213R(@NotNull PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m145167a(53);
        }
        AbstractC36484j0 abstractC36484j0Mo145407u = m145212Q(primitiveType).mo145407u();
        if (abstractC36484j0Mo145407u == null) {
            m145167a(54);
        }
        return abstractC36484j0Mo145407u;
    }

    @NotNull
    /* renamed from: T */
    public AbstractC36484j0 m145214T() {
        AbstractC36484j0 abstractC36484j0M145213R = m145213R(PrimitiveType.SHORT);
        if (abstractC36484j0M145213R == null) {
            m145167a(57);
        }
        return abstractC36484j0M145213R;
    }

    @NotNull
    /* renamed from: U */
    public InterfaceC36414m m145215U() {
        InterfaceC36414m interfaceC36414m = this.f133978f;
        if (interfaceC36414m == null) {
            m145167a(6);
        }
        return interfaceC36414m;
    }

    @NotNull
    /* renamed from: V */
    public InterfaceC35854d m145216V() {
        return m145231p("String");
    }

    @NotNull
    /* renamed from: X */
    public InterfaceC35854d m145218X(int i11) {
        InterfaceC35854d interfaceC35854dM145230o = m145230o(C35803h.f134003n.m147304c(C36206f.m147335h(C35803h.m145250d(i11))));
        if (interfaceC35854dM145230o == null) {
            m145167a(18);
        }
        return interfaceC35854dM145230o;
    }

    @NotNull
    /* renamed from: Y */
    public InterfaceC35854d m145219Y() {
        return m145231p("Unit");
    }

    /* renamed from: f */
    public void m145221f(boolean z11) {
        ModuleDescriptorImpl moduleDescriptorImpl = new ModuleDescriptorImpl(f133971g, this.f133978f, this, null);
        this.f133973a = moduleDescriptorImpl;
        moduleDescriptorImpl.m145472O0(BuiltInsLoader.f133947a.m145120a().mo145119a(this.f133978f, this.f133973a, mo145237v(), mo145210M(), mo145222g(), z11));
        ModuleDescriptorImpl moduleDescriptorImpl2 = this.f133973a;
        moduleDescriptorImpl2.m145477U0(moduleDescriptorImpl2);
    }

    @NotNull
    /* renamed from: g */
    public InterfaceC2885a mo145222g() {
        InterfaceC2885a.a aVar = InterfaceC2885a.a.f2883a;
        if (aVar == null) {
            m145167a(3);
        }
        return aVar;
    }

    @NotNull
    /* renamed from: h */
    public InterfaceC35854d m145223h() {
        return m145231p("Any");
    }

    @NotNull
    /* renamed from: j */
    public InterfaceC35854d m145225j() {
        return m145231p("Array");
    }

    @NotNull
    /* renamed from: k */
    public AbstractC36466d0 m145226k(@NotNull AbstractC36466d0 abstractC36466d0) {
        AbstractC36466d0 abstractC36466d0M145159A;
        if (abstractC36466d0 == null) {
            m145167a(67);
        }
        if (m145172c0(abstractC36466d0)) {
            if (abstractC36466d0.mo148011H0().size() != 1) {
                throw new IllegalStateException();
            }
            AbstractC36466d0 type = abstractC36466d0.mo148011H0().get(0).getType();
            if (type == null) {
                m145167a(68);
            }
            return type;
        }
        AbstractC36466d0 abstractC36466d0M148929n = C36482i1.m148929n(abstractC36466d0);
        AbstractC36484j0 abstractC36484j0 = this.f133975c.invoke().f133986c.get(abstractC36466d0M148929n);
        if (abstractC36484j0 != null) {
            return abstractC36484j0;
        }
        InterfaceC35855d0 interfaceC35855d0M148090i = C36302d.m148090i(abstractC36466d0M148929n);
        if (interfaceC35855d0M148090i != null && (abstractC36466d0M145159A = m145159A(abstractC36466d0M148929n, interfaceC35855d0M148090i)) != null) {
            return abstractC36466d0M145159A;
        }
        throw new IllegalStateException("not array: " + abstractC36466d0);
    }

    @NotNull
    /* renamed from: l */
    public AbstractC36484j0 m145227l(@NotNull Variance variance, @NotNull AbstractC36466d0 abstractC36466d0) {
        if (variance == null) {
            m145167a(82);
        }
        if (abstractC36466d0 == null) {
            m145167a(83);
        }
        AbstractC36484j0 abstractC36484j0M145228m = m145228m(variance, abstractC36466d0, InterfaceC35844e.f134204w0.m145396b());
        if (abstractC36484j0M145228m == null) {
            m145167a(84);
        }
        return abstractC36484j0M145228m;
    }

    @NotNull
    /* renamed from: m */
    public AbstractC36484j0 m145228m(@NotNull Variance variance, @NotNull AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35844e interfaceC35844e) {
        if (variance == null) {
            m145167a(78);
        }
        if (abstractC36466d0 == null) {
            m145167a(79);
        }
        if (interfaceC35844e == null) {
            m145167a(80);
        }
        AbstractC36484j0 abstractC36484j0M148645g = KotlinTypeFactory.m148645g(C36522x0.m149066b(interfaceC35844e), m145225j(), Collections.singletonList(new C36470e1(variance, abstractC36466d0)));
        if (abstractC36484j0M148645g == null) {
            m145167a(81);
        }
        return abstractC36484j0M148645g;
    }

    @NotNull
    /* renamed from: n */
    public AbstractC36484j0 m145229n() {
        AbstractC36484j0 abstractC36484j0M145213R = m145213R(PrimitiveType.BOOLEAN);
        if (abstractC36484j0M145213R == null) {
            m145167a(63);
        }
        return abstractC36484j0M145213R;
    }

    @NotNull
    /* renamed from: o */
    public InterfaceC35854d m145230o(@NotNull C36203c c36203c) {
        if (c36203c == null) {
            m145167a(12);
        }
        InterfaceC35854d interfaceC35854dM145769d = C35923q.m145769d(m145233r(), c36203c, NoLookupLocation.FROM_BUILTINS);
        if (interfaceC35854dM145769d == null) {
            m145167a(13);
        }
        return interfaceC35854dM145769d;
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC35854d m145231p(@NotNull String str) {
        if (str == null) {
            m145167a(14);
        }
        InterfaceC35854d interfaceC35854dInvoke = this.f133977e.invoke(C36206f.m147335h(str));
        if (interfaceC35854dInvoke == null) {
            m145167a(15);
        }
        return interfaceC35854dInvoke;
    }

    @NotNull
    /* renamed from: q */
    public final AbstractC36484j0 m145232q(@NotNull String str) {
        if (str == null) {
            m145167a(46);
        }
        AbstractC36484j0 abstractC36484j0Mo145407u = m145231p(str).mo145407u();
        if (abstractC36484j0Mo145407u == null) {
            m145167a(47);
        }
        return abstractC36484j0Mo145407u;
    }

    @NotNull
    /* renamed from: r */
    public ModuleDescriptorImpl m145233r() {
        if (this.f133973a == null) {
            this.f133973a = this.f133974b.invoke();
        }
        ModuleDescriptorImpl moduleDescriptorImpl = this.f133973a;
        if (moduleDescriptorImpl == null) {
            m145167a(7);
        }
        return moduleDescriptorImpl;
    }

    @NotNull
    /* renamed from: t */
    public AbstractC36484j0 m145235t() {
        AbstractC36484j0 abstractC36484j0M145213R = m145213R(PrimitiveType.BYTE);
        if (abstractC36484j0M145213R == null) {
            m145167a(56);
        }
        return abstractC36484j0M145213R;
    }

    @NotNull
    /* renamed from: u */
    public AbstractC36484j0 m145236u() {
        AbstractC36484j0 abstractC36484j0M145213R = m145213R(PrimitiveType.CHAR);
        if (abstractC36484j0M145213R == null) {
            m145167a(62);
        }
        return abstractC36484j0M145213R;
    }

    @NotNull
    /* renamed from: v */
    public Iterable<InterfaceC2886b> mo145237v() {
        List listSingletonList = Collections.singletonList(new C35801a(this.f133978f, m145233r()));
        if (listSingletonList == null) {
            m145167a(5);
        }
        return listSingletonList;
    }

    @NotNull
    /* renamed from: w */
    public InterfaceC35854d m145238w() {
        InterfaceC35854d interfaceC35854dM145230o = m145230o(C35803h.a.f134048V);
        if (interfaceC35854dM145230o == null) {
            m145167a(34);
        }
        return interfaceC35854dM145230o;
    }

    @NotNull
    /* renamed from: x */
    public InterfaceC35854d m145239x() {
        return m145231p("Comparable");
    }

    @NotNull
    /* renamed from: z */
    public AbstractC36484j0 m145241z() {
        AbstractC36484j0 abstractC36484j0M145213R = m145213R(PrimitiveType.DOUBLE);
        if (abstractC36484j0M145213R == null) {
            m145167a(61);
        }
        return abstractC36484j0M145213R;
    }

    /* renamed from: a */
    public static /* synthetic */ void m145167a(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case 72:
            case 73:
            case 75:
            case 76:
            case 77:
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                i12 = 2;
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case 72:
            case 73:
            case 75:
            case 76:
            case 77:
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 72:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case InterfaceC32369r.f125252x0 /* 143 */:
            case 146:
            case InterfaceC32369r.f125133A0 /* 147 */:
            case InterfaceC32369r.f125137C0 /* 149 */:
            case 157:
            case InterfaceC32369r.f125155L0 /* 158 */:
            case InterfaceC32369r.f125157M0 /* 159 */:
            case 160:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 53:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case InterfaceC32369r.f125218l0 /* 124 */:
            case 125:
            case 126:
            case 127:
            case 128:
            case InterfaceC32369r.f125233q0 /* 129 */:
            case 130:
            case 131:
            case InterfaceC32369r.f125242t0 /* 132 */:
            case 133:
            case 134:
            case InterfaceC32369r.f125245u0 /* 136 */:
            case 137:
            case 138:
            case InterfaceC32369r.f125248v0 /* 139 */:
            case 140:
            case 141:
            case InterfaceC32369r.f125250w0 /* 142 */:
            case 144:
            case 145:
            case 148:
            case 150:
            case InterfaceC32369r.f125141E0 /* 151 */:
            case 152:
            case 153:
            case InterfaceC32369r.f125147H0 /* 154 */:
            case InterfaceC32369r.f125149I0 /* 155 */:
            case InterfaceC32369r.f125151J0 /* 156 */:
            case 162:
                objArr[0] = "type";
                break;
            case 46:
                objArr[0] = "classSimpleName";
                break;
            case 67:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case 161:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i11) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case 72:
            case 73:
            case 75:
            case 76:
            case 77:
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKCallable";
                break;
            case 23:
                objArr[1] = "getKProperty";
                break;
            case 24:
                objArr[1] = "getKProperty0";
                break;
            case 25:
                objArr[1] = "getKProperty1";
                break;
            case 26:
                objArr[1] = "getKProperty2";
                break;
            case 27:
                objArr[1] = "getKMutableProperty0";
                break;
            case 28:
                objArr[1] = "getKMutableProperty1";
                break;
            case 29:
                objArr[1] = "getKMutableProperty2";
                break;
            case 30:
                objArr[1] = "getIterator";
                break;
            case 31:
                objArr[1] = "getIterable";
                break;
            case 32:
                objArr[1] = "getMutableIterable";
                break;
            case 33:
                objArr[1] = "getMutableIterator";
                break;
            case 34:
                objArr[1] = "getCollection";
                break;
            case 35:
                objArr[1] = "getMutableCollection";
                break;
            case 36:
                objArr[1] = "getList";
                break;
            case 37:
                objArr[1] = "getMutableList";
                break;
            case 38:
                objArr[1] = "getSet";
                break;
            case 39:
                objArr[1] = "getMutableSet";
                break;
            case 40:
                objArr[1] = "getMap";
                break;
            case 41:
                objArr[1] = "getMutableMap";
                break;
            case 42:
                objArr[1] = "getMapEntry";
                break;
            case 43:
                objArr[1] = "getMutableMapEntry";
                break;
            case 44:
                objArr[1] = "getListIterator";
                break;
            case 45:
                objArr[1] = "getMutableListIterator";
                break;
            case 47:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 48:
                objArr[1] = "getNothingType";
                break;
            case 49:
                objArr[1] = "getNullableNothingType";
                break;
            case 50:
                objArr[1] = "getAnyType";
                break;
            case 51:
                objArr[1] = "getNullableAnyType";
                break;
            case 52:
                objArr[1] = "getDefaultBound";
                break;
            case 54:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 55:
                objArr[1] = "getNumberType";
                break;
            case 56:
                objArr[1] = "getByteType";
                break;
            case 57:
                objArr[1] = "getShortType";
                break;
            case 58:
                objArr[1] = "getIntType";
                break;
            case 59:
                objArr[1] = "getLongType";
                break;
            case 60:
                objArr[1] = "getFloatType";
                break;
            case 61:
                objArr[1] = "getDoubleType";
                break;
            case 62:
                objArr[1] = "getCharType";
                break;
            case 63:
                objArr[1] = "getBooleanType";
                break;
            case 64:
                objArr[1] = "getUnitType";
                break;
            case 65:
                objArr[1] = "getStringType";
                break;
            case 66:
                objArr[1] = "getIterableType";
                break;
            case 68:
            case 69:
            case 70:
                objArr[1] = "getArrayElementType";
                break;
            case 74:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case 81:
            case 84:
                objArr[1] = "getArrayType";
                break;
            case 86:
                objArr[1] = "getEnumType";
                break;
            case 87:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i11) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 46:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 53:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 67:
                objArr[2] = "getArrayElementType";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case InterfaceC32369r.f125218l0 /* 124 */:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case InterfaceC32369r.f125233q0 /* 129 */:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case InterfaceC32369r.f125242t0 /* 132 */:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case InterfaceC32369r.f125245u0 /* 136 */:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case InterfaceC32369r.f125248v0 /* 139 */:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case InterfaceC32369r.f125250w0 /* 142 */:
                objArr[2] = "isUnit";
                break;
            case InterfaceC32369r.f125252x0 /* 143 */:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case InterfaceC32369r.f125133A0 /* 147 */:
            case 148:
                objArr[2] = "isEnum";
                break;
            case InterfaceC32369r.f125137C0 /* 149 */:
            case 150:
                objArr[2] = "isComparable";
                break;
            case InterfaceC32369r.f125141E0 /* 151 */:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case InterfaceC32369r.f125147H0 /* 154 */:
                objArr[2] = "isMapOrNullableMap";
                break;
            case InterfaceC32369r.f125149I0 /* 155 */:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case InterfaceC32369r.f125151J0 /* 156 */:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case InterfaceC32369r.f125155L0 /* 158 */:
                objArr[2] = "isKClass";
                break;
            case InterfaceC32369r.f125157M0 /* 159 */:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isCloneable";
                break;
            case 161:
                objArr[2] = "isDeprecated";
                break;
            case 162:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                throw new IllegalStateException(str2);
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case 72:
            case 73:
            case 75:
            case 76:
            case 77:
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    /* renamed from: C */
    public InterfaceC35854d m145199C(int i11) {
        return m145231p(C35803h.m145248b(i11));
    }

    @NotNull
    /* renamed from: H */
    public AbstractC36484j0 m145205H() {
        AbstractC36484j0 abstractC36484j0Mo145407u = m145204G().mo145407u();
        if (abstractC36484j0Mo145407u == null) {
            m145167a(48);
        }
        return abstractC36484j0Mo145407u;
    }

    @NotNull
    /* renamed from: I */
    public AbstractC36484j0 m145206I() {
        AbstractC36484j0 abstractC36484j0Mo146400Q0 = m145224i().mo146400Q0(true);
        if (abstractC36484j0Mo146400Q0 == null) {
            m145167a(51);
        }
        return abstractC36484j0Mo146400Q0;
    }

    @NotNull
    /* renamed from: J */
    public AbstractC36484j0 m145207J() {
        AbstractC36484j0 abstractC36484j0Mo146400Q0 = m145205H().mo146400Q0(true);
        if (abstractC36484j0Mo146400Q0 == null) {
            m145167a(49);
        }
        return abstractC36484j0Mo146400Q0;
    }

    @NotNull
    /* renamed from: L */
    public AbstractC36484j0 m145209L() {
        AbstractC36484j0 abstractC36484j0Mo145407u = m145208K().mo145407u();
        if (abstractC36484j0Mo145407u == null) {
            m145167a(55);
        }
        return abstractC36484j0Mo145407u;
    }

    @NotNull
    /* renamed from: W */
    public AbstractC36484j0 m145217W() {
        AbstractC36484j0 abstractC36484j0Mo145407u = m145216V().mo145407u();
        if (abstractC36484j0Mo145407u == null) {
            m145167a(65);
        }
        return abstractC36484j0Mo145407u;
    }

    @NotNull
    /* renamed from: Z */
    public AbstractC36484j0 m145220Z() {
        AbstractC36484j0 abstractC36484j0Mo145407u = m145219Y().mo145407u();
        if (abstractC36484j0Mo145407u == null) {
            m145167a(64);
        }
        return abstractC36484j0Mo145407u;
    }

    @NotNull
    /* renamed from: i */
    public AbstractC36484j0 m145224i() {
        AbstractC36484j0 abstractC36484j0Mo145407u = m145223h().mo145407u();
        if (abstractC36484j0Mo145407u == null) {
            m145167a(50);
        }
        return abstractC36484j0Mo145407u;
    }

    @NotNull
    /* renamed from: s */
    public MemberScope m145234s() {
        MemberScope memberScopeMo145460t = m145233r().mo145422O(C35803h.f134011v).mo145460t();
        if (memberScopeMo145460t == null) {
            m145167a(11);
        }
        return memberScopeMo145460t;
    }

    @NotNull
    /* renamed from: y */
    public AbstractC36484j0 m145240y() {
        AbstractC36484j0 abstractC36484j0M145206I = m145206I();
        if (abstractC36484j0M145206I == null) {
            m145167a(52);
        }
        return abstractC36484j0M145206I;
    }
}
