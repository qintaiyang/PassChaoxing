package com.networkbench.agent.impl.kshark;

import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface LeakingObjectFinder {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public final LeakingObjectFinder invoke(@NotNull final InterfaceC39210l<? super HeapGraph, ? extends Set<Long>> block) {
            C35645f0.m144277q(block, "block");
            return new LeakingObjectFinder() { // from class: com.networkbench.agent.impl.kshark.LeakingObjectFinder$Companion$invoke$1
                @Override // com.networkbench.agent.impl.kshark.LeakingObjectFinder
                @NotNull
                public Set<Long> findLeakingObjectIds(@NotNull HeapGraph graph) {
                    C35645f0.m144277q(graph, "graph");
                    return (Set) block.invoke(graph);
                }
            };
        }

        private Companion() {
        }
    }

    @NotNull
    Set<Long> findLeakingObjectIds(@NotNull HeapGraph heapGraph);
}
