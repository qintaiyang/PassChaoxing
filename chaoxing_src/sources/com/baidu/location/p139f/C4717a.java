package com.baidu.location.p139f;

/* renamed from: com.baidu.location.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4717a {

    /* renamed from: a */
    public int f11393a;

    /* renamed from: b */
    public long f11394b;

    /* renamed from: c */
    public int f11395c;

    /* renamed from: d */
    public int f11396d;

    /* renamed from: e */
    public int f11397e;

    /* renamed from: f */
    public int f11398f;

    /* renamed from: g */
    public long f11399g;

    /* renamed from: h */
    public int f11400h;

    /* renamed from: i */
    public char f11401i;

    /* renamed from: j */
    public int f11402j;

    /* renamed from: k */
    public boolean f11403k;

    /* renamed from: l */
    public int f11404l;

    /* renamed from: m */
    public int f11405m;

    /* renamed from: n */
    public String f11406n;

    /* renamed from: o */
    public String f11407o;

    /* renamed from: p */
    public String f11408p;

    /* renamed from: q */
    public boolean f11409q;

    public C4717a() {
        this.f11393a = -1;
        this.f11394b = -1L;
        this.f11395c = -1;
        this.f11396d = -1;
        this.f11397e = Integer.MAX_VALUE;
        this.f11398f = Integer.MAX_VALUE;
        this.f11399g = 0L;
        this.f11400h = -1;
        this.f11401i = '0';
        this.f11402j = Integer.MAX_VALUE;
        this.f11403k = false;
        this.f11404l = 0;
        this.f11405m = 0;
        this.f11406n = null;
        this.f11407o = null;
        this.f11408p = null;
        this.f11409q = false;
        this.f11399g = System.currentTimeMillis();
    }

    /* renamed from: a */
    public boolean m13482a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f11399g;
        return jCurrentTimeMillis - j11 > 0 && jCurrentTimeMillis - j11 < 3000;
    }

    public C4717a(int i11, long j11, int i12, int i13, int i14, char c11, int i15) {
        this.f11397e = Integer.MAX_VALUE;
        this.f11398f = Integer.MAX_VALUE;
        this.f11399g = 0L;
        this.f11402j = Integer.MAX_VALUE;
        this.f11403k = false;
        this.f11404l = 0;
        this.f11405m = 0;
        this.f11406n = null;
        this.f11407o = null;
        this.f11408p = null;
        this.f11409q = false;
        this.f11393a = i11;
        this.f11394b = j11;
        this.f11395c = i12;
        this.f11396d = i13;
        this.f11400h = i14;
        this.f11401i = c11;
        this.f11399g = System.currentTimeMillis();
        this.f11402j = i15;
    }

    /* renamed from: a */
    public boolean m13483a(C4717a c4717a) {
        if (this.f11393a != c4717a.f11393a || this.f11394b != c4717a.f11394b || this.f11396d != c4717a.f11396d || this.f11395c != c4717a.f11395c) {
            return false;
        }
        String str = this.f11407o;
        if (str == null || !str.equals(c4717a.f11407o)) {
            return this.f11407o == null && c4717a.f11407o == null;
        }
        return true;
    }

    /* renamed from: b */
    public boolean m13484b() {
        return this.f11393a > -1 && this.f11394b > 0;
    }

    /* renamed from: c */
    public boolean m13485c() {
        return this.f11393a == -1 && this.f11394b == -1 && this.f11396d == -1 && this.f11395c == -1;
    }

    /* renamed from: d */
    public boolean m13486d() {
        return this.f11393a > -1 && this.f11394b > -1 && this.f11396d == -1 && this.f11395c == -1;
    }

    /* renamed from: e */
    public boolean m13487e() {
        return this.f11393a > -1 && this.f11394b > -1 && this.f11396d > -1 && this.f11395c > -1;
    }

    public C4717a(C4717a c4717a) {
        this(c4717a.f11393a, c4717a.f11394b, c4717a.f11395c, c4717a.f11396d, c4717a.f11400h, c4717a.f11401i, c4717a.f11402j);
        this.f11399g = c4717a.f11399g;
        this.f11406n = c4717a.f11406n;
        this.f11404l = c4717a.f11404l;
        this.f11408p = c4717a.f11408p;
        this.f11405m = c4717a.f11405m;
        this.f11407o = c4717a.f11407o;
    }
}
