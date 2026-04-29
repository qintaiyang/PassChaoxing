package com.tencent.aai.model;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AudioRecognizeResult {
    private int code;
    private int endTime;
    private String message;
    private String resultJson;
    private final int seq;
    private final int sliceType;
    private int startTime;
    private final String text;
    private final String voiceId;

    public int getCode() {
        return this.code;
    }

    public int getEndTime() {
        return this.endTime;
    }

    public String getMessage() {
        return this.message;
    }

    public String getResultJson() {
        return this.resultJson;
    }

    public int getSeq() {
        return this.seq;
    }

    public int getSliceType() {
        return this.sliceType;
    }

    public int getStartTime() {
        return this.startTime;
    }

    public String getText() {
        return this.text;
    }

    public String getVoiceId() {
        return this.voiceId;
    }

    public AudioRecognizeResult(String str, int i11, String str2, int i12, String str3, int i13, int i14, int i15, String str4) {
        this.code = i12;
        this.message = str3;
        this.voiceId = str;
        this.seq = i11;
        this.text = str2;
        this.sliceType = i13;
        this.startTime = i14;
        this.endTime = i15;
        this.resultJson = str4;
    }
}
