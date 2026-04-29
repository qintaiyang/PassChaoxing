package kotlin.reflect.jvm.internal.impl.descriptors;

import com.google.gson.internal.bind.TypeAdapters;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.C35424v1;
import kotlin.reflect.jvm.internal.impl.descriptors.C35862f1;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.InterfaceC35885f0;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36515u;
import kotlin.reflect.jvm.internal.impl.util.InterfaceC36543k;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r60.InterfaceC39474h;
import r60.InterfaceC39475i;
import r60.InterfaceC39476j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35925r {

    /* renamed from: a */
    @NotNull
    public static final AbstractC35954s f134475a;

    /* renamed from: b */
    @NotNull
    public static final AbstractC35954s f134476b;

    /* renamed from: c */
    @NotNull
    public static final AbstractC35954s f134477c;

    /* renamed from: d */
    @NotNull
    public static final AbstractC35954s f134478d;

    /* renamed from: e */
    @NotNull
    public static final AbstractC35954s f134479e;

    /* renamed from: f */
    @NotNull
    public static final AbstractC35954s f134480f;

    /* renamed from: g */
    @NotNull
    public static final AbstractC35954s f134481g;

    /* renamed from: h */
    @NotNull
    public static final AbstractC35954s f134482h;

    /* renamed from: i */
    @NotNull
    public static final AbstractC35954s f134483i;

    /* renamed from: j */
    public static final Set<AbstractC35954s> f134484j;

    /* renamed from: k */
    public static final Map<AbstractC35954s, Integer> f134485k;

    /* renamed from: l */
    public static final AbstractC35954s f134486l;

    /* renamed from: m */
    public static final InterfaceC39474h f134487m;

    /* renamed from: n */
    public static final InterfaceC39474h f134488n;

    /* renamed from: o */
    @Deprecated
    public static final InterfaceC39474h f134489o;

    /* renamed from: p */
    @NotNull
    public static final InterfaceC36543k f134490p;

    /* renamed from: q */
    @NotNull
    public static final Map<AbstractC35865g1, AbstractC35954s> f134491q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$a */
    public static class a implements InterfaceC39474h {
        @Override // r60.InterfaceC39474h
        @NotNull
        public AbstractC36466d0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$b */
    public static class b implements InterfaceC39474h {
        @Override // r60.InterfaceC39474h
        @NotNull
        public AbstractC36466d0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$c */
    public static class c implements InterfaceC39474h {
        @Override // r60.InterfaceC39474h
        @NotNull
        public AbstractC36466d0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$f */
    public static class f extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m145784g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "from";
            } else if (i11 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i11 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i11 == 2 || i11 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            InterfaceC35854d interfaceC35854d;
            if (interfaceC35919o == null) {
                m145784g(0);
            }
            if (interfaceC35911k == null) {
                m145784g(1);
            }
            InterfaceC35854d interfaceC35854d2 = (InterfaceC35854d) C36302d.m148098q(interfaceC35919o, InterfaceC35854d.class);
            InterfaceC35854d interfaceC35854d3 = (InterfaceC35854d) C36302d.m148099r(interfaceC35911k, InterfaceC35854d.class, false);
            if (interfaceC35854d3 == null) {
                return false;
            }
            if (interfaceC35854d2 != null && C36302d.m148105x(interfaceC35854d2) && (interfaceC35854d = (InterfaceC35854d) C36302d.m148098q(interfaceC35854d2, InterfaceC35854d.class)) != null && C36302d.m148076H(interfaceC35854d3, interfaceC35854d)) {
                return true;
            }
            InterfaceC35919o interfaceC35919oM148081M = C36302d.m148081M(interfaceC35919o);
            InterfaceC35854d interfaceC35854d4 = (InterfaceC35854d) C36302d.m148098q(interfaceC35919oM148081M, InterfaceC35854d.class);
            if (interfaceC35854d4 == null) {
                return false;
            }
            if (C36302d.m148076H(interfaceC35854d3, interfaceC35854d4) && m145785h(interfaceC39474h, interfaceC35919oM148081M, interfaceC35854d3)) {
                return true;
            }
            return mo145781e(interfaceC39474h, interfaceC35919o, interfaceC35854d3.mo468b(), z11);
        }

        /* renamed from: h */
        public final boolean m145785h(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35854d interfaceC35854d) {
            if (interfaceC35919o == null) {
                m145784g(2);
            }
            if (interfaceC35854d == null) {
                m145784g(3);
            }
            if (interfaceC39474h == C35925r.f134489o) {
                return false;
            }
            if (!(interfaceC35919o instanceof CallableMemberDescriptor) || (interfaceC35919o instanceof InterfaceC35909j) || interfaceC39474h == C35925r.f134488n) {
                return true;
            }
            if (interfaceC39474h == C35925r.f134487m || interfaceC39474h == null) {
                return false;
            }
            AbstractC36466d0 abstractC36466d0M160265b = interfaceC39474h instanceof InterfaceC39475i ? ((InterfaceC39475i) interfaceC39474h).m160265b() : interfaceC39474h.getType();
            return C36302d.m148077I(abstractC36466d0M160265b, interfaceC35854d) || C36515u.m149049a(abstractC36466d0M160265b);
        }

        public f(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$h */
    public static class h extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m145787g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            if (interfaceC35919o == null) {
                m145787g(0);
            }
            if (interfaceC35911k == null) {
                m145787g(1);
            }
            return true;
        }

        public h(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$i */
    public static class i extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m145788g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            if (interfaceC35919o == null) {
                m145788g(0);
            }
            if (interfaceC35911k == null) {
                m145788g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }

        public i(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$j */
    public static class j extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m145789g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            if (interfaceC35919o == null) {
                m145789g(0);
            }
            if (interfaceC35911k == null) {
                m145789g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }

        public j(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$d */
    public static class d extends AbstractC35921p {
        /* renamed from: g */
        public static /* synthetic */ void m145780g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "what";
            } else if (i11 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i11 == 1 || i11 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.k, kotlin.reflect.jvm.internal.impl.descriptors.o] */
        /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.reflect.jvm.internal.impl.descriptors.k] */
        /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.reflect.jvm.internal.impl.descriptors.k] */
        /* JADX WARN: Type inference failed for: r4v4, types: [kotlin.reflect.jvm.internal.impl.descriptors.k] */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            if (interfaceC35919o == 0) {
                m145780g(1);
            }
            if (interfaceC35911k == null) {
                m145780g(2);
            }
            if (C36302d.m148078J(interfaceC35919o) && m145782h(interfaceC35911k)) {
                return C35925r.m145775f(interfaceC35919o, interfaceC35911k);
            }
            if (interfaceC35919o instanceof InterfaceC35909j) {
                InterfaceC35863g interfaceC35863gMo468b = ((InterfaceC35909j) interfaceC35919o).mo468b();
                if (z11 && C36302d.m148075G(interfaceC35863gMo468b) && C36302d.m148078J(interfaceC35863gMo468b) && (interfaceC35911k instanceof InterfaceC35909j) && C36302d.m148078J(interfaceC35911k.mo468b()) && C35925r.m145775f(interfaceC35919o, interfaceC35911k)) {
                    return true;
                }
            }
            while (interfaceC35919o != 0) {
                interfaceC35919o = interfaceC35919o.mo468b();
                if (((interfaceC35919o instanceof InterfaceC35854d) && !C36302d.m148105x(interfaceC35919o)) || (interfaceC35919o instanceof InterfaceC35864g0)) {
                    break;
                }
            }
            if (interfaceC35919o == 0) {
                return false;
            }
            while (interfaceC35911k != null) {
                if (interfaceC35919o == interfaceC35911k) {
                    return true;
                }
                if (interfaceC35911k instanceof InterfaceC35864g0) {
                    return (interfaceC35919o instanceof InterfaceC35864g0) && interfaceC35919o.mo145436d().equals(((InterfaceC35864g0) interfaceC35911k).mo145436d()) && C36302d.m148083b(interfaceC35911k, interfaceC35919o);
                }
                interfaceC35911k = interfaceC35911k.mo468b();
            }
            return false;
        }

        /* renamed from: h */
        public final boolean m145782h(@NotNull InterfaceC35911k interfaceC35911k) {
            if (interfaceC35911k == null) {
                m145780g(0);
            }
            return C36302d.m148091j(interfaceC35911k) != InterfaceC35959u0.f134544a;
        }

        public d(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$e */
    public static class e extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m145783g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            InterfaceC35911k interfaceC35911kM148098q;
            if (interfaceC35919o == null) {
                m145783g(0);
            }
            if (interfaceC35911k == null) {
                m145783g(1);
            }
            if (C35925r.f134475a.mo145781e(interfaceC39474h, interfaceC35919o, interfaceC35911k, z11)) {
                if (interfaceC39474h == C35925r.f134488n) {
                    return true;
                }
                if (interfaceC39474h != C35925r.f134487m && (interfaceC35911kM148098q = C36302d.m148098q(interfaceC35919o, InterfaceC35854d.class)) != null && (interfaceC39474h instanceof InterfaceC39476j)) {
                    return ((InterfaceC39476j) interfaceC39474h).mo160264m().mo145348a().equals(interfaceC35911kM148098q.mo145348a());
                }
            }
            return false;
        }

        public e(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$g */
    public static class g extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m145786g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            if (interfaceC35919o == null) {
                m145786g(0);
            }
            if (interfaceC35911k == null) {
                m145786g(1);
            }
            if (C36302d.m148088g(interfaceC35911k).mo145421D(C36302d.m148088g(interfaceC35919o))) {
                return C35925r.f134490p.mo149097a(interfaceC35919o, interfaceC35911k);
            }
            return false;
        }

        public g(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$k */
    public static class k extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m145790g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            if (interfaceC35919o == null) {
                m145790g(0);
            }
            if (interfaceC35911k == null) {
                m145790g(1);
            }
            return false;
        }

        public k(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.r$l */
    public static class l extends AbstractC35921p {
        /* renamed from: g */
        private static /* synthetic */ void m145791g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
        /* renamed from: e */
        public boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
            if (interfaceC35919o == null) {
                m145791g(0);
            }
            if (interfaceC35911k == null) {
                m145791g(1);
            }
            return false;
        }

        public l(AbstractC35865g1 abstractC35865g1) {
            super(abstractC35865g1);
        }
    }

    static {
        d dVar = new d(C35862f1.e.f134224c);
        f134475a = dVar;
        e eVar = new e(C35862f1.f.f134225c);
        f134476b = eVar;
        f fVar = new f(C35862f1.g.f134226c);
        f134477c = fVar;
        g gVar = new g(C35862f1.b.f134221c);
        f134478d = gVar;
        h hVar = new h(C35862f1.h.f134227c);
        f134479e = hVar;
        i iVar = new i(C35862f1.d.f134223c);
        f134480f = iVar;
        j jVar = new j(C35862f1.a.f134220c);
        f134481g = jVar;
        k kVar = new k(C35862f1.c.f134222c);
        f134482h = kVar;
        l lVar = new l(C35862f1.i.f134228c);
        f134483i = lVar;
        f134484j = Collections.unmodifiableSet(C35424v1.m143446u(dVar, eVar, gVar, iVar));
        HashMap mapM149116e = C36551a.m149116e(4);
        mapM149116e.put(eVar, 0);
        mapM149116e.put(dVar, 0);
        mapM149116e.put(gVar, 1);
        mapM149116e.put(fVar, 1);
        mapM149116e.put(hVar, 2);
        f134485k = Collections.unmodifiableMap(mapM149116e);
        f134486l = hVar;
        f134487m = new a();
        f134488n = new b();
        f134489o = new c();
        Iterator it = ServiceLoader.load(InterfaceC36543k.class, InterfaceC36543k.class.getClassLoader()).iterator();
        f134490p = it.hasNext() ? (InterfaceC36543k) it.next() : InterfaceC36543k.a.f136188a;
        f134491q = new HashMap();
        m145778i(dVar);
        m145778i(eVar);
        m145778i(fVar);
        m145778i(gVar);
        m145778i(hVar);
        m145778i(iVar);
        m145778i(jVar);
        m145778i(kVar);
        m145778i(lVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m145770a(int i11) {
        String str = i11 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 16 ? 3 : 2];
        if (i11 != 1 && i11 != 3 && i11 != 5 && i11 != 7) {
            switch (i11) {
                case 9:
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = TypeAdapters.C2690526.f101425f;
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i11 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i11) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    @Nullable
    /* renamed from: d */
    public static Integer m145773d(@NotNull AbstractC35954s abstractC35954s, @NotNull AbstractC35954s abstractC35954s2) {
        if (abstractC35954s == null) {
            m145770a(12);
        }
        if (abstractC35954s2 == null) {
            m145770a(13);
        }
        Integer numM145850a = abstractC35954s.m145850a(abstractC35954s2);
        if (numM145850a != null) {
            return numM145850a;
        }
        Integer numM145850a2 = abstractC35954s2.m145850a(abstractC35954s);
        if (numM145850a2 != null) {
            return Integer.valueOf(-numM145850a2.intValue());
        }
        return null;
    }

    @Nullable
    /* renamed from: e */
    public static InterfaceC35919o m145774e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
        InterfaceC35919o interfaceC35919oM145774e;
        if (interfaceC35919o == null) {
            m145770a(8);
        }
        if (interfaceC35911k == null) {
            m145770a(9);
        }
        for (InterfaceC35919o interfaceC35919o2 = (InterfaceC35919o) interfaceC35919o.mo145348a(); interfaceC35919o2 != null && interfaceC35919o2.getVisibility() != f134480f; interfaceC35919o2 = (InterfaceC35919o) C36302d.m148098q(interfaceC35919o2, InterfaceC35919o.class)) {
            if (!interfaceC35919o2.getVisibility().mo145781e(interfaceC39474h, interfaceC35919o2, interfaceC35911k, z11)) {
                return interfaceC35919o2;
            }
        }
        if (!(interfaceC35919o instanceof InterfaceC35885f0) || (interfaceC35919oM145774e = m145774e(interfaceC39474h, ((InterfaceC35885f0) interfaceC35919o).mo145479H(), interfaceC35911k, z11)) == null) {
            return null;
        }
        return interfaceC35919oM145774e;
    }

    /* renamed from: f */
    public static boolean m145775f(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35911k interfaceC35911k2) {
        if (interfaceC35911k == null) {
            m145770a(6);
        }
        if (interfaceC35911k2 == null) {
            m145770a(7);
        }
        InterfaceC35959u0 interfaceC35959u0M148091j = C36302d.m148091j(interfaceC35911k2);
        if (interfaceC35959u0M148091j != InterfaceC35959u0.f134544a) {
            return interfaceC35959u0M148091j.equals(C36302d.m148091j(interfaceC35911k));
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m145776g(@NotNull AbstractC35954s abstractC35954s) {
        if (abstractC35954s == null) {
            m145770a(14);
        }
        return abstractC35954s == f134475a || abstractC35954s == f134476b;
    }

    /* renamed from: h */
    public static boolean m145777h(@NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11) {
        if (interfaceC35919o == null) {
            m145770a(2);
        }
        if (interfaceC35911k == null) {
            m145770a(3);
        }
        return m145774e(f134488n, interfaceC35919o, interfaceC35911k, z11) == null;
    }

    /* renamed from: i */
    public static void m145778i(AbstractC35954s abstractC35954s) {
        f134491q.put(abstractC35954s.mo145763b(), abstractC35954s);
    }

    @NotNull
    /* renamed from: j */
    public static AbstractC35954s m145779j(@NotNull AbstractC35865g1 abstractC35865g1) {
        if (abstractC35865g1 == null) {
            m145770a(15);
        }
        AbstractC35954s abstractC35954s = f134491q.get(abstractC35865g1);
        if (abstractC35954s != null) {
            return abstractC35954s;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + abstractC35865g1);
    }
}
