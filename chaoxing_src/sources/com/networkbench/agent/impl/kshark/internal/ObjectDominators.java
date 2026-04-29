package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.GcRoot;
import com.networkbench.agent.impl.kshark.HeapField;
import com.networkbench.agent.impl.kshark.HeapGraph;
import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.IgnoredReferenceMatcher;
import com.networkbench.agent.impl.kshark.OnAnalysisProgressListener;
import io.noties.markwon.ext.latex.C34207e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35381h0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36700v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ObjectDominators {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DominatorNode {

        @NotNull
        private final List<Long> dominatedObjectIds;
        private final int retainedCount;
        private final int retainedSize;
        private final int shallowSize;

        public DominatorNode(int i11, int i12, int i13, @NotNull List<Long> dominatedObjectIds) {
            C35645f0.m144277q(dominatedObjectIds, "dominatedObjectIds");
            this.shallowSize = i11;
            this.retainedSize = i12;
            this.retainedCount = i13;
            this.dominatedObjectIds = dominatedObjectIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DominatorNode copy$default(DominatorNode dominatorNode, int i11, int i12, int i13, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                i11 = dominatorNode.shallowSize;
            }
            if ((i14 & 2) != 0) {
                i12 = dominatorNode.retainedSize;
            }
            if ((i14 & 4) != 0) {
                i13 = dominatorNode.retainedCount;
            }
            if ((i14 & 8) != 0) {
                list = dominatorNode.dominatedObjectIds;
            }
            return dominatorNode.copy(i11, i12, i13, list);
        }

        public final int component1() {
            return this.shallowSize;
        }

        public final int component2() {
            return this.retainedSize;
        }

        public final int component3() {
            return this.retainedCount;
        }

        @NotNull
        public final List<Long> component4() {
            return this.dominatedObjectIds;
        }

        @NotNull
        public final DominatorNode copy(int i11, int i12, int i13, @NotNull List<Long> dominatedObjectIds) {
            C35645f0.m144277q(dominatedObjectIds, "dominatedObjectIds");
            return new DominatorNode(i11, i12, i13, dominatedObjectIds);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DominatorNode)) {
                return false;
            }
            DominatorNode dominatorNode = (DominatorNode) obj;
            return this.shallowSize == dominatorNode.shallowSize && this.retainedSize == dominatorNode.retainedSize && this.retainedCount == dominatorNode.retainedCount && C35645f0.m144267g(this.dominatedObjectIds, dominatorNode.dominatedObjectIds);
        }

        @NotNull
        public final List<Long> getDominatedObjectIds() {
            return this.dominatedObjectIds;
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

        public int hashCode() {
            int i11 = ((((this.shallowSize * 31) + this.retainedSize) * 31) + this.retainedCount) * 31;
            List<Long> list = this.dominatedObjectIds;
            return i11 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DominatorNode(shallowSize=" + this.shallowSize + ", retainedSize=" + this.retainedSize + ", retainedCount=" + this.retainedCount + ", dominatedObjectIds=" + this.dominatedObjectIds + ")";
        }
    }

    private final Map<Long, DominatorNode> buildDominatorTree(HeapGraph heapGraph, List<IgnoredReferenceMatcher> list) {
        PathFinder pathFinder = new PathFinder(heapGraph, OnAnalysisProgressListener.Companion.getNO_OP(), list);
        final Map<Long, Integer> mapMapNativeSizes = new AndroidNativeSizeMapper(heapGraph).mapNativeSizes();
        final ShallowSizeCalculator shallowSizeCalculator = new ShallowSizeCalculator(heapGraph);
        DominatorTree dominatorTree = pathFinder.findPathsFromGcRoots(C35424v1.m143436k(), true).getDominatorTree();
        if (dominatorTree == null) {
            C35645f0.m144253L();
        }
        return dominatorTree.buildFullDominatorTree(new InterfaceC39210l<Long, Integer>() { // from class: com.networkbench.agent.impl.kshark.internal.ObjectDominators.buildDominatorTree.1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ Integer invoke(Long l11) {
                return Integer.valueOf(invoke(l11.longValue()));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final int invoke(long j11) {
                Integer num = (Integer) mapMapNativeSizes.get(Long.valueOf(j11));
                return (num != null ? num.intValue() : 0) + shallowSizeCalculator.computeShallowSize(j11);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void printTree(StringBuilder sb2, HeapGraph heapGraph, Map<Long, DominatorNode> map, long j11, int i11, int i12, String str, boolean z11, boolean z12) throws IllegalArgumentException {
        String arrayClassName;
        String str2;
        Map<Long, DominatorNode> map2 = map;
        DominatorNode dominatorNode = (DominatorNode) C35391k1.m142618K(map2, Long.valueOf(j11));
        HeapGraph heapGraph2 = heapGraph;
        HeapObject heapObjectFindObjectById = heapGraph2.findObjectById(j11);
        if (heapObjectFindObjectById instanceof HeapObject.HeapClass) {
            arrayClassName = "class " + ((HeapObject.HeapClass) heapObjectFindObjectById).getName();
        } else if (heapObjectFindObjectById instanceof HeapObject.HeapInstance) {
            arrayClassName = ((HeapObject.HeapInstance) heapObjectFindObjectById).getInstanceClassName();
        } else if (heapObjectFindObjectById instanceof HeapObject.HeapObjectArray) {
            arrayClassName = ((HeapObject.HeapObjectArray) heapObjectFindObjectById).getArrayClassName();
        } else {
            if (!(heapObjectFindObjectById instanceof HeapObject.HeapPrimitiveArray)) {
                throw new NoWhenBranchMatchedException();
            }
            arrayClassName = ((HeapObject.HeapPrimitiveArray) heapObjectFindObjectById).getArrayClassName();
        }
        String str3 = i12 == 0 ? "" : z11 ? "╰─" : "├─";
        String str4 = dominatorNode.getRetainedSize() != dominatorNode.getShallowSize() ? dominatorNode.getRetainedSize() + " bytes (" + dominatorNode.getShallowSize() + " self)" : dominatorNode.getShallowSize() + " bytes";
        String str5 = dominatorNode.getRetainedCount() > 1 ? C34207e.f129636e + dominatorNode.getRetainedCount() + " objects" : "";
        if (z12 && (heapObjectFindObjectById instanceof HeapObject.HeapInstance)) {
            HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObjectFindObjectById;
            if (C35645f0.m144267g(heapInstance.getInstanceClassName(), "java.lang.String")) {
                str2 = " \"" + heapInstance.readAsJavaString() + C36700v0.f136558b;
            }
        } else {
            str2 = "";
        }
        sb2.append(str + str3 + arrayClassName + " #" + heapObjectFindObjectById.getObjectIndex() + " Retained: " + str4 + str5 + str2 + '\n');
        String str6 = i12 != 0 ? z11 ? str + "  " : str + "│ " : "";
        List<Long> dominatedObjectIds = dominatorNode.getDominatedObjectIds();
        ArrayList arrayList = new ArrayList();
        for (Object obj : dominatedObjectIds) {
            if (((DominatorNode) C35391k1.m142618K(map2, Long.valueOf(((Number) obj).longValue()))).getRetainedSize() > i11) {
                arrayList.add(obj);
            }
        }
        int i13 = i11;
        int iM142537L = C35381h0.m142537L(dominatorNode.getDominatedObjectIds());
        int i14 = 0;
        for (Object obj2 : arrayList) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C35381h0.m142553b0();
            }
            printTree(sb2, heapGraph2, map2, ((Number) obj2).longValue(), i13, i12 + 1, str6, i14 == iM142537L, z12);
            heapGraph2 = heapGraph;
            map2 = map;
            i13 = i11;
            i14 = i15;
        }
        if (arrayList.size() < dominatorNode.getDominatedObjectIds().size()) {
            sb2.append(str6 + "╰┄\n");
        }
    }

    public static /* synthetic */ String renderDominatorTree$default(ObjectDominators objectDominators, HeapGraph heapGraph, List list, int i11, String str, boolean z11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            str = null;
        }
        return objectDominators.renderDominatorTree(heapGraph, list, i11, str, (i12 & 16) != 0 ? false : z11);
    }

    @NotNull
    public final String renderDominatorTree(@NotNull HeapGraph graph, @NotNull List<IgnoredReferenceMatcher> ignoredRefs, int i11, @Nullable String str, boolean z11) throws IllegalArgumentException {
        Iterable iterableM143431f;
        C35645f0.m144277q(graph, "graph");
        C35645f0.m144277q(ignoredRefs, "ignoredRefs");
        StringBuilder sb2 = new StringBuilder();
        Map<Long, DominatorNode> mapBuildDominatorTree = buildDominatorTree(graph, ignoredRefs);
        DominatorNode dominatorNode = (DominatorNode) C35391k1.m142618K(mapBuildDominatorTree, 0L);
        sb2.append("Total retained: " + dominatorNode.getRetainedSize() + " bytes in " + dominatorNode.getRetainedCount() + " objects. Root dominators: " + dominatorNode.getDominatedObjectIds().size() + "\n\n");
        if (str != null) {
            for (GcRoot gcRoot : graph.getGcRoots()) {
                if ((gcRoot instanceof GcRoot.ThreadObject) && graph.objectExists(gcRoot.getId())) {
                    HeapObject.HeapInstance asInstance = graph.findObjectById(gcRoot.getId()).getAsInstance();
                    if (asInstance == null) {
                        C35645f0.m144253L();
                    }
                    HeapField heapField = asInstance.get("java.lang.Thread", "name");
                    if (heapField == null) {
                        C35645f0.m144253L();
                    }
                    if (C35645f0.m144267g(heapField.getValue().readAsJavaString(), str)) {
                        iterableM143431f = C35421u1.m143431f(Long.valueOf(gcRoot.getId()));
                    }
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        List<Long> dominatedObjectIds = dominatorNode.getDominatedObjectIds();
        ArrayList arrayList = new ArrayList();
        for (Object obj : dominatedObjectIds) {
            if (((DominatorNode) C35391k1.m142618K(mapBuildDominatorTree, Long.valueOf(((Number) obj).longValue()))).getRetainedSize() > i11) {
                arrayList.add(obj);
            }
        }
        iterableM143431f = arrayList;
        Iterator it = iterableM143431f.iterator();
        while (it.hasNext()) {
            printTree(sb2, graph, mapBuildDominatorTree, ((Number) it.next()).longValue(), i11, 0, "", true, z11);
            sb2.append("\n");
        }
        String string = sb2.toString();
        C35645f0.m144268h(string, "stringBuilder.toString()");
        return string;
    }
}
