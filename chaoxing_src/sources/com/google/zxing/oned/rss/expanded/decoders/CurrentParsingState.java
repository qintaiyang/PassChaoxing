package com.google.zxing.oned.rss.expanded.decoders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class CurrentParsingState {

    /* renamed from: a */
    public int f101739a = 0;

    /* renamed from: b */
    public State f101740b = State.NUMERIC;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    /* renamed from: a */
    public int m108689a() {
        return this.f101739a;
    }

    /* renamed from: b */
    public void m108690b(int i11) {
        this.f101739a += i11;
    }

    /* renamed from: c */
    public boolean m108691c() {
        return this.f101740b == State.ALPHA;
    }

    /* renamed from: d */
    public boolean m108692d() {
        return this.f101740b == State.ISO_IEC_646;
    }

    /* renamed from: e */
    public boolean m108693e() {
        return this.f101740b == State.NUMERIC;
    }

    /* renamed from: f */
    public void m108694f() {
        this.f101740b = State.ALPHA;
    }

    /* renamed from: g */
    public void m108695g() {
        this.f101740b = State.ISO_IEC_646;
    }

    /* renamed from: h */
    public void m108696h() {
        this.f101740b = State.NUMERIC;
    }

    /* renamed from: i */
    public void m108697i(int i11) {
        this.f101739a = i11;
    }
}
