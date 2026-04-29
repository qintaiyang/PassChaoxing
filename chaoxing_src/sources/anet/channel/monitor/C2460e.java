package anet.channel.monitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.monitor.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2460e {

    /* renamed from: b */
    private double f1442b;

    /* renamed from: c */
    private double f1443c;

    /* renamed from: d */
    private double f1444d;

    /* renamed from: e */
    private double f1445e;

    /* renamed from: f */
    private double f1446f;

    /* renamed from: g */
    private double f1447g;

    /* renamed from: h */
    private double f1448h;

    /* renamed from: a */
    private long f1441a = 0;

    /* renamed from: i */
    private double f1449i = 0.0d;

    /* renamed from: j */
    private double f1450j = 0.0d;

    /* renamed from: k */
    private double f1451k = 0.0d;

    /* renamed from: a */
    public double m1539a(double d2, double d3) {
        char c2;
        double d4 = d2 / d3;
        if (d4 < 8.0d) {
            if (this.f1441a != 0) {
                return this.f1451k;
            }
            this.f1451k = d4;
            return d4;
        }
        long j2 = this.f1441a;
        if (j2 == 0) {
            this.f1449i = d4;
            this.f1448h = d4;
            this.f1444d = d4 * 0.1d;
            this.f1443c = 0.02d * d4;
            this.f1445e = 0.1d * d4 * d4;
        } else if (j2 == 1) {
            this.f1450j = d4;
            this.f1448h = d4;
        } else {
            double d5 = this.f1450j;
            double d6 = d4 - d5;
            this.f1449i = d5;
            this.f1450j = d4;
            double d7 = d4 / 0.95d;
            this.f1442b = d7;
            this.f1447g = d7 - (this.f1448h * 0.95d);
            double dSqrt = Math.sqrt(this.f1444d);
            double d8 = this.f1447g;
            if (d8 >= 4.0d * dSqrt) {
                this.f1447g = (d8 * 0.75d) + (dSqrt * 2.0d);
                c2 = 1;
            } else if (d8 <= (-4.0d) * dSqrt) {
                this.f1447g = (dSqrt * (-1.0d)) + (d8 * 0.75d);
                c2 = 2;
            } else {
                c2 = 0;
            }
            double d10 = this.f1444d * 1.05d;
            double d11 = this.f1447g;
            double dMin = Math.min(Math.max(Math.abs(d10 - ((0.0025d * d11) * d11)), this.f1444d * 0.8d), this.f1444d * 1.25d);
            this.f1444d = dMin;
            double d12 = this.f1445e;
            double d13 = d12 / ((0.9025d * d12) + dMin);
            this.f1446f = d13;
            double d14 = this.f1448h + (1.0526315789473684d * d6) + (d13 * this.f1447g);
            this.f1448h = d14;
            if (c2 == 1) {
                this.f1448h = Math.min(d14, this.f1442b);
            } else if (c2 == 2) {
                this.f1448h = Math.max(d14, this.f1442b);
            }
            this.f1445e = (1.0d - (0.95d * this.f1446f)) * (this.f1445e + this.f1443c);
        }
        double d15 = this.f1448h;
        if (d15 < 0.0d) {
            double d16 = this.f1450j * 0.7d;
            this.f1451k = d16;
            this.f1448h = d16;
        } else {
            this.f1451k = d15;
        }
        return this.f1451k;
    }

    /* renamed from: a */
    public void m1540a() {
        this.f1441a = 0L;
        this.f1451k = 0.0d;
    }
}
