package com.baidu.location.p110h;

import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.baidu.location.h.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4277f {

    /* renamed from: a */
    private static C4277f f10024a;

    /* renamed from: b */
    private static final double[] f10025b = {110.389648d, 105.070224d, 96.898845d, 95.617053d, 93.822557d, 91.387165d, 91.387165d, 89.079901d, 87.221341d, 86.259997d, 85.170461d, 85.234525d, 82.863261d, 81.901917d, 79.594685d, 80.395798d, 79.931142d, 77.800174d, 75.252622d, 73.490158d, 73.185732d, 73.874699d, 74.403435d, 74.099003d, 75.460905d, 76.77474d, 78.280852d, 78.15266d, 78.37698d, 78.8897d, 79.690818d, 81.196914d, 81.805762d, 83.888674d, 85.939538d, 87.862215d, 89.031847d, 90.057287d, 91.098741d, 92.156213d, 93.742421d, 95.825333d, 97.956327d, 97.123143d, 98.212679d, 99.206055d, 101.657471d, 102.52267d, 102.23427d, 105.022158d, 106.095662d, 107.858116d, 111.639396d, 109.588503d, 112.280343d, 117.792023d, 118.945559d, 114.203031d, 118.689303d, 123.143466d, 122.726858d, 120.932369d, 123.415857d, 122.374385d, 122.134054d, 121.586108d, 121.17271d, 120.676006d, 120.243409d, 122.790961d, 122.871076d, 121.300884d, 122.134052d, 123.736285d, 126.412019d, 128.559027d, 129.712627d, 131.218707d, 131.987795d, 133.622084d, 135.60888d, 131.378992d, 130.866224d, 128.623088d, 126.091572d, 124.393204d, 122.214164d, 119.65058d, 119.778772d, 118.561044d, 116.510192d, 114.811824d, 119.073776d, 116.446096d, 111.735536d, 110.389648d};

    /* renamed from: c */
    private static final double[] f10026c = {43.216755d, 42.378597d, 43.172612d, 44.421188d, 45.097508d, 45.565732d, 47.334548d, 48.687188d, 49.62362d, 48.947316d, 48.479092d, 47.334548d, 47.438596d, 46.03394d, 45.201556d, 43.344095d, 42.328663d, 41.395882d, 40.829126d, 39.955382d, 39.258748d, 38.361382d, 38.054394d, 37.168842d, 36.389553d, 35.362313d, 34.311457d, 32.587581d, 31.572149d, 30.781055d, 30.438642d, 29.77743d, 30.09623d, 28.714766d, 27.71114d, 27.581258d, 27.014504d, 27.781984d, 27.510415d, 26.506787d, 26.707513d, 27.959095d, 27.29788d, 23.649404d, 23.62579d, 21.677574d, 20.780213d, 21.323353d, 22.185291d, 22.315173d, 22.515897d, 16.802289d, 13.198973d, 0.693351d, 1.541191d, 10.504055d, 15.591095d, 17.892375d, 19.951383d, 22.187501d, 25.375613d, 25.617568d, 30.627458d, 31.082902d, 31.894166d, 32.503117d, 32.805056d, 34.256784d, 35.155304d, 36.90119d, 37.83411d, 37.940728d, 38.64708d, 38.966937d, 40.979374d, 41.253698d, 42.069802d, 42.48888d, 44.65045d, 44.691252d, 48.620679d, 48.091311d, 49.194151d, 50.032311d, 53.274665d, 53.627577d, 53.892257d, 52.987929d, 52.017425d, 50.230825d, 50.186707d, 47.495779d, 47.341379d, 46.503219d, 45.245983d, 43.216755d};

    /* renamed from: d */
    private LinkedList<b> f10027d;

    /* renamed from: com.baidu.location.h.f$a */
    public class a {

        /* renamed from: a */
        double f10028a;

        /* renamed from: b */
        double f10029b;

        public a(double d10, double d11) {
            this.f10028a = d10;
            this.f10029b = d11;
        }
    }

    /* renamed from: com.baidu.location.h.f$b */
    public class b {

        /* renamed from: a */
        a f10031a;

        /* renamed from: b */
        a f10032b;

        public b(a aVar, a aVar2) {
            this.f10031a = aVar;
            this.f10032b = aVar2;
        }

        /* renamed from: a */
        public double m10573a(a aVar) {
            C4277f c4277f = C4277f.this;
            a aVar2 = this.f10032b;
            double d10 = aVar2.f10028a;
            a aVar3 = this.f10031a;
            a aVar4 = c4277f.new a(d10 - aVar3.f10028a, aVar2.f10029b - aVar3.f10029b);
            C4277f c4277f2 = C4277f.this;
            double d11 = aVar.f10028a;
            a aVar5 = this.f10031a;
            a aVar6 = c4277f2.new a(d11 - aVar5.f10028a, aVar.f10029b - aVar5.f10029b);
            return (aVar4.f10028a * aVar6.f10029b) - (aVar4.f10029b * aVar6.f10028a);
        }

        /* renamed from: b */
        public boolean m10574b(a aVar) {
            return C4277f.this.m10571a(m10573a(aVar)) == 0 && aVar.f10028a < Math.max(this.f10031a.f10028a, this.f10032b.f10028a) + 1.0E-8d && aVar.f10028a > Math.min(this.f10031a.f10028a, this.f10032b.f10028a) - 1.0E-8d && aVar.f10029b < Math.max(this.f10031a.f10029b, this.f10032b.f10029b) + 1.0E-8d && aVar.f10029b > Math.min(this.f10031a.f10029b, this.f10032b.f10029b) - 1.0E-8d;
        }
    }

    /* renamed from: a */
    public int m10571a(double d10) {
        if (d10 < -1.0E-8d) {
            return -1;
        }
        return d10 > 1.0E-8d ? 1 : 0;
    }

    /* renamed from: a */
    public static C4277f m10570a() {
        if (f10024a == null) {
            f10024a = new C4277f();
        }
        return f10024a;
    }

    private C4277f() {
        this.f10027d = null;
        int length = f10025b.length;
        this.f10027d = new LinkedList<>();
        int i9 = 0;
        while (i9 < length - 1) {
            LinkedList<b> linkedList = this.f10027d;
            double[] dArr = f10025b;
            double d10 = dArr[i9] * 100000.0d;
            double[] dArr2 = f10026c;
            a aVar = new a(d10, dArr2[i9] * 100000.0d);
            i9++;
            linkedList.add(new b(aVar, new a(dArr[i9] * 100000.0d, dArr2[i9] * 100000.0d)));
        }
    }

    /* renamed from: a */
    public boolean m10572a(double d10, double d11) {
        int i9;
        try {
            try {
                a aVar = new a(d10 * 100000.0d, d11 * 100000.0d);
                Iterator<b> it = this.f10027d.iterator();
                i9 = 0;
                while (it.hasNext()) {
                    b next = it.next();
                    if (next.m10574b(aVar)) {
                        return true;
                    }
                    int iM10571a = m10571a(next.m10573a(aVar));
                    int iM10571a2 = m10571a(next.f10031a.f10029b - aVar.f10029b);
                    int iM10571a3 = m10571a(next.f10032b.f10029b - aVar.f10029b);
                    if (iM10571a > 0 && iM10571a2 <= 0 && iM10571a3 > 0) {
                        i9++;
                    }
                    if (iM10571a < 0 && iM10571a3 <= 0 && iM10571a2 > 0) {
                        i9--;
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
        return i9 != 0;
    }
}
