package com.networkbench.agent.impl.kshark;

import java.io.File;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HeapAnalysisFailure extends HeapAnalysis {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = 8483254400637792414L;
    private final long analysisDurationMillis;
    private final long createdAtTimeMillis;
    private final long dumpDurationMillis;

    @NotNull
    private final HeapAnalysisException exception;

    @NotNull
    private final File heapDumpFile;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ HeapAnalysisFailure(File file, long j11, long j12, long j13, HeapAnalysisException heapAnalysisException, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, j11, (i11 & 4) != 0 ? -1L : j12, j13, heapAnalysisException);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeapAnalysisFailure(@NotNull File heapDumpFile, long j11, long j12, long j13, @NotNull HeapAnalysisException exception) {
        super(null);
        C35645f0.m144277q(heapDumpFile, "heapDumpFile");
        C35645f0.m144277q(exception, "exception");
        this.heapDumpFile = heapDumpFile;
        this.createdAtTimeMillis = j11;
        this.dumpDurationMillis = j12;
        this.analysisDurationMillis = j13;
        this.exception = exception;
    }

    public static /* synthetic */ HeapAnalysisFailure copy$default(HeapAnalysisFailure heapAnalysisFailure, File file, long j11, long j12, long j13, HeapAnalysisException heapAnalysisException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            file = heapAnalysisFailure.getHeapDumpFile();
        }
        if ((i11 & 2) != 0) {
            j11 = heapAnalysisFailure.getCreatedAtTimeMillis();
        }
        if ((i11 & 4) != 0) {
            j12 = heapAnalysisFailure.getDumpDurationMillis();
        }
        if ((i11 & 8) != 0) {
            j13 = heapAnalysisFailure.getAnalysisDurationMillis();
        }
        if ((i11 & 16) != 0) {
            heapAnalysisException = heapAnalysisFailure.exception;
        }
        HeapAnalysisException heapAnalysisException2 = heapAnalysisException;
        long j14 = j13;
        return heapAnalysisFailure.copy(file, j11, j12, j14, heapAnalysisException2);
    }

    @NotNull
    public final HeapAnalysisException component5() {
        return this.exception;
    }

    @NotNull
    public final HeapAnalysisFailure copy(@NotNull File heapDumpFile, long j11, long j12, long j13, @NotNull HeapAnalysisException exception) {
        C35645f0.m144277q(heapDumpFile, "heapDumpFile");
        C35645f0.m144277q(exception, "exception");
        return new HeapAnalysisFailure(heapDumpFile, j11, j12, j13, exception);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeapAnalysisFailure)) {
            return false;
        }
        HeapAnalysisFailure heapAnalysisFailure = (HeapAnalysisFailure) obj;
        return C35645f0.m144267g(getHeapDumpFile(), heapAnalysisFailure.getHeapDumpFile()) && getCreatedAtTimeMillis() == heapAnalysisFailure.getCreatedAtTimeMillis() && getDumpDurationMillis() == heapAnalysisFailure.getDumpDurationMillis() && getAnalysisDurationMillis() == heapAnalysisFailure.getAnalysisDurationMillis() && C35645f0.m144267g(this.exception, heapAnalysisFailure.exception);
    }

    @Override // com.networkbench.agent.impl.kshark.HeapAnalysis
    public long getAnalysisDurationMillis() {
        return this.analysisDurationMillis;
    }

    @Override // com.networkbench.agent.impl.kshark.HeapAnalysis
    public long getCreatedAtTimeMillis() {
        return this.createdAtTimeMillis;
    }

    @Override // com.networkbench.agent.impl.kshark.HeapAnalysis
    public long getDumpDurationMillis() {
        return this.dumpDurationMillis;
    }

    @NotNull
    public final HeapAnalysisException getException() {
        return this.exception;
    }

    @Override // com.networkbench.agent.impl.kshark.HeapAnalysis
    @NotNull
    public File getHeapDumpFile() {
        return this.heapDumpFile;
    }

    @NotNull
    public String toString() {
        return "====================================\nHEAP ANALYSIS FAILED\n\nYou can report this failure at https://github.com/square/leakcanary/issues\nPlease provide the stacktrace, metadata and the heap dump file.\n====================================\nSTACKTRACE\n\n" + this.exception + "====================================\nMETADATA\n\nBuild.VERSION.SDK_INT: " + HeapAnalysisKt.androidSdkInt() + "\nBuild.MANUFACTURER: " + HeapAnalysisKt.androidManufacturer() + "\nLeakCanary version: " + HeapAnalysisKt.leakCanaryVersion() + "\nAnalysis duration: " + getAnalysisDurationMillis() + " ms\nHeap dump file path: " + getHeapDumpFile().getAbsolutePath() + "\nHeap dump timestamp: " + getCreatedAtTimeMillis() + "\n====================================";
    }

    @NotNull
    public final File component1() {
        return getHeapDumpFile();
    }

    public final long component2() {
        return getCreatedAtTimeMillis();
    }

    public final long component3() {
        return getDumpDurationMillis();
    }

    public final long component4() {
        return getAnalysisDurationMillis();
    }

    public int hashCode() {
        int iHashCode;
        File heapDumpFile = getHeapDumpFile();
        int iHashCode2 = 0;
        if (heapDumpFile != null) {
            iHashCode = heapDumpFile.hashCode();
        } else {
            iHashCode = 0;
        }
        long createdAtTimeMillis = getCreatedAtTimeMillis();
        int i11 = ((iHashCode * 31) + ((int) (createdAtTimeMillis ^ (createdAtTimeMillis >>> 32)))) * 31;
        long dumpDurationMillis = getDumpDurationMillis();
        int i12 = (i11 + ((int) (dumpDurationMillis ^ (dumpDurationMillis >>> 32)))) * 31;
        long analysisDurationMillis = getAnalysisDurationMillis();
        int i13 = (i12 + ((int) (analysisDurationMillis ^ (analysisDurationMillis >>> 32)))) * 31;
        HeapAnalysisException heapAnalysisException = this.exception;
        if (heapAnalysisException != null) {
            iHashCode2 = heapAnalysisException.hashCode();
        }
        return i13 + iHashCode2;
    }
}
