package com.networkbench.agent.impl.kshark.internal;

import c50.C3132g;
import com.networkbench.agent.impl.kshark.internal.DominatorTree;
import com.networkbench.agent.impl.kshark.internal.ObjectDominators;
import com.networkbench.agent.impl.kshark.internal.hppc.LongLongScatterMap;
import com.networkbench.agent.impl.kshark.internal.hppc.LongScatterSet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35393l0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class DominatorTree {
    private final LongLongScatterMap dominated;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MutableDominatorNode {

        @NotNull
        private final List<Long> dominated = new ArrayList();
        private int retainedCount;
        private int retainedSize;
        private int shallowSize;

        @NotNull
        public final List<Long> getDominated() {
            return this.dominated;
        }

        public final int getRetainedCount() {
            return this.retainedCount;
        }

        public final int getRetainedSize() {
            return this.retainedSize;
        }

        public final int getShallowSize() {
            return this.shallowSize;
        }

        public final void setRetainedCount(int i11) {
            this.retainedCount = i11;
        }

        public final void setRetainedSize(int i11) {
            this.retainedSize = i11;
        }

        public final void setShallowSize(int i11) {
            this.shallowSize = i11;
        }
    }

    public DominatorTree() {
        this(0, 1, null);
    }

    @NotNull
    public final Map<Long, Pair<Integer, Integer>> computeRetainedSizes(@NotNull Set<Long> retainedObjectIds, @NotNull final InterfaceC39210l<? super Long, Integer> computeSize) {
        C35645f0.m144277q(retainedObjectIds, "retainedObjectIds");
        C35645f0.m144277q(computeSize, "computeSize");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = retainedObjectIds.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(Long.valueOf(((Number) it.next()).longValue()), C35632j1.m144207a(0, 0));
        }
        this.dominated.forEach(new LongLongScatterMap.ForEachCallback() { // from class: com.networkbench.agent.impl.kshark.internal.DominatorTree.computeRetainedSizes.2
            @Override // com.networkbench.agent.impl.kshark.internal.hppc.LongLongScatterMap.ForEachCallback
            public void onEntry(long j11, long j12) {
                int iIntValue;
                Pair pair = (Pair) linkedHashMap.get(Long.valueOf(j11));
                if (pair != null) {
                    int iIntValue2 = ((Number) pair.component1()).intValue();
                    int iIntValue3 = ((Number) pair.component2()).intValue();
                    iIntValue = ((Number) computeSize.invoke(Long.valueOf(j11))).intValue();
                    linkedHashMap.put(Long.valueOf(j11), C35632j1.m144207a(Integer.valueOf(iIntValue2 + iIntValue), Integer.valueOf(iIntValue3 + 1)));
                } else {
                    iIntValue = -1;
                }
                if (j12 != 0) {
                    List listM142546U = C35381h0.m142546U(Long.valueOf(j11));
                    while (j12 != 0) {
                        if (linkedHashMap.containsKey(Long.valueOf(j12))) {
                            Iterator it2 = listM142546U.iterator();
                            while (it2.hasNext()) {
                                DominatorTree.this.dominated.set(((Number) it2.next()).longValue(), j12);
                            }
                            if (iIntValue == -1) {
                                iIntValue = ((Number) computeSize.invoke(Long.valueOf(j11))).intValue();
                            }
                            Pair pair2 = (Pair) C35391k1.m142618K(linkedHashMap, Long.valueOf(j12));
                            linkedHashMap.put(Long.valueOf(j12), C35632j1.m144207a(Integer.valueOf(((Number) pair2.component1()).intValue() + iIntValue), Integer.valueOf(((Number) pair2.component2()).intValue() + 1)));
                            listM142546U.clear();
                        } else {
                            listM142546U.add(Long.valueOf(j12));
                        }
                        j12 = DominatorTree.this.dominated.get(j12);
                    }
                    Iterator it3 = listM142546U.iterator();
                    while (it3.hasNext()) {
                        DominatorTree.this.dominated.set(((Number) it3.next()).longValue(), 0L);
                    }
                }
            }
        });
        this.dominated.release();
        return linkedHashMap;
    }

    public DominatorTree(int i11) {
        this.dominated = new LongLongScatterMap(i11);
    }

    @NotNull
    public final Map<Long, ObjectDominators.DominatorNode> buildFullDominatorTree(@NotNull final InterfaceC39210l<? super Long, Integer> computeSize) {
        C35645f0.m144277q(computeSize, "computeSize");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.dominated.forEach(new LongLongScatterMap.ForEachCallback() { // from class: com.networkbench.agent.impl.kshark.internal.DominatorTree.buildFullDominatorTree.1
            @Override // com.networkbench.agent.impl.kshark.internal.hppc.LongLongScatterMap.ForEachCallback
            public void onEntry(long j11, long j12) {
                Map map = linkedHashMap;
                Long lValueOf = Long.valueOf(j11);
                if (map.get(lValueOf) == null) {
                    map.put(lValueOf, new MutableDominatorNode());
                }
                Map map2 = linkedHashMap;
                Long lValueOf2 = Long.valueOf(j12);
                Object mutableDominatorNode = map2.get(lValueOf2);
                if (mutableDominatorNode == null) {
                    mutableDominatorNode = new MutableDominatorNode();
                    map2.put(lValueOf2, mutableDominatorNode);
                }
                ((MutableDominatorNode) mutableDominatorNode).getDominated().add(Long.valueOf(j11));
            }
        });
        Map<Long, Pair<Integer, Integer>> mapComputeRetainedSizes = computeRetainedSizes(C35427w1.m143457y(C35411r0.m143313f6(linkedHashMap.keySet()), 0L), new InterfaceC39210l<Long, Integer>() { // from class: com.networkbench.agent.impl.kshark.internal.DominatorTree$buildFullDominatorTree$retainedSizes$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ Integer invoke(Long l11) {
                return Integer.valueOf(invoke(l11.longValue()));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final int invoke(long j11) {
                int iIntValue = ((Number) computeSize.invoke(Long.valueOf(j11))).intValue();
                ((DominatorTree.MutableDominatorNode) C35391k1.m142618K(linkedHashMap, Long.valueOf(j11))).setShallowSize(iIntValue);
                return iIntValue;
            }
        });
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            MutableDominatorNode mutableDominatorNode = (MutableDominatorNode) entry.getValue();
            if (jLongValue != 0) {
                Pair pair = (Pair) C35391k1.m142618K(mapComputeRetainedSizes, Long.valueOf(jLongValue));
                int iIntValue = ((Number) pair.component1()).intValue();
                int iIntValue2 = ((Number) pair.component2()).intValue();
                mutableDominatorNode.setRetainedSize(iIntValue);
                mutableDominatorNode.setRetainedCount(iIntValue2);
            }
        }
        MutableDominatorNode mutableDominatorNode2 = (MutableDominatorNode) C35391k1.m142618K(linkedHashMap, 0L);
        List<Long> dominated = mutableDominatorNode2.getDominated();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(dominated, 10));
        Iterator<T> it = dominated.iterator();
        while (it.hasNext()) {
            Object obj = linkedHashMap.get(Long.valueOf(((Number) it.next()).longValue()));
            if (obj == null) {
                C35645f0.m144253L();
            }
            arrayList.add(Integer.valueOf(((MutableDominatorNode) obj).getRetainedSize()));
        }
        mutableDominatorNode2.setRetainedSize(C35411r0.m143193H5(arrayList));
        List<Long> dominated2 = mutableDominatorNode2.getDominated();
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(dominated2, 10));
        Iterator<T> it2 = dominated2.iterator();
        while (it2.hasNext()) {
            Object obj2 = linkedHashMap.get(Long.valueOf(((Number) it2.next()).longValue()));
            if (obj2 == null) {
                C35645f0.m144253L();
            }
            arrayList2.add(Integer.valueOf(((MutableDominatorNode) obj2).getRetainedCount()));
        }
        mutableDominatorNode2.setRetainedCount(C35411r0.m143193H5(arrayList2));
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            List<Long> dominated3 = ((MutableDominatorNode) it3.next()).getDominated();
            if (dominated3.size() > 1) {
                C35393l0.m142678r0(dominated3, new Comparator<T>() { // from class: com.networkbench.agent.impl.kshark.internal.DominatorTree$buildFullDominatorTree$$inlined$forEach$lambda$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t11, T t12) {
                        return C3132g.m5184l(Integer.valueOf(-((DominatorTree.MutableDominatorNode) C35391k1.m142618K(linkedHashMap, Long.valueOf(((Number) t11).longValue()))).getRetainedSize()), Integer.valueOf(-((DominatorTree.MutableDominatorNode) C35391k1.m142618K(linkedHashMap, Long.valueOf(((Number) t12).longValue()))).getRetainedSize()));
                    }
                });
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C35388j1.m142584j(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            MutableDominatorNode mutableDominatorNode3 = (MutableDominatorNode) entry2.getValue();
            linkedHashMap2.put(key, new ObjectDominators.DominatorNode(mutableDominatorNode3.getShallowSize(), mutableDominatorNode3.getRetainedSize(), mutableDominatorNode3.getRetainedCount(), mutableDominatorNode3.getDominated()));
        }
        return linkedHashMap2;
    }

    public final boolean updateDominated(long j11, long j12) {
        int slot = this.dominated.getSlot(j11);
        boolean z11 = slot != -1;
        if (z11) {
            long j13 = 0;
            if (j12 != 0) {
                long slotValue = this.dominated.getSlotValue(slot);
                if (slotValue != 0) {
                    LongScatterSet longScatterSet = new LongScatterSet(0, 1, null);
                    long slotValue2 = slotValue;
                    while (slotValue2 != j13) {
                        longScatterSet.add(slotValue2);
                        long j14 = j13;
                        int slot2 = this.dominated.getSlot(slotValue2);
                        if (slot2 == -1) {
                            throw new IllegalStateException("Did not find dominator for " + slotValue2 + " when going through the dominator chain for " + slotValue + ": " + longScatterSet);
                        }
                        slotValue2 = this.dominated.getSlotValue(slot2);
                        j13 = j14;
                    }
                    long j15 = j13;
                    long slotValue3 = j12;
                    while (slotValue3 != j15 && !longScatterSet.contains(slotValue3)) {
                        int slot3 = this.dominated.getSlot(slotValue3);
                        if (slot3 == -1) {
                            throw new IllegalStateException("Did not find dominator for " + slotValue3 + " when going through the dominator chain for " + j12);
                        }
                        slotValue3 = this.dominated.getSlotValue(slot3);
                    }
                    this.dominated.set(j11, slotValue3);
                }
                return z11;
            }
        }
        this.dominated.set(j11, j12);
        return z11;
    }

    public final boolean updateDominatedAsRoot(long j11) {
        return updateDominated(j11, 0L);
    }

    public /* synthetic */ DominatorTree(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 4 : i11);
    }
}
