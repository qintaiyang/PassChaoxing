package com.chaoxing.mobile.chat.widget.gif;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.gif.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10216c {

    /* renamed from: O */
    public static final int f34556O = 0;

    /* renamed from: P */
    public static final int f34557P = 1;

    /* renamed from: Q */
    public static final int f34558Q = 2;

    /* renamed from: R */
    public static final int f34559R = 4096;

    /* renamed from: A */
    public Bitmap f34560A;

    /* renamed from: H */
    public int f34567H;

    /* renamed from: I */
    public short[] f34568I;

    /* renamed from: J */
    public byte[] f34569J;

    /* renamed from: K */
    public byte[] f34570K;

    /* renamed from: L */
    public byte[] f34571L;

    /* renamed from: M */
    public Vector<a> f34572M;

    /* renamed from: N */
    public int f34573N;

    /* renamed from: a */
    public InputStream f34574a;

    /* renamed from: b */
    public int f34575b;

    /* renamed from: c */
    public int f34576c;

    /* renamed from: d */
    public int f34577d;

    /* renamed from: e */
    public boolean f34578e;

    /* renamed from: f */
    public int f34579f;

    /* renamed from: h */
    public int[] f34581h;

    /* renamed from: i */
    public int[] f34582i;

    /* renamed from: j */
    public int[] f34583j;

    /* renamed from: k */
    public int f34584k;

    /* renamed from: l */
    public int f34585l;

    /* renamed from: m */
    public int f34586m;

    /* renamed from: n */
    public int f34587n;

    /* renamed from: o */
    public boolean f34588o;

    /* renamed from: p */
    public boolean f34589p;

    /* renamed from: q */
    public int f34590q;

    /* renamed from: r */
    public int f34591r;

    /* renamed from: s */
    public int f34592s;

    /* renamed from: t */
    public int f34593t;

    /* renamed from: u */
    public int f34594u;

    /* renamed from: v */
    public int f34595v;

    /* renamed from: w */
    public int f34596w;

    /* renamed from: x */
    public int f34597x;

    /* renamed from: y */
    public int f34598y;

    /* renamed from: z */
    public Bitmap f34599z;

    /* renamed from: g */
    public int f34580g = 1;

    /* renamed from: B */
    public byte[] f34561B = new byte[256];

    /* renamed from: C */
    public int f34562C = 0;

    /* renamed from: D */
    public int f34563D = 0;

    /* renamed from: E */
    public int f34564E = 0;

    /* renamed from: F */
    public boolean f34565F = false;

    /* renamed from: G */
    public int f34566G = 0;

    /* renamed from: c */
    public Bitmap m39014c() {
        return m39016e(0);
    }

    /* renamed from: d */
    public int m39015d(int n11) {
        this.f34566G = -1;
        if (n11 >= 0 && n11 < this.f34573N) {
            this.f34566G = this.f34572M.elementAt(n11).f34601b;
        }
        return this.f34566G;
    }

    /* renamed from: h */
    public void m39019h() {
        this.f34575b = 0;
        this.f34573N = 0;
        this.f34572M = new Vector<>();
        this.f34581h = null;
        this.f34582i = null;
    }

    /* renamed from: n */
    public void m39025n() throws IOException {
        boolean z11 = false;
        while (!z11 && !m39013b()) {
            int iM39020i = m39020i();
            if (iM39020i == 33) {
                int iM39020i2 = m39020i();
                if (iM39020i2 == 1) {
                    m39033v();
                } else if (iM39020i2 == 249) {
                    m39026o();
                } else if (iM39020i2 == 254) {
                    m39033v();
                } else if (iM39020i2 != 255) {
                    m39033v();
                } else {
                    m39023l();
                    String str = "";
                    for (int i11 = 0; i11 < 11; i11++) {
                        str = str + ((char) this.f34561B[i11]);
                    }
                    if (str.equals("NETSCAPE2.0")) {
                        m39029r();
                    } else {
                        m39033v();
                    }
                }
            } else if (iM39020i == 44) {
                m39022k();
            } else if (iM39020i != 59) {
                this.f34575b = 1;
            } else {
                z11 = true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.gif.c$a */
    public static class a {

        /* renamed from: a */
        public Bitmap f34600a;

        /* renamed from: b */
        public int f34601b;

        public a(Bitmap im2, int del) {
            this.f34600a = im2;
            this.f34601b = del;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cf  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00be -> B:41:0x00b8). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m39012a() throws IOException {
        int i11;
        int i12;
        int i13 = this.f34593t * this.f34594u;
        byte[] bArr = this.f34571L;
        if (bArr == null || bArr.length < i13) {
            this.f34571L = new byte[i13];
        }
        if (this.f34568I == null) {
            this.f34568I = new short[4096];
        }
        if (this.f34569J == null) {
            this.f34569J = new byte[4096];
        }
        if (this.f34570K == null) {
            this.f34570K = new byte[4097];
        }
        int iM39020i = m39020i();
        int i14 = 1 << iM39020i;
        int i15 = i14 + 1;
        int i16 = i14 + 2;
        int i17 = iM39020i + 1;
        int i18 = (1 << i17) - 1;
        for (int i19 = 0; i19 < i14; i19++) {
            this.f34568I[i19] = 0;
            this.f34569J[i19] = (byte) i19;
        }
        int i21 = i17;
        int i22 = i16;
        int i23 = i18;
        int i24 = 0;
        int i25 = -1;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int iM39023l = 0;
        int i31 = 0;
        int i32 = 0;
        while (i26 < i13) {
            if (i27 != 0) {
                i11 = i17;
            } else if (i28 < i21) {
                if (iM39023l == 0) {
                    iM39023l = m39023l();
                    if (iM39023l <= 0) {
                        break;
                    } else {
                        i31 = 0;
                    }
                }
                i29 += (this.f34561B[i31] & 255) << i28;
                i28 += 8;
                i31++;
                iM39023l--;
            } else {
                int i33 = i29 & i23;
                i29 >>= i21;
                i28 -= i21;
                if (i33 > i22 || i33 == i15) {
                    break;
                }
                if (i33 == i14) {
                    i21 = i17;
                    i22 = i16;
                    i23 = i18;
                    i25 = -1;
                } else {
                    i11 = i17;
                    if (i25 == -1) {
                        this.f34570K[i27] = this.f34569J[i33];
                        i27++;
                        i24 = i33;
                        i25 = i24;
                        i17 = i11;
                    } else if (i33 == i22) {
                        int i34 = i27 + 1;
                        this.f34570K[i27] = (byte) i24;
                        int i35 = i25;
                        i27 = i34;
                        i12 = i35;
                        if (i12 > i14) {
                            i34 = i27 + 1;
                            int i36 = i12;
                            this.f34570K[i27] = this.f34569J[i36];
                            i35 = this.f34568I[i36];
                            i27 = i34;
                            i12 = i35;
                            if (i12 > i14) {
                                int i37 = i12;
                                byte[] bArr2 = this.f34569J;
                                i24 = bArr2[i37] & 255;
                                if (i22 >= 4096) {
                                    break;
                                }
                                int i38 = i27 + 1;
                                byte b11 = (byte) i24;
                                this.f34570K[i27] = b11;
                                this.f34568I[i22] = (short) i25;
                                bArr2[i22] = b11;
                                i22++;
                                if ((i22 & i23) == 0 && i22 < 4096) {
                                    i21++;
                                    i23 += i22;
                                }
                                i25 = i33;
                                i27 = i38;
                            }
                        }
                    } else {
                        i12 = i33;
                        if (i12 > i14) {
                        }
                    }
                }
            }
            i27--;
            this.f34571L[i32] = this.f34570K[i27];
            i26++;
            i32++;
            i17 = i11;
        }
        for (int i39 = i32; i39 < i13; i39++) {
            this.f34571L[i39] = 0;
        }
    }

    /* renamed from: b */
    public boolean m39013b() {
        return this.f34575b != 0;
    }

    /* renamed from: e */
    public Bitmap m39016e(int n11) {
        int i11 = this.f34573N;
        if (i11 <= 0) {
            return null;
        }
        return this.f34572M.elementAt(n11 % i11).f34600a;
    }

    /* renamed from: f */
    public int m39017f() {
        return this.f34573N;
    }

    /* renamed from: g */
    public int m39018g() {
        return this.f34580g;
    }

    /* renamed from: i */
    public int m39020i() {
        try {
            return this.f34574a.read();
        } catch (Exception unused) {
            this.f34575b = 1;
            return 0;
        }
    }

    /* renamed from: m */
    public int[] m39024m(int ncolors) throws IOException {
        int i11;
        int i12 = ncolors * 3;
        byte[] bArr = new byte[i12];
        try {
            i11 = this.f34574a.read(bArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            i11 = 0;
        }
        if (i11 < i12) {
            this.f34575b = 1;
            return null;
        }
        int[] iArr = new int[256];
        int i13 = 0;
        for (int i14 = 0; i14 < ncolors; i14++) {
            int i15 = bArr[i13] & 255;
            int i16 = i13 + 2;
            int i17 = bArr[i13 + 1] & 255;
            i13 += 3;
            iArr[i14] = (i17 << 8) | (i15 << 16) | (-16777216) | (bArr[i16] & 255);
        }
        return iArr;
    }

    /* renamed from: p */
    public void m39027p() throws IOException {
        String str = "";
        for (int i11 = 0; i11 < 6; i11++) {
            str = str + ((char) m39020i());
        }
        if (!str.startsWith("GIF")) {
            this.f34575b = 1;
            return;
        }
        m39028q();
        if (!this.f34578e || m39013b()) {
            return;
        }
        int[] iArrM39024m = m39024m(this.f34579f);
        this.f34581h = iArrM39024m;
        this.f34585l = iArrM39024m[this.f34584k];
    }

    /* renamed from: t */
    public void m39031t() {
        this.f34564E = this.f34563D;
        this.f34595v = this.f34591r;
        this.f34596w = this.f34592s;
        this.f34597x = this.f34593t;
        this.f34598y = this.f34594u;
        this.f34560A = this.f34599z;
        this.f34586m = this.f34585l;
        this.f34563D = 0;
        this.f34565F = false;
        this.f34566G = 0;
        this.f34582i = null;
    }

    /* renamed from: u */
    public void m39032u() {
        int i11;
        int[] iArr = new int[this.f34576c * this.f34577d];
        int i12 = this.f34564E;
        int i13 = 0;
        if (i12 > 0) {
            if (i12 == 3) {
                int i14 = this.f34573N;
                if (i14 - 2 > 0) {
                    this.f34560A = m39016e(i14 - 3);
                } else {
                    this.f34560A = null;
                }
            }
            Bitmap bitmap = this.f34560A;
            if (bitmap != null) {
                int i15 = this.f34576c;
                bitmap.getPixels(iArr, 0, i15, 0, 0, i15, this.f34577d);
                if (this.f34564E == 2) {
                    int i16 = !this.f34565F ? this.f34586m : 0;
                    for (int i17 = 0; i17 < this.f34598y; i17++) {
                        int i18 = ((this.f34596w + i17) * this.f34576c) + this.f34595v;
                        int i19 = this.f34597x + i18;
                        while (i18 < i19) {
                            iArr[i18] = i16;
                            i18++;
                        }
                    }
                }
            }
        }
        int i21 = 8;
        int i22 = 0;
        int i23 = 1;
        while (true) {
            int i24 = this.f34594u;
            if (i13 >= i24) {
                this.f34599z = Bitmap.createBitmap(iArr, this.f34576c, this.f34577d, Bitmap.Config.ARGB_4444);
                return;
            }
            if (this.f34589p) {
                if (i22 >= i24) {
                    i23++;
                    if (i23 == 2) {
                        i22 = 4;
                    } else if (i23 == 3) {
                        i21 = 4;
                        i22 = 2;
                    } else if (i23 == 4) {
                        i21 = 2;
                        i22 = 1;
                    }
                }
                i11 = i22 + i21;
            } else {
                i11 = i22;
                i22 = i13;
            }
            int i25 = i22 + this.f34592s;
            if (i25 < this.f34577d) {
                int i26 = this.f34576c;
                int i27 = i25 * i26;
                int i28 = this.f34591r + i27;
                int i29 = this.f34593t;
                int i31 = i28 + i29;
                if (i27 + i26 < i31) {
                    i31 = i27 + i26;
                }
                int i32 = i29 * i13;
                while (i28 < i31) {
                    int i33 = i32 + 1;
                    int i34 = this.f34583j[this.f34571L[i32] & 255];
                    if (i34 != 0) {
                        iArr[i28] = i34;
                    }
                    i28++;
                    i32 = i33;
                }
            }
            i13++;
            i22 = i11;
        }
    }

    /* renamed from: j */
    public int m39021j(InputStream is2) throws IOException {
        m39019h();
        if (is2 != null) {
            this.f34574a = is2;
            m39027p();
            if (!m39013b()) {
                m39025n();
                if (this.f34573N < 0) {
                    this.f34575b = 1;
                }
            }
        } else {
            this.f34575b = 2;
        }
        try {
            is2.close();
        } catch (Exception unused) {
        }
        return this.f34575b;
    }

    /* renamed from: k */
    public void m39022k() throws IOException {
        boolean z11;
        boolean z12;
        this.f34591r = m39030s();
        this.f34592s = m39030s();
        this.f34593t = m39030s();
        this.f34594u = m39030s();
        int iM39020i = m39020i();
        int i11 = 0;
        if ((iM39020i & 128) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f34588o = z11;
        int iPow = (int) Math.pow(2.0d, (iM39020i & 7) + 1);
        this.f34590q = iPow;
        if ((iM39020i & 64) != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.f34589p = z12;
        if (this.f34588o) {
            int[] iArrM39024m = m39024m(iPow);
            this.f34582i = iArrM39024m;
            this.f34583j = iArrM39024m;
        } else {
            this.f34583j = this.f34581h;
            if (this.f34584k == this.f34567H) {
                this.f34585l = 0;
            }
        }
        if (this.f34565F) {
            int[] iArr = this.f34583j;
            int i12 = this.f34567H;
            int i13 = iArr[i12];
            iArr[i12] = 0;
            i11 = i13;
        }
        if (this.f34583j == null) {
            this.f34575b = 1;
        }
        if (!m39013b()) {
            m39012a();
            m39033v();
            if (m39013b()) {
                return;
            }
            this.f34573N++;
            this.f34599z = Bitmap.createBitmap(this.f34576c, this.f34577d, Bitmap.Config.ARGB_4444);
            m39032u();
            this.f34572M.addElement(new a(this.f34599z, this.f34566G));
            if (this.f34565F) {
                this.f34583j[this.f34567H] = i11;
            }
            m39031t();
        }
    }

    /* renamed from: l */
    public int m39023l() throws IOException {
        int iM39020i = m39020i();
        this.f34562C = iM39020i;
        int i11 = 0;
        if (iM39020i > 0) {
            while (true) {
                try {
                    int i12 = this.f34562C;
                    if (i11 >= i12) {
                        break;
                    }
                    int i13 = this.f34574a.read(this.f34561B, i11, i12 - i11);
                    if (i13 == -1) {
                        break;
                    }
                    i11 += i13;
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            if (i11 < this.f34562C) {
                this.f34575b = 1;
            }
        }
        return i11;
    }

    /* renamed from: o */
    public void m39026o() {
        m39020i();
        int iM39020i = m39020i();
        int i11 = (iM39020i & 28) >> 2;
        this.f34563D = i11;
        boolean z11 = true;
        if (i11 == 0) {
            this.f34563D = 1;
        }
        if ((iM39020i & 1) == 0) {
            z11 = false;
        }
        this.f34565F = z11;
        this.f34566G = m39030s() * 10;
        this.f34567H = m39020i();
        m39020i();
    }

    /* renamed from: q */
    public void m39028q() {
        boolean z11;
        this.f34576c = m39030s();
        this.f34577d = m39030s();
        int iM39020i = m39020i();
        if ((iM39020i & 128) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f34578e = z11;
        this.f34579f = 2 << (iM39020i & 7);
        this.f34584k = m39020i();
        this.f34587n = m39020i();
    }

    /* renamed from: r */
    public void m39029r() throws IOException {
        do {
            m39023l();
            byte[] bArr = this.f34561B;
            if (bArr[0] == 1) {
                this.f34580g = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f34562C <= 0) {
                return;
            }
        } while (!m39013b());
    }

    /* renamed from: s */
    public int m39030s() {
        return m39020i() | (m39020i() << 8);
    }

    /* renamed from: v */
    public void m39033v() throws IOException {
        do {
            m39023l();
            if (this.f34562C <= 0) {
                return;
            }
        } while (!m39013b());
    }
}
