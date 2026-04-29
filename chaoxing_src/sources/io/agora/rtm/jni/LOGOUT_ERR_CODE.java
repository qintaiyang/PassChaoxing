package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class LOGOUT_ERR_CODE {
    public static final LOGOUT_ERR_CODE LOGOUT_ERR_NOT_INITIALIZED;
    public static final LOGOUT_ERR_CODE LOGOUT_ERR_OK;
    public static final LOGOUT_ERR_CODE LOGOUT_ERR_REJECTED;
    public static final LOGOUT_ERR_CODE LOGOUT_ERR_USER_NOT_LOGGED_IN;
    private static int swigNext;
    private static LOGOUT_ERR_CODE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private LOGOUT_ERR_CODE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        LOGOUT_ERR_CODE logout_err_code = new LOGOUT_ERR_CODE("LOGOUT_ERR_OK", 0);
        LOGOUT_ERR_OK = logout_err_code;
        LOGOUT_ERR_CODE logout_err_code2 = new LOGOUT_ERR_CODE("LOGOUT_ERR_REJECTED", 1);
        LOGOUT_ERR_REJECTED = logout_err_code2;
        LOGOUT_ERR_CODE logout_err_code3 = new LOGOUT_ERR_CODE("LOGOUT_ERR_NOT_INITIALIZED", 101);
        LOGOUT_ERR_NOT_INITIALIZED = logout_err_code3;
        LOGOUT_ERR_CODE logout_err_code4 = new LOGOUT_ERR_CODE("LOGOUT_ERR_USER_NOT_LOGGED_IN", 102);
        LOGOUT_ERR_USER_NOT_LOGGED_IN = logout_err_code4;
        swigValues = new LOGOUT_ERR_CODE[]{logout_err_code, logout_err_code2, logout_err_code3, logout_err_code4};
        swigNext = 0;
    }

    public static LOGOUT_ERR_CODE swigToEnum(int i11) {
        LOGOUT_ERR_CODE[] logout_err_codeArr = swigValues;
        if (i11 < logout_err_codeArr.length && i11 >= 0) {
            LOGOUT_ERR_CODE logout_err_code = logout_err_codeArr[i11];
            if (logout_err_code.swigValue == i11) {
                return logout_err_code;
            }
        }
        int i12 = 0;
        while (true) {
            LOGOUT_ERR_CODE[] logout_err_codeArr2 = swigValues;
            if (i12 >= logout_err_codeArr2.length) {
                return (LOGOUT_ERR_CODE) AgoraRtmServiceJNI.swigToEnumOnError(i11, LOGOUT_ERR_REJECTED);
            }
            LOGOUT_ERR_CODE logout_err_code2 = logout_err_codeArr2[i12];
            if (logout_err_code2.swigValue == i11) {
                return logout_err_code2;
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

    private LOGOUT_ERR_CODE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private LOGOUT_ERR_CODE(String str, LOGOUT_ERR_CODE logout_err_code) {
        this.swigName = str;
        int i11 = logout_err_code.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
