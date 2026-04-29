package com.huawei.hms.mlsdk.common;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MLException extends Exception {
    public static final int ANALYSIS_FAILURE = 11;
    public static final int AUTHENTICATION_REQUIRED = 15;
    public static final int DATA_MISSING = 14;
    public static final int DISCARDED = 1;
    public static final int DUPLICATE_FOUND = 8;
    public static final int EXCEED_RANGE = 13;
    public static final int HASH_MISS = 18;
    public static final int ILLEGAL_PARAMETER = 5;
    public static final int INACTIVE = 3;
    public static final int INNER = 2;
    public static final int INSUFFICIENT_RESOURCE = 10;
    public static final int INSUFFICIENT_SPACE = 17;
    public static final int INTERRUPTED = 12;
    public static final int NOT_SUPPORTED = 4;
    public static final int NO_FOUND = 7;
    public static final int NO_PERMISSION = 9;
    public static final int OVERDUE = 6;
    public static final int SUCCESS = 0;
    public static final int TFLITE_NOT_COMPATIBLE = 16;
    public static final int TOKEN_INVALID = 19;
    public static final int UNKNOWN = -1;
    private final int code;

    public MLException(String str, int i11) {
        super(str);
        this.code = i11;
    }

    public int getErrCode() {
        return this.code;
    }

    public MLException(String str, int i11, Throwable th2) {
        super(str, th2);
        this.code = i11;
    }
}
