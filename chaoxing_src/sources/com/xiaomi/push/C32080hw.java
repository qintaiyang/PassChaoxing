package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32080hw extends AbstractC32085ia {

    /* renamed from: a */
    private static final C32090if f123738a = new C32090if();

    /* renamed from: a */
    protected int f123739a;

    /* renamed from: a */
    protected boolean f123740a;

    /* renamed from: a */
    private byte[] f123741a;

    /* renamed from: b */
    protected boolean f123742b;

    /* renamed from: b */
    private byte[] f123743b;

    /* renamed from: c */
    protected boolean f123744c;

    /* renamed from: c */
    private byte[] f123745c;

    /* renamed from: d */
    private byte[] f123746d;

    /* renamed from: e */
    private byte[] f123747e;

    /* renamed from: f */
    private byte[] f123748f;

    /* renamed from: g */
    private byte[] f123749g;

    /* renamed from: h */
    private byte[] f123750h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.hw$a */
    public static class a implements InterfaceC32087ic {

        /* renamed from: a */
        protected int f123751a;

        /* renamed from: a */
        protected boolean f123752a;

        /* renamed from: b */
        protected boolean f123753b;

        public a() {
            this(false, true);
        }

        public a(boolean z11, boolean z12) {
            this(z11, z12, 0);
        }

        @Override // com.xiaomi.push.InterfaceC32087ic
        /* renamed from: a */
        public AbstractC32085ia mo130508a(AbstractC32095ik abstractC32095ik) {
            C32080hw c32080hw = new C32080hw(abstractC32095ik, this.f123752a, this.f123753b);
            int i11 = this.f123751a;
            if (i11 != 0) {
                c32080hw.m130498b(i11);
            }
            return c32080hw;
        }

        public a(boolean z11, boolean z12, int i11) {
            this.f123752a = z11;
            this.f123753b = z12;
            this.f123751a = i11;
        }
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130484a() {
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: b */
    public void mo130497b() {
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: c */
    public void mo130499c() {
        mo130485a((byte) 0);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130491a(C32090if c32090if) {
    }

    /* renamed from: b */
    public void m130498b(int i11) {
        this.f123739a = i11;
        this.f123744c = true;
    }

    /* renamed from: c */
    public void m130500c(int i11) throws C32078hu {
        if (i11 < 0) {
            throw new C32078hu("Negative length: " + i11);
        }
        if (this.f123744c) {
            int i12 = this.f123739a - i11;
            this.f123739a = i12;
            if (i12 >= 0) {
                return;
            }
            throw new C32078hu("Message length exceeded: " + i11);
        }
    }

    public C32080hw(AbstractC32095ik abstractC32095ik, boolean z11, boolean z12) {
        super(abstractC32095ik);
        this.f123744c = false;
        this.f123741a = new byte[1];
        this.f123743b = new byte[2];
        this.f123745c = new byte[4];
        this.f123746d = new byte[8];
        this.f123747e = new byte[1];
        this.f123748f = new byte[2];
        this.f123749g = new byte[4];
        this.f123750h = new byte[8];
        this.f123740a = z11;
        this.f123742b = z12;
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130488a(C32081hx c32081hx) {
        mo130485a(c32081hx.f123754a);
        mo130494a(c32081hx.f123756a);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130490a(C32083hz c32083hz) {
        mo130485a(c32083hz.f123759a);
        mo130485a(c32083hz.f123761b);
        mo130486a(c32083hz.f123760a);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130489a(C32082hy c32082hy) {
        mo130485a(c32082hy.f123757a);
        mo130486a(c32082hy.f123758a);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130495a(boolean z11) {
        mo130485a(z11 ? (byte) 1 : (byte) 0);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130485a(byte b11) {
        byte[] bArr = this.f123741a;
        bArr[0] = b11;
        ((AbstractC32085ia) this).f123771a.mo130544a(bArr, 0, 1);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130494a(short s11) {
        byte[] bArr = this.f123743b;
        bArr[0] = (byte) ((s11 >> 8) & 255);
        bArr[1] = (byte) (s11 & 255);
        ((AbstractC32085ia) this).f123771a.mo130544a(bArr, 0, 2);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130486a(int i11) {
        byte[] bArr = this.f123745c;
        bArr[0] = (byte) ((i11 >> 24) & 255);
        bArr[1] = (byte) ((i11 >> 16) & 255);
        bArr[2] = (byte) ((i11 >> 8) & 255);
        bArr[3] = (byte) (i11 & 255);
        ((AbstractC32085ia) this).f123771a.mo130544a(bArr, 0, 4);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: d */
    public void mo130501d() {
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: e */
    public void mo130502e() {
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: f */
    public void mo130503f() {
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: g */
    public void mo130504g() {
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: h */
    public void mo130505h() {
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: i */
    public void mo130506i() {
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: j */
    public void mo130507j() {
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130487a(long j11) {
        byte[] bArr = this.f123746d;
        bArr[0] = (byte) ((j11 >> 56) & 255);
        bArr[1] = (byte) ((j11 >> 48) & 255);
        bArr[2] = (byte) ((j11 >> 40) & 255);
        bArr[3] = (byte) ((j11 >> 32) & 255);
        bArr[4] = (byte) ((j11 >> 24) & 255);
        bArr[5] = (byte) ((j11 >> 16) & 255);
        bArr[6] = (byte) ((j11 >> 8) & 255);
        bArr[7] = (byte) (j11 & 255);
        ((AbstractC32085ia) this).f123771a.mo130544a(bArr, 0, 8);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130492a(String str) throws C32078hu, UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo130486a(bytes.length);
            ((AbstractC32085ia) this).f123771a.mo130544a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C32078hu("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public void mo130493a(ByteBuffer byteBuffer) {
        int iLimit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo130486a(iLimit);
        ((AbstractC32085ia) this).f123771a.mo130544a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public C32090if mo130479a() {
        return f123738a;
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public C32081hx mo130475a() throws C32078hu {
        byte bMo130471a = mo130471a();
        return new C32081hx("", bMo130471a, bMo130471a == 0 ? (short) 0 : mo130483a());
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public C32083hz mo130477a() {
        return new C32083hz(mo130471a(), mo130471a(), mo130473a());
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public C32082hy mo130476a() {
        return new C32082hy(mo130471a(), mo130473a());
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public C32089ie mo130478a() {
        return new C32089ie(mo130471a(), mo130473a());
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public boolean mo130496a() {
        return mo130471a() == 1;
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public byte mo130471a() throws C32078hu {
        if (((AbstractC32085ia) this).f123771a.mo130550b() >= 1) {
            byte b11 = ((AbstractC32085ia) this).f123771a.mo130548a()[((AbstractC32085ia) this).f123771a.mo130549a_()];
            ((AbstractC32085ia) this).f123771a.mo130546a(1);
            return b11;
        }
        m130470a(this.f123747e, 0, 1);
        return this.f123747e[0];
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public short mo130483a() throws C32078hu {
        int iMo130549a_;
        byte[] bArrMo130548a = this.f123748f;
        if (((AbstractC32085ia) this).f123771a.mo130550b() >= 2) {
            bArrMo130548a = ((AbstractC32085ia) this).f123771a.mo130548a();
            iMo130549a_ = ((AbstractC32085ia) this).f123771a.mo130549a_();
            ((AbstractC32085ia) this).f123771a.mo130546a(2);
        } else {
            m130470a(this.f123748f, 0, 2);
            iMo130549a_ = 0;
        }
        return (short) ((bArrMo130548a[iMo130549a_ + 1] & 255) | ((bArrMo130548a[iMo130549a_] & 255) << 8));
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public int mo130473a() throws C32078hu {
        int iMo130549a_;
        byte[] bArrMo130548a = this.f123749g;
        if (((AbstractC32085ia) this).f123771a.mo130550b() >= 4) {
            bArrMo130548a = ((AbstractC32085ia) this).f123771a.mo130548a();
            iMo130549a_ = ((AbstractC32085ia) this).f123771a.mo130549a_();
            ((AbstractC32085ia) this).f123771a.mo130546a(4);
        } else {
            m130470a(this.f123749g, 0, 4);
            iMo130549a_ = 0;
        }
        return (bArrMo130548a[iMo130549a_ + 3] & 255) | ((bArrMo130548a[iMo130549a_] & 255) << 24) | ((bArrMo130548a[iMo130549a_ + 1] & 255) << 16) | ((bArrMo130548a[iMo130549a_ + 2] & 255) << 8);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public long mo130474a() throws C32078hu {
        int iMo130549a_;
        byte[] bArrMo130548a = this.f123750h;
        if (((AbstractC32085ia) this).f123771a.mo130550b() >= 8) {
            bArrMo130548a = ((AbstractC32085ia) this).f123771a.mo130548a();
            iMo130549a_ = ((AbstractC32085ia) this).f123771a.mo130549a_();
            ((AbstractC32085ia) this).f123771a.mo130546a(8);
        } else {
            m130470a(this.f123750h, 0, 8);
            iMo130549a_ = 0;
        }
        return (bArrMo130548a[iMo130549a_ + 7] & 255) | ((bArrMo130548a[iMo130549a_] & 255) << 56) | ((bArrMo130548a[iMo130549a_ + 1] & 255) << 48) | ((bArrMo130548a[iMo130549a_ + 2] & 255) << 40) | ((bArrMo130548a[iMo130549a_ + 3] & 255) << 32) | ((bArrMo130548a[iMo130549a_ + 4] & 255) << 24) | ((bArrMo130548a[iMo130549a_ + 5] & 255) << 16) | ((bArrMo130548a[iMo130549a_ + 6] & 255) << 8);
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public double mo130472a() {
        return Double.longBitsToDouble(mo130474a());
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public String mo130480a() throws C32078hu {
        int iMo130473a = mo130473a();
        if (((AbstractC32085ia) this).f123771a.mo130550b() >= iMo130473a) {
            try {
                String str = new String(((AbstractC32085ia) this).f123771a.mo130548a(), ((AbstractC32085ia) this).f123771a.mo130549a_(), iMo130473a, "UTF-8");
                ((AbstractC32085ia) this).f123771a.mo130546a(iMo130473a);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new C32078hu("JVM DOES NOT SUPPORT UTF-8");
            }
        }
        return m130481a(iMo130473a);
    }

    /* renamed from: a */
    public String m130481a(int i11) throws C32078hu {
        try {
            m130500c(i11);
            byte[] bArr = new byte[i11];
            ((AbstractC32085ia) this).f123771a.m130552b(bArr, 0, i11);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C32078hu("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public ByteBuffer mo130482a() throws C32078hu {
        int iMo130473a = mo130473a();
        m130500c(iMo130473a);
        if (((AbstractC32085ia) this).f123771a.mo130550b() >= iMo130473a) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(((AbstractC32085ia) this).f123771a.mo130548a(), ((AbstractC32085ia) this).f123771a.mo130549a_(), iMo130473a);
            ((AbstractC32085ia) this).f123771a.mo130546a(iMo130473a);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo130473a];
        ((AbstractC32085ia) this).f123771a.m130552b(bArr, 0, iMo130473a);
        return ByteBuffer.wrap(bArr);
    }

    /* renamed from: a */
    private int m130470a(byte[] bArr, int i11, int i12) throws C32078hu {
        m130500c(i12);
        return ((AbstractC32085ia) this).f123771a.m130552b(bArr, i11, i12);
    }
}
