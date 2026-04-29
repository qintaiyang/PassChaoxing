package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class CANCEL_MEDIA_ERR_CODE {
    public static final CANCEL_MEDIA_ERR_CODE CANCEL_MEDIA_ERR_FAILURE;
    public static final CANCEL_MEDIA_ERR_CODE CANCEL_MEDIA_ERR_NOT_EXIST;
    public static final CANCEL_MEDIA_ERR_CODE CANCEL_MEDIA_ERR_NOT_INITIALIZED;
    public static final CANCEL_MEDIA_ERR_CODE CANCEL_MEDIA_ERR_NOT_LOGGED_IN;
    public static final CANCEL_MEDIA_ERR_CODE CANCEL_MEDIA_ERR_OK;
    private static int swigNext;
    private static CANCEL_MEDIA_ERR_CODE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private CANCEL_MEDIA_ERR_CODE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        CANCEL_MEDIA_ERR_CODE cancel_media_err_code = new CANCEL_MEDIA_ERR_CODE("CANCEL_MEDIA_ERR_OK", 0);
        CANCEL_MEDIA_ERR_OK = cancel_media_err_code;
        CANCEL_MEDIA_ERR_CODE cancel_media_err_code2 = new CANCEL_MEDIA_ERR_CODE("CANCEL_MEDIA_ERR_FAILURE", 1);
        CANCEL_MEDIA_ERR_FAILURE = cancel_media_err_code2;
        CANCEL_MEDIA_ERR_CODE cancel_media_err_code3 = new CANCEL_MEDIA_ERR_CODE("CANCEL_MEDIA_ERR_NOT_EXIST", 2);
        CANCEL_MEDIA_ERR_NOT_EXIST = cancel_media_err_code3;
        CANCEL_MEDIA_ERR_CODE cancel_media_err_code4 = new CANCEL_MEDIA_ERR_CODE("CANCEL_MEDIA_ERR_NOT_INITIALIZED", 101);
        CANCEL_MEDIA_ERR_NOT_INITIALIZED = cancel_media_err_code4;
        CANCEL_MEDIA_ERR_CODE cancel_media_err_code5 = new CANCEL_MEDIA_ERR_CODE("CANCEL_MEDIA_ERR_NOT_LOGGED_IN", 102);
        CANCEL_MEDIA_ERR_NOT_LOGGED_IN = cancel_media_err_code5;
        swigValues = new CANCEL_MEDIA_ERR_CODE[]{cancel_media_err_code, cancel_media_err_code2, cancel_media_err_code3, cancel_media_err_code4, cancel_media_err_code5};
        swigNext = 0;
    }

    public static CANCEL_MEDIA_ERR_CODE swigToEnum(int i11) {
        CANCEL_MEDIA_ERR_CODE[] cancel_media_err_codeArr = swigValues;
        if (i11 < cancel_media_err_codeArr.length && i11 >= 0) {
            CANCEL_MEDIA_ERR_CODE cancel_media_err_code = cancel_media_err_codeArr[i11];
            if (cancel_media_err_code.swigValue == i11) {
                return cancel_media_err_code;
            }
        }
        int i12 = 0;
        while (true) {
            CANCEL_MEDIA_ERR_CODE[] cancel_media_err_codeArr2 = swigValues;
            if (i12 >= cancel_media_err_codeArr2.length) {
                return (CANCEL_MEDIA_ERR_CODE) AgoraRtmServiceJNI.swigToEnumOnError(i11, CANCEL_MEDIA_ERR_FAILURE);
            }
            CANCEL_MEDIA_ERR_CODE cancel_media_err_code2 = cancel_media_err_codeArr2[i12];
            if (cancel_media_err_code2.swigValue == i11) {
                return cancel_media_err_code2;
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

    private CANCEL_MEDIA_ERR_CODE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private CANCEL_MEDIA_ERR_CODE(String str, CANCEL_MEDIA_ERR_CODE cancel_media_err_code) {
        this.swigName = str;
        int i11 = cancel_media_err_code.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
