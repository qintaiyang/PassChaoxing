package com.baidu.mapapi.map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapapi.map.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4358a {

    /* renamed from: a */
    public final double f11573a;

    /* renamed from: b */
    public final double f11574b;

    /* renamed from: c */
    public final double f11575c;

    /* renamed from: d */
    public final double f11576d;

    /* renamed from: e */
    public final double f11577e;

    /* renamed from: f */
    public final double f11578f;

    /* renamed from: a */
    public boolean m11278a(double d10, double d11) {
        return this.f11573a <= d10 && d10 <= this.f11575c && this.f11574b <= d11 && d11 <= this.f11576d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("minX: " + this.f11573a);
        sb.append(" minY: " + this.f11574b);
        sb.append(" maxX: " + this.f11575c);
        sb.append(" maxY: " + this.f11576d);
        sb.append(" midX: " + this.f11577e);
        sb.append(" midY: " + this.f11578f);
        return sb.toString();
    }

    public C4358a(double d10, double d11, double d12, double d13) {
        this.f11573a = d10;
        this.f11574b = d12;
        this.f11575c = d11;
        this.f11576d = d13;
        this.f11577e = (d10 + d11) / 2.0d;
        this.f11578f = (d12 + d13) / 2.0d;
    }
}
