package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class CHANNEL_MESSAGE_ERR_CODE {
    public static final CHANNEL_MESSAGE_ERR_CODE CHANNEL_MESSAGE_ERR_FAILURE;
    public static final CHANNEL_MESSAGE_ERR_CODE CHANNEL_MESSAGE_ERR_INVALID_MESSAGE;
    public static final CHANNEL_MESSAGE_ERR_CODE CHANNEL_MESSAGE_ERR_NOT_INITIALIZED;
    public static final CHANNEL_MESSAGE_ERR_CODE CHANNEL_MESSAGE_ERR_OK;
    public static final CHANNEL_MESSAGE_ERR_CODE CHANNEL_MESSAGE_ERR_SENT_TIMEOUT;
    public static final CHANNEL_MESSAGE_ERR_CODE CHANNEL_MESSAGE_ERR_TOO_OFTEN;
    public static final CHANNEL_MESSAGE_ERR_CODE CHANNEL_MESSAGE_ERR_USER_NOT_LOGGED_IN;
    private static int swigNext;
    private static CHANNEL_MESSAGE_ERR_CODE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private CHANNEL_MESSAGE_ERR_CODE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        CHANNEL_MESSAGE_ERR_CODE channel_message_err_code = new CHANNEL_MESSAGE_ERR_CODE("CHANNEL_MESSAGE_ERR_OK", 0);
        CHANNEL_MESSAGE_ERR_OK = channel_message_err_code;
        CHANNEL_MESSAGE_ERR_CODE channel_message_err_code2 = new CHANNEL_MESSAGE_ERR_CODE("CHANNEL_MESSAGE_ERR_FAILURE", 1);
        CHANNEL_MESSAGE_ERR_FAILURE = channel_message_err_code2;
        CHANNEL_MESSAGE_ERR_CODE channel_message_err_code3 = new CHANNEL_MESSAGE_ERR_CODE("CHANNEL_MESSAGE_ERR_SENT_TIMEOUT", 2);
        CHANNEL_MESSAGE_ERR_SENT_TIMEOUT = channel_message_err_code3;
        CHANNEL_MESSAGE_ERR_CODE channel_message_err_code4 = new CHANNEL_MESSAGE_ERR_CODE("CHANNEL_MESSAGE_ERR_TOO_OFTEN", 3);
        CHANNEL_MESSAGE_ERR_TOO_OFTEN = channel_message_err_code4;
        CHANNEL_MESSAGE_ERR_CODE channel_message_err_code5 = new CHANNEL_MESSAGE_ERR_CODE("CHANNEL_MESSAGE_ERR_INVALID_MESSAGE", 4);
        CHANNEL_MESSAGE_ERR_INVALID_MESSAGE = channel_message_err_code5;
        CHANNEL_MESSAGE_ERR_CODE channel_message_err_code6 = new CHANNEL_MESSAGE_ERR_CODE("CHANNEL_MESSAGE_ERR_NOT_INITIALIZED", 101);
        CHANNEL_MESSAGE_ERR_NOT_INITIALIZED = channel_message_err_code6;
        CHANNEL_MESSAGE_ERR_CODE channel_message_err_code7 = new CHANNEL_MESSAGE_ERR_CODE("CHANNEL_MESSAGE_ERR_USER_NOT_LOGGED_IN", 102);
        CHANNEL_MESSAGE_ERR_USER_NOT_LOGGED_IN = channel_message_err_code7;
        swigValues = new CHANNEL_MESSAGE_ERR_CODE[]{channel_message_err_code, channel_message_err_code2, channel_message_err_code3, channel_message_err_code4, channel_message_err_code5, channel_message_err_code6, channel_message_err_code7};
        swigNext = 0;
    }

    public static CHANNEL_MESSAGE_ERR_CODE swigToEnum(int i11) {
        CHANNEL_MESSAGE_ERR_CODE[] channel_message_err_codeArr = swigValues;
        if (i11 < channel_message_err_codeArr.length && i11 >= 0) {
            CHANNEL_MESSAGE_ERR_CODE channel_message_err_code = channel_message_err_codeArr[i11];
            if (channel_message_err_code.swigValue == i11) {
                return channel_message_err_code;
            }
        }
        int i12 = 0;
        while (true) {
            CHANNEL_MESSAGE_ERR_CODE[] channel_message_err_codeArr2 = swigValues;
            if (i12 >= channel_message_err_codeArr2.length) {
                return (CHANNEL_MESSAGE_ERR_CODE) AgoraRtmServiceJNI.swigToEnumOnError(i11, CHANNEL_MESSAGE_ERR_FAILURE);
            }
            CHANNEL_MESSAGE_ERR_CODE channel_message_err_code2 = channel_message_err_codeArr2[i12];
            if (channel_message_err_code2.swigValue == i11) {
                return channel_message_err_code2;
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

    private CHANNEL_MESSAGE_ERR_CODE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private CHANNEL_MESSAGE_ERR_CODE(String str, CHANNEL_MESSAGE_ERR_CODE channel_message_err_code) {
        this.swigName = str;
        int i11 = channel_message_err_code.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
