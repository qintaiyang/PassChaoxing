package com.networkbench.agent.impl.oom.javaoom.monitor.tracker;

import com.networkbench.agent.impl.base.Monitor;
import com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitorConfig;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class OOMTracker extends Monitor<OOMMonitorConfig> {
    @NotNull
    public abstract String reason();

    public abstract void reset();

    public abstract boolean track();
}
