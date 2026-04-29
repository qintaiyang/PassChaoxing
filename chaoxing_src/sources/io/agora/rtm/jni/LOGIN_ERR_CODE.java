package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class LOGIN_ERR_CODE {
    public static final LOGIN_ERR_CODE LOGIN_ERR_ALREADY_LOGGED_IN;
    public static final LOGIN_ERR_CODE LOGIN_ERR_INVALID_APP_ID;
    public static final LOGIN_ERR_CODE LOGIN_ERR_INVALID_ARGUMENT;
    public static final LOGIN_ERR_CODE LOGIN_ERR_INVALID_TOKEN;
    public static final LOGIN_ERR_CODE LOGIN_ERR_NOT_AUTHORIZED;
    public static final LOGIN_ERR_CODE LOGIN_ERR_NOT_INITIALIZED;
    public static final LOGIN_ERR_CODE LOGIN_ERR_OK;
    public static final LOGIN_ERR_CODE LOGIN_ERR_REJECTED;
    public static final LOGIN_ERR_CODE LOGIN_ERR_TIMEOUT;
    public static final LOGIN_ERR_CODE LOGIN_ERR_TOKEN_EXPIRED;
    public static final LOGIN_ERR_CODE LOGIN_ERR_TOO_OFTEN;
    public static final LOGIN_ERR_CODE LOGIN_ERR_UNKNOWN;
    private static int swigNext;
    private static LOGIN_ERR_CODE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private LOGIN_ERR_CODE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        LOGIN_ERR_CODE login_err_code = new LOGIN_ERR_CODE("LOGIN_ERR_OK", 0);
        LOGIN_ERR_OK = login_err_code;
        LOGIN_ERR_CODE login_err_code2 = new LOGIN_ERR_CODE("LOGIN_ERR_UNKNOWN", 1);
        LOGIN_ERR_UNKNOWN = login_err_code2;
        LOGIN_ERR_CODE login_err_code3 = new LOGIN_ERR_CODE("LOGIN_ERR_REJECTED", 2);
        LOGIN_ERR_REJECTED = login_err_code3;
        LOGIN_ERR_CODE login_err_code4 = new LOGIN_ERR_CODE("LOGIN_ERR_INVALID_ARGUMENT", 3);
        LOGIN_ERR_INVALID_ARGUMENT = login_err_code4;
        LOGIN_ERR_CODE login_err_code5 = new LOGIN_ERR_CODE("LOGIN_ERR_INVALID_APP_ID", 4);
        LOGIN_ERR_INVALID_APP_ID = login_err_code5;
        LOGIN_ERR_CODE login_err_code6 = new LOGIN_ERR_CODE("LOGIN_ERR_INVALID_TOKEN", 5);
        LOGIN_ERR_INVALID_TOKEN = login_err_code6;
        LOGIN_ERR_CODE login_err_code7 = new LOGIN_ERR_CODE("LOGIN_ERR_TOKEN_EXPIRED", 6);
        LOGIN_ERR_TOKEN_EXPIRED = login_err_code7;
        LOGIN_ERR_CODE login_err_code8 = new LOGIN_ERR_CODE("LOGIN_ERR_NOT_AUTHORIZED", 7);
        LOGIN_ERR_NOT_AUTHORIZED = login_err_code8;
        LOGIN_ERR_CODE login_err_code9 = new LOGIN_ERR_CODE("LOGIN_ERR_ALREADY_LOGGED_IN", 8);
        LOGIN_ERR_ALREADY_LOGGED_IN = login_err_code9;
        LOGIN_ERR_CODE login_err_code10 = new LOGIN_ERR_CODE("LOGIN_ERR_TIMEOUT", 9);
        LOGIN_ERR_TIMEOUT = login_err_code10;
        LOGIN_ERR_CODE login_err_code11 = new LOGIN_ERR_CODE("LOGIN_ERR_TOO_OFTEN", 10);
        LOGIN_ERR_TOO_OFTEN = login_err_code11;
        LOGIN_ERR_CODE login_err_code12 = new LOGIN_ERR_CODE("LOGIN_ERR_NOT_INITIALIZED", 101);
        LOGIN_ERR_NOT_INITIALIZED = login_err_code12;
        swigValues = new LOGIN_ERR_CODE[]{login_err_code, login_err_code2, login_err_code3, login_err_code4, login_err_code5, login_err_code6, login_err_code7, login_err_code8, login_err_code9, login_err_code10, login_err_code11, login_err_code12};
        swigNext = 0;
    }

    public static LOGIN_ERR_CODE swigToEnum(int i11) {
        LOGIN_ERR_CODE[] login_err_codeArr = swigValues;
        if (i11 < login_err_codeArr.length && i11 >= 0) {
            LOGIN_ERR_CODE login_err_code = login_err_codeArr[i11];
            if (login_err_code.swigValue == i11) {
                return login_err_code;
            }
        }
        int i12 = 0;
        while (true) {
            LOGIN_ERR_CODE[] login_err_codeArr2 = swigValues;
            if (i12 >= login_err_codeArr2.length) {
                return (LOGIN_ERR_CODE) AgoraRtmServiceJNI.swigToEnumOnError(i11, LOGIN_ERR_UNKNOWN);
            }
            LOGIN_ERR_CODE login_err_code2 = login_err_codeArr2[i12];
            if (login_err_code2.swigValue == i11) {
                return login_err_code2;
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

    private LOGIN_ERR_CODE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private LOGIN_ERR_CODE(String str, LOGIN_ERR_CODE login_err_code) {
        this.swigName = str;
        int i11 = login_err_code.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
