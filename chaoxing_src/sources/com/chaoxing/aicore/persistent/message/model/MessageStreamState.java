package com.chaoxing.aicore.persistent.message.model;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum MessageStreamState {
    non,
    start,
    appending,
    end,
    interrupt,
    close;

    public boolean isReceiveComplete() {
        return this == end || this == close;
    }

    public boolean isStreamFinish() {
        return this == non || this == interrupt || this == close;
    }

    public boolean isStreaming() {
        return this == start || this == appending;
    }

    public boolean isAtLeast(MessageStreamState state) {
        if (compareTo(state) >= 0) {
            return true;
        }
        return false;
    }
}
