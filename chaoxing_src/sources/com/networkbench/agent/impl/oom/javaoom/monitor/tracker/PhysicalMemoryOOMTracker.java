package com.networkbench.agent.impl.oom.javaoom.monitor.tracker;

import com.networkbench.agent.impl.base.MonitorLog;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.model.SystemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class PhysicalMemoryOOMTracker extends OOMTracker {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "OOMMonitor_PhysicalMemoryTracker";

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
        return "reason_lmk_oom";
    }

    @Override // com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker
    public boolean track() {
        SystemInfo.MemInfo memInfo = SystemInfo.INSTANCE.getMemInfo();
        if (memInfo.getRate() < getMonitorConfig().getDeviceMemoryThreshold()) {
            MonitorLog.m117049e(TAG, "oom meminfo.rate < " + (getMonitorConfig().getDeviceMemoryThreshold() * 100) + '%');
            return false;
        }
        if (memInfo.getRate() < 0.1f) {
            MonitorLog.m117051i(TAG, "oom meminfo.rate < 10.0%");
            return false;
        }
        if (memInfo.getRate() < 0.15f) {
            MonitorLog.m117051i(TAG, "oom meminfo.rate < 15.0%");
            return false;
        }
        if (memInfo.getRate() < 0.2f) {
            MonitorLog.m117051i(TAG, "oom meminfo.rate < 20.0%");
            return false;
        }
        if (memInfo.getRate() >= 0.3f) {
            return false;
        }
        MonitorLog.m117051i(TAG, "oom meminfo.rate < 30.0%");
        return false;
    }

    @Override // com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker
    public void reset() {
    }
}
