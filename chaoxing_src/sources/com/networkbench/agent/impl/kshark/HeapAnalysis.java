package com.networkbench.agent.impl.kshark;

import java.io.File;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class HeapAnalysis implements Serializable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final long DUMP_DURATION_UNKNOWN = -1;
    private static final long serialVersionUID = -8657286725869987172L;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private HeapAnalysis() {
    }

    public abstract long getAnalysisDurationMillis();

    public abstract long getCreatedAtTimeMillis();

    public abstract long getDumpDurationMillis();

    @NotNull
    public abstract File getHeapDumpFile();

    public /* synthetic */ HeapAnalysis(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
