package com.networkbench.agent.impl.session;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum SpanStatus {
    SPAN_STATUS_OK(1),
    SPAN_STATUS_ERROR(-1),
    SPAN_STATUS_UNKNOWN(0);

    private int value;

    public int getValue() {
        return this.value;
    }

    SpanStatus(int i11) {
        this.value = i11;
    }
}
