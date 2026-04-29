package com.rkcloud.conferenceengine.common.lps.constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum ConnectState {
    CONNECTED(0),
    CONNECTING(1),
    DISCONNECTING(2),
    DISCONNECT(3);

    private final int value;

    public static ConnectState valueOf(int i11) {
        if (i11 == 0) {
            return CONNECTED;
        }
        if (i11 == 1) {
            return CONNECTING;
        }
        if (i11 == 2) {
            return DISCONNECTING;
        }
        if (i11 != 3) {
            return null;
        }
        return DISCONNECT;
    }

    public int value() {
        return this.value;
    }

    ConnectState(int i11) {
        this.value = i11;
    }
}
