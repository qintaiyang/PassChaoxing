package com.fanzhou.scholarship.document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.document.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5645b {

    /* renamed from: a */
    public int f17203a;

    /* renamed from: b */
    public String f17204b;

    /* renamed from: c */
    public long f17205c;

    /* renamed from: d */
    public int f17206d;

    /* renamed from: a */
    public int m18987a() {
        return this.f17203a;
    }

    /* renamed from: b */
    public int m18988b() {
        return this.f17206d;
    }

    /* renamed from: c */
    public String m18989c() {
        return this.f17204b;
    }

    /* renamed from: d */
    public long m18990d() {
        return this.f17205c;
    }

    /* renamed from: e */
    public void m18991e(int channel) {
        this.f17203a = channel;
    }

    public boolean equals(Object o9) {
        if (o9 instanceof C5645b) {
            C5645b c5645b = (C5645b) o9;
            if (this.f17204b != null && c5645b.m18989c() != null && this.f17204b.equals(c5645b.m18989c()) && this.f17203a == c5645b.m18987a()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m18992f(int count) {
        this.f17206d = count;
    }

    /* renamed from: g */
    public void m18993g(String keyword) {
        this.f17204b = keyword;
    }

    /* renamed from: h */
    public void m18994h(long searchTime) {
        this.f17205c = searchTime;
    }
}
