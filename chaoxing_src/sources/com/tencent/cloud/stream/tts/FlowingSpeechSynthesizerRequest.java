package com.tencent.cloud.stream.tts;

import com.tencent.cloud.stream.tts.core.p444ws.CommonRequest;
import java.util.Map;
import p1101xw.InterfaceC41491c;
import p643i2.AbstractC33807e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FlowingSpeechSynthesizerRequest extends CommonRequest {

    @InterfaceC41491c("Action")
    private String action;

    @InterfaceC41491c(AbstractC33807e.f129179h)
    private Integer appId;

    @InterfaceC41491c("Codec")
    private String codec;

    @InterfaceC41491c("EmotionCategory")
    private String emotionCategory;

    @InterfaceC41491c("EmotionIntensity")
    private Integer emotionIntensity;

    @InterfaceC41491c("EnableSubtitle")
    private Boolean enableSubtitle;

    @InterfaceC41491c("Expired")
    protected Long expired;

    @InterfaceC41491c("SampleRate")
    private Integer sampleRate;

    @InterfaceC41491c("SecretId")
    private String secretid;

    @InterfaceC41491c("SegmentRate")
    private Integer segmentRate;

    @InterfaceC41491c("SessionId")
    private String sessionId;

    @InterfaceC41491c("Speed")
    private Float speed;

    @InterfaceC41491c("Timestamp")
    protected Long timestamp;

    @InterfaceC41491c("VoiceType")
    private Integer voiceType;

    @InterfaceC41491c("Volume")
    private Float volume;

    public String getAction() {
        return this.action;
    }

    public Integer getAppId() {
        return this.appId;
    }

    public String getCodec() {
        return this.codec;
    }

    public String getEmotionCategory() {
        return this.emotionCategory;
    }

    public Integer getEmotionIntensity() {
        return this.emotionIntensity;
    }

    public Boolean getEnableSubtitle() {
        return this.enableSubtitle;
    }

    public Long getExpired() {
        return this.expired;
    }

    public Integer getSampleRate() {
        return this.sampleRate;
    }

    public String getSecretid() {
        return this.secretid;
    }

    public Integer getSegmentRate() {
        return this.segmentRate;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public Float getSpeed() {
        return this.speed;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public Integer getVoiceType() {
        return this.voiceType;
    }

    public Float getVolume() {
        return this.volume;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setAppId(Integer appId) {
        this.appId = appId;
    }

    public void setCodec(String codec) {
        this.codec = codec;
    }

    public void setEmotionCategory(String emotionCategory) {
        this.emotionCategory = emotionCategory;
    }

    public void setEmotionIntensity(Integer emotionIntensity) {
        this.emotionIntensity = emotionIntensity;
    }

    public void setEnableSubtitle(Boolean enableSubtitle) {
        this.enableSubtitle = enableSubtitle;
    }

    public void setExpired(Long expired) {
        this.expired = expired;
    }

    public void setSampleRate(Integer sampleRate) {
        this.sampleRate = sampleRate;
    }

    public void setSecretid(String secretid) {
        this.secretid = secretid;
    }

    public void setSegmentRate(Integer segmentRate) {
        this.segmentRate = segmentRate;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setSpeed(Float speed) {
        this.speed = speed;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public void setVoiceType(Integer voiceType) {
        this.voiceType = voiceType;
    }

    public void setVolume(Float volume) {
        this.volume = volume;
    }

    @Override // com.tencent.cloud.stream.tts.core.p444ws.CommonRequest
    public Map<String, Object> toTreeMap() throws SecurityException, NumberFormatException {
        Map<String, Object> treeMap = super.toTreeMap();
        if (treeMap != null) {
            for (String str : treeMap.keySet()) {
                if (treeMap.get(str) instanceof Float) {
                    float f11 = Float.parseFloat(treeMap.get(str).toString());
                    Float fValueOf = Float.valueOf(f11);
                    if (fValueOf.intValue() == f11) {
                        treeMap.put(str, Integer.valueOf(fValueOf.intValue()));
                    } else {
                        treeMap.put(str, fValueOf);
                    }
                }
            }
        }
        return treeMap;
    }
}
