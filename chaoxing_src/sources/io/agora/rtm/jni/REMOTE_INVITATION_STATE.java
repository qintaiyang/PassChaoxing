package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class REMOTE_INVITATION_STATE {
    public static final REMOTE_INVITATION_STATE REMOTE_INVITATION_STATE_ACCEPTED;
    public static final REMOTE_INVITATION_STATE REMOTE_INVITATION_STATE_ACCEPT_SENT_TO_LOCAL;
    public static final REMOTE_INVITATION_STATE REMOTE_INVITATION_STATE_CANCELED;
    public static final REMOTE_INVITATION_STATE REMOTE_INVITATION_STATE_FAILURE;
    public static final REMOTE_INVITATION_STATE REMOTE_INVITATION_STATE_IDLE;
    public static final REMOTE_INVITATION_STATE REMOTE_INVITATION_STATE_INVITATION_RECEIVED;
    public static final REMOTE_INVITATION_STATE REMOTE_INVITATION_STATE_REFUSED;
    private static int swigNext;
    private static REMOTE_INVITATION_STATE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private REMOTE_INVITATION_STATE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        REMOTE_INVITATION_STATE remote_invitation_state = new REMOTE_INVITATION_STATE("REMOTE_INVITATION_STATE_IDLE", 0);
        REMOTE_INVITATION_STATE_IDLE = remote_invitation_state;
        REMOTE_INVITATION_STATE remote_invitation_state2 = new REMOTE_INVITATION_STATE("REMOTE_INVITATION_STATE_INVITATION_RECEIVED", 1);
        REMOTE_INVITATION_STATE_INVITATION_RECEIVED = remote_invitation_state2;
        REMOTE_INVITATION_STATE remote_invitation_state3 = new REMOTE_INVITATION_STATE("REMOTE_INVITATION_STATE_ACCEPT_SENT_TO_LOCAL", 2);
        REMOTE_INVITATION_STATE_ACCEPT_SENT_TO_LOCAL = remote_invitation_state3;
        REMOTE_INVITATION_STATE remote_invitation_state4 = new REMOTE_INVITATION_STATE("REMOTE_INVITATION_STATE_REFUSED", 3);
        REMOTE_INVITATION_STATE_REFUSED = remote_invitation_state4;
        REMOTE_INVITATION_STATE remote_invitation_state5 = new REMOTE_INVITATION_STATE("REMOTE_INVITATION_STATE_ACCEPTED", 4);
        REMOTE_INVITATION_STATE_ACCEPTED = remote_invitation_state5;
        REMOTE_INVITATION_STATE remote_invitation_state6 = new REMOTE_INVITATION_STATE("REMOTE_INVITATION_STATE_CANCELED", 5);
        REMOTE_INVITATION_STATE_CANCELED = remote_invitation_state6;
        REMOTE_INVITATION_STATE remote_invitation_state7 = new REMOTE_INVITATION_STATE("REMOTE_INVITATION_STATE_FAILURE", 6);
        REMOTE_INVITATION_STATE_FAILURE = remote_invitation_state7;
        swigValues = new REMOTE_INVITATION_STATE[]{remote_invitation_state, remote_invitation_state2, remote_invitation_state3, remote_invitation_state4, remote_invitation_state5, remote_invitation_state6, remote_invitation_state7};
        swigNext = 0;
    }

    public static REMOTE_INVITATION_STATE swigToEnum(int i11) {
        REMOTE_INVITATION_STATE[] remote_invitation_stateArr = swigValues;
        if (i11 < remote_invitation_stateArr.length && i11 >= 0) {
            REMOTE_INVITATION_STATE remote_invitation_state = remote_invitation_stateArr[i11];
            if (remote_invitation_state.swigValue == i11) {
                return remote_invitation_state;
            }
        }
        int i12 = 0;
        while (true) {
            REMOTE_INVITATION_STATE[] remote_invitation_stateArr2 = swigValues;
            if (i12 >= remote_invitation_stateArr2.length) {
                throw new IllegalArgumentException("No enum " + REMOTE_INVITATION_STATE.class + " with value " + i11);
            }
            REMOTE_INVITATION_STATE remote_invitation_state2 = remote_invitation_stateArr2[i12];
            if (remote_invitation_state2.swigValue == i11) {
                return remote_invitation_state2;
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

    private REMOTE_INVITATION_STATE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private REMOTE_INVITATION_STATE(String str, REMOTE_INVITATION_STATE remote_invitation_state) {
        this.swigName = str;
        int i11 = remote_invitation_state.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
