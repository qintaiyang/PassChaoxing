package com.efs.sdk.memleaksdk.monitor;

import android.os.Build;
import com.efs.sdk.memleaksdk.monitor.internal.C25580ai;
import java.util.Locale;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UMonitorConfigJava {
    private int analysisMaxTimesPerVersion;
    private int analysisPeriodPerVersion;
    private boolean debugMode;
    private float deviceMemoryThreshold;
    private boolean enableHprofDumpAnalysis;
    private int fdThreshold;
    private int forceDumpJavaHeapDeltaThreshold;
    private float forceDumpJavaHeapMaxThreshold;
    private float heapThreshold;
    private long loopInterval;
    private int maxOverThresholdCount;
    private UMonitorReporter reporter;
    private int threadThreshold;

    public static class Builder {
        private UMonitorReporter reporter;
        private int analysisMaxTimesPerVersion = 5;
        private int analysisPeriodPerVersion = 1296000000;
        private int maxOverThresholdCount = 3;
        private Float heapThreshold = null;
        private int fdThreshold = 1000;
        private Integer threadThreshold = null;
        private float deviceMemoryThreshold = 0.05f;
        private float forceDumpJavaHeapMaxThreshold = 0.9f;
        private int forceDumpJavaHeapDeltaThreshold = 358400;
        private long loopInterval = 15000;
        private boolean enableHprofDumpAnalysis = true;
        private boolean debugMode = true;

        public UMonitorConfigJava build() {
            if (this.heapThreshold == null) {
                float fMo104464b = C25580ai.f97416a.mo104464b(Runtime.getRuntime().maxMemory());
                if (fMo104464b >= 502.0f) {
                    this.heapThreshold = Float.valueOf(0.8f);
                } else if (fMo104464b >= 246.0f) {
                    this.heapThreshold = Float.valueOf(0.85f);
                } else {
                    this.heapThreshold = Float.valueOf(0.9f);
                }
            }
            if (this.threadThreshold == null) {
                String upperCase = Build.MANUFACTURER.toUpperCase(Locale.US);
                if (("HUAWEI".equals(upperCase) || "EMUI".equals(upperCase)) && Build.VERSION.SDK_INT <= 26) {
                    this.threadThreshold = 450;
                } else {
                    this.threadThreshold = 750;
                }
            }
            UMonitorConfigJava uMonitorConfigJava = new UMonitorConfigJava();
            uMonitorConfigJava.analysisMaxTimesPerVersion = this.analysisMaxTimesPerVersion;
            uMonitorConfigJava.analysisPeriodPerVersion = this.analysisPeriodPerVersion;
            uMonitorConfigJava.heapThreshold = this.heapThreshold.floatValue();
            uMonitorConfigJava.fdThreshold = this.fdThreshold;
            uMonitorConfigJava.threadThreshold = this.threadThreshold.intValue();
            uMonitorConfigJava.deviceMemoryThreshold = this.deviceMemoryThreshold;
            uMonitorConfigJava.maxOverThresholdCount = this.maxOverThresholdCount;
            uMonitorConfigJava.forceDumpJavaHeapMaxThreshold = this.forceDumpJavaHeapMaxThreshold;
            uMonitorConfigJava.forceDumpJavaHeapDeltaThreshold = this.forceDumpJavaHeapDeltaThreshold;
            uMonitorConfigJava.loopInterval = this.loopInterval;
            uMonitorConfigJava.enableHprofDumpAnalysis = this.enableHprofDumpAnalysis;
            uMonitorConfigJava.reporter = this.reporter;
            uMonitorConfigJava.debugMode = this.debugMode;
            return uMonitorConfigJava;
        }

        public Builder setAnalysisMaxTimesPerVersion(int i11) {
            this.analysisMaxTimesPerVersion = i11;
            return this;
        }

        public Builder setAnalysisPeriodPerVersion(int i11) {
            this.analysisPeriodPerVersion = i11;
            return this;
        }

        public Builder setDebugMode(boolean z11) {
            this.debugMode = z11;
            return this;
        }

        public Builder setDeviceMemoryThreshold(float f11) {
            this.deviceMemoryThreshold = f11;
            return this;
        }

        public Builder setEnableHprofDumpAnalysis(boolean z11) {
            this.enableHprofDumpAnalysis = z11;
            return this;
        }

        public Builder setFdThreshold(int i11) {
            this.fdThreshold = i11;
            return this;
        }

        public Builder setForceDumpJavaHeapDeltaThreshold(int i11) {
            this.forceDumpJavaHeapDeltaThreshold = i11;
            return this;
        }

        public Builder setForceDumpJavaHeapMaxThreshold(float f11) {
            this.forceDumpJavaHeapMaxThreshold = f11;
            return this;
        }

        public Builder setLoopInterval(long j11) {
            this.loopInterval = j11;
            return this;
        }

        public Builder setMaxOverThresholdCount(int i11) {
            this.maxOverThresholdCount = i11;
            return this;
        }

        public Builder setReporter(UMonitorReporter uMonitorReporter) {
            this.reporter = uMonitorReporter;
            return this;
        }

        public Builder setHeapThreshold(float f11) {
            this.heapThreshold = Float.valueOf(f11);
            return this;
        }

        public Builder setThreadThreshold(int i11) {
            this.threadThreshold = Integer.valueOf(i11);
            return this;
        }
    }

    private UMonitorConfigJava() {
    }

    public int getAnalysisMaxTimesPerVersion() {
        return this.analysisMaxTimesPerVersion;
    }

    public int getAnalysisPeriodPerVersion() {
        return this.analysisPeriodPerVersion;
    }

    public float getDeviceMemoryThreshold() {
        return this.deviceMemoryThreshold;
    }

    public boolean getEnableHprofDumpAnalysis() {
        return this.enableHprofDumpAnalysis;
    }

    public int getFdThreshold() {
        return this.fdThreshold;
    }

    public int getForceDumpJavaHeapDeltaThreshold() {
        return this.forceDumpJavaHeapDeltaThreshold;
    }

    public float getForceDumpJavaHeapMaxThreshold() {
        return this.forceDumpJavaHeapMaxThreshold;
    }

    public float getHeapThreshold() {
        return this.heapThreshold;
    }

    public long getLoopInterval() {
        return this.loopInterval;
    }

    public int getMaxOverThresholdCount() {
        return this.maxOverThresholdCount;
    }

    public UMonitorReporter getReporter() {
        return this.reporter;
    }

    public int getThreadThreshold() {
        return this.threadThreshold;
    }

    public boolean isDebugMode() {
        return this.debugMode;
    }
}
