package com.chaoxing.mobile.group.dao;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.dao.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14144f {

    /* renamed from: a */
    public String f48565a;

    /* renamed from: b */
    public long f48566b;

    /* renamed from: c */
    public int f48567c;

    /* renamed from: a */
    public int m54403a() {
        return this.f48567c;
    }

    /* renamed from: b */
    public String m54404b() {
        return this.f48565a;
    }

    /* renamed from: c */
    public long m54405c() {
        return this.f48566b;
    }

    /* renamed from: d */
    public void m54406d(int count) {
        this.f48567c = count;
    }

    /* renamed from: e */
    public void m54407e(String keyword) {
        this.f48565a = keyword;
    }

    public boolean equals(Object o11) {
        if (o11 instanceof C14144f) {
            C14144f c14144f = (C14144f) o11;
            if (this.f48565a != null && c14144f.m54404b() != null && this.f48565a.equals(c14144f.m54404b())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m54408f(long searchTime) {
        this.f48566b = searchTime;
    }
}
