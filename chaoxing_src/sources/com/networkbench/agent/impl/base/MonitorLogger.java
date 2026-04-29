package com.networkbench.agent.impl.base;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class MonitorLogger implements Logger {

    @NotNull
    public static final MonitorLogger INSTANCE = new MonitorLogger();

    @Override // com.networkbench.agent.impl.base.Logger
    public void addCustomStatEvent(@NotNull String key, @Nullable String str, boolean z11) {
        C35645f0.m144276p(key, "key");
        MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getLogger$koom_monitor_base_release().addCustomStatEvent(key, str, z11);
    }

    @Override // com.networkbench.agent.impl.base.Logger
    public void addExceptionEvent(@NotNull String message, int i11) {
        C35645f0.m144276p(message, "message");
        MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getLogger$koom_monitor_base_release().addExceptionEvent(message, i11);
    }

    private MonitorLogger() {
    }
}
