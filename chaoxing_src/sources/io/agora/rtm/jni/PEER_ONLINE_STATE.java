package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class PEER_ONLINE_STATE {
    public static final PEER_ONLINE_STATE PEER_ONLINE_STATE_OFFLINE;
    public static final PEER_ONLINE_STATE PEER_ONLINE_STATE_ONLINE;
    public static final PEER_ONLINE_STATE PEER_ONLINE_STATE_UNREACHABLE;
    private static int swigNext;
    private static PEER_ONLINE_STATE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private PEER_ONLINE_STATE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        PEER_ONLINE_STATE peer_online_state = new PEER_ONLINE_STATE("PEER_ONLINE_STATE_ONLINE", 0);
        PEER_ONLINE_STATE_ONLINE = peer_online_state;
        PEER_ONLINE_STATE peer_online_state2 = new PEER_ONLINE_STATE("PEER_ONLINE_STATE_UNREACHABLE", 1);
        PEER_ONLINE_STATE_UNREACHABLE = peer_online_state2;
        PEER_ONLINE_STATE peer_online_state3 = new PEER_ONLINE_STATE("PEER_ONLINE_STATE_OFFLINE", 2);
        PEER_ONLINE_STATE_OFFLINE = peer_online_state3;
        swigValues = new PEER_ONLINE_STATE[]{peer_online_state, peer_online_state2, peer_online_state3};
        swigNext = 0;
    }

    public static PEER_ONLINE_STATE swigToEnum(int i11) {
        PEER_ONLINE_STATE[] peer_online_stateArr = swigValues;
        if (i11 < peer_online_stateArr.length && i11 >= 0) {
            PEER_ONLINE_STATE peer_online_state = peer_online_stateArr[i11];
            if (peer_online_state.swigValue == i11) {
                return peer_online_state;
            }
        }
        int i12 = 0;
        while (true) {
            PEER_ONLINE_STATE[] peer_online_stateArr2 = swigValues;
            if (i12 >= peer_online_stateArr2.length) {
                throw new IllegalArgumentException("No enum " + PEER_ONLINE_STATE.class + " with value " + i11);
            }
            PEER_ONLINE_STATE peer_online_state2 = peer_online_stateArr2[i12];
            if (peer_online_state2.swigValue == i11) {
                return peer_online_state2;
            }
            i12++;
        }
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }

    private PEER_ONLINE_STATE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private PEER_ONLINE_STATE(String str, PEER_ONLINE_STATE peer_online_state) {
        this.swigName = str;
        int i11 = peer_online_state.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
