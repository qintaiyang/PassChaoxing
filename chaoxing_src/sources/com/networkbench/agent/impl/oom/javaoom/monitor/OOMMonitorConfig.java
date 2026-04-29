package com.networkbench.agent.impl.oom.javaoom.monitor;

import android.os.Build;
import com.networkbench.agent.impl.base.MonitorBuildConfig;
import com.networkbench.agent.impl.base.MonitorConfig;
import com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class OOMMonitorConfig extends MonitorConfig<OOMMonitor> {
    private final int analysisMaxTimesPerVersion;
    private final int analysisPeriodPerVersion;
    private final float deviceMemoryThreshold;
    private final boolean enableHprofDumpAnalysis;
    private final int fdThreshold;
    private final int forceDumpJavaHeapDeltaThreshold;
    private final float forceDumpJavaHeapMaxThreshold;
    private final float heapThreshold;

    @Nullable
    private final OOMHprofUploader hprofUploader;
    private final long loopInterval;
    private final int maxOverThresholdCount;

    @Nullable
    private final OOMReportUploader reportUploader;
    private final int threadThreshold;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder implements MonitorConfig.Builder<OOMMonitorConfig> {

        @NotNull
        public static final Companion Companion = new Companion(null);
        private static final InterfaceC35477f0 DEFAULT_HEAP_THRESHOLD$delegate = C35485h0.m143661c(new InterfaceC39199a<Float>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitorConfig$Builder$Companion$DEFAULT_HEAP_THRESHOLD$2
            @Override // q50.InterfaceC39199a
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final float invoke2() {
                float mb2 = SizeUnit.BYTE.INSTANCE.toMB(Runtime.getRuntime().maxMemory());
                if (mb2 >= 502) {
                    return 0.8f;
                }
                return mb2 >= ((float) 246) ? 0.85f : 0.9f;
            }
        });
        private static final InterfaceC35477f0 DEFAULT_THREAD_THRESHOLD$delegate = C35485h0.m143661c(new InterfaceC39199a<Integer>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitorConfig$Builder$Companion$DEFAULT_THREAD_THRESHOLD$2
            @Override // q50.InterfaceC39199a
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                return (!C35645f0.m144267g(MonitorBuildConfig.getROM(), "EMUI") || Build.VERSION.SDK_INT > 26) ? 750 : 450;
            }
        });
        private Float mHeapThreshold;
        private OOMHprofUploader mHprofUploader;
        private OOMReportUploader mReportUploader;
        private Integer mThreadThreshold;
        private int mAnalysisMaxTimesPerVersion = 5;
        private int mAnalysisPeriodPerVersion = 1296000000;
        private int mVssSizeThreshold = 3650000;
        private int mFdThreshold = 1000;
        private float mDeviceMemoryThreshold = 0.05f;
        private float mForceDumpJavaHeapMaxThreshold = 0.9f;
        private int mForceDumpJavaHeapDeltaThreshold = 350000;
        private int mMaxOverThresholdCount = 3;
        private long mLoopInterval = 15000;
        private boolean mEnableHprofDumpAnalysis = true;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final float getDEFAULT_HEAP_THRESHOLD() {
                InterfaceC35477f0 interfaceC35477f0 = Builder.DEFAULT_HEAP_THRESHOLD$delegate;
                Companion companion = Builder.Companion;
                return ((Number) interfaceC35477f0.getValue()).floatValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int getDEFAULT_THREAD_THRESHOLD() {
                InterfaceC35477f0 interfaceC35477f0 = Builder.DEFAULT_THREAD_THRESHOLD$delegate;
                Companion companion = Builder.Companion;
                return ((Number) interfaceC35477f0.getValue()).intValue();
            }
        }

        @Override // com.networkbench.agent.impl.base.MonitorConfig.Builder
        @NotNull
        public OOMMonitorConfig build() {
            int i11 = this.mAnalysisMaxTimesPerVersion;
            int i12 = this.mAnalysisPeriodPerVersion;
            Float f11 = this.mHeapThreshold;
            float fFloatValue = f11 != null ? f11.floatValue() : Companion.getDEFAULT_HEAP_THRESHOLD();
            int i13 = this.mFdThreshold;
            Integer num = this.mThreadThreshold;
            return new OOMMonitorConfig(i11, i12, fFloatValue, i13, num != null ? num.intValue() : Companion.getDEFAULT_THREAD_THRESHOLD(), this.mDeviceMemoryThreshold, this.mMaxOverThresholdCount, this.mForceDumpJavaHeapMaxThreshold, this.mForceDumpJavaHeapDeltaThreshold, this.mLoopInterval, this.mEnableHprofDumpAnalysis, this.mHprofUploader, this.mReportUploader);
        }

        @NotNull
        public final Builder setAnalysisMaxTimesPerVersion(int i11) {
            this.mAnalysisMaxTimesPerVersion = i11;
            return this;
        }

        @NotNull
        public final Builder setAnalysisPeriodPerVersion(int i11) {
            this.mAnalysisPeriodPerVersion = i11;
            return this;
        }

        @NotNull
        public final Builder setDeviceMemoryThreshold(float f11) {
            this.mDeviceMemoryThreshold = f11;
            return this;
        }

        @NotNull
        public final Builder setEnableHprofDumpAnalysis(boolean z11) {
            this.mEnableHprofDumpAnalysis = z11;
            return this;
        }

        @NotNull
        public final Builder setFdThreshold(int i11) {
            this.mFdThreshold = i11;
            return this;
        }

        @NotNull
        public final Builder setForceDumpJavaHeapDeltaThreshold(int i11) {
            this.mForceDumpJavaHeapDeltaThreshold = i11;
            return this;
        }

        @NotNull
        public final Builder setForceDumpJavaHeapMaxThreshold(float f11) {
            this.mForceDumpJavaHeapMaxThreshold = f11;
            return this;
        }

        @NotNull
        public final Builder setHprofUploader(@NotNull OOMHprofUploader hprofUploader) {
            C35645f0.m144276p(hprofUploader, "hprofUploader");
            this.mHprofUploader = hprofUploader;
            return this;
        }

        @NotNull
        public final Builder setLoopInterval(long j11) {
            this.mLoopInterval = j11;
            return this;
        }

        @NotNull
        public final Builder setMaxOverThresholdCount(int i11) {
            this.mMaxOverThresholdCount = i11;
            return this;
        }

        @NotNull
        public final Builder setReportUploader(@NotNull OOMReportUploader reportUploader) {
            C35645f0.m144276p(reportUploader, "reportUploader");
            this.mReportUploader = reportUploader;
            return this;
        }

        @NotNull
        public final Builder setVssSizeThreshold(int i11) {
            this.mVssSizeThreshold = i11;
            return this;
        }

        @NotNull
        public final Builder setHeapThreshold(float f11) {
            this.mHeapThreshold = Float.valueOf(f11);
            return this;
        }

        @NotNull
        public final Builder setThreadThreshold(int i11) {
            this.mThreadThreshold = Integer.valueOf(i11);
            return this;
        }
    }

    public final int getAnalysisMaxTimesPerVersion() {
        return this.analysisMaxTimesPerVersion;
    }

    public final int getAnalysisPeriodPerVersion() {
        return this.analysisPeriodPerVersion;
    }

    public final float getDeviceMemoryThreshold() {
        return this.deviceMemoryThreshold;
    }

    public final boolean getEnableHprofDumpAnalysis() {
        return this.enableHprofDumpAnalysis;
    }

    public final int getFdThreshold() {
        return this.fdThreshold;
    }

    public final int getForceDumpJavaHeapDeltaThreshold() {
        return this.forceDumpJavaHeapDeltaThreshold;
    }

    public final float getForceDumpJavaHeapMaxThreshold() {
        return this.forceDumpJavaHeapMaxThreshold;
    }

    public final float getHeapThreshold() {
        return this.heapThreshold;
    }

    @Nullable
    public final OOMHprofUploader getHprofUploader() {
        return this.hprofUploader;
    }

    public final long getLoopInterval() {
        return this.loopInterval;
    }

    public final int getMaxOverThresholdCount() {
        return this.maxOverThresholdCount;
    }

    @Nullable
    public final OOMReportUploader getReportUploader() {
        return this.reportUploader;
    }

    public final int getThreadThreshold() {
        return this.threadThreshold;
    }

    public OOMMonitorConfig(int i11, int i12, float f11, int i13, int i14, float f12, int i15, float f13, int i16, long j11, boolean z11, @Nullable OOMHprofUploader oOMHprofUploader, @Nullable OOMReportUploader oOMReportUploader) {
        this.analysisMaxTimesPerVersion = i11;
        this.analysisPeriodPerVersion = i12;
        this.heapThreshold = f11;
        this.fdThreshold = i13;
        this.threadThreshold = i14;
        this.deviceMemoryThreshold = f12;
        this.maxOverThresholdCount = i15;
        this.forceDumpJavaHeapMaxThreshold = f13;
        this.forceDumpJavaHeapDeltaThreshold = i16;
        this.loopInterval = j11;
        this.enableHprofDumpAnalysis = z11;
        this.hprofUploader = oOMHprofUploader;
        this.reportUploader = oOMReportUploader;
    }
}
