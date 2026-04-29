package com.fanzhou.scholarship.document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.document.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C25894b {

    /* renamed from: a */
    public int f99007a;

    /* renamed from: b */
    public String f99008b;

    /* renamed from: c */
    public long f99009c;

    /* renamed from: d */
    public int f99010d;

    /* renamed from: a */
    public int m105750a() {
        return this.f99007a;
    }

    /* renamed from: b */
    public int m105751b() {
        return this.f99010d;
    }

    /* renamed from: c */
    public String m105752c() {
        return this.f99008b;
    }

    /* renamed from: d */
    public long m105753d() {
        return this.f99009c;
    }

    /* renamed from: e */
    public void m105754e(int channel) {
        this.f99007a = channel;
    }

    public boolean equals(Object o11) {
        if (o11 instanceof C25894b) {
            C25894b c25894b = (C25894b) o11;
            if (this.f99008b != null && c25894b.m105752c() != null && this.f99008b.equals(c25894b.m105752c()) && this.f99007a == c25894b.m105750a()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m105755f(int count) {
        this.f99010d = count;
    }

    /* renamed from: g */
    public void m105756g(String keyword) {
        this.f99008b = keyword;
    }

    /* renamed from: h */
    public void m105757h(long searchTime) {
        this.f99009c = searchTime;
    }
}
