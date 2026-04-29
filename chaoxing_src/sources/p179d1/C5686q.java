package p179d1;

import com.alibaba.android.arouter.utils.C3209b;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import p179d1.C5689t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5686q {

    /* renamed from: a */
    public C5686q f17456a;

    /* renamed from: b */
    public final C5689t f17457b;

    /* renamed from: c */
    public final int f17458c;

    /* renamed from: d */
    public final int f17459d;

    /* renamed from: e */
    public final String f17460e;

    /* renamed from: f */
    public final int f17461f;

    /* renamed from: g */
    public final String f17462g;

    /* renamed from: h */
    public int f17463h;

    /* renamed from: i */
    public int f17464i;

    /* renamed from: j */
    public final C5677h f17465j;

    /* renamed from: k */
    public int f17466k;

    /* renamed from: l */
    public C5677h f17467l;

    /* renamed from: m */
    public C5684o f17468m;

    /* renamed from: n */
    public C5684o f17469n;

    /* renamed from: o */
    public C5684o f17470o;

    /* renamed from: p */
    public int[] f17471p;

    /* renamed from: q */
    public int[] f17472q;

    /* renamed from: r */
    public boolean f17473r;

    /* renamed from: s */
    public int f17474s;

    /* renamed from: a */
    public final void m19135a(C5684o c5684o) {
        C5684o c5684o2 = this.f17470o;
        c5684o2.f17449h = new C5681l(c5684o, c5684o2.f17449h);
    }

    /* renamed from: b */
    public int m19136b() {
        int i9 = this.f17465j.f17336b;
        if (i9 <= 0) {
            return 8;
        }
        if (i9 <= 65535) {
            this.f17457b.m19165e(C5680k.f17355a);
            int i10 = this.f17465j.f17336b + 26;
            if (this.f17467l == null) {
                return i10;
            }
            this.f17457b.m19165e(C5680k.f17356b);
            return i10 + this.f17467l.f17336b + 8;
        }
        throw new JSONException("Method too large: " + this.f17457b.f17609c + C3209b.f5673h + this.f17460e + " " + this.f17462g + ", length " + this.f17465j.f17336b);
    }

    /* renamed from: c */
    public final void m19137c() {
        C5684o c5684o = new C5684o();
        c5684o.f17447f = new C5683n(c5684o);
        C5677h c5677h = this.f17465j;
        c5684o.m19132d(c5677h.f17335a, c5677h.f17336b);
        this.f17469n.f17448g = c5684o;
        this.f17469n = c5684o;
        this.f17470o = null;
    }

    /* renamed from: d */
    public final void m19138d(int i9, int i10) {
        while (i9 < i10) {
            int i11 = this.f17472q[i9];
            C5677h c5677h = this.f17467l;
            int i12 = ((-67108864) & i11) >> 26;
            if (i12 == 0) {
                int i13 = i11 & C5683n.f17386M;
                int i14 = i11 & C5683n.f17385L;
                if (i14 == 4194304) {
                    c5677h.m19092f(i13);
                } else if (i14 == 8388608) {
                    C5677h c5677hM19092f = c5677h.m19092f(7);
                    C5689t c5689t = this.f17457b;
                    c5677hM19092f.m19096j(c5689t.m19166f(7, c5689t.f17615i[i13].f17604e).f17600a);
                } else {
                    if (i14 != 12582912) {
                        throw new AssertionError();
                    }
                    c5677h.m19092f(8).m19096j((int) this.f17457b.f17615i[i13].f17605f);
                }
            } else {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int i15 = i12 - 1;
                    if (i12 > 0) {
                        sb.append('[');
                        i12 = i15;
                    } else {
                        if ((i11 & C5683n.f17385L) == 8388608) {
                            sb.append('L');
                            sb.append(this.f17457b.f17615i[i11 & C5683n.f17386M].f17604e);
                            sb.append(';');
                        } else {
                            int i16 = i11 & C5683n.f17386M;
                            if (i16 == 1) {
                                sb.append('I');
                            } else if (i16 == 2) {
                                sb.append('F');
                            } else if (i16 == 3) {
                                sb.append('D');
                            } else if (i16 != 4) {
                                switch (i16) {
                                    case 9:
                                        sb.append('Z');
                                        break;
                                    case 10:
                                        sb.append('B');
                                        break;
                                    case 11:
                                        sb.append('C');
                                        break;
                                    case 12:
                                        sb.append('S');
                                        break;
                                    default:
                                        throw new AssertionError();
                                }
                            } else {
                                sb.append('J');
                            }
                        }
                        c5677h.m19092f(7).m19096j(this.f17457b.m19166f(7, sb.toString()).f17600a);
                    }
                }
            }
            i9++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m19139e() {
        char c10;
        int[] iArr = this.f17472q;
        int i9 = iArr[1];
        int i10 = iArr[2];
        int i11 = this.f17466k == 0 ? iArr[0] : (iArr[0] - this.f17471p[0]) - 1;
        int i12 = this.f17471p[1];
        int i13 = i9 - i12;
        if (i10 == 0) {
            switch (i13) {
                case -3:
                case -2:
                case -1:
                    c10 = 248;
                    break;
                case 0:
                    if (i11 < 64) {
                        c10 = 0;
                        break;
                    } else {
                        c10 = 251;
                        break;
                    }
                case 1:
                case 2:
                case 3:
                    c10 = 252;
                    break;
                default:
                    c10 = 255;
                    break;
            }
        } else if (i13 == 0 && i10 == 1) {
            c10 = i11 < 63 ? '@' : (char) 247;
        }
        if (c10 != 255) {
            int i14 = 3;
            for (int i15 = 0; i15 < i12 && i15 < i9; i15++) {
                if (this.f17472q[i14] != this.f17471p[i14]) {
                    c10 = 255;
                } else {
                    i14++;
                }
            }
        }
        if (c10 == 0) {
            this.f17467l.m19092f(i11);
            return;
        }
        if (c10 == '@') {
            this.f17467l.m19092f(i11 + 64);
            m19138d(i9 + 3, i9 + 4);
            return;
        }
        if (c10 == 247) {
            this.f17467l.m19092f(C5683n.f17408l).m19096j(i11);
            m19138d(i9 + 3, i9 + 4);
            return;
        }
        if (c10 == 248) {
            this.f17467l.m19092f(i13 + C5683n.f17410n).m19096j(i11);
            return;
        }
        if (c10 == 251) {
            this.f17467l.m19092f(C5683n.f17410n).m19096j(i11);
            return;
        }
        if (c10 == 252) {
            this.f17467l.m19092f(i13 + C5683n.f17410n).m19096j(i11);
            m19138d(i12 + 3, i9 + 3);
            return;
        }
        this.f17467l.m19092f(255).m19096j(i11).m19096j(i9);
        int i16 = i9 + 3;
        m19138d(3, i16);
        this.f17467l.m19096j(i10);
        m19138d(i16, i10 + i16);
    }

    /* renamed from: f */
    public void m19140f(C5677h c5677h) {
        c5677h.m19096j(this.f17458c).m19096j(this.f17459d).m19096j(this.f17461f);
        int i9 = 1;
        c5677h.m19096j(this.f17465j.f17336b > 0 ? 1 : 0);
        int i10 = this.f17465j.f17336b;
        if (i10 > 0) {
            int i11 = i10 + 12;
            C5677h c5677h2 = this.f17467l;
            if (c5677h2 != null) {
                i11 += c5677h2.f17336b + 8;
            } else {
                i9 = 0;
            }
            C5677h c5677hM19094h = c5677h.m19096j(this.f17457b.m19165e(C5680k.f17355a)).m19094h(i11).m19096j(this.f17463h).m19096j(this.f17464i).m19094h(this.f17465j.f17336b);
            C5677h c5677h3 = this.f17465j;
            c5677hM19094h.m19093g(c5677h3.f17335a, 0, c5677h3.f17336b);
            c5677h.m19096j(0);
            c5677h.m19096j(i9);
            if (this.f17467l != null) {
                C5677h c5677hM19096j = c5677h.m19096j(this.f17457b.m19165e(C5680k.f17356b)).m19094h(this.f17467l.f17336b + 2).m19096j(this.f17466k);
                C5677h c5677h4 = this.f17467l;
                c5677hM19096j.m19093g(c5677h4.f17335a, 0, c5677h4.f17336b);
            }
        }
    }

    /* renamed from: g */
    public void m19141g(int i9, int i10) {
        this.f17472q[i9] = i10;
    }

    /* renamed from: h */
    public void m19142h(int i9, String str, String str2, String str3) {
        this.f17474s = this.f17465j.f17336b;
        C5689t.a aVarM19163c = this.f17457b.m19163c(9, str, str2, str3);
        this.f17465j.m19090d(i9, aVarM19163c.f17600a);
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(i9, 0, aVarM19163c, this.f17457b);
        }
    }

    /* renamed from: i */
    public void m19143i() {
        if (this.f17471p != null) {
            if (this.f17467l == null) {
                this.f17467l = new C5677h(2048);
            }
            m19139e();
            this.f17466k++;
        }
        this.f17471p = this.f17472q;
        this.f17472q = null;
    }

    /* renamed from: j */
    public int m19144j(int i9, int i10, int i11) {
        int i12 = i10 + 3 + i11;
        int[] iArr = this.f17472q;
        if (iArr == null || iArr.length < i12) {
            this.f17472q = new int[i12];
        }
        int[] iArr2 = this.f17472q;
        iArr2[0] = i9;
        iArr2[1] = i10;
        iArr2[2] = i11;
        return 3;
    }

    /* renamed from: k */
    public void m19145k(int i9, int i10) {
        C5677h c5677h = this.f17465j;
        this.f17474s = c5677h.f17336b;
        if (i9 > 255 || i10 > 127 || i10 < -128) {
            c5677h.m19092f(C5680k.f17363i).m19090d(InterfaceC5687r.f17585t0, i9).m19096j(i10);
        } else {
            c5677h.m19092f(InterfaceC5687r.f17585t0).m19089c(i9, i10);
        }
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(InterfaceC5687r.f17585t0, i9, null, null);
        }
    }

    /* renamed from: l */
    public void m19146l(int i9) {
        C5677h c5677h = this.f17465j;
        this.f17474s = c5677h.f17336b;
        c5677h.m19092f(i9);
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(i9, 0, null, null);
            if ((i9 < 172 || i9 > 177) && i9 != 191) {
                return;
            }
            m19137c();
        }
    }

    /* renamed from: m */
    public void m19147m(int i9, int i10) {
        C5677h c5677h = this.f17465j;
        this.f17474s = c5677h.f17336b;
        if (i9 == 17) {
            c5677h.m19090d(i9, i10);
        } else {
            c5677h.m19089c(i9, i10);
        }
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(i9, i10, null, null);
        }
    }

    /* renamed from: n */
    public void m19148n(int i9, C5684o c5684o) {
        C5677h c5677h = this.f17465j;
        int i10 = c5677h.f17336b;
        this.f17474s = i10;
        int i11 = i9 >= 200 ? i9 - 33 : i9;
        if ((c5684o.f17443b & 4) != 0 && c5684o.f17444c - i10 < -32768) {
            throw new JSONException("not supported");
        }
        if (i11 != i9) {
            c5677h.m19092f(i9);
            C5677h c5677h2 = this.f17465j;
            c5684o.m19131c(c5677h2, c5677h2.f17336b - 1, true);
        } else {
            c5677h.m19092f(i11);
            C5677h c5677h3 = this.f17465j;
            c5684o.m19131c(c5677h3, c5677h3.f17336b - 1, false);
        }
        C5684o c5684o2 = this.f17470o;
        if (c5684o2 != null) {
            c5684o2.f17447f.m19117c(i11, 0, null, null);
            C5684o c5684oM19130b = c5684o.m19130b();
            c5684oM19130b.f17443b = (short) (c5684oM19130b.f17443b | 2);
            m19135a(c5684o);
            C5684o c5684o3 = i11 != 167 ? new C5684o() : null;
            if (c5684o3 != null) {
                m19149o(c5684o3);
            }
            if (i11 == 167) {
                m19137c();
            }
        }
    }

    /* renamed from: o */
    public void m19149o(C5684o c5684o) {
        boolean z9 = this.f17473r;
        C5677h c5677h = this.f17465j;
        this.f17473r = z9 | c5684o.m19132d(c5677h.f17335a, c5677h.f17336b);
        short s9 = c5684o.f17443b;
        if ((s9 & 1) != 0) {
            return;
        }
        C5684o c5684o2 = this.f17470o;
        if (c5684o2 != null) {
            if (c5684o.f17444c == c5684o2.f17444c) {
                c5684o2.f17443b = (short) ((s9 & 2) | c5684o2.f17443b);
                c5684o.f17447f = c5684o2.f17447f;
                return;
            }
            m19135a(c5684o);
        }
        C5684o c5684o3 = this.f17469n;
        if (c5684o3 != null) {
            if (c5684o.f17444c == c5684o3.f17444c) {
                c5684o3.f17443b = (short) (c5684o3.f17443b | (c5684o.f17443b & 2));
                c5684o.f17447f = c5684o3.f17447f;
                this.f17470o = c5684o3;
                return;
            }
            c5684o3.f17448g = c5684o;
        }
        this.f17469n = c5684o;
        this.f17470o = c5684o;
        c5684o.f17447f = new C5683n(c5684o);
    }

    /* renamed from: p */
    public void m19150p(int i9) {
        this.f17474s = this.f17465j.f17336b;
        AbstractC5688s abstractC5688sM19161a = this.f17457b.m19161a(3, i9);
        int i10 = abstractC5688sM19161a.f17600a;
        if (i10 >= 256) {
            this.f17465j.m19090d(19, i10);
        } else {
            this.f17465j.m19089c(18, i10);
        }
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(18, 0, abstractC5688sM19161a, this.f17457b);
        }
    }

    /* renamed from: q */
    public void m19151q(long j9) {
        this.f17474s = this.f17465j.f17336b;
        AbstractC5688s abstractC5688sM19162b = this.f17457b.m19162b(5, j9);
        this.f17465j.m19090d(20, abstractC5688sM19162b.f17600a);
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(18, 0, abstractC5688sM19162b, this.f17457b);
        }
    }

    /* renamed from: s */
    public void m19153s(String str) {
        this.f17474s = this.f17465j.f17336b;
        AbstractC5688s abstractC5688sM19166f = this.f17457b.m19166f(8, str);
        int i9 = abstractC5688sM19166f.f17600a;
        if (i9 >= 256) {
            this.f17465j.m19090d(19, i9);
        } else {
            this.f17465j.m19089c(18, i9);
        }
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(18, 0, abstractC5688sM19166f, this.f17457b);
        }
    }

    /* renamed from: t */
    public void m19154t(C5684o c5684o, int[] iArr, C5684o[] c5684oArr) {
        C5677h c5677h = this.f17465j;
        this.f17474s = c5677h.f17336b;
        c5677h.m19092f(InterfaceC5687r.f17522X0).m19093g(null, 0, (4 - (this.f17465j.f17336b % 4)) % 4);
        c5684o.m19131c(this.f17465j, this.f17474s, true);
        this.f17465j.m19094h(c5684oArr.length);
        for (int i9 = 0; i9 < c5684oArr.length; i9++) {
            this.f17465j.m19094h(iArr[i9]);
            c5684oArr[i9].m19131c(this.f17465j, this.f17474s, true);
        }
        m19157w(c5684o, c5684oArr);
    }

    /* renamed from: u */
    public void m19155u(int i9, int i10) {
        C5683n c5683n = this.f17468m.f17447f;
        c5683n.m19127o(this.f17457b, this.f17458c, this.f17462g, this.f17464i);
        c5683n.m19115a(this);
        C5684o c5684o = this.f17468m;
        c5684o.f17450i = C5684o.f17441s;
        int iMax = 0;
        while (c5684o != C5684o.f17441s) {
            C5684o c5684o2 = c5684o.f17450i;
            c5684o.f17450i = null;
            c5684o.f17443b = (short) (c5684o.f17443b | 8);
            int length = c5684o.f17447f.f17425c.length + c5684o.f17446e;
            if (length > iMax) {
                iMax = length;
            }
            for (C5681l c5681l = c5684o.f17449h; c5681l != null; c5681l = c5681l.f17369b) {
                C5684o c5684oM19130b = c5681l.f17368a.m19130b();
                if (c5684o.f17447f.m19121i(this.f17457b, c5684oM19130b.f17447f) && c5684oM19130b.f17450i == null) {
                    c5684oM19130b.f17450i = c5684o2;
                    c5684o2 = c5684oM19130b;
                }
            }
            c5684o = c5684o2;
        }
        for (C5684o c5684o3 = this.f17468m; c5684o3 != null; c5684o3 = c5684o3.f17448g) {
            if ((c5684o3.f17443b & 10) == 10) {
                c5684o3.f17447f.m19115a(this);
            }
            if ((c5684o3.f17443b & 8) == 0) {
                C5684o c5684o4 = c5684o3.f17448g;
                int i11 = c5684o3.f17444c;
                int i12 = (c5684o4 == null ? this.f17465j.f17336b : c5684o4.f17444c) - 1;
                if (i12 >= i11) {
                    for (int i13 = i11; i13 < i12; i13++) {
                        this.f17465j.f17335a[i13] = 0;
                    }
                    this.f17465j.f17335a[i12] = InterfaceC3351j.a.f6075J;
                    this.f17472q[m19144j(i11, 0, 1)] = this.f17457b.m19168h("java/lang/Throwable") | 8388608;
                    m19143i();
                    iMax = Math.max(iMax, 1);
                }
            }
        }
        this.f17463h = iMax;
    }

    /* renamed from: v */
    public void m19156v(int i9, String str, String str2, String str3, boolean z9) {
        this.f17474s = this.f17465j.f17336b;
        C5689t.a aVarM19163c = this.f17457b.m19163c(z9 ? 11 : 10, str, str2, str3);
        if (i9 == 185) {
            this.f17465j.m19090d(InterfaceC5687r.f17562l1, aVarM19163c.f17600a).m19089c(aVarM19163c.m19160a() >> 2, 0);
        } else {
            this.f17465j.m19090d(i9, aVarM19163c.f17600a);
        }
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(i9, 0, aVarM19163c, this.f17457b);
        }
    }

    /* renamed from: w */
    public final void m19157w(C5684o c5684o, C5684o[] c5684oArr) {
        C5684o c5684o2 = this.f17470o;
        if (c5684o2 != null) {
            c5684o2.f17447f.m19117c(InterfaceC5687r.f17522X0, 0, null, null);
            m19135a(c5684o);
            C5684o c5684oM19130b = c5684o.m19130b();
            c5684oM19130b.f17443b = (short) (c5684oM19130b.f17443b | 2);
            for (C5684o c5684o3 : c5684oArr) {
                m19135a(c5684o3);
                C5684o c5684oM19130b2 = c5684o3.m19130b();
                c5684oM19130b2.f17443b = (short) (c5684oM19130b2.f17443b | 2);
            }
            m19137c();
        }
    }

    /* renamed from: x */
    public void m19158x(int i9, String str) {
        this.f17474s = this.f17465j.f17336b;
        AbstractC5688s abstractC5688sM19166f = this.f17457b.m19166f(7, str);
        this.f17465j.m19090d(i9, abstractC5688sM19166f.f17600a);
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(i9, this.f17474s, abstractC5688sM19166f, this.f17457b);
        }
    }

    /* renamed from: y */
    public void m19159y(int i9, int i10) {
        C5677h c5677h = this.f17465j;
        this.f17474s = c5677h.f17336b;
        if (i10 < 4 && i9 != 169) {
            c5677h.m19092f((i9 < 54 ? ((i9 - 21) << 2) + 26 : ((i9 - 54) << 2) + 59) + i10);
        } else if (i10 >= 256) {
            c5677h.m19092f(C5680k.f17363i).m19090d(i9, i10);
        } else {
            c5677h.m19089c(i9, i10);
        }
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(i9, i10, null, null);
        }
        int i11 = (i9 == 22 || i9 == 24 || i9 == 55 || i9 == 57) ? i10 + 2 : i10 + 1;
        if (i11 > this.f17464i) {
            this.f17464i = i11;
        }
    }

    public C5686q(C5689t c5689t, int i9, String str, String str2, int i10) {
        int i11;
        this.f17457b = c5689t;
        if ("<init>".equals(str)) {
            i11 = 262144 | i9;
        } else {
            i11 = i9;
        }
        this.f17458c = i11;
        this.f17459d = c5689t.m19165e(str);
        this.f17460e = str;
        this.f17461f = c5689t.m19165e(str2);
        this.f17462g = str2;
        this.f17465j = new C5677h(i10);
        int iM19174b = C5690u.m19174b(str2) >> 2;
        this.f17464i = (i9 & 8) != 0 ? iM19174b - 1 : iM19174b;
        C5684o c5684o = new C5684o();
        this.f17468m = c5684o;
        m19149o(c5684o);
    }

    /* renamed from: r */
    public void m19152r(Class cls) {
        AbstractC5688s abstractC5688sM19166f;
        String strM19084a = C5676g.m19084a(cls);
        C5690u c5690uM19175f = C5690u.m19175f(strM19084a, 0, strM19084a.length());
        this.f17474s = this.f17465j.f17336b;
        int i9 = c5690uM19175f.f17653a;
        if (i9 == 12) {
            i9 = 10;
        }
        if (i9 == 10) {
            abstractC5688sM19166f = this.f17457b.m19166f(7, c5690uM19175f.f17654b.substring(c5690uM19175f.f17655c, c5690uM19175f.f17656d));
        } else {
            abstractC5688sM19166f = this.f17457b.m19166f(7, c5690uM19175f.m19177d());
        }
        int i10 = abstractC5688sM19166f.f17600a;
        if (i10 >= 256) {
            this.f17465j.m19090d(19, i10);
        } else {
            this.f17465j.m19089c(18, i10);
        }
        C5684o c5684o = this.f17470o;
        if (c5684o != null) {
            c5684o.f17447f.m19117c(18, 0, abstractC5688sM19166f, this.f17457b);
        }
    }
}
