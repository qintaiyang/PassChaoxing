package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.cz */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30810cz extends AbstractC30818dg {

    /* renamed from: a */
    protected static final int f118199a = -65536;

    /* renamed from: b */
    protected static final int f118200b = -2147418112;

    /* renamed from: h */
    private static final C30823dl f118201h = new C30823dl();

    /* renamed from: c */
    protected boolean f118202c;

    /* renamed from: d */
    protected boolean f118203d;

    /* renamed from: e */
    protected int f118204e;

    /* renamed from: f */
    protected boolean f118205f;

    /* renamed from: i */
    private byte[] f118206i;

    /* renamed from: j */
    private byte[] f118207j;

    /* renamed from: k */
    private byte[] f118208k;

    /* renamed from: l */
    private byte[] f118209l;

    /* renamed from: m */
    private byte[] f118210m;

    /* renamed from: n */
    private byte[] f118211n;

    /* renamed from: o */
    private byte[] f118212o;

    /* renamed from: p */
    private byte[] f118213p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.cz$a */
    public static class a implements InterfaceC30820di {

        /* renamed from: a */
        protected boolean f118214a;

        /* renamed from: b */
        protected boolean f118215b;

        /* renamed from: c */
        protected int f118216c;

        public a() {
            this(false, true);
        }

        public a(boolean z11, boolean z12) {
            this(z11, z12, 0);
        }

        @Override // com.umeng.analytics.pro.InterfaceC30820di
        /* renamed from: a */
        public AbstractC30818dg mo125561a(AbstractC30832du abstractC30832du) {
            C30810cz c30810cz = new C30810cz(abstractC30832du, this.f118214a, this.f118215b);
            int i11 = this.f118216c;
            if (i11 != 0) {
                c30810cz.m125536c(i11);
            }
            return c30810cz;
        }

        public a(boolean z11, boolean z12, int i11) {
            this.f118214a = z11;
            this.f118215b = z12;
            this.f118216c = i11;
        }
    }

    public C30810cz(AbstractC30832du abstractC30832du) {
        this(abstractC30832du, false, true);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125518a() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: b */
    public void mo125534b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: c */
    public void mo125535c() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: d */
    public void mo125537d() throws C30798cn {
        mo125519a((byte) 0);
    }

    public C30810cz(AbstractC30832du abstractC30832du, boolean z11, boolean z12) {
        super(abstractC30832du);
        this.f118205f = false;
        this.f118206i = new byte[1];
        this.f118207j = new byte[2];
        this.f118208k = new byte[4];
        this.f118209l = new byte[8];
        this.f118210m = new byte[1];
        this.f118211n = new byte[2];
        this.f118212o = new byte[4];
        this.f118213p = new byte[8];
        this.f118202c = z11;
        this.f118203d = z12;
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125528a(C30823dl c30823dl) {
    }

    /* renamed from: b */
    public String m125533b(int i11) throws C30798cn {
        try {
            m125538d(i11);
            byte[] bArr = new byte[i11];
            this.f118268g.m125617d(bArr, 0, i11);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C30798cn("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    /* renamed from: c */
    public void m125536c(int i11) {
        this.f118204e = i11;
        this.f118205f = true;
    }

    /* renamed from: d */
    public void m125538d(int i11) throws C30798cn {
        if (i11 < 0) {
            throw new C30819dh("Negative length: " + i11);
        }
        if (this.f118205f) {
            int i12 = this.f118204e - i11;
            this.f118204e = i12;
            if (i12 >= 0) {
                return;
            }
            throw new C30819dh("Message length exceeded: " + i11);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: j */
    public C30823dl mo125544j() {
        return f118201h;
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: n */
    public C30815dd mo125548n() throws C30798cn {
        return new C30815dd(mo125555u(), mo125555u(), mo125557w());
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: p */
    public C30814dc mo125550p() throws C30798cn {
        return new C30814dc(mo125555u(), mo125557w());
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: r */
    public C30822dk mo125552r() throws C30798cn {
        return new C30822dk(mo125555u(), mo125557w());
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: u */
    public byte mo125555u() throws C30798cn {
        if (this.f118268g.mo125615h() < 1) {
            m125516a(this.f118210m, 0, 1);
            return this.f118210m[0];
        }
        byte b11 = this.f118268g.mo125613f()[this.f118268g.mo125614g()];
        this.f118268g.mo125609a(1);
        return b11;
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: v */
    public short mo125556v() throws C30798cn {
        int iMo125614g;
        byte[] bArrMo125613f = this.f118211n;
        if (this.f118268g.mo125615h() >= 2) {
            bArrMo125613f = this.f118268g.mo125613f();
            iMo125614g = this.f118268g.mo125614g();
            this.f118268g.mo125609a(2);
        } else {
            m125516a(this.f118211n, 0, 2);
            iMo125614g = 0;
        }
        return (short) ((bArrMo125613f[iMo125614g + 1] & 255) | ((bArrMo125613f[iMo125614g] & 255) << 8));
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: w */
    public int mo125557w() throws C30798cn {
        int iMo125614g;
        byte[] bArrMo125613f = this.f118212o;
        if (this.f118268g.mo125615h() >= 4) {
            bArrMo125613f = this.f118268g.mo125613f();
            iMo125614g = this.f118268g.mo125614g();
            this.f118268g.mo125609a(4);
        } else {
            m125516a(this.f118212o, 0, 4);
            iMo125614g = 0;
        }
        return (bArrMo125613f[iMo125614g + 3] & 255) | ((bArrMo125613f[iMo125614g] & 255) << 24) | ((bArrMo125613f[iMo125614g + 1] & 255) << 16) | ((bArrMo125613f[iMo125614g + 2] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: x */
    public long mo125558x() throws C30798cn {
        int iMo125614g;
        byte[] bArrMo125613f = this.f118213p;
        if (this.f118268g.mo125615h() >= 8) {
            bArrMo125613f = this.f118268g.mo125613f();
            iMo125614g = this.f118268g.mo125614g();
            this.f118268g.mo125609a(8);
        } else {
            m125516a(this.f118213p, 0, 8);
            iMo125614g = 0;
        }
        return (bArrMo125613f[iMo125614g + 7] & 255) | ((bArrMo125613f[iMo125614g] & 255) << 56) | ((bArrMo125613f[iMo125614g + 1] & 255) << 48) | ((bArrMo125613f[iMo125614g + 2] & 255) << 40) | ((bArrMo125613f[iMo125614g + 3] & 255) << 32) | ((bArrMo125613f[iMo125614g + 4] & 255) << 24) | ((bArrMo125613f[iMo125614g + 5] & 255) << 16) | ((bArrMo125613f[iMo125614g + 6] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: A */
    public ByteBuffer mo125517A() throws C30798cn {
        int iMo125557w = mo125557w();
        m125538d(iMo125557w);
        if (this.f118268g.mo125615h() >= iMo125557w) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f118268g.mo125613f(), this.f118268g.mo125614g(), iMo125557w);
            this.f118268g.mo125609a(iMo125557w);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo125557w];
        this.f118268g.m125617d(bArr, 0, iMo125557w);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125526a(C30816de c30816de) throws C30798cn, UnsupportedEncodingException {
        if (this.f118203d) {
            mo125521a(f118200b | c30816de.f118262b);
            mo125529a(c30816de.f118261a);
            mo125521a(c30816de.f118263c);
        } else {
            mo125529a(c30816de.f118261a);
            mo125519a(c30816de.f118262b);
            mo125521a(c30816de.f118263c);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: h */
    public C30816de mo125542h() throws C30798cn {
        int iMo125557w = mo125557w();
        if (iMo125557w < 0) {
            if (((-65536) & iMo125557w) == f118200b) {
                return new C30816de(mo125560z(), (byte) (iMo125557w & 255), mo125557w());
            }
            throw new C30819dh(4, "Bad version in readMessageBegin");
        }
        if (!this.f118202c) {
            return new C30816de(m125533b(iMo125557w), mo125555u(), mo125557w());
        }
        throw new C30819dh(4, "Missing version in readMessageBegin, old client?");
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: l */
    public C30813db mo125546l() throws C30798cn {
        short sMo125556v;
        byte bMo125555u = mo125555u();
        if (bMo125555u == 0) {
            sMo125556v = 0;
        } else {
            sMo125556v = mo125556v();
        }
        return new C30813db("", bMo125555u, sMo125556v);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: t */
    public boolean mo125554t() throws C30798cn {
        if (mo125555u() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: y */
    public double mo125559y() throws C30798cn {
        return Double.longBitsToDouble(mo125558x());
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: z */
    public String mo125560z() throws C30798cn {
        int iMo125557w = mo125557w();
        if (this.f118268g.mo125615h() >= iMo125557w) {
            try {
                String str = new String(this.f118268g.mo125613f(), this.f118268g.mo125614g(), iMo125557w, "UTF-8");
                this.f118268g.mo125609a(iMo125557w);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new C30798cn("JVM DOES NOT SUPPORT UTF-8");
            }
        }
        return m125533b(iMo125557w);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125523a(C30813db c30813db) throws C30798cn {
        mo125519a(c30813db.f118254b);
        mo125531a(c30813db.f118255c);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125525a(C30815dd c30815dd) throws C30798cn {
        mo125519a(c30815dd.f118258a);
        mo125519a(c30815dd.f118259b);
        mo125521a(c30815dd.f118260c);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125524a(C30814dc c30814dc) throws C30798cn {
        mo125519a(c30814dc.f118256a);
        mo125521a(c30814dc.f118257b);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125527a(C30822dk c30822dk) throws C30798cn {
        mo125519a(c30822dk.f118278a);
        mo125521a(c30822dk.f118279b);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: e */
    public void mo125539e() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: f */
    public void mo125540f() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: g */
    public void mo125541g() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: i */
    public void mo125543i() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: k */
    public void mo125545k() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: m */
    public void mo125547m() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: o */
    public void mo125549o() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: q */
    public void mo125551q() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: s */
    public void mo125553s() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125532a(boolean z11) throws C30798cn {
        mo125519a(z11 ? (byte) 1 : (byte) 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125519a(byte b11) throws C30798cn {
        byte[] bArr = this.f118206i;
        bArr[0] = b11;
        this.f118268g.mo125606b(bArr, 0, 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125531a(short s11) throws C30798cn {
        byte[] bArr = this.f118207j;
        bArr[0] = (byte) ((s11 >> 8) & 255);
        bArr[1] = (byte) (s11 & 255);
        this.f118268g.mo125606b(bArr, 0, 2);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125521a(int i11) throws C30798cn {
        byte[] bArr = this.f118208k;
        bArr[0] = (byte) ((i11 >> 24) & 255);
        bArr[1] = (byte) ((i11 >> 16) & 255);
        bArr[2] = (byte) ((i11 >> 8) & 255);
        bArr[3] = (byte) (i11 & 255);
        this.f118268g.mo125606b(bArr, 0, 4);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125522a(long j11) throws C30798cn {
        byte[] bArr = this.f118209l;
        bArr[0] = (byte) ((j11 >> 56) & 255);
        bArr[1] = (byte) ((j11 >> 48) & 255);
        bArr[2] = (byte) ((j11 >> 40) & 255);
        bArr[3] = (byte) ((j11 >> 32) & 255);
        bArr[4] = (byte) ((j11 >> 24) & 255);
        bArr[5] = (byte) ((j11 >> 16) & 255);
        bArr[6] = (byte) ((j11 >> 8) & 255);
        bArr[7] = (byte) (j11 & 255);
        this.f118268g.mo125606b(bArr, 0, 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125520a(double d11) throws C30798cn {
        mo125522a(Double.doubleToLongBits(d11));
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125529a(String str) throws C30798cn, UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo125521a(bytes.length);
            this.f118268g.mo125606b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C30798cn("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: a */
    public void mo125530a(ByteBuffer byteBuffer) throws C30798cn {
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        mo125521a(iLimit);
        this.f118268g.mo125606b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    /* renamed from: a */
    private int m125516a(byte[] bArr, int i11, int i12) throws C30798cn {
        m125538d(i12);
        return this.f118268g.m125617d(bArr, i11, i12);
    }
}
