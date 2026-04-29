package com.chaoxing.aicore.tts;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TTEvent {

    /* renamed from: a */
    public TTSEventType f17428a;

    /* renamed from: b */
    public String f17429b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TTSEventType {
        TTS_BEGIN,
        TTS_END,
        TTS_RESUME,
        TTS_PAUSE,
        TTS_ERROR
    }

    /* renamed from: a */
    public String m20182a() {
        return this.f17429b;
    }

    /* renamed from: b */
    public TTSEventType m20183b() {
        return this.f17428a;
    }

    /* renamed from: c */
    public void m20184c(String data) {
        this.f17429b = data;
    }

    /* renamed from: d */
    public void m20185d(TTSEventType eventType) {
        this.f17428a = eventType;
    }

    public TTEvent(TTSEventType eventType) {
        this.f17428a = eventType;
    }
}
