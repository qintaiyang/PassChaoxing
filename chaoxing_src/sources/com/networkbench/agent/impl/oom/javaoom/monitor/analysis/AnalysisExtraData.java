package com.networkbench.agent.impl.oom.javaoom.monitor.analysis;

import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AnalysisExtraData {

    @Nullable
    private String currentPage;

    @Nullable
    private String reason;

    @Nullable
    private String usageSeconds;

    @Nullable
    public final String getCurrentPage() {
        return this.currentPage;
    }

    @Nullable
    public final String getReason() {
        return this.reason;
    }

    @Nullable
    public final String getUsageSeconds() {
        return this.usageSeconds;
    }

    public final void setCurrentPage(@Nullable String str) {
        this.currentPage = str;
    }

    public final void setReason(@Nullable String str) {
        this.reason = str;
    }

    public final void setUsageSeconds(@Nullable String str) {
        this.usageSeconds = str;
    }
}
