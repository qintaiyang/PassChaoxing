package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25642cq;
import com.efs.sdk.memleaksdk.monitor.internal.C25605bg;
import com.efs.sdk.memleaksdk.monitor.internal.C25607bi;
import com.efs.sdk.memleaksdk.monitor.internal.C25609bk;
import com.efs.sdk.memleaksdk.monitor.internal.C25640co;
import com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25614bp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25589ar {

    /* renamed from: a */
    private final InterfaceC25614bp f97593a;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        final InterfaceC25592au f97594a;

        /* renamed from: b */
        @NotNull
        final List<AbstractC25621bw> f97595b;

        /* renamed from: c */
        final boolean f97596c;

        /* renamed from: d */
        @NotNull
        final List<Object> f97597d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull InterfaceC25592au graph, @NotNull List<? extends AbstractC25621bw> referenceMatchers, boolean z11, @NotNull List<? extends Object> objectInspectors) {
            C35645f0.m144276p(graph, "graph");
            C35645f0.m144276p(referenceMatchers, "referenceMatchers");
            C35645f0.m144276p(objectInspectors, "objectInspectors");
            this.f97594a = graph;
            this.f97595b = referenceMatchers;
            this.f97596c = z11;
            this.f97597d = objectInspectors;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$b */
    public static final class b {

        /* renamed from: a */
        @NotNull
        final AbstractC25593av f97598a;

        /* renamed from: b */
        @NotNull
        final C25607bi.b f97599b;

        /* renamed from: c */
        @NotNull
        final String f97600c;

        /* renamed from: d */
        @NotNull
        final Set<String> f97601d;

        public b(@NotNull AbstractC25593av heapObject, @NotNull C25607bi.b leakingStatus, @NotNull String leakingStatusReason, @NotNull Set<String> labels) {
            C35645f0.m144276p(heapObject, "heapObject");
            C35645f0.m144276p(leakingStatus, "leakingStatus");
            C35645f0.m144276p(leakingStatusReason, "leakingStatusReason");
            C35645f0.m144276p(labels, "labels");
            this.f97598a = heapObject;
            this.f97599b = leakingStatus;
            this.f97600c = leakingStatusReason;
            this.f97601d = labels;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$c */
    public static final class c {

        /* renamed from: a */
        @NotNull
        public final List<C25583al> f97602a;

        /* renamed from: b */
        @NotNull
        private final List<C25611bm> f97603b;

        /* renamed from: c */
        @NotNull
        private final List<C25607bi> f97604c;

        public c(@NotNull List<C25583al> applicationLeaks, @NotNull List<C25611bm> libraryLeaks, @NotNull List<C25607bi> unreachableObjects) {
            C35645f0.m144276p(applicationLeaks, "applicationLeaks");
            C35645f0.m144276p(libraryLeaks, "libraryLeaks");
            C35645f0.m144276p(unreachableObjects, "unreachableObjects");
            this.f97602a = applicationLeaks;
            this.f97603b = libraryLeaks;
            this.f97604c = unreachableObjects;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C35645f0.m144267g(this.f97602a, cVar.f97602a) && C35645f0.m144267g(this.f97603b, cVar.f97603b) && C35645f0.m144267g(this.f97604c, cVar.f97604c);
        }

        public int hashCode() {
            List<C25583al> list = this.f97602a;
            int iHashCode = (list != null ? list.hashCode() : 0) * 31;
            List<C25611bm> list2 = this.f97603b;
            int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
            List<C25607bi> list3 = this.f97604c;
            return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LeaksAndUnreachableObjects(applicationLeaks=" + this.f97602a + ", libraryLeaks=" + this.f97603b + ", unreachableObjects=" + this.f97604c + ")";
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$d */
    public static final class d {

        /* renamed from: a */
        @NotNull
        final AbstractC25642cq.c f97605a;

        /* renamed from: b */
        @NotNull
        final List<AbstractC25642cq.a> f97606b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(@NotNull AbstractC25642cq.c root, @NotNull List<? extends AbstractC25642cq.a> childPath) {
            C35645f0.m144276p(root, "root");
            C35645f0.m144276p(childPath, "childPath");
            this.f97605a = root;
            this.f97606b = childPath;
        }

        @NotNull
        /* renamed from: a */
        public final List<AbstractC25642cq> m104570a() {
            return C35411r0.m143197I4(C35378g0.m142517l(this.f97605a), this.f97606b);
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$e */
    public static abstract class e {

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$e$a */
        public static final class a extends e {

            /* renamed from: a */
            @NotNull
            final AbstractC25642cq f97607a;

            /* renamed from: b */
            private final long f97608b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j11, @NotNull AbstractC25642cq pathNode) {
                super((byte) 0);
                C35645f0.m144276p(pathNode, "pathNode");
                this.f97608b = j11;
                this.f97607a = pathNode;
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$e$b */
        public static final class b extends e {

            /* renamed from: a */
            @NotNull
            final Map<Long, e> f97609a;

            /* renamed from: b */
            private final long f97610b;

            public b(long j11) {
                super((byte) 0);
                this.f97610b = j11;
                this.f97609a = new LinkedHashMap();
            }

            /* renamed from: a */
            public long m104571a() {
                return this.f97610b;
            }

            @NotNull
            public String toString() {
                return "ParentNode(objectId=" + m104571a() + ", children=" + this.f97609a + ')';
            }
        }

        private e() {
        }

        public /* synthetic */ e(byte b11) {
            this();
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$f */
    public static final class f extends Lambda implements InterfaceC39210l<Integer, Integer> {

        /* renamed from: a */
        final /* synthetic */ Ref.IntRef f97611a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.IntRef intRef) {
            super(1);
            this.f97611a = intRef;
        }

        @Nullable
        /* renamed from: a */
        public final Integer m104572a(int i11) {
            if (i11 < this.f97611a.element) {
                return Integer.valueOf(i11 + 1);
            }
            return null;
        }

        @Override // q50.InterfaceC39210l
        public /* synthetic */ Integer invoke(Integer num) {
            return m104572a(num.intValue());
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$g */
    public static final class g extends Lambda implements InterfaceC39210l<Integer, Integer> {

        /* renamed from: a */
        final /* synthetic */ Ref.IntRef f97612a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref.IntRef intRef) {
            super(1);
            this.f97612a = intRef;
        }

        @Nullable
        /* renamed from: a */
        public final Integer m104573a(int i11) {
            if (i11 > this.f97612a.element) {
                return Integer.valueOf(i11 - 1);
            }
            return null;
        }

        @Override // q50.InterfaceC39210l
        public /* synthetic */ Integer invoke(Integer num) {
            return m104573a(num.intValue());
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$h */
    public static final class h extends Lambda implements InterfaceC39210l<Long, Integer> {

        /* renamed from: a */
        final /* synthetic */ Map f97613a;

        /* renamed from: b */
        final /* synthetic */ C25643cr f97614b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Map map, C25643cr c25643cr) {
            super(1);
            this.f97613a = map;
            this.f97614b = c25643cr;
        }

        /* renamed from: a */
        public final int m104574a(long j11) {
            Integer num = (Integer) this.f97613a.get(Long.valueOf(j11));
            return (num != null ? num.intValue() : 0) + this.f97614b.m104855a(j11);
        }

        @Override // q50.InterfaceC39210l
        public /* synthetic */ Integer invoke(Long l11) {
            return Integer.valueOf(m104574a(l11.longValue()));
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$i */
    public static final class i extends Lambda implements InterfaceC39199a<e.b> {

        /* renamed from: a */
        final /* synthetic */ long f97615a;

        /* renamed from: b */
        final /* synthetic */ e.b f97616b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(long j11, e.b bVar) {
            super(0);
            this.f97615a = j11;
            this.f97616b = bVar;
        }

        @Override // q50.InterfaceC39199a
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e.b invoke() {
            e.b bVar = new e.b(this.f97615a);
            this.f97616b.f97609a.put(Long.valueOf(this.f97615a), bVar);
            return bVar;
        }
    }

    @NotNull
    /* renamed from: a */
    public final c m104569a(@NotNull a findLeaks, @NotNull Set<Long> leakingObjectIds) {
        C35645f0.m144276p(findLeaks, "$this$findLeaks");
        C35645f0.m144276p(leakingObjectIds, "leakingObjectIds");
        C25640co.b bVarM104841a = new C25640co(findLeaks.f97594a, this.f97593a, findLeaks.f97595b).m104841a(leakingObjectIds, findLeaks.f97596c);
        List<C25607bi> listM104558a = m104558a(findLeaks, bVarM104841a, leakingObjectIds);
        List<d> listM104561a = m104561a(bVarM104841a.f98041a);
        List<List<b>> listM104559a = m104559a(findLeaks, listM104561a);
        C25632cg c25632cg = bVarM104841a.f98042b;
        Pair<List<C25583al>, List<C25611bm>> pairM104564a = m104564a(findLeaks, listM104561a, listM104559a, c25632cg != null ? m104563a(findLeaks, listM104559a, c25632cg) : null);
        return new c(pairM104564a.component1(), pairM104564a.component2(), listM104558a);
    }

    public C25589ar(@NotNull InterfaceC25614bp listener) {
        C35645f0.m144276p(listener, "listener");
        this.f97593a = listener;
    }

    /* renamed from: b */
    private final List<b> m104568b(List<C25613bo> list) {
        int i11;
        Pair pairM144207a;
        Pair pairM144207a2;
        int size = list.size();
        int i12 = size - 1;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = i12;
        ArrayList arrayList = new ArrayList();
        List<C25613bo> list2 = list;
        Iterator<T> it = list2.iterator();
        int i13 = 0;
        while (it.hasNext()) {
            Pair<C25607bi.b, String> pairM104565a = m104565a((C25613bo) it.next(), i13 == i12);
            if (i13 == i12) {
                int i14 = C25590as.f97618b[pairM104565a.getFirst().ordinal()];
                if (i14 != 1) {
                    if (i14 == 2) {
                        pairM104565a = C35632j1.m144207a(C25607bi.b.LEAKING, "This is the leaking object");
                    } else {
                        if (i14 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        pairM104565a = C35632j1.m144207a(C25607bi.b.LEAKING, "This is the leaking object. Conflicts with " + pairM104565a.getSecond());
                    }
                }
            }
            arrayList.add(pairM104565a);
            C25607bi.b bVarComponent1 = pairM104565a.component1();
            if (bVarComponent1 == C25607bi.b.NOT_LEAKING) {
                intRef.element = i13;
                intRef2.element = i12;
            } else if (bVarComponent1 == C25607bi.b.LEAKING && intRef2.element == i12) {
                intRef2.element = i13;
            }
            i13++;
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(C25645ct.m104863a(m104557a(((C25613bo) it2.next()).f97857d), '.'));
        }
        int i15 = intRef.element;
        int i16 = 0;
        while (i16 < i15) {
            Pair pair = (Pair) arrayList.get(i16);
            C25607bi.b bVar = (C25607bi.b) pair.component1();
            String str = (String) pair.component2();
            int i17 = i16 + 1;
            for (Number number : SequencesKt__SequencesKt.m149293t(Integer.valueOf(i17), new f(intRef))) {
                C25607bi.b bVar2 = (C25607bi.b) ((Pair) arrayList.get(number.intValue())).getFirst();
                C25607bi.b bVar3 = C25607bi.b.NOT_LEAKING;
                if (bVar2 == bVar3) {
                    String str2 = (String) arrayList2.get(number.intValue());
                    int i18 = C25590as.f97619c[bVar.ordinal()];
                    if (i18 == 1) {
                        pairM144207a2 = C35632j1.m144207a(bVar3, str2 + "↓ is not leaking");
                    } else if (i18 == 2) {
                        pairM144207a2 = C35632j1.m144207a(bVar3, str2 + "↓ is not leaking and " + str);
                    } else {
                        if (i18 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        pairM144207a2 = C35632j1.m144207a(bVar3, str2 + "↓ is not leaking. Conflicts with " + str);
                    }
                    arrayList.set(i16, pairM144207a2);
                    i16 = i17;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
        int i19 = intRef2.element;
        int i21 = size - 2;
        if (i19 < i21 && i21 >= (i11 = i19 + 1)) {
            while (true) {
                Pair pair2 = (Pair) arrayList.get(i21);
                C25607bi.b bVar4 = (C25607bi.b) pair2.component1();
                String str3 = (String) pair2.component2();
                for (Number number2 : SequencesKt__SequencesKt.m149293t(Integer.valueOf(i21 - 1), new g(intRef2))) {
                    C25607bi.b bVar5 = (C25607bi.b) ((Pair) arrayList.get(number2.intValue())).getFirst();
                    C25607bi.b bVar6 = C25607bi.b.LEAKING;
                    if (bVar5 == bVar6) {
                        String str4 = (String) arrayList2.get(number2.intValue());
                        int i22 = C25590as.f97620d[bVar4.ordinal()];
                        if (i22 == 1) {
                            pairM144207a = C35632j1.m144207a(bVar6, str4 + "↑ is leaking");
                        } else {
                            if (i22 != 2) {
                                if (i22 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                throw new IllegalStateException("Should never happen");
                            }
                            pairM144207a = C35632j1.m144207a(bVar6, str4 + "↑ is leaking and " + str3);
                        }
                        arrayList.set(i21, pairM144207a);
                        if (i21 == i11) {
                            break;
                        }
                        i21--;
                    }
                }
                throw new NoSuchElementException("Sequence contains no element matching the predicate.");
            }
        }
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(list2, 10));
        int i23 = 0;
        for (Object obj : list2) {
            int i24 = i23 + 1;
            if (i23 < 0) {
                C35381h0.m142553b0();
            }
            C25613bo c25613bo = (C25613bo) obj;
            Pair pair3 = (Pair) arrayList.get(i23);
            arrayList3.add(new b(c25613bo.f97857d, (C25607bi.b) pair3.component1(), (String) pair3.component2(), c25613bo.f97854a));
            i23 = i24;
        }
        return arrayList3;
    }

    /* renamed from: a */
    private final List<d> m104561a(List<? extends AbstractC25642cq> list) {
        e.b bVar = new e.b(0L);
        for (AbstractC25642cq abstractC25642cq : list) {
            ArrayList arrayList = new ArrayList();
            AbstractC25642cq abstractC25642cqMo104849b = abstractC25642cq;
            while (abstractC25642cqMo104849b instanceof AbstractC25642cq.a) {
                arrayList.add(0, Long.valueOf(abstractC25642cqMo104849b.mo104848a()));
                abstractC25642cqMo104849b = ((AbstractC25642cq.a) abstractC25642cqMo104849b).mo104849b();
            }
            arrayList.add(0, Long.valueOf(abstractC25642cqMo104849b.mo104848a()));
            m104567a(abstractC25642cq, arrayList, 0, bVar);
        }
        ArrayList<AbstractC25642cq> arrayList2 = new ArrayList();
        m104566a(bVar, arrayList2);
        if (arrayList2.size() != list.size()) {
            C25623by c25623by = C25623by.f97906b;
            if (C25623by.f97905a != null) {
                list.size();
                arrayList2.size();
            }
        } else {
            C25623by c25623by2 = C25623by.f97906b;
            if (C25623by.f97905a != null) {
                arrayList2.size();
            }
        }
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
        for (AbstractC25642cq abstractC25642cqMo104849b2 : arrayList2) {
            ArrayList arrayList4 = new ArrayList();
            while (abstractC25642cqMo104849b2 instanceof AbstractC25642cq.a) {
                arrayList4.add(0, abstractC25642cqMo104849b2);
                abstractC25642cqMo104849b2 = ((AbstractC25642cq.a) abstractC25642cqMo104849b2).mo104849b();
            }
            if (abstractC25642cqMo104849b2 != null) {
                arrayList3.add(new d((AbstractC25642cq.c) abstractC25642cqMo104849b2, arrayList4));
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.internal.ReferencePathNode.RootNode");
            }
        }
        return arrayList3;
    }

    /* renamed from: a */
    private final void m104567a(AbstractC25642cq abstractC25642cq, List<Long> list, int i11, e.b bVar) {
        while (true) {
            long jLongValue = list.get(i11).longValue();
            if (i11 == C35381h0.m142537L(list)) {
                bVar.f97609a.put(Long.valueOf(jLongValue), new e.a(jLongValue, abstractC25642cq));
                return;
            }
            Object obj = (e) bVar.f97609a.get(Long.valueOf(jLongValue));
            if (obj == null) {
                obj = (e) new i(jLongValue, bVar).invoke();
            }
            if (!(obj instanceof e.b)) {
                return;
            }
            i11++;
            bVar = (e.b) obj;
        }
    }

    /* renamed from: a */
    private final Pair<List<C25583al>, List<C25611bm>> m104564a(a aVar, List<d> list, List<? extends List<b>> list2, Map<Long, Pair<Integer, Integer>> map) {
        Object next;
        AbstractC25642cq.b bVar;
        this.f97593a.mo104443a(InterfaceC25614bp.b.BUILDING_LEAK_TRACES);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            d dVar = (d) obj;
            List<C25607bi> listM104562a = m104562a(list2.get(i11), map);
            C25605bg c25605bg = new C25605bg(C25605bg.b.f97811k.m104735a(dVar.f97605a.mo104854b()), m104560a(aVar, dVar.f97606b, listM104562a), (C25607bi) C35411r0.m143385u3(listM104562a));
            Object obj2 = dVar.f97605a;
            if (obj2 instanceof AbstractC25642cq.b) {
                bVar = (AbstractC25642cq.b) obj2;
            } else {
                Iterator<T> it = dVar.f97606b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((AbstractC25642cq.a) next) instanceof AbstractC25642cq.b) {
                        break;
                    }
                }
                bVar = (AbstractC25642cq.b) next;
            }
            if (bVar != null) {
                C25612bn c25612bnMo104853f = bVar.mo104853f();
                String strM104862a = C25645ct.m104862a(c25612bnMo104853f.mo104726a().toString());
                Object objM144207a = linkedHashMap2.get(strM104862a);
                if (objM144207a == null) {
                    objM144207a = C35632j1.m144207a(c25612bnMo104853f, new ArrayList());
                    linkedHashMap2.put(strM104862a, objM144207a);
                }
                ((List) ((Pair) objM144207a).getSecond()).add(c25605bg);
            } else {
                String strM104732c = c25605bg.m104732c();
                Object arrayList = linkedHashMap.get(strM104732c);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(strM104732c, arrayList);
                }
                ((List) arrayList).add(c25605bg);
            }
            i11 = i12;
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C25583al((List) ((Map.Entry) it2.next()).getValue()));
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
        Iterator it3 = linkedHashMap2.entrySet().iterator();
        while (it3.hasNext()) {
            Pair pair = (Pair) ((Map.Entry) it3.next()).getValue();
            C25612bn c25612bn = (C25612bn) pair.component1();
            arrayList3.add(new C25611bm((List) pair.component2(), c25612bn.mo104726a(), c25612bn.f97851a));
        }
        return C35632j1.m144207a(arrayList2, arrayList3);
    }

    /* renamed from: a */
    private final List<List<b>> m104559a(a aVar, List<d> list) {
        this.f97593a.mo104443a(InterfaceC25614bp.b.INSPECTING_OBJECTS);
        List<d> list2 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List<AbstractC25642cq> listM104570a = ((d) it.next()).m104570a();
            List<AbstractC25642cq> list3 = listM104570a;
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list3, 10));
            int i11 = 0;
            for (Object obj : list3) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C35381h0.m142553b0();
                }
                C25613bo c25613bo = new C25613bo(aVar.f97594a.mo104578a(((AbstractC25642cq) obj).mo104848a()));
                Object obj2 = i12 < listM104570a.size() ? (AbstractC25642cq) listM104570a.get(i12) : null;
                if (obj2 instanceof AbstractC25642cq.b) {
                    c25613bo.f97854a.add("Library leak match: " + ((AbstractC25642cq.b) obj2).mo104853f().mo104726a());
                }
                arrayList2.add(c25613bo);
                i11 = i12;
            }
            arrayList.add(arrayList2);
        }
        Iterator<T> it2 = aVar.f97597d.iterator();
        while (it2.hasNext()) {
            it2.next();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Iterator it4 = ((List) it3.next()).iterator();
                while (it4.hasNext()) {
                    it4.next();
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList3.add(m104568b((List) it5.next()));
        }
        return arrayList3;
    }

    /* renamed from: a */
    private final Map<Long, Pair<Integer, Integer>> m104563a(a aVar, List<? extends List<b>> list, C25632cg c25632cg) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                C25607bi.b bVar = ((b) obj).f97599b;
                if (bVar == C25607bi.b.UNKNOWN || bVar == C25607bi.b.LEAKING) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Long.valueOf(((b) it2.next()).f97598a.mo104585a()));
            }
            C35396m0.m142729s0(arrayList, arrayList3);
        }
        Set<Long> setM143313f6 = C35411r0.m143313f6(arrayList);
        this.f97593a.mo104443a(InterfaceC25614bp.b.COMPUTING_NATIVE_RETAINED_SIZE);
        Map<Long, Integer> mapM104761a = new C25628cc(aVar.f97594a).m104761a();
        this.f97593a.mo104443a(InterfaceC25614bp.b.COMPUTING_RETAINED_SIZE);
        return c25632cg.m104784a(setM143313f6, new h(mapM104761a, new C25643cr(aVar.f97594a)));
    }

    /* renamed from: a */
    private final List<C25607bi> m104562a(List<b> list, Map<Long, Pair<Integer, Integer>> map) {
        C25607bi.c cVar;
        Pair<Integer, Integer> pair;
        Integer num;
        List<b> list2 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        for (b bVar : list2) {
            AbstractC25593av abstractC25593av = bVar.f97598a;
            String strM104557a = m104557a(abstractC25593av);
            if (abstractC25593av instanceof AbstractC25593av.b) {
                cVar = C25607bi.c.CLASS;
            } else if (!(abstractC25593av instanceof AbstractC25593av.d) && !(abstractC25593av instanceof AbstractC25593av.e)) {
                cVar = C25607bi.c.INSTANCE;
            } else {
                cVar = C25607bi.c.ARRAY;
            }
            C25607bi.c cVar2 = cVar;
            if (map != null) {
                pair = map.get(Long.valueOf(bVar.f97598a.mo104585a()));
                num = null;
            } else {
                pair = null;
                num = null;
            }
            long jMo104585a = abstractC25593av.mo104585a();
            Pair<Integer, Integer> pair2 = pair;
            Integer num2 = num;
            arrayList.add(new C25607bi(jMo104585a, cVar2, strM104557a, bVar.f97601d, bVar.f97599b, bVar.f97600c, pair2 != null ? pair2.getFirst() : num2, pair2 != null ? pair2.getSecond() : num2));
        }
        return arrayList;
    }

    /* renamed from: a */
    private final List<C25609bk> m104560a(a aVar, List<? extends AbstractC25642cq.a> list, List<C25607bi> list2) {
        String strM104594f;
        List<? extends AbstractC25642cq.a> list3 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list3, 10));
        int i11 = 0;
        for (Object obj : list3) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            AbstractC25642cq.a aVar2 = (AbstractC25642cq.a) obj;
            C25607bi c25607bi = list2.get(i11);
            C25609bk.b bVarMo104850c = aVar2.mo104850c();
            if (aVar2.mo104852e() != 0) {
                AbstractC25593av.b bVarM104588d = aVar.f97594a.mo104578a(aVar2.mo104852e()).m104588d();
                C35645f0.m144273m(bVarM104588d);
                strM104594f = bVarM104588d.m104594f();
            } else {
                strM104594f = list2.get(i11).f97819b;
            }
            arrayList.add(new C25609bk(c25607bi, bVarMo104850c, strM104594f, aVar2.mo104851d()));
            i11 = i12;
        }
        return arrayList;
    }

    /* renamed from: a */
    private final Pair<C25607bi.b, String> m104565a(C25613bo c25613bo, boolean z11) {
        String strM143370r3;
        C25607bi.b bVar = C25607bi.b.UNKNOWN;
        if (!c25613bo.f97856c.isEmpty()) {
            bVar = C25607bi.b.NOT_LEAKING;
            strM143370r3 = C35411r0.m143370r3(c25613bo.f97856c, " and ", null, null, 0, null, null, 62, null);
        } else {
            strM143370r3 = "";
        }
        Set<String> set = c25613bo.f97855b;
        if (!set.isEmpty()) {
            String strM143370r32 = C35411r0.m143370r3(set, " and ", null, null, 0, null, null, 62, null);
            if (bVar != C25607bi.b.NOT_LEAKING) {
                bVar = C25607bi.b.LEAKING;
                strM143370r3 = strM143370r32;
            } else if (z11) {
                bVar = C25607bi.b.LEAKING;
                strM143370r3 = strM143370r32 + ". Conflicts with " + strM143370r3;
            } else {
                strM143370r3 = strM143370r3 + ". Conflicts with " + strM143370r32;
            }
        }
        return C35632j1.m144207a(bVar, strM143370r3);
    }

    /* renamed from: a */
    private final String m104557a(AbstractC25593av abstractC25593av) {
        if (abstractC25593av instanceof AbstractC25593av.b) {
            return ((AbstractC25593av.b) abstractC25593av).m104594f();
        }
        if (abstractC25593av instanceof AbstractC25593av.c) {
            return ((AbstractC25593av.c) abstractC25593av).m104616h();
        }
        if (abstractC25593av instanceof AbstractC25593av.d) {
            return ((AbstractC25593av.d) abstractC25593av).m104625f();
        }
        if (abstractC25593av instanceof AbstractC25593av.e) {
            return ((AbstractC25593av.e) abstractC25593av).m104629g();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: a */
    private final List<C25607bi> m104558a(a aVar, C25640co.b bVar, Set<Long> set) {
        List<AbstractC25642cq> list = bVar.f98041a;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((AbstractC25642cq) it.next()).mo104848a()));
        }
        Set setM143456x = C35427w1.m143456x(set, C35411r0.m143313f6(arrayList));
        ArrayList<C25613bo> arrayList2 = new ArrayList(C35384i0.m142570d0(setM143456x, 10));
        Iterator it2 = setM143456x.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C25613bo(aVar.f97594a.mo104578a(((Number) it2.next()).longValue())));
        }
        Iterator<T> it3 = aVar.f97597d.iterator();
        while (it3.hasNext()) {
            it3.next();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                it4.next();
            }
        }
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
        for (C25613bo c25613bo : arrayList2) {
            Pair<C25607bi.b, String> pairM104565a = m104565a(c25613bo, true);
            C25607bi.b bVarComponent1 = pairM104565a.component1();
            String strComponent2 = pairM104565a.component2();
            int i11 = C25590as.f97617a[bVarComponent1.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    strComponent2 = "This is a leaking object";
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strComponent2 = "This is a leaking object. Conflicts with " + strComponent2;
                }
            }
            arrayList3.add(new b(c25613bo.f97857d, C25607bi.b.LEAKING, strComponent2, c25613bo.f97854a));
        }
        return m104562a(arrayList3, (Map<Long, Pair<Integer, Integer>>) null);
    }

    /* renamed from: a */
    private final void m104566a(e.b bVar, List<AbstractC25642cq> list) {
        for (e eVar : bVar.f97609a.values()) {
            if (eVar instanceof e.b) {
                m104566a((e.b) eVar, list);
            } else if (eVar instanceof e.a) {
                list.add(((e.a) eVar).f97607a);
            }
        }
    }
}
