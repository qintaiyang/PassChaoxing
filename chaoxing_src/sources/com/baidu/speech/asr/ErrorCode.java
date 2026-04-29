package com.baidu.speech.asr;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ErrorCode {
    public static final int RECOGNIZER_OK = 0;
    public static final int RECORDING_EXCEPTION = 1001;
    public static final int RECORDING_FILE_OPEN_FAIL = 1005;
    public static final int RECORDING_INTERRUPT = 1003;
    public static final int RECORDING_NO_PERMISSION = 1002;
    public static final int RECORDING_OPEN_FAIL = 1004;

    public String getDesc(int i11) {
        return "";
    }

    public String getMessage(int i11) {
        String desc = getDesc(i11);
        if (desc != null) {
            return desc;
        }
        return "错误:" + i11;
    }
}
