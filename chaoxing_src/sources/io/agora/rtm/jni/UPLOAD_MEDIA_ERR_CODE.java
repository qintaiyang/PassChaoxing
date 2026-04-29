package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class UPLOAD_MEDIA_ERR_CODE {
    public static final UPLOAD_MEDIA_ERR_CODE UPLOAD_MEDIA_ERR_CONCURRENCY_LIMIT_EXCEEDED;
    public static final UPLOAD_MEDIA_ERR_CODE UPLOAD_MEDIA_ERR_FAILURE;
    public static final UPLOAD_MEDIA_ERR_CODE UPLOAD_MEDIA_ERR_INTERRUPTED;
    public static final UPLOAD_MEDIA_ERR_CODE UPLOAD_MEDIA_ERR_INVALID_ARGUMENT;
    public static final UPLOAD_MEDIA_ERR_CODE UPLOAD_MEDIA_ERR_NOT_INITIALIZED;
    public static final UPLOAD_MEDIA_ERR_CODE UPLOAD_MEDIA_ERR_NOT_LOGGED_IN;
    public static final UPLOAD_MEDIA_ERR_CODE UPLOAD_MEDIA_ERR_OK;
    public static final UPLOAD_MEDIA_ERR_CODE UPLOAD_MEDIA_ERR_SIZE_OVERFLOW;
    public static final UPLOAD_MEDIA_ERR_CODE UPLOAD_MEDIA_ERR_TIMEOUT;
    private static int swigNext;
    private static UPLOAD_MEDIA_ERR_CODE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private UPLOAD_MEDIA_ERR_CODE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code = new UPLOAD_MEDIA_ERR_CODE("UPLOAD_MEDIA_ERR_OK", 0);
        UPLOAD_MEDIA_ERR_OK = upload_media_err_code;
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code2 = new UPLOAD_MEDIA_ERR_CODE("UPLOAD_MEDIA_ERR_FAILURE", 1);
        UPLOAD_MEDIA_ERR_FAILURE = upload_media_err_code2;
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code3 = new UPLOAD_MEDIA_ERR_CODE("UPLOAD_MEDIA_ERR_INVALID_ARGUMENT", 2);
        UPLOAD_MEDIA_ERR_INVALID_ARGUMENT = upload_media_err_code3;
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code4 = new UPLOAD_MEDIA_ERR_CODE("UPLOAD_MEDIA_ERR_TIMEOUT", 3);
        UPLOAD_MEDIA_ERR_TIMEOUT = upload_media_err_code4;
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code5 = new UPLOAD_MEDIA_ERR_CODE("UPLOAD_MEDIA_ERR_SIZE_OVERFLOW", 4);
        UPLOAD_MEDIA_ERR_SIZE_OVERFLOW = upload_media_err_code5;
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code6 = new UPLOAD_MEDIA_ERR_CODE("UPLOAD_MEDIA_ERR_CONCURRENCY_LIMIT_EXCEEDED", 5);
        UPLOAD_MEDIA_ERR_CONCURRENCY_LIMIT_EXCEEDED = upload_media_err_code6;
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code7 = new UPLOAD_MEDIA_ERR_CODE("UPLOAD_MEDIA_ERR_INTERRUPTED", 6);
        UPLOAD_MEDIA_ERR_INTERRUPTED = upload_media_err_code7;
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code8 = new UPLOAD_MEDIA_ERR_CODE("UPLOAD_MEDIA_ERR_NOT_INITIALIZED", 101);
        UPLOAD_MEDIA_ERR_NOT_INITIALIZED = upload_media_err_code8;
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code9 = new UPLOAD_MEDIA_ERR_CODE("UPLOAD_MEDIA_ERR_NOT_LOGGED_IN", 102);
        UPLOAD_MEDIA_ERR_NOT_LOGGED_IN = upload_media_err_code9;
        swigValues = new UPLOAD_MEDIA_ERR_CODE[]{upload_media_err_code, upload_media_err_code2, upload_media_err_code3, upload_media_err_code4, upload_media_err_code5, upload_media_err_code6, upload_media_err_code7, upload_media_err_code8, upload_media_err_code9};
        swigNext = 0;
    }

    public static UPLOAD_MEDIA_ERR_CODE swigToEnum(int i11) {
        UPLOAD_MEDIA_ERR_CODE[] upload_media_err_codeArr = swigValues;
        if (i11 < upload_media_err_codeArr.length && i11 >= 0) {
            UPLOAD_MEDIA_ERR_CODE upload_media_err_code = upload_media_err_codeArr[i11];
            if (upload_media_err_code.swigValue == i11) {
                return upload_media_err_code;
            }
        }
        int i12 = 0;
        while (true) {
            UPLOAD_MEDIA_ERR_CODE[] upload_media_err_codeArr2 = swigValues;
            if (i12 >= upload_media_err_codeArr2.length) {
                return (UPLOAD_MEDIA_ERR_CODE) AgoraRtmServiceJNI.swigToEnumOnError(i11, UPLOAD_MEDIA_ERR_FAILURE);
            }
            UPLOAD_MEDIA_ERR_CODE upload_media_err_code2 = upload_media_err_codeArr2[i12];
            if (upload_media_err_code2.swigValue == i11) {
                return upload_media_err_code2;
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

    private UPLOAD_MEDIA_ERR_CODE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private UPLOAD_MEDIA_ERR_CODE(String str, UPLOAD_MEDIA_ERR_CODE upload_media_err_code) {
        this.swigName = str;
        int i11 = upload_media_err_code.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
