package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class LEAVE_CHANNEL_ERR {
    public static final LEAVE_CHANNEL_ERR LEAVE_CHANNEL_ERR_FAILURE;
    public static final LEAVE_CHANNEL_ERR LEAVE_CHANNEL_ERR_NOT_INITIALIZED;
    public static final LEAVE_CHANNEL_ERR LEAVE_CHANNEL_ERR_NOT_IN_CHANNEL;
    public static final LEAVE_CHANNEL_ERR LEAVE_CHANNEL_ERR_OK;
    public static final LEAVE_CHANNEL_ERR LEAVE_CHANNEL_ERR_REJECTED;
    public static final LEAVE_CHANNEL_ERR LEAVE_CHANNEL_ERR_USER_NOT_LOGGED_IN;
    private static int swigNext;
    private static LEAVE_CHANNEL_ERR[] swigValues;
    private final String swigName;
    private final int swigValue;

    private LEAVE_CHANNEL_ERR(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        LEAVE_CHANNEL_ERR leave_channel_err = new LEAVE_CHANNEL_ERR("LEAVE_CHANNEL_ERR_OK", 0);
        LEAVE_CHANNEL_ERR_OK = leave_channel_err;
        LEAVE_CHANNEL_ERR leave_channel_err2 = new LEAVE_CHANNEL_ERR("LEAVE_CHANNEL_ERR_FAILURE", 1);
        LEAVE_CHANNEL_ERR_FAILURE = leave_channel_err2;
        LEAVE_CHANNEL_ERR leave_channel_err3 = new LEAVE_CHANNEL_ERR("LEAVE_CHANNEL_ERR_REJECTED", 2);
        LEAVE_CHANNEL_ERR_REJECTED = leave_channel_err3;
        LEAVE_CHANNEL_ERR leave_channel_err4 = new LEAVE_CHANNEL_ERR("LEAVE_CHANNEL_ERR_NOT_IN_CHANNEL", 3);
        LEAVE_CHANNEL_ERR_NOT_IN_CHANNEL = leave_channel_err4;
        LEAVE_CHANNEL_ERR leave_channel_err5 = new LEAVE_CHANNEL_ERR("LEAVE_CHANNEL_ERR_NOT_INITIALIZED", 101);
        LEAVE_CHANNEL_ERR_NOT_INITIALIZED = leave_channel_err5;
        LEAVE_CHANNEL_ERR leave_channel_err6 = new LEAVE_CHANNEL_ERR("LEAVE_CHANNEL_ERR_USER_NOT_LOGGED_IN", 102);
        LEAVE_CHANNEL_ERR_USER_NOT_LOGGED_IN = leave_channel_err6;
        swigValues = new LEAVE_CHANNEL_ERR[]{leave_channel_err, leave_channel_err2, leave_channel_err3, leave_channel_err4, leave_channel_err5, leave_channel_err6};
        swigNext = 0;
    }

    public static LEAVE_CHANNEL_ERR swigToEnum(int i11) {
        LEAVE_CHANNEL_ERR[] leave_channel_errArr = swigValues;
        if (i11 < leave_channel_errArr.length && i11 >= 0) {
            LEAVE_CHANNEL_ERR leave_channel_err = leave_channel_errArr[i11];
            if (leave_channel_err.swigValue == i11) {
                return leave_channel_err;
            }
        }
        int i12 = 0;
        while (true) {
            LEAVE_CHANNEL_ERR[] leave_channel_errArr2 = swigValues;
            if (i12 >= leave_channel_errArr2.length) {
                return (LEAVE_CHANNEL_ERR) AgoraRtmServiceJNI.swigToEnumOnError(i11, LEAVE_CHANNEL_ERR_FAILURE);
            }
            LEAVE_CHANNEL_ERR leave_channel_err2 = leave_channel_errArr2[i12];
            if (leave_channel_err2.swigValue == i11) {
                return leave_channel_err2;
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

    private LEAVE_CHANNEL_ERR(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private LEAVE_CHANNEL_ERR(String str, LEAVE_CHANNEL_ERR leave_channel_err) {
        this.swigName = str;
        int i11 = leave_channel_err.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
