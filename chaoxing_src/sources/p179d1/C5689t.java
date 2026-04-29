package p179d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5689t {

    /* renamed from: a */
    public final C5679j f17607a;

    /* renamed from: b */
    public int f17608b;

    /* renamed from: c */
    public String f17609c;

    /* renamed from: d */
    public int f17610d;

    /* renamed from: e */
    public a[] f17611e = new a[256];

    /* renamed from: f */
    public int f17612f = 1;

    /* renamed from: g */
    public C5677h f17613g = new C5677h(4096);

    /* renamed from: h */
    public int f17614h;

    /* renamed from: i */
    public a[] f17615i;

    /* renamed from: b */
    public AbstractC5688s m19162b(int i9, long j9) {
        int i10 = (((int) j9) + i9 + ((int) (j9 >>> 32))) & Integer.MAX_VALUE;
        a[] aVarArr = this.f17611e;
        for (a aVar = aVarArr[i10 % aVarArr.length]; aVar != null; aVar = aVar.f17617i) {
            if (aVar.f17601b == i9 && aVar.f17616h == i10 && aVar.f17605f == j9) {
                return aVar;
            }
        }
        int i11 = this.f17612f;
        this.f17613g.m19092f(i9).m19095i(j9);
        this.f17612f += 2;
        return m19171k(new a(i11, i9, j9, i10));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d1.t$a */
    public static class a extends AbstractC5688s {

        /* renamed from: h */
        public final int f17616h;

        /* renamed from: i */
        public a f17617i;

        public a(int i9, int i10, String str, String str2, String str3, long j9, int i11) {
            super(i9, i10, str, str2, str3, j9);
            this.f17616h = i11;
        }

        public a(int i9, int i10, String str, int i11) {
            super(i9, i10, null, null, str, 0L);
            this.f17616h = i11;
        }

        public a(int i9, int i10, String str, long j9, int i11) {
            super(i9, i10, null, null, str, j9);
            this.f17616h = i11;
        }

        public a(int i9, int i10, String str, String str2, int i11) {
            super(i9, i10, null, str, str2, 0L);
            this.f17616h = i11;
        }

        public a(int i9, int i10, long j9, int i11) {
            super(i9, i10, null, null, null, j9);
            this.f17616h = i11;
        }
    }

    /* renamed from: g */
    public int m19167g(int i9, int i10) {
        long j9;
        long j10;
        if (i9 < i10) {
            j9 = i9;
            j10 = i10;
        } else {
            j9 = i10;
            j10 = i9;
        }
        long j11 = j9 | (j10 << 32);
        int i11 = (i9 + InterfaceC5687r.f17579r0 + i10) & Integer.MAX_VALUE;
        a[] aVarArr = this.f17611e;
        for (a aVar = aVarArr[i11 % aVarArr.length]; aVar != null; aVar = aVar.f17617i) {
            if (aVar.f17601b == 130 && aVar.f17616h == i11 && aVar.f17605f == j11) {
                return aVar.f17606g;
            }
        }
        a[] aVarArr2 = this.f17615i;
        int iM19168h = m19168h(this.f17607a.m19105a(aVarArr2[i9].f17604e, aVarArr2[i10].f17604e));
        m19171k(new a(this.f17614h, InterfaceC5687r.f17579r0, j11, i11)).f17606g = iM19168h;
        return iM19168h;
    }

    /* renamed from: i */
    public final int m19169i(a aVar) {
        if (this.f17615i == null) {
            this.f17615i = new a[16];
        }
        int i9 = this.f17614h;
        a[] aVarArr = this.f17615i;
        if (i9 == aVarArr.length) {
            a[] aVarArr2 = new a[aVarArr.length * 2];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
            this.f17615i = aVarArr2;
        }
        a[] aVarArr3 = this.f17615i;
        int i10 = this.f17614h;
        this.f17614h = i10 + 1;
        aVarArr3[i10] = aVar;
        return m19171k(aVar).f17600a;
    }

    /* renamed from: k */
    public final a m19171k(a aVar) {
        int i9 = this.f17610d;
        a[] aVarArr = this.f17611e;
        if (i9 > (aVarArr.length * 3) / 4) {
            int length = aVarArr.length;
            int i10 = (length * 2) + 1;
            a[] aVarArr2 = new a[i10];
            for (int i11 = length - 1; i11 >= 0; i11--) {
                a aVar2 = this.f17611e[i11];
                while (aVar2 != null) {
                    int i12 = aVar2.f17616h % i10;
                    a aVar3 = aVar2.f17617i;
                    aVar2.f17617i = aVarArr2[i12];
                    aVarArr2[i12] = aVar2;
                    aVar2 = aVar3;
                }
            }
            this.f17611e = aVarArr2;
        }
        this.f17610d++;
        int i13 = aVar.f17616h;
        a[] aVarArr3 = this.f17611e;
        int length2 = i13 % aVarArr3.length;
        aVar.f17617i = aVarArr3[length2];
        aVarArr3[length2] = aVar;
        return aVar;
    }

    /* renamed from: l */
    public int m19172l(int i9, String str) {
        this.f17608b = i9;
        this.f17609c = str;
        return m19166f(7, str).f17600a;
    }

    public C5689t(C5679j c5679j) {
        this.f17607a = c5679j;
    }

    /* renamed from: a */
    public AbstractC5688s m19161a(int i9, int i10) {
        int i11 = (i9 + i10) & Integer.MAX_VALUE;
        a[] aVarArr = this.f17611e;
        for (a aVar = aVarArr[i11 % aVarArr.length]; aVar != null; aVar = aVar.f17617i) {
            if (aVar.f17601b == i9 && aVar.f17616h == i11 && aVar.f17605f == i10) {
                return aVar;
            }
        }
        this.f17613g.m19092f(i9).m19094h(i10);
        int i12 = this.f17612f;
        this.f17612f = i12 + 1;
        return m19171k(new a(i12, i9, i10, i11));
    }

    /* renamed from: c */
    public a m19163c(int i9, String str, String str2, String str3) {
        int iHashCode = ((str.hashCode() * str2.hashCode() * str3.hashCode()) + i9) & Integer.MAX_VALUE;
        a[] aVarArr = this.f17611e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f17617i) {
            if (aVar.f17601b == i9 && aVar.f17616h == iHashCode && aVar.f17602c.equals(str) && aVar.f17603d.equals(str2) && aVar.f17604e.equals(str3)) {
                return aVar;
            }
        }
        this.f17613g.m19091e(i9, m19166f(7, str).f17600a, m19164d(str2, str3));
        int i10 = this.f17612f;
        this.f17612f = i10 + 1;
        return m19171k(new a(i10, i9, str, str2, str3, 0L, iHashCode));
    }

    /* renamed from: d */
    public int m19164d(String str, String str2) {
        int iHashCode = ((str.hashCode() * str2.hashCode()) + 12) & Integer.MAX_VALUE;
        a[] aVarArr = this.f17611e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f17617i) {
            if (aVar.f17601b == 12 && aVar.f17616h == iHashCode && aVar.f17603d.equals(str) && aVar.f17604e.equals(str2)) {
                return aVar.f17600a;
            }
        }
        this.f17613g.m19091e(12, m19165e(str), m19165e(str2));
        int i9 = this.f17612f;
        this.f17612f = i9 + 1;
        return m19171k(new a(i9, 12, str, str2, iHashCode)).f17600a;
    }

    /* renamed from: e */
    public int m19165e(String str) {
        int iHashCode = (str.hashCode() + 1) & Integer.MAX_VALUE;
        a[] aVarArr = this.f17611e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f17617i) {
            if (aVar.f17601b == 1 && aVar.f17616h == iHashCode && aVar.f17604e.equals(str)) {
                return aVar.f17600a;
            }
        }
        this.f17613g.m19092f(1).m19097k(str);
        int i9 = this.f17612f;
        this.f17612f = i9 + 1;
        return m19171k(new a(i9, 1, str, iHashCode)).f17600a;
    }

    /* renamed from: f */
    public AbstractC5688s m19166f(int i9, String str) {
        int iHashCode = (str.hashCode() + i9) & Integer.MAX_VALUE;
        a[] aVarArr = this.f17611e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f17617i) {
            if (aVar.f17601b == i9 && aVar.f17616h == iHashCode && aVar.f17604e.equals(str)) {
                return aVar;
            }
        }
        this.f17613g.m19090d(i9, m19165e(str));
        int i10 = this.f17612f;
        this.f17612f = i10 + 1;
        return m19171k(new a(i10, i9, str, iHashCode));
    }

    /* renamed from: h */
    public int m19168h(String str) {
        int iHashCode = (str.hashCode() + 128) & Integer.MAX_VALUE;
        a[] aVarArr = this.f17611e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f17617i) {
            if (aVar.f17601b == 128 && aVar.f17616h == iHashCode && aVar.f17604e.equals(str)) {
                return aVar.f17600a;
            }
        }
        return m19169i(new a(this.f17614h, 128, str, iHashCode));
    }

    /* renamed from: j */
    public int m19170j(String str, int i9) {
        int iHashCode = (str.hashCode() + InterfaceC5687r.f17576q0 + i9) & Integer.MAX_VALUE;
        a[] aVarArr = this.f17611e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f17617i) {
            if (aVar.f17601b == 129 && aVar.f17616h == iHashCode && aVar.f17605f == i9 && aVar.f17604e.equals(str)) {
                return aVar.f17600a;
            }
        }
        return m19169i(new a(this.f17614h, InterfaceC5687r.f17576q0, str, i9, iHashCode));
    }
}
