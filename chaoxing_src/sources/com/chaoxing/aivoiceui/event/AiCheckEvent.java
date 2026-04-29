package com.chaoxing.aivoiceui.event;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCheckEvent {

    /* renamed from: a */
    public final CheckType f17468a;

    /* renamed from: b */
    public From f17469b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CheckType {
        check,
        cancel_check
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum From {
        non,
        home,
        activity_agent
    }

    /* renamed from: a */
    public static AiCheckEvent m20257a() {
        return new AiCheckEvent(CheckType.cancel_check);
    }

    /* renamed from: b */
    public static AiCheckEvent m20258b(From from) {
        AiCheckEvent aiCheckEvent = new AiCheckEvent(CheckType.check);
        aiCheckEvent.f17469b = from;
        return aiCheckEvent;
    }

    public AiCheckEvent(CheckType checkType) {
        this.f17468a = checkType;
    }
}
