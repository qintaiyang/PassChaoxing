package p501d1;

import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import p501d1.C32371t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C32368q {

    /* renamed from: a */
    public C32368q f125113a;

    /* renamed from: b */
    public final C32371t f125114b;

    /* renamed from: c */
    public final int f125115c;

    /* renamed from: d */
    public final int f125116d;

    /* renamed from: e */
    public final String f125117e;

    /* renamed from: f */
    public final int f125118f;

    /* renamed from: g */
    public final String f125119g;

    /* renamed from: h */
    public int f125120h;

    /* renamed from: i */
    public int f125121i;

    /* renamed from: j */
    public final C32359h f125122j;

    /* renamed from: k */
    public int f125123k;

    /* renamed from: l */
    public C32359h f125124l;

    /* renamed from: m */
    public C32366o f125125m;

    /* renamed from: n */
    public C32366o f125126n;

    /* renamed from: o */
    public C32366o f125127o;

    /* renamed from: p */
    public int[] f125128p;

    /* renamed from: q */
    public int[] f125129q;

    /* renamed from: r */
    public boolean f125130r;

    /* renamed from: s */
    public int f125131s;

    /* renamed from: a */
    public final void m131890a(C32366o c32366o) {
        C32366o c32366o2 = this.f125127o;
        c32366o2.f125106h = new C32363l(c32366o, c32366o2.f125106h);
    }

    /* renamed from: b */
    public int m131891b() {
        int i11 = this.f125122j.f124993b;
        if (i11 <= 0) {
            return 8;
        }
        if (i11 <= 65535) {
            this.f125114b.m131920e(C32362k.f125012a);
            int i12 = this.f125122j.f124993b + 26;
            if (this.f125124l == null) {
                return i12;
            }
            this.f125114b.m131920e(C32362k.f125013b);
            return i12 + this.f125124l.f124993b + 8;
        }
        throw new JSONException("Method too large: " + this.f125114b.f125266c + C3734b.f7400h + this.f125117e + " " + this.f125119g + ", length " + this.f125122j.f124993b);
    }

    /* renamed from: c */
    public final void m131892c() {
        C32366o c32366o = new C32366o();
        c32366o.f125104f = new C32365n(c32366o);
        C32359h c32359h = this.f125122j;
        c32366o.m131887d(c32359h.f124992a, c32359h.f124993b);
        this.f125126n.f125105g = c32366o;
        this.f125126n = c32366o;
        this.f125127o = null;
    }

    /* renamed from: d */
    public final void m131893d(int i11, int i12) {
        while (i11 < i12) {
            int i13 = this.f125129q[i11];
            C32359h c32359h = this.f125124l;
            int i14 = ((-67108864) & i13) >> 26;
            if (i14 == 0) {
                int i15 = i13 & C32365n.f125043M;
                int i16 = i13 & C32365n.f125042L;
                if (i16 == 4194304) {
                    c32359h.m131847f(i15);
                } else if (i16 == 8388608) {
                    C32359h c32359hM131847f = c32359h.m131847f(7);
                    C32371t c32371t = this.f125114b;
                    c32359hM131847f.m131851j(c32371t.m131921f(7, c32371t.f125272i[i15].f125261e).f125257a);
                } else {
                    if (i16 != 12582912) {
                        throw new AssertionError();
                    }
                    c32359h.m131847f(8).m131851j((int) this.f125114b.f125272i[i15].f125262f);
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i17 = i14 - 1;
                    if (i14 > 0) {
                        sb2.append('[');
                        i14 = i17;
                    } else {
                        if ((i13 & C32365n.f125042L) == 8388608) {
                            sb2.append('L');
                            sb2.append(this.f125114b.f125272i[i13 & C32365n.f125043M].f125261e);
                            sb2.append(';');
                        } else {
                            int i18 = i13 & C32365n.f125043M;
                            if (i18 == 1) {
                                sb2.append('I');
                            } else if (i18 == 2) {
                                sb2.append('F');
                            } else if (i18 == 3) {
                                sb2.append('D');
                            } else if (i18 != 4) {
                                switch (i18) {
                                    case 9:
                                        sb2.append('Z');
                                        break;
                                    case 10:
                                        sb2.append('B');
                                        break;
                                    case 11:
                                        sb2.append('C');
                                        break;
                                    case 12:
                                        sb2.append('S');
                                        break;
                                    default:
                                        throw new AssertionError();
                                }
                            } else {
                                sb2.append('J');
                            }
                        }
                        c32359h.m131847f(7).m131851j(this.f125114b.m131921f(7, sb2.toString()).f125257a);
                    }
                }
            }
            i11++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m131894e() {
        char c11;
        int[] iArr = this.f125129q;
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = this.f125123k == 0 ? iArr[0] : (iArr[0] - this.f125128p[0]) - 1;
        int i14 = this.f125128p[1];
        int i15 = i11 - i14;
        if (i12 == 0) {
            switch (i15) {
                case -3:
                case -2:
                case -1:
                    c11 = 248;
                    break;
                case 0:
                    if (i13 < 64) {
                        c11 = 0;
                        break;
                    } else {
                        c11 = 251;
                        break;
                    }
                case 1:
                case 2:
                case 3:
                    c11 = 252;
                    break;
                default:
                    c11 = 255;
                    break;
            }
        } else if (i15 == 0 && i12 == 1) {
            c11 = i13 < 63 ? '@' : (char) 247;
        }
        if (c11 != 255) {
            int i16 = 3;
            for (int i17 = 0; i17 < i14 && i17 < i11; i17++) {
                if (this.f125129q[i16] != this.f125128p[i16]) {
                    c11 = 255;
                } else {
                    i16++;
                }
            }
        }
        if (c11 == 0) {
            this.f125124l.m131847f(i13);
            return;
        }
        if (c11 == '@') {
            this.f125124l.m131847f(i13 + 64);
            m131893d(i11 + 3, i11 + 4);
            return;
        }
        if (c11 == 247) {
            this.f125124l.m131847f(C32365n.f125065l).m131851j(i13);
            m131893d(i11 + 3, i11 + 4);
            return;
        }
        if (c11 == 248) {
            this.f125124l.m131847f(i15 + C32365n.f125067n).m131851j(i13);
            return;
        }
        if (c11 == 251) {
            this.f125124l.m131847f(C32365n.f125067n).m131851j(i13);
            return;
        }
        if (c11 == 252) {
            this.f125124l.m131847f(i15 + C32365n.f125067n).m131851j(i13);
            m131893d(i14 + 3, i11 + 3);
            return;
        }
        this.f125124l.m131847f(255).m131851j(i13).m131851j(i11);
        int i18 = i11 + 3;
        m131893d(3, i18);
        this.f125124l.m131851j(i12);
        m131893d(i18, i12 + i18);
    }

    /* renamed from: f */
    public void m131895f(C32359h c32359h) {
        c32359h.m131851j(this.f125115c).m131851j(this.f125116d).m131851j(this.f125118f);
        int i11 = 1;
        c32359h.m131851j(this.f125122j.f124993b > 0 ? 1 : 0);
        int i12 = this.f125122j.f124993b;
        if (i12 > 0) {
            int i13 = i12 + 12;
            C32359h c32359h2 = this.f125124l;
            if (c32359h2 != null) {
                i13 += c32359h2.f124993b + 8;
            } else {
                i11 = 0;
            }
            C32359h c32359hM131849h = c32359h.m131851j(this.f125114b.m131920e(C32362k.f125012a)).m131849h(i13).m131851j(this.f125120h).m131851j(this.f125121i).m131849h(this.f125122j.f124993b);
            C32359h c32359h3 = this.f125122j;
            c32359hM131849h.m131848g(c32359h3.f124992a, 0, c32359h3.f124993b);
            c32359h.m131851j(0);
            c32359h.m131851j(i11);
            if (this.f125124l != null) {
                C32359h c32359hM131851j = c32359h.m131851j(this.f125114b.m131920e(C32362k.f125013b)).m131849h(this.f125124l.f124993b + 2).m131851j(this.f125123k);
                C32359h c32359h4 = this.f125124l;
                c32359hM131851j.m131848g(c32359h4.f124992a, 0, c32359h4.f124993b);
            }
        }
    }

    /* renamed from: g */
    public void m131896g(int i11, int i12) {
        this.f125129q[i11] = i12;
    }

    /* renamed from: h */
    public void m131897h(int i11, String str, String str2, String str3) {
        this.f125131s = this.f125122j.f124993b;
        C32371t.a aVarM131918c = this.f125114b.m131918c(9, str, str2, str3);
        this.f125122j.m131845d(i11, aVarM131918c.f125257a);
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(i11, 0, aVarM131918c, this.f125114b);
        }
    }

    /* renamed from: i */
    public void m131898i() {
        if (this.f125128p != null) {
            if (this.f125124l == null) {
                this.f125124l = new C32359h(2048);
            }
            m131894e();
            this.f125123k++;
        }
        this.f125128p = this.f125129q;
        this.f125129q = null;
    }

    /* renamed from: j */
    public int m131899j(int i11, int i12, int i13) {
        int i14 = i12 + 3 + i13;
        int[] iArr = this.f125129q;
        if (iArr == null || iArr.length < i14) {
            this.f125129q = new int[i14];
        }
        int[] iArr2 = this.f125129q;
        iArr2[0] = i11;
        iArr2[1] = i12;
        iArr2[2] = i13;
        return 3;
    }

    /* renamed from: k */
    public void m131900k(int i11, int i12) {
        C32359h c32359h = this.f125122j;
        this.f125131s = c32359h.f124993b;
        if (i11 > 255 || i12 > 127 || i12 < -128) {
            c32359h.m131847f(C32362k.f125020i).m131845d(InterfaceC32369r.f125242t0, i11).m131851j(i12);
        } else {
            c32359h.m131847f(InterfaceC32369r.f125242t0).m131844c(i11, i12);
        }
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(InterfaceC32369r.f125242t0, i11, null, null);
        }
    }

    /* renamed from: l */
    public void m131901l(int i11) {
        C32359h c32359h = this.f125122j;
        this.f125131s = c32359h.f124993b;
        c32359h.m131847f(i11);
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(i11, 0, null, null);
            if ((i11 < 172 || i11 > 177) && i11 != 191) {
                return;
            }
            m131892c();
        }
    }

    /* renamed from: m */
    public void m131902m(int i11, int i12) {
        C32359h c32359h = this.f125122j;
        this.f125131s = c32359h.f124993b;
        if (i11 == 17) {
            c32359h.m131845d(i11, i12);
        } else {
            c32359h.m131844c(i11, i12);
        }
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(i11, i12, null, null);
        }
    }

    /* renamed from: n */
    public void m131903n(int i11, C32366o c32366o) {
        C32359h c32359h = this.f125122j;
        int i12 = c32359h.f124993b;
        this.f125131s = i12;
        int i13 = i11 >= 200 ? i11 - 33 : i11;
        if ((c32366o.f125100b & 4) != 0 && c32366o.f125101c - i12 < -32768) {
            throw new JSONException("not supported");
        }
        if (i13 != i11) {
            c32359h.m131847f(i11);
            C32359h c32359h2 = this.f125122j;
            c32366o.m131886c(c32359h2, c32359h2.f124993b - 1, true);
        } else {
            c32359h.m131847f(i13);
            C32359h c32359h3 = this.f125122j;
            c32366o.m131886c(c32359h3, c32359h3.f124993b - 1, false);
        }
        C32366o c32366o2 = this.f125127o;
        if (c32366o2 != null) {
            c32366o2.f125104f.m131872c(i13, 0, null, null);
            C32366o c32366oM131885b = c32366o.m131885b();
            c32366oM131885b.f125100b = (short) (c32366oM131885b.f125100b | 2);
            m131890a(c32366o);
            C32366o c32366o3 = i13 != 167 ? new C32366o() : null;
            if (c32366o3 != null) {
                m131904o(c32366o3);
            }
            if (i13 == 167) {
                m131892c();
            }
        }
    }

    /* renamed from: o */
    public void m131904o(C32366o c32366o) {
        boolean z11 = this.f125130r;
        C32359h c32359h = this.f125122j;
        this.f125130r = z11 | c32366o.m131887d(c32359h.f124992a, c32359h.f124993b);
        short s11 = c32366o.f125100b;
        if ((s11 & 1) != 0) {
            return;
        }
        C32366o c32366o2 = this.f125127o;
        if (c32366o2 != null) {
            if (c32366o.f125101c == c32366o2.f125101c) {
                c32366o2.f125100b = (short) ((s11 & 2) | c32366o2.f125100b);
                c32366o.f125104f = c32366o2.f125104f;
                return;
            }
            m131890a(c32366o);
        }
        C32366o c32366o3 = this.f125126n;
        if (c32366o3 != null) {
            if (c32366o.f125101c == c32366o3.f125101c) {
                c32366o3.f125100b = (short) (c32366o3.f125100b | (c32366o.f125100b & 2));
                c32366o.f125104f = c32366o3.f125104f;
                this.f125127o = c32366o3;
                return;
            }
            c32366o3.f125105g = c32366o;
        }
        this.f125126n = c32366o;
        this.f125127o = c32366o;
        c32366o.f125104f = new C32365n(c32366o);
    }

    /* renamed from: p */
    public void m131905p(int i11) {
        this.f125131s = this.f125122j.f124993b;
        AbstractC32370s abstractC32370sM131916a = this.f125114b.m131916a(3, i11);
        int i12 = abstractC32370sM131916a.f125257a;
        if (i12 >= 256) {
            this.f125122j.m131845d(19, i12);
        } else {
            this.f125122j.m131844c(18, i12);
        }
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(18, 0, abstractC32370sM131916a, this.f125114b);
        }
    }

    /* renamed from: q */
    public void m131906q(long j11) {
        this.f125131s = this.f125122j.f124993b;
        AbstractC32370s abstractC32370sM131917b = this.f125114b.m131917b(5, j11);
        this.f125122j.m131845d(20, abstractC32370sM131917b.f125257a);
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(18, 0, abstractC32370sM131917b, this.f125114b);
        }
    }

    /* renamed from: s */
    public void m131908s(String str) {
        this.f125131s = this.f125122j.f124993b;
        AbstractC32370s abstractC32370sM131921f = this.f125114b.m131921f(8, str);
        int i11 = abstractC32370sM131921f.f125257a;
        if (i11 >= 256) {
            this.f125122j.m131845d(19, i11);
        } else {
            this.f125122j.m131844c(18, i11);
        }
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(18, 0, abstractC32370sM131921f, this.f125114b);
        }
    }

    /* renamed from: t */
    public void m131909t(C32366o c32366o, int[] iArr, C32366o[] c32366oArr) {
        C32359h c32359h = this.f125122j;
        this.f125131s = c32359h.f124993b;
        c32359h.m131847f(InterfaceC32369r.f125179X0).m131848g(null, 0, (4 - (this.f125122j.f124993b % 4)) % 4);
        c32366o.m131886c(this.f125122j, this.f125131s, true);
        this.f125122j.m131849h(c32366oArr.length);
        for (int i11 = 0; i11 < c32366oArr.length; i11++) {
            this.f125122j.m131849h(iArr[i11]);
            c32366oArr[i11].m131886c(this.f125122j, this.f125131s, true);
        }
        m131912w(c32366o, c32366oArr);
    }

    /* renamed from: u */
    public void m131910u(int i11, int i12) {
        C32365n c32365n = this.f125125m.f125104f;
        c32365n.m131882o(this.f125114b, this.f125115c, this.f125119g, this.f125121i);
        c32365n.m131870a(this);
        C32366o c32366o = this.f125125m;
        c32366o.f125107i = C32366o.f125098s;
        int iMax = 0;
        while (c32366o != C32366o.f125098s) {
            C32366o c32366o2 = c32366o.f125107i;
            c32366o.f125107i = null;
            c32366o.f125100b = (short) (c32366o.f125100b | 8);
            int length = c32366o.f125104f.f125082c.length + c32366o.f125103e;
            if (length > iMax) {
                iMax = length;
            }
            for (C32363l c32363l = c32366o.f125106h; c32363l != null; c32363l = c32363l.f125026b) {
                C32366o c32366oM131885b = c32363l.f125025a.m131885b();
                if (c32366o.f125104f.m131876i(this.f125114b, c32366oM131885b.f125104f) && c32366oM131885b.f125107i == null) {
                    c32366oM131885b.f125107i = c32366o2;
                    c32366o2 = c32366oM131885b;
                }
            }
            c32366o = c32366o2;
        }
        for (C32366o c32366o3 = this.f125125m; c32366o3 != null; c32366o3 = c32366o3.f125105g) {
            if ((c32366o3.f125100b & 10) == 10) {
                c32366o3.f125104f.m131870a(this);
            }
            if ((c32366o3.f125100b & 8) == 0) {
                C32366o c32366o4 = c32366o3.f125105g;
                int i13 = c32366o3.f125101c;
                int i14 = (c32366o4 == null ? this.f125122j.f124993b : c32366o4.f125101c) - 1;
                if (i14 >= i13) {
                    for (int i15 = i13; i15 < i14; i15++) {
                        this.f125122j.f124992a[i15] = 0;
                    }
                    this.f125122j.f124992a[i14] = InterfaceC3877j.a.f7802J;
                    this.f125129q[m131899j(i13, 0, 1)] = this.f125114b.m131923h("java/lang/Throwable") | 8388608;
                    m131898i();
                    iMax = Math.max(iMax, 1);
                }
            }
        }
        this.f125120h = iMax;
    }

    /* renamed from: v */
    public void m131911v(int i11, String str, String str2, String str3, boolean z11) {
        this.f125131s = this.f125122j.f124993b;
        C32371t.a aVarM131918c = this.f125114b.m131918c(z11 ? 11 : 10, str, str2, str3);
        if (i11 == 185) {
            this.f125122j.m131845d(185, aVarM131918c.f125257a).m131844c(aVarM131918c.m131915a() >> 2, 0);
        } else {
            this.f125122j.m131845d(i11, aVarM131918c.f125257a);
        }
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(i11, 0, aVarM131918c, this.f125114b);
        }
    }

    /* renamed from: w */
    public final void m131912w(C32366o c32366o, C32366o[] c32366oArr) {
        C32366o c32366o2 = this.f125127o;
        if (c32366o2 != null) {
            c32366o2.f125104f.m131872c(InterfaceC32369r.f125179X0, 0, null, null);
            m131890a(c32366o);
            C32366o c32366oM131885b = c32366o.m131885b();
            c32366oM131885b.f125100b = (short) (c32366oM131885b.f125100b | 2);
            for (C32366o c32366o3 : c32366oArr) {
                m131890a(c32366o3);
                C32366o c32366oM131885b2 = c32366o3.m131885b();
                c32366oM131885b2.f125100b = (short) (c32366oM131885b2.f125100b | 2);
            }
            m131892c();
        }
    }

    /* renamed from: x */
    public void m131913x(int i11, String str) {
        this.f125131s = this.f125122j.f124993b;
        AbstractC32370s abstractC32370sM131921f = this.f125114b.m131921f(7, str);
        this.f125122j.m131845d(i11, abstractC32370sM131921f.f125257a);
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(i11, this.f125131s, abstractC32370sM131921f, this.f125114b);
        }
    }

    /* renamed from: y */
    public void m131914y(int i11, int i12) {
        C32359h c32359h = this.f125122j;
        this.f125131s = c32359h.f124993b;
        if (i12 < 4 && i11 != 169) {
            c32359h.m131847f((i11 < 54 ? ((i11 - 21) << 2) + 26 : ((i11 - 54) << 2) + 59) + i12);
        } else if (i12 >= 256) {
            c32359h.m131847f(C32362k.f125020i).m131845d(i11, i12);
        } else {
            c32359h.m131844c(i11, i12);
        }
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(i11, i12, null, null);
        }
        int i13 = (i11 == 22 || i11 == 24 || i11 == 55 || i11 == 57) ? i12 + 2 : i12 + 1;
        if (i13 > this.f125121i) {
            this.f125121i = i13;
        }
    }

    public C32368q(C32371t c32371t, int i11, String str, String str2, int i12) {
        int i13;
        this.f125114b = c32371t;
        if ("<init>".equals(str)) {
            i13 = 262144 | i11;
        } else {
            i13 = i11;
        }
        this.f125115c = i13;
        this.f125116d = c32371t.m131920e(str);
        this.f125117e = str;
        this.f125118f = c32371t.m131920e(str2);
        this.f125119g = str2;
        this.f125122j = new C32359h(i12);
        int iM131929b = C32372u.m131929b(str2) >> 2;
        this.f125121i = (i11 & 8) != 0 ? iM131929b - 1 : iM131929b;
        C32366o c32366o = new C32366o();
        this.f125125m = c32366o;
        m131904o(c32366o);
    }

    /* renamed from: r */
    public void m131907r(Class cls) {
        AbstractC32370s abstractC32370sM131921f;
        String strM131839a = C32358g.m131839a(cls);
        C32372u c32372uM131930f = C32372u.m131930f(strM131839a, 0, strM131839a.length());
        this.f125131s = this.f125122j.f124993b;
        int i11 = c32372uM131930f.f125310a;
        if (i11 == 12) {
            i11 = 10;
        }
        if (i11 == 10) {
            abstractC32370sM131921f = this.f125114b.m131921f(7, c32372uM131930f.f125311b.substring(c32372uM131930f.f125312c, c32372uM131930f.f125313d));
        } else {
            abstractC32370sM131921f = this.f125114b.m131921f(7, c32372uM131930f.m131932d());
        }
        int i12 = abstractC32370sM131921f.f125257a;
        if (i12 >= 256) {
            this.f125122j.m131845d(19, i12);
        } else {
            this.f125122j.m131844c(18, i12);
        }
        C32366o c32366o = this.f125127o;
        if (c32366o != null) {
            c32366o.f125104f.m131872c(18, 0, abstractC32370sM131921f, this.f125114b);
        }
    }
}
