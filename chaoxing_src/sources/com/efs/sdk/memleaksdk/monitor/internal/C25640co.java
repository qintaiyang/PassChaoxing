package com.efs.sdk.memleaksdk.monitor.internal;

import c50.C3132g;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25587ap;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25599ba;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25622bx;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25627cb;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq;
import com.efs.sdk.memleaksdk.monitor.internal.C25609bk;
import com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25614bp;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35393l0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import y50.C41577u;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25640co {

    /* renamed from: a */
    private final Map<String, Map<String, AbstractC25621bw>> f98030a;

    /* renamed from: b */
    private final Map<String, Map<String, AbstractC25621bw>> f98031b;

    /* renamed from: c */
    private final Map<String, AbstractC25621bw> f98032c;

    /* renamed from: d */
    private final Map<String, AbstractC25621bw> f98033d;

    /* renamed from: e */
    private final int f98034e;

    /* renamed from: f */
    private Map<Long, Short> f98035f;

    /* renamed from: g */
    private final InterfaceC25592au f98036g;

    /* renamed from: h */
    private final InterfaceC25614bp f98037h;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$a */
    public static final class a {

        /* renamed from: a */
        final long f98038a;

        /* renamed from: b */
        final long f98039b;

        /* renamed from: c */
        @NotNull
        final String f98040c;

        public a(long j11, long j12, @NotNull String fieldName) {
            C35645f0.m144276p(fieldName, "fieldName");
            this.f98038a = j11;
            this.f98039b = j12;
            this.f98040c = fieldName;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$b */
    public static final class b {

        /* renamed from: a */
        @NotNull
        public final List<AbstractC25642cq> f98041a;

        /* renamed from: b */
        @Nullable
        public final C25632cg f98042b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull List<? extends AbstractC25642cq> pathsToLeakingObjects, @Nullable C25632cg c25632cg) {
            C35645f0.m144276p(pathsToLeakingObjects, "pathsToLeakingObjects");
            this.f98041a = pathsToLeakingObjects;
            this.f98042b = c25632cg;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$c */
    public static final class c {

        /* renamed from: a */
        @NotNull
        final Deque<AbstractC25642cq> f98043a;

        /* renamed from: b */
        @NotNull
        final Deque<AbstractC25642cq> f98044b;

        /* renamed from: c */
        @NotNull
        final C25656dd f98045c;

        /* renamed from: d */
        @NotNull
        final C25656dd f98046d;

        /* renamed from: e */
        @NotNull
        final d f98047e;

        /* renamed from: f */
        boolean f98048f;

        /* renamed from: g */
        @NotNull
        final C25656dd f98049g;

        /* renamed from: h */
        final int f98050h;

        /* renamed from: i */
        final boolean f98051i;

        /* renamed from: j */
        final long f98052j;

        public c(@NotNull C25656dd leakingObjectIds, int i11, boolean z11, long j11, int i12) {
            C35645f0.m144276p(leakingObjectIds, "leakingObjectIds");
            this.f98049g = leakingObjectIds;
            this.f98050h = i11;
            this.f98051i = z11;
            this.f98052j = j11;
            this.f98043a = new ArrayDeque();
            this.f98044b = new ArrayDeque();
            this.f98045c = new C25656dd(0, 1);
            this.f98046d = new C25656dd(0, 1);
            this.f98047e = z11 ? new d.a(i12) : new d.b(i12);
        }

        /* renamed from: a */
        public final boolean m104842a() {
            return (this.f98043a.isEmpty() && this.f98044b.isEmpty()) ? false : true;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$d */
    public static abstract class d {

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$d$a */
        public static final class a extends d {

            /* renamed from: a */
            @NotNull
            final C25632cg f98053a;

            public a(int i11) {
                super((byte) 0);
                this.f98053a = new C25632cg(i11);
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.C25640co.d
            /* renamed from: a */
            public boolean mo104843a(long j11, long j12) {
                return this.f98053a.m104785a(j11, j12);
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$d$b */
        public static final class b extends d {

            /* renamed from: a */
            private final C25656dd f98054a;

            public b(int i11) {
                super((byte) 0);
                this.f98054a = new C25656dd(i11);
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.C25640co.d
            /* renamed from: a */
            public boolean mo104843a(long j11, long j12) {
                return !this.f98054a.m104937a(j11);
            }
        }

        private d() {
        }

        /* renamed from: a */
        public abstract boolean mo104843a(long j11, long j12);

        public /* synthetic */ d(byte b11) {
            this();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$e */
    public static final class e extends Lambda implements InterfaceC39199a<String> {

        /* renamed from: a */
        final /* synthetic */ AbstractC25593av.c f98055a;

        /* renamed from: b */
        final /* synthetic */ C25640co f98056b;

        /* renamed from: c */
        final /* synthetic */ c f98057c;

        /* renamed from: d */
        final /* synthetic */ Map f98058d;

        /* renamed from: e */
        final /* synthetic */ Map f98059e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC25593av.c cVar, C25640co c25640co, c cVar2, Map map, Map map2) {
            super(0);
            this.f98055a = cVar;
            this.f98056b = c25640co;
            this.f98057c = cVar2;
            this.f98058d = map;
            this.f98059e = map2;
        }

        @Override // q50.InterfaceC39199a
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String strM104637g;
            C25594aw c25594aw;
            C25591at c25591atM104613b = this.f98055a.m104613b(C35661n0.m144339d(Thread.class), "name");
            if (c25591atM104613b == null || (c25594aw = c25591atM104613b.f97623c) == null || (strM104637g = c25594aw.m104637g()) == null) {
                strM104637g = "";
            }
            this.f98059e.put(this.f98055a, strM104637g);
            return strM104637g;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$f */
    public static final class f<T> implements Comparator<Pair<? extends AbstractC25593av, ? extends AbstractC25587ap>> {

        /* renamed from: a */
        final /* synthetic */ InterfaceC39210l f98060a;

        public f(InterfaceC39210l interfaceC39210l) {
            this.f98060a = interfaceC39210l;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compare(Pair<? extends AbstractC25593av, ? extends AbstractC25587ap> pair, Pair<? extends AbstractC25593av, ? extends AbstractC25587ap> pair2) {
            AbstractC25593av abstractC25593avComponent1 = pair.component1();
            AbstractC25587ap abstractC25587apComponent2 = pair.component2();
            AbstractC25593av abstractC25593avComponent12 = pair2.component1();
            String name = pair2.component2().getClass().getName();
            String name2 = abstractC25587apComponent2.getClass().getName();
            C35645f0.m144275o(name2, "root1::class.java.name");
            int iCompareTo = name.compareTo(name2);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            return ((String) this.f98060a.invoke(abstractC25593avComponent1)).compareTo((String) this.f98060a.invoke(abstractC25593avComponent12));
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$g */
    public static final class g extends Lambda implements InterfaceC39210l<AbstractC25593av, String> {

        /* renamed from: a */
        public static final g f98061a = new g();

        public g() {
            super(1);
        }

        @Override // q50.InterfaceC39210l
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull AbstractC25593av graphObject) {
            C35645f0.m144276p(graphObject, "graphObject");
            if (graphObject instanceof AbstractC25593av.b) {
                return ((AbstractC25593av.b) graphObject).m104594f();
            }
            if (graphObject instanceof AbstractC25593av.c) {
                return ((AbstractC25593av.c) graphObject).m104616h();
            }
            if (graphObject instanceof AbstractC25593av.d) {
                return ((AbstractC25593av.d) graphObject).m104625f();
            }
            if (graphObject instanceof AbstractC25593av.e) {
                return ((AbstractC25593av.e) graphObject).m104629g();
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$h */
    public static final class h<T> implements Comparator<T> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return C3132g.m5184l(((a) t11).f98040c, ((a) t12).f98040c);
        }
    }

    @NotNull
    /* renamed from: a */
    public final b m104841a(@NotNull Set<Long> leakingObjectIds, boolean z11) {
        C35645f0.m144276p(leakingObjectIds, "leakingObjectIds");
        this.f98037h.mo104443a(InterfaceC25614bp.b.FINDING_PATHS_TO_RETAINED_OBJECTS);
        AbstractC25593av.b bVarMo104577a = this.f98036g.mo104577a("java.lang.Object");
        return m104829a(new c(m104830a(leakingObjectIds), m104828a(bVarMo104577a, this.f98036g), z11, bVarMo104577a != null ? bVarMo104577a.mo104585a() : -1L, C41577u.m168385u(this.f98036g.mo104581c() / 2, 4)));
    }

    public C25640co(@NotNull InterfaceC25592au graph, @NotNull InterfaceC25614bp listener, @NotNull List<? extends AbstractC25621bw> referenceMatchers) {
        C35645f0.m144276p(graph, "graph");
        C35645f0.m144276p(listener, "listener");
        C35645f0.m144276p(referenceMatchers, "referenceMatchers");
        this.f98036g = graph;
        this.f98037h = listener;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList<AbstractC25621bw> arrayList = new ArrayList();
        for (Object obj : referenceMatchers) {
            AbstractC25621bw abstractC25621bw = (AbstractC25621bw) obj;
            if ((abstractC25621bw instanceof C25603be) || ((abstractC25621bw instanceof C25612bn) && ((C25612bn) abstractC25621bw).f97852b.invoke(this.f98036g).booleanValue())) {
                arrayList.add(obj);
            }
        }
        for (AbstractC25621bw abstractC25621bw2 : arrayList) {
            AbstractC25622bx abstractC25622bxMo104726a = abstractC25621bw2.mo104726a();
            if (abstractC25622bxMo104726a instanceof AbstractC25622bx.c) {
                linkedHashMap3.put(((AbstractC25622bx.c) abstractC25622bxMo104726a).f97899b, abstractC25621bw2);
            } else if (abstractC25622bxMo104726a instanceof AbstractC25622bx.e) {
                AbstractC25622bx.e eVar = (AbstractC25622bx.e) abstractC25622bxMo104726a;
                Map linkedHashMap5 = (Map) linkedHashMap2.get(eVar.f97903b);
                if (linkedHashMap5 == null) {
                    linkedHashMap5 = new LinkedHashMap();
                    linkedHashMap2.put(eVar.f97903b, linkedHashMap5);
                }
                linkedHashMap5.put(eVar.f97904c, abstractC25621bw2);
            } else if (abstractC25622bxMo104726a instanceof AbstractC25622bx.b) {
                AbstractC25622bx.b bVar = (AbstractC25622bx.b) abstractC25622bxMo104726a;
                Map linkedHashMap6 = (Map) linkedHashMap.get(bVar.f97896b);
                if (linkedHashMap6 == null) {
                    linkedHashMap6 = new LinkedHashMap();
                    linkedHashMap.put(bVar.f97896b, linkedHashMap6);
                }
                linkedHashMap6.put(bVar.f97897c, abstractC25621bw2);
            } else if (abstractC25622bxMo104726a instanceof AbstractC25622bx.d) {
                linkedHashMap4.put(((AbstractC25622bx.d) abstractC25622bxMo104726a).f97901b, abstractC25621bw2);
            }
        }
        this.f98030a = linkedHashMap;
        this.f98031b = linkedHashMap2;
        this.f98032c = linkedHashMap3;
        this.f98033d = linkedHashMap4;
        this.f98034e = 1024;
        this.f98035f = new LinkedHashMap();
    }

    /* renamed from: b */
    private final AbstractC25642cq m104839b(c cVar) {
        if (!cVar.f98048f && !cVar.f98043a.isEmpty()) {
            AbstractC25642cq removedNode = cVar.f98043a.poll();
            cVar.f98045c.m104939c(removedNode.mo104848a());
            C35645f0.m144275o(removedNode, "removedNode");
            return removedNode;
        }
        cVar.f98048f = true;
        AbstractC25642cq removedNode2 = cVar.f98044b.poll();
        cVar.f98046d.m104939c(removedNode2.mo104848a());
        C35645f0.m144275o(removedNode2, "removedNode");
        return removedNode2;
    }

    /* renamed from: c */
    private final void m104840c(c cVar) throws IllegalArgumentException {
        AbstractC25621bw abstractC25621bw;
        List<Pair<AbstractC25593av, AbstractC25587ap>> listM104831a = m104831a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<T> it = listM104831a.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            AbstractC25593av abstractC25593av = (AbstractC25593av) pair.component1();
            AbstractC25587ap abstractC25587ap = (AbstractC25587ap) pair.component2();
            if (abstractC25587ap instanceof AbstractC25587ap.m) {
                Integer numValueOf = Integer.valueOf(((AbstractC25587ap.m) abstractC25587ap).f97586a);
                AbstractC25593av.c cVarM104589e = abstractC25593av.m104589e();
                C35645f0.m144273m(cVarM104589e);
                linkedHashMap2.put(numValueOf, C35632j1.m144207a(cVarM104589e, abstractC25587ap));
                m104837a(cVar, new AbstractC25642cq.c.b(abstractC25587ap.mo104555a(), abstractC25587ap));
            } else if (abstractC25587ap instanceof AbstractC25587ap.d) {
                Pair pair2 = (Pair) linkedHashMap2.get(Integer.valueOf(((AbstractC25587ap.d) abstractC25587ap).f97568a));
                if (pair2 == null) {
                    m104837a(cVar, new AbstractC25642cq.c.b(abstractC25587ap.mo104555a(), abstractC25587ap));
                } else {
                    AbstractC25593av.c cVar2 = (AbstractC25593av.c) pair2.component1();
                    AbstractC25587ap.m mVar = (AbstractC25587ap.m) pair2.component2();
                    String strInvoke = (String) linkedHashMap.get(cVar2);
                    if (strInvoke == null) {
                        strInvoke = new e(cVar2, this, cVar, linkedHashMap2, linkedHashMap).invoke();
                    }
                    AbstractC25621bw abstractC25621bw2 = this.f98032c.get(strInvoke);
                    if (!(abstractC25621bw2 instanceof C25603be)) {
                        AbstractC25642cq.c.b bVar = new AbstractC25642cq.c.b(mVar.mo104555a(), abstractC25587ap);
                        C25609bk.b bVar2 = C25609bk.b.LOCAL;
                        m104837a(cVar, abstractC25621bw2 instanceof C25612bn ? new AbstractC25642cq.a.C42196a(abstractC25587ap.mo104555a(), bVar, bVar2, "", (C25612bn) abstractC25621bw2, 0L, 32) : new AbstractC25642cq.a.b(abstractC25587ap.mo104555a(), bVar, bVar2, "", 0L, 16));
                    }
                }
            } else if (abstractC25587ap instanceof AbstractC25587ap.e) {
                if (abstractC25593av instanceof AbstractC25593av.b) {
                    abstractC25621bw = this.f98033d.get(((AbstractC25593av.b) abstractC25593av).m104594f());
                } else if (abstractC25593av instanceof AbstractC25593av.c) {
                    abstractC25621bw = this.f98033d.get(((AbstractC25593av.c) abstractC25593av).m104616h());
                } else if (abstractC25593av instanceof AbstractC25593av.d) {
                    abstractC25621bw = this.f98033d.get(((AbstractC25593av.d) abstractC25593av).m104625f());
                } else {
                    if (!(abstractC25593av instanceof AbstractC25593av.e)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    abstractC25621bw = this.f98033d.get(((AbstractC25593av.e) abstractC25593av).m104629g());
                }
                if (!(abstractC25621bw instanceof C25603be)) {
                    if (abstractC25621bw instanceof C25612bn) {
                        m104837a(cVar, new AbstractC25642cq.c.a(abstractC25587ap.mo104555a(), abstractC25587ap, (C25612bn) abstractC25621bw));
                    } else {
                        m104837a(cVar, new AbstractC25642cq.c.b(abstractC25587ap.mo104555a(), abstractC25587ap));
                    }
                }
            } else {
                m104837a(cVar, new AbstractC25642cq.c.b(abstractC25587ap.mo104555a(), abstractC25587ap));
            }
        }
    }

    /* renamed from: a */
    private final int m104828a(AbstractC25593av.b bVar, InterfaceC25592au interfaceC25592au) {
        if (bVar != null) {
            int iM104597i = bVar.m104597i();
            int iMo104576a = interfaceC25592au.mo104576a() + EnumC25616br.INT.f97888j;
            if (iM104597i == iMo104576a) {
                return iMo104576a;
            }
        }
        return 0;
    }

    /* renamed from: a */
    private final C25656dd m104830a(Set<Long> set) {
        C25656dd c25656dd = new C25656dd(0, 1);
        c25656dd.m104936a(set.size());
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            c25656dd.m104937a(((Number) it.next()).longValue());
        }
        return c25656dd;
    }

    /* renamed from: a */
    private final b m104829a(c cVar) throws IllegalArgumentException {
        m104840c(cVar);
        ArrayList arrayList = new ArrayList();
        while (cVar.m104842a()) {
            AbstractC25642cq abstractC25642cqM104839b = m104839b(cVar);
            if (cVar.f98049g.m104938b(abstractC25642cqM104839b.mo104848a())) {
                arrayList.add(abstractC25642cqM104839b);
                if (arrayList.size() == cVar.f98049g.m104935a()) {
                    if (!cVar.f98051i) {
                        break;
                    }
                    this.f98037h.mo104443a(InterfaceC25614bp.b.FINDING_DOMINATORS);
                }
            }
            AbstractC25593av abstractC25593avMo104578a = this.f98036g.mo104578a(abstractC25642cqM104839b.mo104848a());
            if (abstractC25593avMo104578a instanceof AbstractC25593av.b) {
                m104834a(cVar, (AbstractC25593av.b) abstractC25593avMo104578a, abstractC25642cqM104839b);
            } else if (abstractC25593avMo104578a instanceof AbstractC25593av.c) {
                m104835a(cVar, (AbstractC25593av.c) abstractC25593avMo104578a, abstractC25642cqM104839b);
            } else if (abstractC25593avMo104578a instanceof AbstractC25593av.d) {
                m104836a(cVar, (AbstractC25593av.d) abstractC25593avMo104578a, abstractC25642cqM104839b);
            }
        }
        d dVar = cVar.f98047e;
        return new b(arrayList, dVar instanceof d.a ? ((d.a) dVar).f98053a : null);
    }

    /* renamed from: a */
    private final List<Pair<AbstractC25593av, AbstractC25587ap>> m104831a() {
        g gVar = g.f98061a;
        List<AbstractC25587ap> listMo104583d = this.f98036g.mo104583d();
        ArrayList<AbstractC25587ap> arrayList = new ArrayList();
        for (Object obj : listMo104583d) {
            if (this.f98036g.mo104582c(((AbstractC25587ap) obj).mo104555a())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        for (AbstractC25587ap abstractC25587ap : arrayList) {
            arrayList2.add(C35632j1.m144207a(this.f98036g.mo104578a(abstractC25587ap.mo104555a()), abstractC25587ap));
        }
        return C35411r0.m143409z5(arrayList2, new f(gVar));
    }

    /* renamed from: a */
    private final void m104834a(c cVar, AbstractC25593av.b bVar, AbstractC25642cq abstractC25642cq) throws IllegalArgumentException {
        AbstractC25642cq c42196a;
        Map<String, AbstractC25621bw> mapM142667z = this.f98031b.get(bVar.m104594f());
        if (mapM142667z == null) {
            mapM142667z = C35391k1.m142667z();
        }
        for (C25591at c25591at : bVar.m104604p()) {
            if (c25591at.f97623c.m104635e()) {
                String str = c25591at.f97622b;
                if (!C35645f0.m144267g(str, "$staticOverhead") && !C35645f0.m144267g(str, "$classOverhead")) {
                    AbstractC25627cb abstractC25627cb = c25591at.f97623c.f97653a;
                    if (abstractC25627cb != null) {
                        long j11 = ((AbstractC25627cb.i) abstractC25627cb).f97924b;
                        AbstractC25621bw abstractC25621bw = mapM142667z.get(str);
                        if (abstractC25621bw == null) {
                            c42196a = new AbstractC25642cq.a.b(j11, abstractC25642cq, C25609bk.b.STATIC_FIELD, str, 0L, 16);
                        } else if (abstractC25621bw instanceof C25612bn) {
                            c42196a = new AbstractC25642cq.a.C42196a(j11, abstractC25642cq, C25609bk.b.STATIC_FIELD, str, (C25612bn) abstractC25621bw, 0L, 32);
                        } else {
                            if (!(abstractC25621bw instanceof C25603be)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            c42196a = null;
                        }
                        if (c42196a != null) {
                            m104837a(cVar, c42196a);
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.ValueHolder.ReferenceHolder");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private final void m104835a(c cVar, AbstractC25593av.c cVar2, AbstractC25642cq abstractC25642cq) throws IllegalArgumentException {
        AbstractC25642cq c42196a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<AbstractC25593av.b> it = cVar2.m104617i().m104599k().iterator();
        while (it.hasNext()) {
            Map<String, AbstractC25621bw> map = this.f98030a.get(it.next().m104594f());
            if (map != null) {
                for (Map.Entry<String, AbstractC25621bw> entry : map.entrySet()) {
                    String key = entry.getKey();
                    AbstractC25621bw value = entry.getValue();
                    if (!linkedHashMap.containsKey(key)) {
                        linkedHashMap.put(key, value);
                    }
                }
            }
        }
        List<a> listM104833a = m104833a(cVar2, m104832a(cVar2.m104617i(), cVar.f98052j));
        if (listM104833a.size() > 1) {
            C35393l0.m142678r0(listM104833a, new h());
        }
        for (a aVar : listM104833a) {
            AbstractC25621bw abstractC25621bw = (AbstractC25621bw) linkedHashMap.get(aVar.f98040c);
            if (abstractC25621bw == null) {
                c42196a = new AbstractC25642cq.a.b(aVar.f98039b, abstractC25642cq, C25609bk.b.INSTANCE_FIELD, aVar.f98040c, aVar.f98038a);
            } else if (abstractC25621bw instanceof C25612bn) {
                c42196a = new AbstractC25642cq.a.C42196a(aVar.f98039b, abstractC25642cq, C25609bk.b.INSTANCE_FIELD, aVar.f98040c, (C25612bn) abstractC25621bw, aVar.f98038a);
            } else {
                if (!(abstractC25621bw instanceof C25603be)) {
                    throw new NoWhenBranchMatchedException();
                }
                c42196a = null;
            }
            if (c42196a != null) {
                m104837a(cVar, c42196a);
            }
        }
    }

    /* renamed from: a */
    private final List<a> m104833a(AbstractC25593av.c cVar, List<AbstractC25593av.b> list) {
        InterfaceC25592au interfaceC25592auM104615g = cVar.m104615g();
        ArrayList arrayList = new ArrayList();
        C25633ch c25633ch = null;
        int iM104827a = 0;
        for (AbstractC25593av.b bVar : list) {
            for (AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a c42192a : bVar.m104603o()) {
                if (c42192a.f97695b != 2) {
                    iM104827a += m104827a(interfaceC25592auM104615g, c42192a);
                } else {
                    if (c25633ch == null) {
                        c25633ch = new C25633ch(cVar.mo104586b(), interfaceC25592auM104615g.mo104576a());
                    }
                    c25633ch.m104791a(iM104827a);
                    long jM104790a = c25633ch.m104790a();
                    if (jM104790a != 0) {
                        arrayList.add(new a(bVar.mo104585a(), jM104790a, bVar.m104592a(c42192a)));
                    }
                    iM104827a = 0;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private final List<AbstractC25593av.b> m104832a(AbstractC25593av.b bVar, long j11) {
        ArrayList arrayList = new ArrayList();
        while (bVar != null && bVar.mo104585a() != j11) {
            arrayList.add(bVar);
            bVar = bVar.m104598j();
        }
        return arrayList;
    }

    /* renamed from: a */
    private final void m104836a(c cVar, AbstractC25593av.d dVar, AbstractC25642cq abstractC25642cq) throws IllegalArgumentException {
        long[] jArr = dVar.mo104586b().f97703a;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (long j11 : jArr) {
            if (j11 != 0 && this.f98036g.mo104582c(j11)) {
                arrayList.add(Long.valueOf(j11));
            }
        }
        for (Object obj : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            m104837a(cVar, new AbstractC25642cq.a.b(((Number) obj).longValue(), abstractC25642cq, C25609bk.b.ARRAY_ENTRY, String.valueOf(i11), 0L, 16));
            i11 = i12;
        }
    }

    /* renamed from: a */
    private final boolean m104838a(AbstractC25593av.c cVar) {
        if (!C36670g0.m149884J2(cVar.m104616h(), "java.util", false, 2, null) && !C36670g0.m149884J2(cVar.m104616h(), "android.util", false, 2, null) && !C36670g0.m149884J2(cVar.m104616h(), "java.lang.String", false, 2, null)) {
            Short sh2 = this.f98035f.get(Long.valueOf(cVar.m104618j()));
            if (sh2 == null) {
                sh2 = (short) 0;
            }
            if (sh2.shortValue() < this.f98034e) {
                this.f98035f.put(Long.valueOf(cVar.m104618j()), Short.valueOf((short) (sh2.shortValue() + 1)));
            }
            if (sh2.shortValue() >= this.f98034e) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m104837a(c cVar, AbstractC25642cq abstractC25642cq) throws IllegalArgumentException {
        boolean z11;
        if (abstractC25642cq.mo104848a() == 0) {
            return;
        }
        if (cVar.f98048f || (abstractC25642cq instanceof AbstractC25642cq.b) || ((abstractC25642cq instanceof AbstractC25642cq.c) && (((AbstractC25642cq.c) abstractC25642cq).mo104854b() instanceof AbstractC25587ap.m))) {
            z11 = true;
        } else {
            if (abstractC25642cq instanceof AbstractC25642cq.a.b) {
                AbstractC25642cq.a.b bVar = (AbstractC25642cq.a.b) abstractC25642cq;
                if (!(bVar.mo104849b() instanceof AbstractC25642cq.c) || !(((AbstractC25642cq.c) bVar.mo104849b()).mo104854b() instanceof AbstractC25587ap.d)) {
                }
            }
            z11 = false;
        }
        boolean zMo104843a = cVar.f98047e.mo104843a(abstractC25642cq.mo104848a(), abstractC25642cq instanceof AbstractC25642cq.c ? 0L : ((AbstractC25642cq.a) abstractC25642cq).mo104849b().mo104848a());
        if (zMo104843a && (z11 || cVar.f98045c.m104938b(abstractC25642cq.mo104848a()) || !cVar.f98046d.m104938b(abstractC25642cq.mo104848a()))) {
            return;
        }
        if (zMo104843a) {
            cVar.f98043a.add(abstractC25642cq);
            cVar.f98045c.m104937a(abstractC25642cq.mo104848a());
            for (AbstractC25642cq abstractC25642cq2 : cVar.f98044b) {
                if (abstractC25642cq2.mo104848a() == abstractC25642cq.mo104848a()) {
                    cVar.f98044b.remove(abstractC25642cq2);
                    cVar.f98046d.m104939c(abstractC25642cq.mo104848a());
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (!cVar.f98049g.m104938b(abstractC25642cq.mo104848a())) {
            AbstractC25593av abstractC25593avMo104578a = this.f98036g.mo104578a(abstractC25642cq.mo104848a());
            if (!(abstractC25593avMo104578a instanceof AbstractC25593av.b)) {
                if (abstractC25593avMo104578a instanceof AbstractC25593av.c) {
                    AbstractC25593av.c cVar2 = (AbstractC25593av.c) abstractC25593avMo104578a;
                    if (cVar2.m104614f() || C35645f0.m144267g(cVar2.m104616h(), "java.lang.String") || cVar2.m104617i().m104595g() <= cVar.f98050h) {
                        return;
                    }
                    for (AbstractC25593av.b bVar2 : cVar2.m104617i().m104599k()) {
                        if (bVar2.mo104585a() != cVar.f98052j && bVar2.m104596h()) {
                            if (m104838a(cVar2)) {
                                return;
                            }
                        }
                    }
                    return;
                }
                if (abstractC25593avMo104578a instanceof AbstractC25593av.d) {
                    if (C25641cp.m104847a((AbstractC25593av.d) abstractC25593avMo104578a)) {
                        return;
                    }
                } else {
                    if (!(abstractC25593avMo104578a instanceof AbstractC25593av.e)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
            }
        }
        if (z11) {
            cVar.f98044b.add(abstractC25642cq);
            cVar.f98046d.m104937a(abstractC25642cq.mo104848a());
        } else {
            cVar.f98043a.add(abstractC25642cq);
            cVar.f98045c.m104937a(abstractC25642cq.mo104848a());
        }
    }

    /* renamed from: a */
    private final int m104827a(InterfaceC25592au interfaceC25592au, AbstractC25599ba.a.AbstractC42190a.C42191a.C42192a c42192a) {
        int i11 = c42192a.f97695b;
        if (i11 == 2) {
            return interfaceC25592au.mo104576a();
        }
        if (i11 == EnumC25616br.BOOLEAN.f97887i) {
            return 1;
        }
        if (i11 == EnumC25616br.CHAR.f97887i) {
            return 2;
        }
        if (i11 == EnumC25616br.FLOAT.f97887i) {
            return 4;
        }
        if (i11 == EnumC25616br.DOUBLE.f97887i) {
            return 8;
        }
        if (i11 == EnumC25616br.BYTE.f97887i) {
            return 1;
        }
        if (i11 == EnumC25616br.SHORT.f97887i) {
            return 2;
        }
        if (i11 == EnumC25616br.INT.f97887i) {
            return 4;
        }
        if (i11 == EnumC25616br.LONG.f97887i) {
            return 8;
        }
        throw new IllegalStateException("Unknown type " + c42192a.f97695b);
    }
}
