package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class DOWNLOAD_MEDIA_ERR_CODE {
    public static final DOWNLOAD_MEDIA_ERR_CODE DOWNLOAD_MEDIA_ERR_CONCURRENCY_LIMIT_EXCEEDED;
    public static final DOWNLOAD_MEDIA_ERR_CODE DOWNLOAD_MEDIA_ERR_FAILURE;
    public static final DOWNLOAD_MEDIA_ERR_CODE DOWNLOAD_MEDIA_ERR_INTERRUPTED;
    public static final DOWNLOAD_MEDIA_ERR_CODE DOWNLOAD_MEDIA_ERR_INVALID_ARGUMENT;
    public static final DOWNLOAD_MEDIA_ERR_CODE DOWNLOAD_MEDIA_ERR_NOT_EXIST;
    public static final DOWNLOAD_MEDIA_ERR_CODE DOWNLOAD_MEDIA_ERR_NOT_INITIALIZED;
    public static final DOWNLOAD_MEDIA_ERR_CODE DOWNLOAD_MEDIA_ERR_NOT_LOGGED_IN;
    public static final DOWNLOAD_MEDIA_ERR_CODE DOWNLOAD_MEDIA_ERR_OK;
    public static final DOWNLOAD_MEDIA_ERR_CODE DOWNLOAD_MEDIA_ERR_TIMEOUT;
    private static int swigNext;
    private static DOWNLOAD_MEDIA_ERR_CODE[] swigValues;
    private final String swigName;
    private final int swigValue;

    private DOWNLOAD_MEDIA_ERR_CODE(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code = new DOWNLOAD_MEDIA_ERR_CODE("DOWNLOAD_MEDIA_ERR_OK", 0);
        DOWNLOAD_MEDIA_ERR_OK = download_media_err_code;
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code2 = new DOWNLOAD_MEDIA_ERR_CODE("DOWNLOAD_MEDIA_ERR_FAILURE", 1);
        DOWNLOAD_MEDIA_ERR_FAILURE = download_media_err_code2;
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code3 = new DOWNLOAD_MEDIA_ERR_CODE("DOWNLOAD_MEDIA_ERR_INVALID_ARGUMENT", 2);
        DOWNLOAD_MEDIA_ERR_INVALID_ARGUMENT = download_media_err_code3;
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code4 = new DOWNLOAD_MEDIA_ERR_CODE("DOWNLOAD_MEDIA_ERR_TIMEOUT", 3);
        DOWNLOAD_MEDIA_ERR_TIMEOUT = download_media_err_code4;
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code5 = new DOWNLOAD_MEDIA_ERR_CODE("DOWNLOAD_MEDIA_ERR_NOT_EXIST", 4);
        DOWNLOAD_MEDIA_ERR_NOT_EXIST = download_media_err_code5;
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code6 = new DOWNLOAD_MEDIA_ERR_CODE("DOWNLOAD_MEDIA_ERR_CONCURRENCY_LIMIT_EXCEEDED", 5);
        DOWNLOAD_MEDIA_ERR_CONCURRENCY_LIMIT_EXCEEDED = download_media_err_code6;
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code7 = new DOWNLOAD_MEDIA_ERR_CODE("DOWNLOAD_MEDIA_ERR_INTERRUPTED", 6);
        DOWNLOAD_MEDIA_ERR_INTERRUPTED = download_media_err_code7;
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code8 = new DOWNLOAD_MEDIA_ERR_CODE("DOWNLOAD_MEDIA_ERR_NOT_INITIALIZED", 101);
        DOWNLOAD_MEDIA_ERR_NOT_INITIALIZED = download_media_err_code8;
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code9 = new DOWNLOAD_MEDIA_ERR_CODE("DOWNLOAD_MEDIA_ERR_NOT_LOGGED_IN", 102);
        DOWNLOAD_MEDIA_ERR_NOT_LOGGED_IN = download_media_err_code9;
        swigValues = new DOWNLOAD_MEDIA_ERR_CODE[]{download_media_err_code, download_media_err_code2, download_media_err_code3, download_media_err_code4, download_media_err_code5, download_media_err_code6, download_media_err_code7, download_media_err_code8, download_media_err_code9};
        swigNext = 0;
    }

    public static DOWNLOAD_MEDIA_ERR_CODE swigToEnum(int i11) {
        DOWNLOAD_MEDIA_ERR_CODE[] download_media_err_codeArr = swigValues;
        if (i11 < download_media_err_codeArr.length && i11 >= 0) {
            DOWNLOAD_MEDIA_ERR_CODE download_media_err_code = download_media_err_codeArr[i11];
            if (download_media_err_code.swigValue == i11) {
                return download_media_err_code;
            }
        }
        int i12 = 0;
        while (true) {
            DOWNLOAD_MEDIA_ERR_CODE[] download_media_err_codeArr2 = swigValues;
            if (i12 >= download_media_err_codeArr2.length) {
                return (DOWNLOAD_MEDIA_ERR_CODE) AgoraRtmServiceJNI.swigToEnumOnError(i11, DOWNLOAD_MEDIA_ERR_FAILURE);
            }
            DOWNLOAD_MEDIA_ERR_CODE download_media_err_code2 = download_media_err_codeArr2[i12];
            if (download_media_err_code2.swigValue == i11) {
                return download_media_err_code2;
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

    private DOWNLOAD_MEDIA_ERR_CODE(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private DOWNLOAD_MEDIA_ERR_CODE(String str, DOWNLOAD_MEDIA_ERR_CODE download_media_err_code) {
        this.swigName = str;
        int i11 = download_media_err_code.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
