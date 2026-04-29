package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class LOCAL_INVITATION_STATE {
    public static final LOCAL_INVITATION_STATE LOCAL_INVITATION_STATE_ACCEPTED_BY_REMOTE;
    public static final LOCAL_INVITATION_STATE LOCAL_INVITATION_STATE_CANCELED;
    public static final LOCAL_INVITATION_STATE LOCAL_INVITATION_STATE_FAILURE;
    public static final LOCAL_INVITATION_STATE LOCAL_INVITATION_STATE_IDLE;
    public static final LOCAL_INVITATION_STATE LOCAL_INVITATION_STATE_RECEIVED_BY_REMOTE;
    public static final LOCAL_INVITATION_STATE LOCAL_INVITATION_STATE_REFUSED_BY_REMOTE;
    public static final LOCAL_INVITATION_STATE LOCAL_INVITATION_STATE_SENT_TO_REMOTE;
    private static int swigNext;
    private static LOCAL_INVITATION_STATE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private LOCAL_INVITATION_STATE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        LOCAL_INVITATION_STATE local_invitation_state = new LOCAL_INVITATION_STATE("LOCAL_INVITATION_STATE_IDLE", 0);
        LOCAL_INVITATION_STATE_IDLE = local_invitation_state;
        LOCAL_INVITATION_STATE local_invitation_state2 = new LOCAL_INVITATION_STATE("LOCAL_INVITATION_STATE_SENT_TO_REMOTE", 1);
        LOCAL_INVITATION_STATE_SENT_TO_REMOTE = local_invitation_state2;
        LOCAL_INVITATION_STATE local_invitation_state3 = new LOCAL_INVITATION_STATE("LOCAL_INVITATION_STATE_RECEIVED_BY_REMOTE", 2);
        LOCAL_INVITATION_STATE_RECEIVED_BY_REMOTE = local_invitation_state3;
        LOCAL_INVITATION_STATE local_invitation_state4 = new LOCAL_INVITATION_STATE("LOCAL_INVITATION_STATE_ACCEPTED_BY_REMOTE", 3);
        LOCAL_INVITATION_STATE_ACCEPTED_BY_REMOTE = local_invitation_state4;
        LOCAL_INVITATION_STATE local_invitation_state5 = new LOCAL_INVITATION_STATE("LOCAL_INVITATION_STATE_REFUSED_BY_REMOTE", 4);
        LOCAL_INVITATION_STATE_REFUSED_BY_REMOTE = local_invitation_state5;
        LOCAL_INVITATION_STATE local_invitation_state6 = new LOCAL_INVITATION_STATE("LOCAL_INVITATION_STATE_CANCELED", 5);
        LOCAL_INVITATION_STATE_CANCELED = local_invitation_state6;
        LOCAL_INVITATION_STATE local_invitation_state7 = new LOCAL_INVITATION_STATE("LOCAL_INVITATION_STATE_FAILURE", 6);
        LOCAL_INVITATION_STATE_FAILURE = local_invitation_state7;
        swigValues = new LOCAL_INVITATION_STATE[]{local_invitation_state, local_invitation_state2, local_invitation_state3, local_invitation_state4, local_invitation_state5, local_invitation_state6, local_invitation_state7};
        swigNext = 0;
    }

    public static LOCAL_INVITATION_STATE swigToEnum(int i11) {
        LOCAL_INVITATION_STATE[] local_invitation_stateArr = swigValues;
        if (i11 < local_invitation_stateArr.length && i11 >= 0) {
            LOCAL_INVITATION_STATE local_invitation_state = local_invitation_stateArr[i11];
            if (local_invitation_state.swigValue == i11) {
                return local_invitation_state;
            }
        }
        int i12 = 0;
        while (true) {
            LOCAL_INVITATION_STATE[] local_invitation_stateArr2 = swigValues;
            if (i12 >= local_invitation_stateArr2.length) {
                throw new IllegalArgumentException("No enum " + LOCAL_INVITATION_STATE.class + " with value " + i11);
            }
            LOCAL_INVITATION_STATE local_invitation_state2 = local_invitation_stateArr2[i12];
            if (local_invitation_state2.swigValue == i11) {
                return local_invitation_state2;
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

    private LOCAL_INVITATION_STATE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private LOCAL_INVITATION_STATE(String str, LOCAL_INVITATION_STATE local_invitation_state) {
        this.swigName = str;
        int i11 = local_invitation_state.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
