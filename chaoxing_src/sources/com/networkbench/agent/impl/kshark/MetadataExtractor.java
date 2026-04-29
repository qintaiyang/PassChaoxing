package com.networkbench.agent.impl.kshark;

import java.util.Map;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface MetadataExtractor {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final MetadataExtractor NO_OP = new MetadataExtractor() { // from class: com.networkbench.agent.impl.kshark.MetadataExtractor$Companion$NO_OP$1
            @Override // com.networkbench.agent.impl.kshark.MetadataExtractor
            @NotNull
            public final Map<String, String> extractMetadata(@NotNull HeapGraph it) {
                C35645f0.m144277q(it, "it");
                return C35391k1.m142667z();
            }
        };

        @NotNull
        public final MetadataExtractor getNO_OP() {
            return NO_OP;
        }

        @NotNull
        public final MetadataExtractor invoke(@NotNull final InterfaceC39210l<? super HeapGraph, ? extends Map<String, String>> block) {
            C35645f0.m144277q(block, "block");
            return new MetadataExtractor() { // from class: com.networkbench.agent.impl.kshark.MetadataExtractor$Companion$invoke$1
                @Override // com.networkbench.agent.impl.kshark.MetadataExtractor
                @NotNull
                public Map<String, String> extractMetadata(@NotNull HeapGraph graph) {
                    C35645f0.m144277q(graph, "graph");
                    return (Map) block.invoke(graph);
                }
            };
        }

        private Companion() {
        }
    }

    @NotNull
    Map<String, String> extractMetadata(@NotNull HeapGraph heapGraph);
}
