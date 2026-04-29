package com.landicorp.tms_for_noack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class L_ResultCode {
    public static final int TRANS_DECODE_ERROR_BYTEFORMAT = 6;
    public static final String TRANS_DECODE_ERROR_BYTEFORMAT_MESSAGE = "Byte format error, prompt send command again.";
    public static final int TRANS_DECODE_ERROR_FRAMEFORMAT = 7;
    public static final String TRANS_DECODE_ERROR_FRAMEFORMAT_MESSAGE = "Frame format error, prompt send command again.";
    protected static final int TRANS_ERROR_ALREADY_OVER = 2;
    protected static final String TRANS_ERROR_ALREADY_OVER_MESSAGE = "Parse the wave data is already over!";
    public static final int TRANS_ERROR_BLUETOOTH_DISCONNECTED = 20;
    public static final String TRANS_ERROR_BLUETOOTH_DISCONNECTED_MESSAGE = "Bluetooth channel disconnected";
    public static final int TRANS_ERROR_DATA_TIMEOUT = 14;
    public static final String TRANS_ERROR_DATA_TIMEOUT_MESSAGE = "Timeout,prompt check the device is power on. ";
    protected static final int TRANS_ERROR_NOT_OVER = 1;
    protected static final String TRANS_ERROR_NOT_OVER_MESSAGE = "Parse the wave data isn't over!";
    public static final int TRANS_ERROR_RECORD_FAILED = 10;
    public static final String TRANS_ERROR_RECORD_FAILED_MESSAGE = "AudioRecord read data error, you must call openDevice again.";
    public static final int TRANS_ERROR_REPEAT = 17;
    public static final int TRANS_ERROR_SUBFRAME = 18;
    public static final int TRANS_ERROR_TIMEOUT = 5;
    public static final String TRANS_ERROR_TIMEOUT_MESSAGE = "Timeout,prompt check the device is power on. ";
    public static final int TRANS_ERROR_TRACK_FAILED = 9;
    public static final String TRANS_ERROR_TRACK_FAILED_MESSAGE = "AudioTrack write data error, you must call openDevice again.";
    public static final int TRANS_ERROR_UNKNOWN = 8;
    public static final String TRANS_ERROR_UNKNOWN_MESSAGE = "Unknown Error, call closeResource and open device again.";
    public static final int TRANS_ERROR_USER_CANCEL_FAILED = 13;
    public static final String TRANS_ERROR_USER_CANCEL_FAILED_MESSAGE = "Cancel failed.";
    public static final int TRANS_ERROR_USER_CANCEL_SUCCESS = 12;
    public static final String TRANS_ERROR_USER_CANCEL_SUCCESS_MESSAGE = "Cancel success.";
    public static final int TRANS_EXCHANGE_ERROR_STATE = 11;
    public static final String TRANS_EXCHANGE_ERROR_STATE_MESSAGE = "Exchage state error,prompt send command again.";
    public static final int TRANS_RECV_ERROR_HAS_NOISE = 3;
    public static final String TRANS_RECV_ERROR_HAS_NOISE_MESSAGE = "Failed to decode audio waveform, prompt send command again.";
    public static final int TRANS_RECV_ERROR_MALLOC_MEMORY = 4;
    public static final String TRANS_RECV_ERROR_MALLOC_MEMORY_MESSAGE = "Not enough memory, call closeAudioResource and open device again.";
    public static final int TRANS_SUCCESS = 0;
    private int Code;
    private String CodeDespriction;

    public int getCode() {
        return this.Code;
    }

    public String getCodeDespriction() {
        return this.CodeDespriction;
    }

    public void setCode(int i11) {
        this.Code = i11;
    }

    public void setCodeDespriction(String str) {
        this.CodeDespriction = str;
    }

    public L_ResultCode(int i11, String str) {
        this.Code = i11;
        this.CodeDespriction = str;
    }

    public void autoDespriction(int i11) {
        switch (i11) {
            case 1:
                setCodeDespriction(TRANS_ERROR_NOT_OVER_MESSAGE);
                break;
            case 2:
                setCodeDespriction(TRANS_ERROR_ALREADY_OVER_MESSAGE);
                break;
            case 3:
                setCodeDespriction("Failed to decode audio waveform, prompt send command again.");
                break;
            case 4:
                setCodeDespriction("Not enough memory, call closeAudioResource and open device again.");
                break;
            case 5:
                setCodeDespriction("Timeout,prompt check the device is power on. ");
                break;
            case 6:
                setCodeDespriction("Byte format error, prompt send command again.");
                break;
            case 7:
                setCodeDespriction("Frame format error, prompt send command again.");
                break;
            case 8:
            default:
                setCodeDespriction("Unknown Error, call closeResource and open device again.");
                break;
            case 9:
                setCodeDespriction("AudioTrack write data error, you must call openDevice again.");
                break;
            case 10:
                setCodeDespriction("AudioRecord read data error, you must call openDevice again.");
                break;
            case 11:
                setCodeDespriction("Exchage state error,prompt send command again.");
                break;
        }
    }
}
