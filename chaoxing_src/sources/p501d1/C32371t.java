package p501d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C32371t {

    /* renamed from: a */
    public final C32361j f125264a;

    /* renamed from: b */
    public int f125265b;

    /* renamed from: c */
    public String f125266c;

    /* renamed from: d */
    public int f125267d;

    /* renamed from: e */
    public a[] f125268e = new a[256];

    /* renamed from: f */
    public int f125269f = 1;

    /* renamed from: g */
    public C32359h f125270g = new C32359h(4096);

    /* renamed from: h */
    public int f125271h;

    /* renamed from: i */
    public a[] f125272i;

    /* renamed from: b */
    public AbstractC32370s m131917b(int i11, long j11) {
        int i12 = (((int) j11) + i11 + ((int) (j11 >>> 32))) & Integer.MAX_VALUE;
        a[] aVarArr = this.f125268e;
        for (a aVar = aVarArr[i12 % aVarArr.length]; aVar != null; aVar = aVar.f125274i) {
            if (aVar.f125258b == i11 && aVar.f125273h == i12 && aVar.f125262f == j11) {
                return aVar;
            }
        }
        int i13 = this.f125269f;
        this.f125270g.m131847f(i11).m131850i(j11);
        this.f125269f += 2;
        return m131926k(new a(i13, i11, j11, i12));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d1.t$a */
    public static class a extends AbstractC32370s {

        /* renamed from: h */
        public final int f125273h;

        /* renamed from: i */
        public a f125274i;

        public a(int i11, int i12, String str, String str2, String str3, long j11, int i13) {
            super(i11, i12, str, str2, str3, j11);
            this.f125273h = i13;
        }

        public a(int i11, int i12, String str, int i13) {
            super(i11, i12, null, null, str, 0L);
            this.f125273h = i13;
        }

        public a(int i11, int i12, String str, long j11, int i13) {
            super(i11, i12, null, null, str, j11);
            this.f125273h = i13;
        }

        public a(int i11, int i12, String str, String str2, int i13) {
            super(i11, i12, null, str, str2, 0L);
            this.f125273h = i13;
        }

        public a(int i11, int i12, long j11, int i13) {
            super(i11, i12, null, null, null, j11);
            this.f125273h = i13;
        }
    }

    /* renamed from: g */
    public int m131922g(int i11, int i12) {
        long j11;
        long j12;
        if (i11 < i12) {
            j11 = i11;
            j12 = i12;
        } else {
            j11 = i12;
            j12 = i11;
        }
        long j13 = j11 | (j12 << 32);
        int i13 = (i11 + 130 + i12) & Integer.MAX_VALUE;
        a[] aVarArr = this.f125268e;
        for (a aVar = aVarArr[i13 % aVarArr.length]; aVar != null; aVar = aVar.f125274i) {
            if (aVar.f125258b == 130 && aVar.f125273h == i13 && aVar.f125262f == j13) {
                return aVar.f125263g;
            }
        }
        a[] aVarArr2 = this.f125272i;
        int iM131923h = m131923h(this.f125264a.m131860a(aVarArr2[i11].f125261e, aVarArr2[i12].f125261e));
        m131926k(new a(this.f125271h, 130, j13, i13)).f125263g = iM131923h;
        return iM131923h;
    }

    /* renamed from: i */
    public final int m131924i(a aVar) {
        if (this.f125272i == null) {
            this.f125272i = new a[16];
        }
        int i11 = this.f125271h;
        a[] aVarArr = this.f125272i;
        if (i11 == aVarArr.length) {
            a[] aVarArr2 = new a[aVarArr.length * 2];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
            this.f125272i = aVarArr2;
        }
        a[] aVarArr3 = this.f125272i;
        int i12 = this.f125271h;
        this.f125271h = i12 + 1;
        aVarArr3[i12] = aVar;
        return m131926k(aVar).f125257a;
    }

    /* renamed from: k */
    public final a m131926k(a aVar) {
        int i11 = this.f125267d;
        a[] aVarArr = this.f125268e;
        if (i11 > (aVarArr.length * 3) / 4) {
            int length = aVarArr.length;
            int i12 = (length * 2) + 1;
            a[] aVarArr2 = new a[i12];
            for (int i13 = length - 1; i13 >= 0; i13--) {
                a aVar2 = this.f125268e[i13];
                while (aVar2 != null) {
                    int i14 = aVar2.f125273h % i12;
                    a aVar3 = aVar2.f125274i;
                    aVar2.f125274i = aVarArr2[i14];
                    aVarArr2[i14] = aVar2;
                    aVar2 = aVar3;
                }
            }
            this.f125268e = aVarArr2;
        }
        this.f125267d++;
        int i15 = aVar.f125273h;
        a[] aVarArr3 = this.f125268e;
        int length2 = i15 % aVarArr3.length;
        aVar.f125274i = aVarArr3[length2];
        aVarArr3[length2] = aVar;
        return aVar;
    }

    /* renamed from: l */
    public int m131927l(int i11, String str) {
        this.f125265b = i11;
        this.f125266c = str;
        return m131921f(7, str).f125257a;
    }

    public C32371t(C32361j c32361j) {
        this.f125264a = c32361j;
    }

    /* renamed from: a */
    public AbstractC32370s m131916a(int i11, int i12) {
        int i13 = (i11 + i12) & Integer.MAX_VALUE;
        a[] aVarArr = this.f125268e;
        for (a aVar = aVarArr[i13 % aVarArr.length]; aVar != null; aVar = aVar.f125274i) {
            if (aVar.f125258b == i11 && aVar.f125273h == i13 && aVar.f125262f == i12) {
                return aVar;
            }
        }
        this.f125270g.m131847f(i11).m131849h(i12);
        int i14 = this.f125269f;
        this.f125269f = i14 + 1;
        return m131926k(new a(i14, i11, i12, i13));
    }

    /* renamed from: c */
    public a m131918c(int i11, String str, String str2, String str3) {
        int iHashCode = ((str.hashCode() * str2.hashCode() * str3.hashCode()) + i11) & Integer.MAX_VALUE;
        a[] aVarArr = this.f125268e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f125274i) {
            if (aVar.f125258b == i11 && aVar.f125273h == iHashCode && aVar.f125259c.equals(str) && aVar.f125260d.equals(str2) && aVar.f125261e.equals(str3)) {
                return aVar;
            }
        }
        this.f125270g.m131846e(i11, m131921f(7, str).f125257a, m131919d(str2, str3));
        int i12 = this.f125269f;
        this.f125269f = i12 + 1;
        return m131926k(new a(i12, i11, str, str2, str3, 0L, iHashCode));
    }

    /* renamed from: d */
    public int m131919d(String str, String str2) {
        int iHashCode = ((str.hashCode() * str2.hashCode()) + 12) & Integer.MAX_VALUE;
        a[] aVarArr = this.f125268e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f125274i) {
            if (aVar.f125258b == 12 && aVar.f125273h == iHashCode && aVar.f125260d.equals(str) && aVar.f125261e.equals(str2)) {
                return aVar.f125257a;
            }
        }
        this.f125270g.m131846e(12, m131920e(str), m131920e(str2));
        int i11 = this.f125269f;
        this.f125269f = i11 + 1;
        return m131926k(new a(i11, 12, str, str2, iHashCode)).f125257a;
    }

    /* renamed from: e */
    public int m131920e(String str) {
        int iHashCode = (str.hashCode() + 1) & Integer.MAX_VALUE;
        a[] aVarArr = this.f125268e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f125274i) {
            if (aVar.f125258b == 1 && aVar.f125273h == iHashCode && aVar.f125261e.equals(str)) {
                return aVar.f125257a;
            }
        }
        this.f125270g.m131847f(1).m131852k(str);
        int i11 = this.f125269f;
        this.f125269f = i11 + 1;
        return m131926k(new a(i11, 1, str, iHashCode)).f125257a;
    }

    /* renamed from: f */
    public AbstractC32370s m131921f(int i11, String str) {
        int iHashCode = (str.hashCode() + i11) & Integer.MAX_VALUE;
        a[] aVarArr = this.f125268e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f125274i) {
            if (aVar.f125258b == i11 && aVar.f125273h == iHashCode && aVar.f125261e.equals(str)) {
                return aVar;
            }
        }
        this.f125270g.m131845d(i11, m131920e(str));
        int i12 = this.f125269f;
        this.f125269f = i12 + 1;
        return m131926k(new a(i12, i11, str, iHashCode));
    }

    /* renamed from: h */
    public int m131923h(String str) {
        int iHashCode = (str.hashCode() + 128) & Integer.MAX_VALUE;
        a[] aVarArr = this.f125268e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f125274i) {
            if (aVar.f125258b == 128 && aVar.f125273h == iHashCode && aVar.f125261e.equals(str)) {
                return aVar.f125257a;
            }
        }
        return m131924i(new a(this.f125271h, 128, str, iHashCode));
    }

    /* renamed from: j */
    public int m131925j(String str, int i11) {
        int iHashCode = (str.hashCode() + InterfaceC32369r.f125233q0 + i11) & Integer.MAX_VALUE;
        a[] aVarArr = this.f125268e;
        for (a aVar = aVarArr[iHashCode % aVarArr.length]; aVar != null; aVar = aVar.f125274i) {
            if (aVar.f125258b == 129 && aVar.f125273h == iHashCode && aVar.f125262f == i11 && aVar.f125261e.equals(str)) {
                return aVar.f125257a;
            }
        }
        return m131924i(new a(this.f125271h, InterfaceC32369r.f125233q0, str, i11, iHashCode));
    }
}
