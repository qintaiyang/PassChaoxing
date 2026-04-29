package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class RENEW_TOKEN_ERR_CODE {
    public static final RENEW_TOKEN_ERR_CODE RENEW_TOKEN_ERR_FAILURE;
    public static final RENEW_TOKEN_ERR_CODE RENEW_TOKEN_ERR_INVALID_ARGUMENT;
    public static final RENEW_TOKEN_ERR_CODE RENEW_TOKEN_ERR_INVALID_TOKEN;
    public static final RENEW_TOKEN_ERR_CODE RENEW_TOKEN_ERR_NOT_INITIALIZED;
    public static final RENEW_TOKEN_ERR_CODE RENEW_TOKEN_ERR_OK;
    public static final RENEW_TOKEN_ERR_CODE RENEW_TOKEN_ERR_REJECTED;
    public static final RENEW_TOKEN_ERR_CODE RENEW_TOKEN_ERR_TOKEN_EXPIRED;
    public static final RENEW_TOKEN_ERR_CODE RENEW_TOKEN_ERR_TOO_OFTEN;
    public static final RENEW_TOKEN_ERR_CODE RENEW_TOKEN_ERR_USER_NOT_LOGGED_IN;
    private static int swigNext;
    private static RENEW_TOKEN_ERR_CODE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private RENEW_TOKEN_ERR_CODE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        RENEW_TOKEN_ERR_CODE renew_token_err_code = new RENEW_TOKEN_ERR_CODE("RENEW_TOKEN_ERR_OK", 0);
        RENEW_TOKEN_ERR_OK = renew_token_err_code;
        RENEW_TOKEN_ERR_CODE renew_token_err_code2 = new RENEW_TOKEN_ERR_CODE("RENEW_TOKEN_ERR_FAILURE", 1);
        RENEW_TOKEN_ERR_FAILURE = renew_token_err_code2;
        RENEW_TOKEN_ERR_CODE renew_token_err_code3 = new RENEW_TOKEN_ERR_CODE("RENEW_TOKEN_ERR_INVALID_ARGUMENT", 2);
        RENEW_TOKEN_ERR_INVALID_ARGUMENT = renew_token_err_code3;
        RENEW_TOKEN_ERR_CODE renew_token_err_code4 = new RENEW_TOKEN_ERR_CODE("RENEW_TOKEN_ERR_REJECTED", 3);
        RENEW_TOKEN_ERR_REJECTED = renew_token_err_code4;
        RENEW_TOKEN_ERR_CODE renew_token_err_code5 = new RENEW_TOKEN_ERR_CODE("RENEW_TOKEN_ERR_TOO_OFTEN", 4);
        RENEW_TOKEN_ERR_TOO_OFTEN = renew_token_err_code5;
        RENEW_TOKEN_ERR_CODE renew_token_err_code6 = new RENEW_TOKEN_ERR_CODE("RENEW_TOKEN_ERR_TOKEN_EXPIRED", 5);
        RENEW_TOKEN_ERR_TOKEN_EXPIRED = renew_token_err_code6;
        RENEW_TOKEN_ERR_CODE renew_token_err_code7 = new RENEW_TOKEN_ERR_CODE("RENEW_TOKEN_ERR_INVALID_TOKEN", 6);
        RENEW_TOKEN_ERR_INVALID_TOKEN = renew_token_err_code7;
        RENEW_TOKEN_ERR_CODE renew_token_err_code8 = new RENEW_TOKEN_ERR_CODE("RENEW_TOKEN_ERR_NOT_INITIALIZED", 101);
        RENEW_TOKEN_ERR_NOT_INITIALIZED = renew_token_err_code8;
        RENEW_TOKEN_ERR_CODE renew_token_err_code9 = new RENEW_TOKEN_ERR_CODE("RENEW_TOKEN_ERR_USER_NOT_LOGGED_IN", 102);
        RENEW_TOKEN_ERR_USER_NOT_LOGGED_IN = renew_token_err_code9;
        swigValues = new RENEW_TOKEN_ERR_CODE[]{renew_token_err_code, renew_token_err_code2, renew_token_err_code3, renew_token_err_code4, renew_token_err_code5, renew_token_err_code6, renew_token_err_code7, renew_token_err_code8, renew_token_err_code9};
        swigNext = 0;
    }

    public static RENEW_TOKEN_ERR_CODE swigToEnum(int i11) {
        RENEW_TOKEN_ERR_CODE[] renew_token_err_codeArr = swigValues;
        if (i11 < renew_token_err_codeArr.length && i11 >= 0) {
            RENEW_TOKEN_ERR_CODE renew_token_err_code = renew_token_err_codeArr[i11];
            if (renew_token_err_code.swigValue == i11) {
                return renew_token_err_code;
            }
        }
        int i12 = 0;
        while (true) {
            RENEW_TOKEN_ERR_CODE[] renew_token_err_codeArr2 = swigValues;
            if (i12 >= renew_token_err_codeArr2.length) {
                return (RENEW_TOKEN_ERR_CODE) AgoraRtmServiceJNI.swigToEnumOnError(i11, RENEW_TOKEN_ERR_FAILURE);
            }
            RENEW_TOKEN_ERR_CODE renew_token_err_code2 = renew_token_err_codeArr2[i12];
            if (renew_token_err_code2.swigValue == i11) {
                return renew_token_err_code2;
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

    private RENEW_TOKEN_ERR_CODE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private RENEW_TOKEN_ERR_CODE(String str, RENEW_TOKEN_ERR_CODE renew_token_err_code) {
        this.swigName = str;
        int i11 = renew_token_err_code.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
