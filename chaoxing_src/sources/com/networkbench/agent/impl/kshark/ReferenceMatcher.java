package com.networkbench.agent.impl.kshark;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class ReferenceMatcher {
    private ReferenceMatcher() {
    }

    @NotNull
    public abstract ReferencePattern getPattern();

    public /* synthetic */ ReferenceMatcher(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
