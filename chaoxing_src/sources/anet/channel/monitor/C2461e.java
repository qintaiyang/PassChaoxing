package anet.channel.monitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.monitor.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2461e {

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
    public double m1539a(double d10, double d11) {
        char c10;
        double d12 = d10 / d11;
        if (d12 < 8.0d) {
            if (this.f1441a != 0) {
                return this.f1451k;
            }
            this.f1451k = d12;
            return d12;
        }
        long j9 = this.f1441a;
        if (j9 == 0) {
            this.f1449i = d12;
            this.f1448h = d12;
            this.f1444d = d12 * 0.1d;
            this.f1443c = 0.02d * d12;
            this.f1445e = 0.1d * d12 * d12;
        } else if (j9 == 1) {
            this.f1450j = d12;
            this.f1448h = d12;
        } else {
            double d13 = this.f1450j;
            double d14 = d12 - d13;
            this.f1449i = d13;
            this.f1450j = d12;
            double d15 = d12 / 0.95d;
            this.f1442b = d15;
            this.f1447g = d15 - (this.f1448h * 0.95d);
            double dSqrt = Math.sqrt(this.f1444d);
            double d16 = this.f1447g;
            if (d16 >= 4.0d * dSqrt) {
                this.f1447g = (d16 * 0.75d) + (dSqrt * 2.0d);
                c10 = 1;
            } else if (d16 <= (-4.0d) * dSqrt) {
                this.f1447g = (dSqrt * (-1.0d)) + (d16 * 0.75d);
                c10 = 2;
            } else {
                c10 = 0;
            }
            double d17 = this.f1444d * 1.05d;
            double d18 = this.f1447g;
            double dMin = Math.min(Math.max(Math.abs(d17 - ((0.0025d * d18) * d18)), this.f1444d * 0.8d), this.f1444d * 1.25d);
            this.f1444d = dMin;
            double d19 = this.f1445e;
            double d20 = d19 / ((0.9025d * d19) + dMin);
            this.f1446f = d20;
            double d21 = this.f1448h + (1.0526315789473684d * d14) + (d20 * this.f1447g);
            this.f1448h = d21;
            if (c10 == 1) {
                this.f1448h = Math.min(d21, this.f1442b);
            } else if (c10 == 2) {
                this.f1448h = Math.max(d21, this.f1442b);
            }
            this.f1445e = (1.0d - (0.95d * this.f1446f)) * (this.f1445e + this.f1443c);
        }
        double d22 = this.f1448h;
        if (d22 < 0.0d) {
            double d23 = this.f1450j * 0.7d;
            this.f1451k = d23;
            this.f1448h = d23;
        } else {
            this.f1451k = d22;
        }
        return this.f1451k;
    }

    /* renamed from: a */
    public void m1540a() {
        this.f1441a = 0L;
        this.f1451k = 0.0d;
    }
}
