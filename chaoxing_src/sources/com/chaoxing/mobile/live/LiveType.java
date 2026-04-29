package com.chaoxing.mobile.live;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public enum LiveType {
    STREAM(0),
    PLAY(1),
    REPLAY(2);

    private int type;

    public int getType() {
        return this.type;
    }

    LiveType(int type) {
        this.type = type;
    }
}
