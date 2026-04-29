package com.baidu.mapapi.map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapapi.map.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4884a {

    /* renamed from: a */
    public final double f13300a;

    /* renamed from: b */
    public final double f13301b;

    /* renamed from: c */
    public final double f13302c;

    /* renamed from: d */
    public final double f13303d;

    /* renamed from: e */
    public final double f13304e;

    /* renamed from: f */
    public final double f13305f;

    /* renamed from: a */
    public boolean m14559a(double d11, double d12) {
        return this.f13300a <= d11 && d11 <= this.f13302c && this.f13301b <= d12 && d12 <= this.f13303d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("minX: " + this.f13300a);
        sb2.append(" minY: " + this.f13301b);
        sb2.append(" maxX: " + this.f13302c);
        sb2.append(" maxY: " + this.f13303d);
        sb2.append(" midX: " + this.f13304e);
        sb2.append(" midY: " + this.f13305f);
        return sb2.toString();
    }

    public C4884a(double d11, double d12, double d13, double d14) {
        this.f13300a = d11;
        this.f13301b = d13;
        this.f13302c = d12;
        this.f13303d = d14;
        this.f13304e = (d11 + d12) / 2.0d;
        this.f13305f = (d13 + d14) / 2.0d;
    }
}
