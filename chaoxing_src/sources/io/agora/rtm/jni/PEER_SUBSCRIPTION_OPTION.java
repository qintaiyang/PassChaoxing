package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class PEER_SUBSCRIPTION_OPTION {
    public static final PEER_SUBSCRIPTION_OPTION PEER_SUBSCRIPTION_OPTION_ONLINE_STATUS;
    private static int swigNext;
    private static PEER_SUBSCRIPTION_OPTION[] swigValues;
    private final String swigName;
    private final int swigValue;

    private PEER_SUBSCRIPTION_OPTION(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        PEER_SUBSCRIPTION_OPTION peer_subscription_option = new PEER_SUBSCRIPTION_OPTION("PEER_SUBSCRIPTION_OPTION_ONLINE_STATUS", 0);
        PEER_SUBSCRIPTION_OPTION_ONLINE_STATUS = peer_subscription_option;
        swigValues = new PEER_SUBSCRIPTION_OPTION[]{peer_subscription_option};
        swigNext = 0;
    }

    public static PEER_SUBSCRIPTION_OPTION swigToEnum(int i11) {
        PEER_SUBSCRIPTION_OPTION[] peer_subscription_optionArr = swigValues;
        if (i11 < peer_subscription_optionArr.length && i11 >= 0) {
            PEER_SUBSCRIPTION_OPTION peer_subscription_option = peer_subscription_optionArr[i11];
            if (peer_subscription_option.swigValue == i11) {
                return peer_subscription_option;
            }
        }
        int i12 = 0;
        while (true) {
            PEER_SUBSCRIPTION_OPTION[] peer_subscription_optionArr2 = swigValues;
            if (i12 >= peer_subscription_optionArr2.length) {
                throw new IllegalArgumentException("No enum " + PEER_SUBSCRIPTION_OPTION.class + " with value " + i11);
            }
            PEER_SUBSCRIPTION_OPTION peer_subscription_option2 = peer_subscription_optionArr2[i12];
            if (peer_subscription_option2.swigValue == i11) {
                return peer_subscription_option2;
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

    private PEER_SUBSCRIPTION_OPTION(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private PEER_SUBSCRIPTION_OPTION(String str, PEER_SUBSCRIPTION_OPTION peer_subscription_option) {
        this.swigName = str;
        int i11 = peer_subscription_option.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
