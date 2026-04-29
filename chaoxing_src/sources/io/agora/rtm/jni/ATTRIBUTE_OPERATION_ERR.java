package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class ATTRIBUTE_OPERATION_ERR {
    public static final ATTRIBUTE_OPERATION_ERR ATTRIBUTE_OPERATION_ERR_FAILURE;
    public static final ATTRIBUTE_OPERATION_ERR ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT;
    public static final ATTRIBUTE_OPERATION_ERR ATTRIBUTE_OPERATION_ERR_NOT_INITIALIZED;
    public static final ATTRIBUTE_OPERATION_ERR ATTRIBUTE_OPERATION_ERR_NOT_READY;
    public static final ATTRIBUTE_OPERATION_ERR ATTRIBUTE_OPERATION_ERR_OK;
    public static final ATTRIBUTE_OPERATION_ERR ATTRIBUTE_OPERATION_ERR_SIZE_OVERFLOW;
    public static final ATTRIBUTE_OPERATION_ERR ATTRIBUTE_OPERATION_ERR_TIMEOUT;
    public static final ATTRIBUTE_OPERATION_ERR ATTRIBUTE_OPERATION_ERR_TOO_OFTEN;
    public static final ATTRIBUTE_OPERATION_ERR ATTRIBUTE_OPERATION_ERR_USER_NOT_FOUND;
    public static final ATTRIBUTE_OPERATION_ERR ATTRIBUTE_OPERATION_ERR_USER_NOT_LOGGED_IN;
    private static int swigNext;
    private static ATTRIBUTE_OPERATION_ERR[] swigValues;
    private final String swigName;
    private final int swigValue;

    private ATTRIBUTE_OPERATION_ERR(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err = new ATTRIBUTE_OPERATION_ERR("ATTRIBUTE_OPERATION_ERR_OK", 0);
        ATTRIBUTE_OPERATION_ERR_OK = attribute_operation_err;
        ATTRIBUTE_OPERATION_ERR attribute_operation_err2 = new ATTRIBUTE_OPERATION_ERR("ATTRIBUTE_OPERATION_ERR_NOT_READY", 1);
        ATTRIBUTE_OPERATION_ERR_NOT_READY = attribute_operation_err2;
        ATTRIBUTE_OPERATION_ERR attribute_operation_err3 = new ATTRIBUTE_OPERATION_ERR("ATTRIBUTE_OPERATION_ERR_FAILURE", 2);
        ATTRIBUTE_OPERATION_ERR_FAILURE = attribute_operation_err3;
        ATTRIBUTE_OPERATION_ERR attribute_operation_err4 = new ATTRIBUTE_OPERATION_ERR("ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT", 3);
        ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT = attribute_operation_err4;
        ATTRIBUTE_OPERATION_ERR attribute_operation_err5 = new ATTRIBUTE_OPERATION_ERR("ATTRIBUTE_OPERATION_ERR_SIZE_OVERFLOW", 4);
        ATTRIBUTE_OPERATION_ERR_SIZE_OVERFLOW = attribute_operation_err5;
        ATTRIBUTE_OPERATION_ERR attribute_operation_err6 = new ATTRIBUTE_OPERATION_ERR("ATTRIBUTE_OPERATION_ERR_TOO_OFTEN", 5);
        ATTRIBUTE_OPERATION_ERR_TOO_OFTEN = attribute_operation_err6;
        ATTRIBUTE_OPERATION_ERR attribute_operation_err7 = new ATTRIBUTE_OPERATION_ERR("ATTRIBUTE_OPERATION_ERR_USER_NOT_FOUND", 6);
        ATTRIBUTE_OPERATION_ERR_USER_NOT_FOUND = attribute_operation_err7;
        ATTRIBUTE_OPERATION_ERR attribute_operation_err8 = new ATTRIBUTE_OPERATION_ERR("ATTRIBUTE_OPERATION_ERR_TIMEOUT", 7);
        ATTRIBUTE_OPERATION_ERR_TIMEOUT = attribute_operation_err8;
        ATTRIBUTE_OPERATION_ERR attribute_operation_err9 = new ATTRIBUTE_OPERATION_ERR("ATTRIBUTE_OPERATION_ERR_NOT_INITIALIZED", 101);
        ATTRIBUTE_OPERATION_ERR_NOT_INITIALIZED = attribute_operation_err9;
        ATTRIBUTE_OPERATION_ERR attribute_operation_err10 = new ATTRIBUTE_OPERATION_ERR("ATTRIBUTE_OPERATION_ERR_USER_NOT_LOGGED_IN", 102);
        ATTRIBUTE_OPERATION_ERR_USER_NOT_LOGGED_IN = attribute_operation_err10;
        swigValues = new ATTRIBUTE_OPERATION_ERR[]{attribute_operation_err, attribute_operation_err2, attribute_operation_err3, attribute_operation_err4, attribute_operation_err5, attribute_operation_err6, attribute_operation_err7, attribute_operation_err8, attribute_operation_err9, attribute_operation_err10};
        swigNext = 0;
    }

    public static ATTRIBUTE_OPERATION_ERR swigToEnum(int i11) {
        ATTRIBUTE_OPERATION_ERR[] attribute_operation_errArr = swigValues;
        if (i11 < attribute_operation_errArr.length && i11 >= 0) {
            ATTRIBUTE_OPERATION_ERR attribute_operation_err = attribute_operation_errArr[i11];
            if (attribute_operation_err.swigValue == i11) {
                return attribute_operation_err;
            }
        }
        int i12 = 0;
        while (true) {
            ATTRIBUTE_OPERATION_ERR[] attribute_operation_errArr2 = swigValues;
            if (i12 >= attribute_operation_errArr2.length) {
                return (ATTRIBUTE_OPERATION_ERR) AgoraRtmServiceJNI.swigToEnumOnError(i11, ATTRIBUTE_OPERATION_ERR_FAILURE);
            }
            ATTRIBUTE_OPERATION_ERR attribute_operation_err2 = attribute_operation_errArr2[i12];
            if (attribute_operation_err2.swigValue == i11) {
                return attribute_operation_err2;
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

    private ATTRIBUTE_OPERATION_ERR(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private ATTRIBUTE_OPERATION_ERR(String str, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
        this.swigName = str;
        int i11 = attribute_operation_err.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
