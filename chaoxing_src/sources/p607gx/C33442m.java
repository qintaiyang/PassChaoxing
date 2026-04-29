package p607gx;

import com.google.zxing.client.result.ParsedResultType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33442m extends AbstractC33446q {

    /* renamed from: b */
    public final double f128156b;

    /* renamed from: c */
    public final double f128157c;

    /* renamed from: d */
    public final double f128158d;

    /* renamed from: e */
    public final String f128159e;

    public C33442m(double d11, double d12, double d13, String str) {
        super(ParsedResultType.GEO);
        this.f128156b = d11;
        this.f128157c = d12;
        this.f128158d = d13;
        this.f128159e = str;
    }

    @Override // p607gx.AbstractC33446q
    /* renamed from: a */
    public String mo135393a() {
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append(this.f128156b);
        sb2.append(", ");
        sb2.append(this.f128157c);
        if (this.f128158d > 0.0d) {
            sb2.append(", ");
            sb2.append(this.f128158d);
            sb2.append('m');
        }
        if (this.f128159e != null) {
            sb2.append(" (");
            sb2.append(this.f128159e);
            sb2.append(')');
        }
        return sb2.toString();
    }

    /* renamed from: e */
    public double m135515e() {
        return this.f128158d;
    }

    /* renamed from: f */
    public String m135516f() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("geo:");
        sb2.append(this.f128156b);
        sb2.append(',');
        sb2.append(this.f128157c);
        if (this.f128158d > 0.0d) {
            sb2.append(',');
            sb2.append(this.f128158d);
        }
        if (this.f128159e != null) {
            sb2.append('?');
            sb2.append(this.f128159e);
        }
        return sb2.toString();
    }

    /* renamed from: g */
    public double m135517g() {
        return this.f128156b;
    }

    /* renamed from: h */
    public double m135518h() {
        return this.f128157c;
    }

    /* renamed from: i */
    public String m135519i() {
        return this.f128159e;
    }
}
