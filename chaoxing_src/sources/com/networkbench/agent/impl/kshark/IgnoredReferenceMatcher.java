package com.networkbench.agent.impl.kshark;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class IgnoredReferenceMatcher extends ReferenceMatcher {

    @NotNull
    private final ReferencePattern pattern;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IgnoredReferenceMatcher(@NotNull ReferencePattern pattern) {
        super(null);
        C35645f0.m144277q(pattern, "pattern");
        this.pattern = pattern;
    }

    @Override // com.networkbench.agent.impl.kshark.ReferenceMatcher
    @NotNull
    public ReferencePattern getPattern() {
        return this.pattern;
    }

    @NotNull
    public String toString() {
        return "ignored ref: " + getPattern();
    }
}
