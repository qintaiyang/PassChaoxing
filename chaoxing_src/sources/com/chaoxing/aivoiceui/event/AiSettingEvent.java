package com.chaoxing.aivoiceui.event;

import com.chaoxing.aicore.persistent.message.AiPlatform;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSettingEvent {

    /* renamed from: a */
    public Type f17470a;

    /* renamed from: b */
    public boolean f17471b;

    /* renamed from: c */
    public boolean f17472c;

    /* renamed from: d */
    public int f17473d;

    /* renamed from: e */
    public AiPlatform f17474e = AiPlatform.star;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        ai_float,
        speak,
        profile
    }

    /* renamed from: a */
    public static AiSettingEvent m20259a(boolean z11) {
        AiSettingEvent aiSettingEvent = new AiSettingEvent(Type.ai_float);
        aiSettingEvent.f17471b = z11;
        return aiSettingEvent;
    }

    /* renamed from: b */
    public static AiSettingEvent m20260b(int i11) {
        AiSettingEvent aiSettingEvent = new AiSettingEvent(Type.profile);
        aiSettingEvent.f17473d = i11;
        return aiSettingEvent;
    }

    /* renamed from: c */
    public static AiSettingEvent m20261c(boolean z11) {
        AiSettingEvent aiSettingEvent = new AiSettingEvent(Type.speak);
        aiSettingEvent.f17472c = z11;
        return aiSettingEvent;
    }

    public AiSettingEvent(Type type) {
        this.f17470a = type;
    }
}
