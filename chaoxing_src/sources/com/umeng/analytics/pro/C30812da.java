package com.umeng.analytics.pro;

import com.alibaba.fastjson2.InterfaceC3877j;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.da */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30812da extends AbstractC30818dg {

    /* renamed from: d */
    private static final C30823dl f118223d = new C30823dl("");

    /* renamed from: e */
    private static final C30813db f118224e = new C30813db("", (byte) 0, 0);

    /* renamed from: f */
    private static final byte[] f118225f = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};

    /* renamed from: h */
    private static final byte f118226h = -126;

    /* renamed from: i */
    private static final byte f118227i = 1;

    /* renamed from: j */
    private static final byte f118228j = 31;

    /* renamed from: k */
    private static final byte f118229k = -32;

    /* renamed from: l */
    private static final int f118230l = 5;

    /* renamed from: a */
    byte[] f118231a;

    /* renamed from: b */
    byte[] f118232b;

    /* renamed from: c */
    byte[] f118233c;

    /* renamed from: m */
    private C30790cf f118234m;

    /* renamed from: n */
    private short f118235n;

    /* renamed from: o */
    private C30813db f118236o;

    /* renamed from: p */
    private Boolean f118237p;

    /* renamed from: q */
    private final long f118238q;

    /* renamed from: r */
    private byte[] f118239r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.da$a */
    public static class a implements InterfaceC30820di {

        /* renamed from: a */
        private final long f118240a;

        public a() {
            this.f118240a = -1L;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30820di
        /* renamed from: a */
        public AbstractC30818dg mo125561a(AbstractC30832du abstractC30832du) {
            return new C30812da(abstractC30832du, this.f118240a);
        }

        public a(int i11) {
            this.f118240a = i11;
        }
    }

    public C30812da(AbstractC30832du abstractC30832du, long j11) {
        super(abstractC30832du);
        this.f118234m = new C30790cf(15);
        this.f118235n = (short) 0;
        this.f118236o = null;
        this.f118237p = null;
        this.f118231a = new byte[5];
        this.f118232b = new byte[10];
        this.f118239r = new byte[1];
        this.f118233c = new byte[1];
        this.f118238q = j11;
    }

    /* renamed from: c */
    private int m125578c(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    /* renamed from: d */
    private long m125582d(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    /* renamed from: g */
    private int m125587g(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125518a() throws C30798cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: b */
    public void mo125534b() throws C30798cn {
        this.f118235n = this.f118234m.m125433a();
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: e */
    public void mo125539e() throws C30798cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: f */
    public void mo125540f() throws C30798cn {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.da$b */
    public static class b {

        /* renamed from: a */
        public static final byte f118241a = 1;

        /* renamed from: b */
        public static final byte f118242b = 2;

        /* renamed from: c */
        public static final byte f118243c = 3;

        /* renamed from: d */
        public static final byte f118244d = 4;

        /* renamed from: e */
        public static final byte f118245e = 5;

        /* renamed from: f */
        public static final byte f118246f = 6;

        /* renamed from: g */
        public static final byte f118247g = 7;

        /* renamed from: h */
        public static final byte f118248h = 8;

        /* renamed from: i */
        public static final byte f118249i = 9;

        /* renamed from: j */
        public static final byte f118250j = 10;

        /* renamed from: k */
        public static final byte f118251k = 11;

        /* renamed from: l */
        public static final byte f118252l = 12;

        private b() {
        }
    }

    /* renamed from: E */
    private int m125569E() throws C30798cn {
        int i11 = 0;
        if (this.f118268g.mo125615h() >= 5) {
            byte[] bArrMo125613f = this.f118268g.mo125613f();
            int iMo125614g = this.f118268g.mo125614g();
            int i12 = 0;
            int i13 = 0;
            while (true) {
                byte b11 = bArrMo125613f[iMo125614g + i11];
                i12 |= (b11 & Byte.MAX_VALUE) << i13;
                if ((b11 & 128) != 128) {
                    this.f118268g.mo125609a(i11 + 1);
                    return i12;
                }
                i13 += 7;
                i11++;
            }
        } else {
            int i14 = 0;
            while (true) {
                byte bMo125555u = mo125555u();
                i11 |= (bMo125555u & Byte.MAX_VALUE) << i14;
                if ((bMo125555u & 128) != 128) {
                    return i11;
                }
                i14 += 7;
            }
        }
    }

    /* renamed from: F */
    private long m125570F() throws C30798cn {
        int i11 = 0;
        long j11 = 0;
        if (this.f118268g.mo125615h() >= 10) {
            byte[] bArrMo125613f = this.f118268g.mo125613f();
            int iMo125614g = this.f118268g.mo125614g();
            long j12 = 0;
            int i12 = 0;
            while (true) {
                j12 |= (r7 & Byte.MAX_VALUE) << i12;
                if ((bArrMo125613f[iMo125614g + i11] & 128) != 128) {
                    this.f118268g.mo125609a(i11 + 1);
                    return j12;
                }
                i12 += 7;
                i11++;
            }
        } else {
            while (true) {
                j11 |= (r0 & Byte.MAX_VALUE) << i11;
                if ((mo125555u() & 128) != 128) {
                    return j11;
                }
                i11 += 7;
            }
        }
    }

    /* renamed from: b */
    private void m125576b(int i11) throws C30798cn {
        int i12 = 0;
        while ((i11 & (-128)) != 0) {
            this.f118231a[i12] = (byte) ((i11 & 127) | 128);
            i11 >>>= 7;
            i12++;
        }
        byte[] bArr = this.f118231a;
        bArr[i12] = (byte) i11;
        this.f118268g.mo125606b(bArr, 0, i12 + 1);
    }

    /* renamed from: c */
    private long m125579c(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    /* renamed from: e */
    private byte[] m125585e(int i11) throws C30798cn {
        if (i11 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i11];
        this.f118268g.m125617d(bArr, 0, i11);
        return bArr;
    }

    /* renamed from: f */
    private void m125586f(int i11) throws C30819dh {
        if (i11 < 0) {
            throw new C30819dh("Negative length: " + i11);
        }
        long j11 = this.f118238q;
        if (j11 == -1 || i11 <= j11) {
            return;
        }
        throw new C30819dh("Length exceeded max allowed: " + i11);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: B */
    public void mo125588B() {
        this.f118234m.m125436c();
        this.f118235n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125526a(C30816de c30816de) throws C30798cn {
        m125575b((byte) -126);
        m125583d(((c30816de.f118262b << 5) & (-32)) | 1);
        m125576b(c30816de.f118263c);
        mo125529a(c30816de.f118261a);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: d */
    public void mo125537d() throws C30798cn {
        m125575b((byte) 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: g */
    public void mo125541g() throws C30798cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: j */
    public C30823dl mo125544j() throws C30798cn {
        this.f118234m.m125434a(this.f118235n);
        this.f118235n = (short) 0;
        return f118223d;
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: k */
    public void mo125545k() throws C30798cn {
        this.f118235n = this.f118234m.m125433a();
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: r */
    public C30822dk mo125552r() throws C30798cn {
        return new C30822dk(mo125550p());
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: t */
    public boolean mo125554t() throws C30798cn {
        Boolean bool = this.f118237p;
        if (bool == null) {
            return mo125555u() == 1;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.f118237p = null;
        return zBooleanValue;
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: u */
    public byte mo125555u() throws C30798cn {
        if (this.f118268g.mo125615h() <= 0) {
            this.f118268g.m125617d(this.f118233c, 0, 1);
            return this.f118233c[0];
        }
        byte b11 = this.f118268g.mo125613f()[this.f118268g.mo125614g()];
        this.f118268g.mo125609a(1);
        return b11;
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: y */
    public double mo125559y() throws C30798cn {
        byte[] bArr = new byte[8];
        this.f118268g.m125617d(bArr, 0, 8);
        return Double.longBitsToDouble(m125571a(bArr));
    }

    /* renamed from: d */
    private void m125583d(int i11) throws C30798cn {
        m125575b((byte) i11);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: A */
    public ByteBuffer mo125517A() throws C30798cn {
        int iM125569E = m125569E();
        m125586f(iM125569E);
        if (iM125569E == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[iM125569E];
        this.f118268g.m125617d(bArr, 0, iM125569E);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: c */
    public void mo125535c() throws C30798cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: h */
    public C30816de mo125542h() throws C30798cn {
        byte bMo125555u = mo125555u();
        if (bMo125555u == -126) {
            byte bMo125555u2 = mo125555u();
            byte b11 = (byte) (bMo125555u2 & f118228j);
            if (b11 == 1) {
                return new C30816de(mo125560z(), (byte) ((bMo125555u2 >> 5) & 3), m125569E());
            }
            throw new C30819dh("Expected version 1 but got " + ((int) b11));
        }
        throw new C30819dh("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(bMo125555u));
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: l */
    public C30813db mo125546l() throws C30798cn {
        short sMo125556v;
        Boolean bool;
        byte bMo125555u = mo125555u();
        if (bMo125555u == 0) {
            return f118224e;
        }
        short s11 = (short) ((bMo125555u & InterfaceC3877j.a.f7822b0) >> 4);
        if (s11 == 0) {
            sMo125556v = mo125556v();
        } else {
            sMo125556v = (short) (this.f118235n + s11);
        }
        byte b11 = (byte) (bMo125555u & 15);
        C30813db c30813db = new C30813db("", m125581d(b11), sMo125556v);
        if (m125580c(bMo125555u)) {
            if (b11 == 1) {
                bool = Boolean.TRUE;
            } else {
                bool = Boolean.FALSE;
            }
            this.f118237p = bool;
        }
        this.f118235n = c30813db.f118255c;
        return c30813db;
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: n */
    public C30815dd mo125548n() throws C30798cn {
        byte bMo125555u;
        int iM125569E = m125569E();
        if (iM125569E == 0) {
            bMo125555u = 0;
        } else {
            bMo125555u = mo125555u();
        }
        return new C30815dd(m125581d((byte) (bMo125555u >> 4)), m125581d((byte) (bMo125555u & 15)), iM125569E);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: p */
    public C30814dc mo125550p() throws C30798cn {
        byte bMo125555u = mo125555u();
        int iM125569E = (bMo125555u >> 4) & 15;
        if (iM125569E == 15) {
            iM125569E = m125569E();
        }
        return new C30814dc(m125581d(bMo125555u), iM125569E);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: v */
    public short mo125556v() throws C30798cn {
        return (short) m125587g(m125569E());
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: w */
    public int mo125557w() throws C30798cn {
        return m125587g(m125569E());
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: x */
    public long mo125558x() throws C30798cn {
        return m125582d(m125570F());
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: z */
    public String mo125560z() throws C30798cn {
        int iM125569E = m125569E();
        m125586f(iM125569E);
        if (iM125569E == 0) {
            return "";
        }
        try {
            if (this.f118268g.mo125615h() >= iM125569E) {
                String str = new String(this.f118268g.mo125613f(), this.f118268g.mo125614g(), iM125569E, "UTF-8");
                this.f118268g.mo125609a(iM125569E);
                return str;
            }
            return new String(m125585e(iM125569E), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C30798cn("UTF-8 not supported!");
        }
    }

    /* renamed from: c */
    private boolean m125580c(byte b11) {
        int i11 = b11 & 15;
        return i11 == 1 || i11 == 2;
    }

    /* renamed from: d */
    private byte m125581d(byte b11) throws C30819dh {
        byte b12 = (byte) (b11 & 15);
        switch (b12) {
            case 0:
                return (byte) 0;
            case 1:
            case 2:
                return (byte) 2;
            case 3:
                return (byte) 3;
            case 4:
                return (byte) 6;
            case 5:
                return (byte) 8;
            case 6:
                return (byte) 10;
            case 7:
                return (byte) 4;
            case 8:
                return (byte) 11;
            case 9:
                return (byte) 15;
            case 10:
                return (byte) 14;
            case 11:
                return (byte) 13;
            case 12:
                return (byte) 12;
            default:
                throw new C30819dh("don't know what type: " + ((int) b12));
        }
    }

    /* renamed from: b */
    private void m125577b(long j11) throws C30798cn {
        int i11 = 0;
        while (((-128) & j11) != 0) {
            this.f118232b[i11] = (byte) ((127 & j11) | 128);
            j11 >>>= 7;
            i11++;
        }
        byte[] bArr = this.f118232b;
        bArr[i11] = (byte) j11;
        this.f118268g.mo125606b(bArr, 0, i11 + 1);
    }

    /* renamed from: e */
    private byte m125584e(byte b11) {
        return f118225f[b11];
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125528a(C30823dl c30823dl) throws C30798cn {
        this.f118234m.m125434a(this.f118235n);
        this.f118235n = (short) 0;
    }

    /* renamed from: b */
    private void m125575b(byte b11) throws C30798cn {
        byte[] bArr = this.f118239r;
        bArr[0] = b11;
        this.f118268g.m125616b(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125523a(C30813db c30813db) throws C30798cn {
        if (c30813db.f118254b == 2) {
            this.f118236o = c30813db;
        } else {
            m125573a(c30813db, (byte) -1);
        }
    }

    public C30812da(AbstractC30832du abstractC30832du) {
        this(abstractC30832du, -1L);
    }

    /* renamed from: a */
    private void m125573a(C30813db c30813db, byte b11) throws C30798cn {
        if (b11 == -1) {
            b11 = m125584e(c30813db.f118254b);
        }
        short s11 = c30813db.f118255c;
        short s12 = this.f118235n;
        if (s11 > s12 && s11 - s12 <= 15) {
            m125583d(b11 | ((s11 - s12) << 4));
        } else {
            m125575b(b11);
            mo125531a(c30813db.f118255c);
        }
        this.f118235n = c30813db.f118255c;
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125525a(C30815dd c30815dd) throws C30798cn {
        int i11 = c30815dd.f118260c;
        if (i11 == 0) {
            m125583d(0);
            return;
        }
        m125576b(i11);
        m125583d(m125584e(c30815dd.f118259b) | (m125584e(c30815dd.f118258a) << 4));
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: i */
    public void mo125543i() throws C30798cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: m */
    public void mo125547m() throws C30798cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: o */
    public void mo125549o() throws C30798cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: q */
    public void mo125551q() throws C30798cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: s */
    public void mo125553s() throws C30798cn {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125524a(C30814dc c30814dc) throws C30798cn {
        m125589a(c30814dc.f118256a, c30814dc.f118257b);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125527a(C30822dk c30822dk) throws C30798cn {
        m125589a(c30822dk.f118278a, c30822dk.f118279b);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125532a(boolean z11) throws C30798cn {
        C30813db c30813db = this.f118236o;
        if (c30813db != null) {
            m125573a(c30813db, z11 ? (byte) 1 : (byte) 2);
            this.f118236o = null;
        } else {
            m125575b(z11 ? (byte) 1 : (byte) 2);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125519a(byte b11) throws C30798cn {
        m125575b(b11);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125531a(short s11) throws C30798cn {
        m125576b(m125578c((int) s11));
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125521a(int i11) throws C30798cn {
        m125576b(m125578c(i11));
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125522a(long j11) throws C30798cn {
        m125577b(m125579c(j11));
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125520a(double d11) throws C30798cn {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        m125572a(Double.doubleToLongBits(d11), bArr, 0);
        this.f118268g.m125616b(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125529a(String str) throws C30798cn {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            m125574a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C30798cn("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125530a(ByteBuffer byteBuffer) throws C30798cn {
        m125574a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    /* renamed from: a */
    private void m125574a(byte[] bArr, int i11, int i12) throws C30798cn {
        m125576b(i12);
        this.f118268g.mo125606b(bArr, i11, i12);
    }

    /* renamed from: a */
    public void m125589a(byte b11, int i11) throws C30798cn {
        if (i11 <= 14) {
            m125583d(m125584e(b11) | (i11 << 4));
        } else {
            m125583d(m125584e(b11) | InterfaceC3877j.a.f7822b0);
            m125576b(i11);
        }
    }

    /* renamed from: a */
    private void m125572a(long j11, byte[] bArr, int i11) {
        bArr[i11] = (byte) (j11 & 255);
        bArr[i11 + 1] = (byte) ((j11 >> 8) & 255);
        bArr[i11 + 2] = (byte) ((j11 >> 16) & 255);
        bArr[i11 + 3] = (byte) ((j11 >> 24) & 255);
        bArr[i11 + 4] = (byte) ((j11 >> 32) & 255);
        bArr[i11 + 5] = (byte) ((j11 >> 40) & 255);
        bArr[i11 + 6] = (byte) ((j11 >> 48) & 255);
        bArr[i11 + 7] = (byte) ((j11 >> 56) & 255);
    }

    /* renamed from: a */
    private long m125571a(byte[] bArr) {
        return ((bArr[7] & 255) << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (255 & bArr[0]);
    }
}
