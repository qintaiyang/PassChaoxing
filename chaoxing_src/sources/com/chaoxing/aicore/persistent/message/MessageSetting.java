package com.chaoxing.aicore.persistent.message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MessageSetting {

    /* renamed from: a */
    public boolean f17029a;

    /* renamed from: b */
    public boolean f17030b;

    /* renamed from: c */
    public boolean f17031c;

    /* renamed from: d */
    public long f17032d;

    /* renamed from: e */
    public Part f17033e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Part {
        all,
        extra
    }

    public MessageSetting() {
        this.f17029a = true;
        this.f17030b = true;
        this.f17033e = Part.all;
    }

    /* renamed from: a */
    public long m19347a() {
        return this.f17032d;
    }

    /* renamed from: b */
    public Part m19348b() {
        return this.f17033e;
    }

    /* renamed from: c */
    public boolean m19349c() {
        return this.f17030b;
    }

    /* renamed from: d */
    public boolean m19350d() {
        return this.f17029a;
    }

    /* renamed from: e */
    public boolean m19351e() {
        return this.f17031c;
    }

    /* renamed from: f */
    public void m19352f(long delay) {
        this.f17032d = delay;
    }

    /* renamed from: g */
    public void m19353g(boolean notifyUI) {
        this.f17030b = notifyUI;
    }

    /* renamed from: h */
    public void m19354h(Part part) {
        this.f17033e = part;
    }

    /* renamed from: i */
    public void m19355i(boolean save) {
        this.f17029a = save;
    }

    /* renamed from: j */
    public void m19356j(boolean scrollToEnd) {
        this.f17031c = scrollToEnd;
    }

    public MessageSetting(boolean notifyUI) {
        this.f17029a = true;
        this.f17030b = true;
        this.f17033e = Part.all;
        this.f17030b = notifyUI;
    }

    public MessageSetting(long delay) {
        this.f17029a = true;
        this.f17030b = true;
        this.f17033e = Part.all;
        this.f17032d = delay;
    }
}
