package com.networkbench.agent.impl.kshark;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class FilteringLeakingObjectFinder implements LeakingObjectFinder {
    private final List<LeakingObjectFilter> filters;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface LeakingObjectFilter {
        boolean isLeakingObject(@NotNull HeapObject heapObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilteringLeakingObjectFinder(@NotNull List<? extends LeakingObjectFilter> filters) {
        C35645f0.m144277q(filters, "filters");
        this.filters = filters;
    }

    @Override // com.networkbench.agent.impl.kshark.LeakingObjectFinder
    @NotNull
    public Set<Long> findLeakingObjectIds(@NotNull HeapGraph graph) {
        C35645f0.m144277q(graph, "graph");
        return SequencesKt___SequencesKt.m149347L3(SequencesKt___SequencesKt.m149353N1(SequencesKt___SequencesKt.m149360P0(graph.getObjects(), new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.FilteringLeakingObjectFinder.findLeakingObjectIds.1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                return Boolean.valueOf(invoke2(heapObject));
            }

            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(@NotNull HeapObject heapObject) {
                C35645f0.m144277q(heapObject, "heapObject");
                List list = FilteringLeakingObjectFinder.this.filters;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return false;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((LeakingObjectFilter) it.next()).isLeakingObject(heapObject)) {
                        return true;
                    }
                }
                return false;
            }
        }), new InterfaceC39210l<HeapObject, Long>() { // from class: com.networkbench.agent.impl.kshark.FilteringLeakingObjectFinder.findLeakingObjectIds.2
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ Long invoke(HeapObject heapObject) {
                return Long.valueOf(invoke2(heapObject));
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final long invoke2(@NotNull HeapObject it) {
                C35645f0.m144277q(it, "it");
                return it.getObjectId();
            }
        }));
    }
}
