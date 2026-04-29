package com.heytap.msp.push.encrypt;

import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.StringUtils;

/* renamed from: com.heytap.msp.push.encrypt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27128b implements BinaryDecoder, BinaryEncoder {

    /* renamed from: a */
    private static final int f102190a = 2;

    /* renamed from: b */
    public static final int f102191b = 76;

    /* renamed from: c */
    public static final int f102192c = 64;

    /* renamed from: d */
    protected static final int f102193d = 255;

    /* renamed from: e */
    protected static final byte f102194e = 61;

    /* renamed from: m */
    private static final int f102195m = 8192;

    /* renamed from: f */
    protected final byte f102196f = 61;

    /* renamed from: g */
    protected final int f102197g;

    /* renamed from: h */
    protected byte[] f102198h;

    /* renamed from: i */
    protected int f102199i;

    /* renamed from: j */
    protected boolean f102200j;

    /* renamed from: k */
    protected int f102201k;

    /* renamed from: l */
    protected int f102202l;

    /* renamed from: n */
    private final int f102203n;

    /* renamed from: o */
    private final int f102204o;

    /* renamed from: p */
    private final int f102205p;

    /* renamed from: q */
    private int f102206q;

    /* renamed from: a */
    private void m109231a() {
        byte[] bArr = this.f102198h;
        if (bArr == null) {
            this.f102198h = new byte[m109240d()];
            this.f102199i = 0;
            this.f102206q = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f102198h = bArr2;
        }
    }

    /* renamed from: e */
    private void m109233e() {
        this.f102198h = null;
        this.f102199i = 0;
        this.f102206q = 0;
        this.f102201k = 0;
        this.f102202l = 0;
        this.f102200j = false;
    }

    /* renamed from: a */
    public abstract void mo109227a(byte[] bArr, int i11, int i12);

    /* renamed from: b */
    public abstract void mo109229b(byte[] bArr, int i11, int i12);

    /* renamed from: b */
    public boolean m109235b() {
        return this.f102198h != null;
    }

    /* renamed from: b */
    public abstract boolean mo109230b(byte b11);

    /* renamed from: c */
    public int m109237c() {
        if (this.f102198h != null) {
            return this.f102199i - this.f102206q;
        }
        return 0;
    }

    /* renamed from: d */
    public int m109240d() {
        return 8192;
    }

    @Override // org.apache.commons.codec.Decoder
    public Object decode(Object obj) throws DecoderException {
        if (obj instanceof byte[]) {
            return decode((byte[]) obj);
        }
        if (obj instanceof String) {
            return m109239c((String) obj);
        }
        throw new DecoderException("Parameter supplied to Base-N decode is not a byte[] or a String");
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof byte[]) {
            return encode((byte[]) obj);
        }
        throw new EncoderException("Parameter supplied to Base-N encode is not a byte[]");
    }

    /* renamed from: l */
    public boolean m109244l(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b11 : bArr) {
            if (61 == b11 || mo109230b(b11)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public long m109245m(byte[] bArr) {
        int length = bArr.length;
        int i11 = this.f102203n;
        long j11 = (((length + i11) - 1) / i11) * this.f102204o;
        int i12 = this.f102197g;
        return i12 > 0 ? j11 + ((((i12 + j11) - 1) / i12) * this.f102205p) : j11;
    }

    /* renamed from: a */
    public void m109234a(int i11) {
        byte[] bArr = this.f102198h;
        if (bArr == null || bArr.length < this.f102199i + i11) {
            m109231a();
        }
    }

    /* renamed from: b */
    public boolean m109236b(byte[] bArr, boolean z11) {
        byte b11;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (!mo109230b(bArr[i11]) && (!z11 || ((b11 = bArr[i11]) != 61 && !m109232c(b11)))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public int m109238c(byte[] bArr, int i11, int i12) {
        if (this.f102198h == null) {
            return this.f102200j ? -1 : 0;
        }
        int iMin = Math.min(m109237c(), i12);
        System.arraycopy(this.f102198h, this.f102206q, bArr, i11, iMin);
        int i13 = this.f102206q + iMin;
        this.f102206q = i13;
        if (i13 >= this.f102199i) {
            this.f102198h = null;
        }
        return iMin;
    }

    /* renamed from: d */
    public boolean m109241d(String str) {
        return m109236b(StringUtils.getBytesUtf8(str), true);
    }

    @Override // org.apache.commons.codec.BinaryDecoder
    public byte[] decode(byte[] bArr) {
        m109233e();
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        mo109229b(bArr, 0, bArr.length);
        mo109229b(bArr, 0, -1);
        int i11 = this.f102199i;
        byte[] bArr2 = new byte[i11];
        m109238c(bArr2, 0, i11);
        return bArr2;
    }

    @Override // org.apache.commons.codec.BinaryEncoder
    public byte[] encode(byte[] bArr) {
        m109233e();
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        mo109227a(bArr, 0, bArr.length);
        mo109227a(bArr, 0, -1);
        int i11 = this.f102199i - this.f102206q;
        byte[] bArr2 = new byte[i11];
        m109238c(bArr2, 0, i11);
        return bArr2;
    }

    public AbstractC27128b(int i11, int i12, int i13, int i14) {
        int i15;
        this.f102203n = i11;
        this.f102204o = i12;
        if (i13 > 0 && i14 > 0) {
            i15 = (i13 / i12) * i12;
        } else {
            i15 = 0;
        }
        this.f102197g = i15;
        this.f102205p = i14;
    }

    /* renamed from: c */
    public static boolean m109232c(byte b11) {
        return b11 == 9 || b11 == 10 || b11 == 13 || b11 == 32;
    }

    /* renamed from: j */
    public String m109242j(byte[] bArr) {
        return StringUtils.newStringUtf8(encode(bArr));
    }

    /* renamed from: k */
    public String m109243k(byte[] bArr) {
        return StringUtils.newStringUtf8(encode(bArr));
    }

    /* renamed from: c */
    public byte[] m109239c(String str) {
        return decode(StringUtils.getBytesUtf8(str));
    }
}
