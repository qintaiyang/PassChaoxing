package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.OnAnalysisProgressListener;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface OnAnalysisProgressListener {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final OnAnalysisProgressListener NO_OP = new OnAnalysisProgressListener() { // from class: com.networkbench.agent.impl.kshark.OnAnalysisProgressListener$Companion$NO_OP$1
            @Override // com.networkbench.agent.impl.kshark.OnAnalysisProgressListener
            public final void onAnalysisProgress(@NotNull OnAnalysisProgressListener.Step it) {
                C35645f0.m144277q(it, "it");
            }
        };

        @NotNull
        public final OnAnalysisProgressListener getNO_OP() {
            return NO_OP;
        }

        @NotNull
        public final OnAnalysisProgressListener invoke(@NotNull final InterfaceC39210l<? super Step, C35487h2> block) {
            C35645f0.m144277q(block, "block");
            return new OnAnalysisProgressListener() { // from class: com.networkbench.agent.impl.kshark.OnAnalysisProgressListener$Companion$invoke$1
                @Override // com.networkbench.agent.impl.kshark.OnAnalysisProgressListener
                public void onAnalysisProgress(@NotNull OnAnalysisProgressListener.Step step) {
                    C35645f0.m144277q(step, "step");
                    block.invoke(step);
                }
            };
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Step {
        PARSING_HEAP_DUMP,
        EXTRACTING_METADATA,
        FINDING_RETAINED_OBJECTS,
        FINDING_PATHS_TO_RETAINED_OBJECTS,
        FINDING_DOMINATORS,
        INSPECTING_OBJECTS,
        COMPUTING_NATIVE_RETAINED_SIZE,
        COMPUTING_RETAINED_SIZE,
        BUILDING_LEAK_TRACES,
        REPORTING_HEAP_ANALYSIS
    }

    void onAnalysisProgress(@NotNull Step step);
}
