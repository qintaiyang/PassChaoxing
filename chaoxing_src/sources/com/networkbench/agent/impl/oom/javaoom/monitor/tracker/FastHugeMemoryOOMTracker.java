package com.networkbench.agent.impl.oom.javaoom.monitor.tracker;

import com.networkbench.agent.impl.base.MonitorLog;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.model.SystemInfo;
import com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class FastHugeMemoryOOMTracker extends OOMTracker {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String REASON_HIGH_WATERMARK = "high_watermark";
    private static final String REASON_HUGE_DELTA = "delta";
    private static final String TAG = "OOMMonitor_FastHugeMemoryTracker";
    private String mDumpReason = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker
    @NotNull
    public String reason() {
        return "reason_fast_huge_" + this.mDumpReason;
    }

    @Override // com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker
    public boolean track() {
        SystemInfo systemInfo = SystemInfo.INSTANCE;
        if (systemInfo.getJavaHeap().getRate() > getMonitorConfig().getForceDumpJavaHeapMaxThreshold()) {
            this.mDumpReason = REASON_HIGH_WATERMARK;
            MonitorLog.m117051i(TAG, "[meet condition] fast huge memory allocated detected, high memory watermark, force dump analysis!");
            return true;
        }
        if (systemInfo.getLastJavaHeap().getMax() == 0 || r1.getUsed() - r0.getUsed() <= SizeUnit.C29563KB.INSTANCE.toByte(getMonitorConfig().getForceDumpJavaHeapDeltaThreshold())) {
            return false;
        }
        this.mDumpReason = REASON_HUGE_DELTA;
        MonitorLog.m117051i(TAG, "[meet condition] fast huge memory allocated detected, over the delta threshold!");
        return true;
    }

    @Override // com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker
    public void reset() {
    }
}
