package com.chaoxing.library.app.swipeback;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.swipeback.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8119a implements InterfaceC8124f {

    /* renamed from: c */
    public static final int f26418c = 40;

    /* renamed from: a */
    public C8123e f26419a;

    /* renamed from: b */
    public int f26420b = 500;

    /* renamed from: a */
    public void m31106a(boolean enable) {
        if (enable) {
            this.f26419a.m31116a(this);
        } else {
            this.f26419a.m31116a(this);
        }
    }

    /* renamed from: b */
    public void m31107b(int offset) {
        this.f26420b = offset;
    }

    @Override // com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipe(float percent, int px2) {
        C8123e c8123eM31111d = C8121c.m31111d(this.f26419a);
        if (c8123eM31111d != null) {
            c8123eM31111d.m31118c().setX(Math.min(((-this.f26420b) * Math.max(1.0f - percent, 0.0f)) + 40.0f, 0.0f));
            if (percent == 0.0f) {
                c8123eM31111d.m31118c().setX(0.0f);
            }
        }
    }

    @Override // com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        C8123e c8123eM31111d = C8121c.m31111d(this.f26419a);
        if (c8123eM31111d != null) {
            c8123eM31111d.m31118c().setX(0.0f);
        }
    }

    public C8119a(C8123e curActivity) {
        this.f26419a = curActivity;
    }

    @Override // com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onEdgeTouch() {
    }

    @Override // com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeBegin() {
    }
}
