package com.heytap.mcssdk.p296a;

import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.StringUtils;

/* renamed from: com.heytap.mcssdk.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27101b implements BinaryDecoder, BinaryEncoder {

    /* renamed from: a */
    private static final int f102016a = 2;

    /* renamed from: b */
    public static final int f102017b = 76;

    /* renamed from: c */
    public static final int f102018c = 64;

    /* renamed from: d */
    protected static final int f102019d = 255;

    /* renamed from: e */
    protected static final byte f102020e = 61;

    /* renamed from: m */
    private static final int f102021m = 8192;

    /* renamed from: f */
    protected final byte f102022f = 61;

    /* renamed from: g */
    protected final int f102023g;

    /* renamed from: h */
    protected byte[] f102024h;

    /* renamed from: i */
    protected int f102025i;

    /* renamed from: j */
    protected boolean f102026j;

    /* renamed from: k */
    protected int f102027k;

    /* renamed from: l */
    protected int f102028l;

    /* renamed from: n */
    private final int f102029n;

    /* renamed from: o */
    private final int f102030o;

    /* renamed from: p */
    private final int f102031p;

    /* renamed from: q */
    private int f102032q;

    /* renamed from: a */
    private void m109082a() {
        byte[] bArr = this.f102024h;
        if (bArr == null) {
            this.f102024h = new byte[m109091d()];
            this.f102025i = 0;
            this.f102032q = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f102024h = bArr2;
        }
    }

    /* renamed from: e */
    private void m109084e() {
        this.f102024h = null;
        this.f102025i = 0;
        this.f102032q = 0;
        this.f102027k = 0;
        this.f102028l = 0;
        this.f102026j = false;
    }

    /* renamed from: a */
    public abstract void mo109078a(byte[] bArr, int i11, int i12);

    /* renamed from: b */
    public abstract void mo109080b(byte[] bArr, int i11, int i12);

    /* renamed from: b */
    public boolean m109086b() {
        return this.f102024h != null;
    }

    /* renamed from: b */
    public abstract boolean mo109081b(byte b11);

    /* renamed from: c */
    public int m109088c() {
        if (this.f102024h != null) {
            return this.f102025i - this.f102032q;
        }
        return 0;
    }

    /* renamed from: d */
    public int m109091d() {
        return 8192;
    }

    @Override // org.apache.commons.codec.Decoder
    public Object decode(Object obj) throws DecoderException {
        if (obj instanceof byte[]) {
            return decode((byte[]) obj);
        }
        if (obj instanceof String) {
            return m109090c((String) obj);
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
    public boolean m109095l(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b11 : bArr) {
            if (61 == b11 || mo109081b(b11)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public long m109096m(byte[] bArr) {
        int length = bArr.length;
        int i11 = this.f102029n;
        long j11 = (((length + i11) - 1) / i11) * this.f102030o;
        int i12 = this.f102023g;
        return i12 > 0 ? j11 + ((((i12 + j11) - 1) / i12) * this.f102031p) : j11;
    }

    /* renamed from: a */
    public void m109085a(int i11) {
        byte[] bArr = this.f102024h;
        if (bArr == null || bArr.length < this.f102025i + i11) {
            m109082a();
        }
    }

    /* renamed from: b */
    public boolean m109087b(byte[] bArr, boolean z11) {
        byte b11;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (!mo109081b(bArr[i11]) && (!z11 || ((b11 = bArr[i11]) != 61 && !m109083c(b11)))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public int m109089c(byte[] bArr, int i11, int i12) {
        if (this.f102024h == null) {
            return this.f102026j ? -1 : 0;
        }
        int iMin = Math.min(m109088c(), i12);
        System.arraycopy(this.f102024h, this.f102032q, bArr, i11, iMin);
        int i13 = this.f102032q + iMin;
        this.f102032q = i13;
        if (i13 >= this.f102025i) {
            this.f102024h = null;
        }
        return iMin;
    }

    /* renamed from: d */
    public boolean m109092d(String str) {
        return m109087b(StringUtils.getBytesUtf8(str), true);
    }

    @Override // org.apache.commons.codec.BinaryDecoder
    public byte[] decode(byte[] bArr) {
        m109084e();
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        mo109080b(bArr, 0, bArr.length);
        mo109080b(bArr, 0, -1);
        int i11 = this.f102025i;
        byte[] bArr2 = new byte[i11];
        m109089c(bArr2, 0, i11);
        return bArr2;
    }

    @Override // org.apache.commons.codec.BinaryEncoder
    public byte[] encode(byte[] bArr) {
        m109084e();
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        mo109078a(bArr, 0, bArr.length);
        mo109078a(bArr, 0, -1);
        int i11 = this.f102025i - this.f102032q;
        byte[] bArr2 = new byte[i11];
        m109089c(bArr2, 0, i11);
        return bArr2;
    }

    public AbstractC27101b(int i11, int i12, int i13, int i14) {
        int i15;
        this.f102029n = i11;
        this.f102030o = i12;
        if (i13 > 0 && i14 > 0) {
            i15 = (i13 / i12) * i12;
        } else {
            i15 = 0;
        }
        this.f102023g = i15;
        this.f102031p = i14;
    }

    /* renamed from: c */
    public static boolean m109083c(byte b11) {
        return b11 == 9 || b11 == 10 || b11 == 13 || b11 == 32;
    }

    /* renamed from: j */
    public String m109093j(byte[] bArr) {
        return StringUtils.newStringUtf8(encode(bArr));
    }

    /* renamed from: k */
    public String m109094k(byte[] bArr) {
        return StringUtils.newStringUtf8(encode(bArr));
    }

    /* renamed from: c */
    public byte[] m109090c(String str) {
        return decode(StringUtils.getBytesUtf8(str));
    }
}
