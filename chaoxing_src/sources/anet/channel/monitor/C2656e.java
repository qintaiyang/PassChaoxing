package anet.channel.monitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.monitor.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2656e {

    /* renamed from: b */
    private double f2172b;

    /* renamed from: c */
    private double f2173c;

    /* renamed from: d */
    private double f2174d;

    /* renamed from: e */
    private double f2175e;

    /* renamed from: f */
    private double f2176f;

    /* renamed from: g */
    private double f2177g;

    /* renamed from: h */
    private double f2178h;

    /* renamed from: a */
    private long f2171a = 0;

    /* renamed from: i */
    private double f2179i = 0.0d;

    /* renamed from: j */
    private double f2180j = 0.0d;

    /* renamed from: k */
    private double f2181k = 0.0d;

    /* renamed from: a */
    public double m2475a(double d11, double d12) {
        char c11;
        double d13 = d11 / d12;
        if (d13 < 8.0d) {
            if (this.f2171a != 0) {
                return this.f2181k;
            }
            this.f2181k = d13;
            return d13;
        }
        long j11 = this.f2171a;
        if (j11 == 0) {
            this.f2179i = d13;
            this.f2178h = d13;
            this.f2174d = d13 * 0.1d;
            this.f2173c = 0.02d * d13;
            this.f2175e = 0.1d * d13 * d13;
        } else if (j11 == 1) {
            this.f2180j = d13;
            this.f2178h = d13;
        } else {
            double d14 = this.f2180j;
            double d15 = d13 - d14;
            this.f2179i = d14;
            this.f2180j = d13;
            double d16 = d13 / 0.95d;
            this.f2172b = d16;
            this.f2177g = d16 - (this.f2178h * 0.95d);
            double dSqrt = Math.sqrt(this.f2174d);
            double d17 = this.f2177g;
            if (d17 >= 4.0d * dSqrt) {
                this.f2177g = (d17 * 0.75d) + (dSqrt * 2.0d);
                c11 = 1;
            } else if (d17 <= (-4.0d) * dSqrt) {
                this.f2177g = (dSqrt * (-1.0d)) + (d17 * 0.75d);
                c11 = 2;
            } else {
                c11 = 0;
            }
            double d18 = this.f2174d * 1.05d;
            double d19 = this.f2177g;
            double dMin = Math.min(Math.max(Math.abs(d18 - ((0.0025d * d19) * d19)), this.f2174d * 0.8d), this.f2174d * 1.25d);
            this.f2174d = dMin;
            double d21 = this.f2175e;
            double d22 = d21 / ((0.9025d * d21) + dMin);
            this.f2176f = d22;
            double d23 = this.f2178h + (1.0526315789473684d * d15) + (d22 * this.f2177g);
            this.f2178h = d23;
            if (c11 == 1) {
                this.f2178h = Math.min(d23, this.f2172b);
            } else if (c11 == 2) {
                this.f2178h = Math.max(d23, this.f2172b);
            }
            this.f2175e = (1.0d - (0.95d * this.f2176f)) * (this.f2175e + this.f2173c);
        }
        double d24 = this.f2178h;
        if (d24 < 0.0d) {
            double d25 = this.f2180j * 0.7d;
            this.f2181k = d25;
            this.f2178h = d25;
        } else {
            this.f2181k = d24;
        }
        return this.f2181k;
    }

    /* renamed from: a */
    public void m2476a() {
        this.f2171a = 0L;
        this.f2181k = 0.0d;
    }
}
