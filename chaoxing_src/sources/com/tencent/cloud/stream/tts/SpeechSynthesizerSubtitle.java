package com.tencent.cloud.stream.tts;

import p1101xw.InterfaceC41491c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SpeechSynthesizerSubtitle {

    @InterfaceC41491c("BeginIndex")
    private Integer beginIndex;

    @InterfaceC41491c("BeginTime")
    private Integer beginTime;

    @InterfaceC41491c("EndIndex")
    private Integer endIndex;

    @InterfaceC41491c("EndTime")
    private Integer endTime;

    @InterfaceC41491c("Phoneme")
    private String phoneme;

    @InterfaceC41491c("Text")
    private String text;

    public Integer getBeginIndex() {
        return this.beginIndex;
    }

    public Integer getBeginTime() {
        return this.beginTime;
    }

    public Integer getEndIndex() {
        return this.endIndex;
    }

    public Integer getEndTime() {
        return this.endTime;
    }

    public String getPhoneme() {
        return this.phoneme;
    }

    public String getText() {
        return this.text;
    }

    public void setBeginIndex(Integer beginIndex) {
        this.beginIndex = beginIndex;
    }

    public void setBeginTime(Integer beginTime) {
        this.beginTime = beginTime;
    }

    public void setEndIndex(Integer endIndex) {
        this.endIndex = endIndex;
    }

    public void setEndTime(Integer endTime) {
        this.endTime = endTime;
    }

    public void setPhoneme(String phoneme) {
        this.phoneme = phoneme;
    }

    public void setText(String text) {
        this.text = text;
    }
}
