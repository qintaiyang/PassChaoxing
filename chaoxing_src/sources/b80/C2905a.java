package b80;

import d80.C32447a;
import d80.C32457k;
import e80.C32760j0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.CompressionMethod;
import x70.C41317a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C2905a extends AbstractC2906b<C41317a> {

    /* renamed from: f */
    public byte[] f2896f;

    /* renamed from: g */
    public byte[] f2897g;

    /* renamed from: h */
    public int f2898h;

    /* renamed from: i */
    public int f2899i;

    /* renamed from: j */
    public int f2900j;

    /* renamed from: k */
    public int f2901k;

    /* renamed from: l */
    public int f2902l;

    /* renamed from: m */
    public int f2903m;

    /* renamed from: n */
    public int f2904n;

    /* renamed from: c0 */
    public final byte[] m4036c0() throws IOException {
        byte[] bArr = new byte[2];
        m4049q(bArr);
        return bArr;
    }

    @Override // b80.AbstractC2906b, java.io.InputStream
    public int read() throws IOException {
        if (read(this.f2896f) == -1) {
            return -1;
        }
        return this.f2896f[0];
    }

    /* renamed from: D */
    public final void m4034D(int i11) {
        int i12 = this.f2899i - i11;
        this.f2899i = i12;
        if (i12 <= 0) {
            this.f2899i = 0;
        }
    }

    /* renamed from: i0 */
    public final void m4038i0(int i11) {
        int i12 = this.f2898h + i11;
        this.f2898h = i12;
        if (i12 >= 15) {
            this.f2898h = 15;
        }
    }

    @Override // b80.AbstractC2906b
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public C41317a mo4042p(C32457k c32457k, char[] cArr, boolean z11) throws IOException {
        return new C41317a(c32457k.m132122c(), cArr, m4037f0(c32457k), m4036c0(), z11);
    }

    /* renamed from: m0 */
    public byte[] m4040m0(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[10];
        if (C32760j0.m133222l(inputStream, bArr) == 10) {
            return bArr;
        }
        throw new ZipException("Invalid AES Mac bytes. Could not read sufficient data");
    }

    /* renamed from: v */
    public final void m4043v(byte[] bArr, int i11) {
        int i12 = this.f2900j;
        int i13 = this.f2899i;
        if (i12 >= i13) {
            i12 = i13;
        }
        this.f2903m = i12;
        System.arraycopy(this.f2897g, this.f2898h, bArr, i11, i12);
        m4038i0(this.f2903m);
        m4034D(this.f2903m);
        int i14 = this.f2902l;
        int i15 = this.f2903m;
        this.f2902l = i14 + i15;
        this.f2900j -= i15;
        this.f2901k += i15;
    }

    public C2905a(C2914j c2914j, C32457k c32457k, char[] cArr, int i11, boolean z11) throws IOException {
        super(c2914j, c32457k, cArr, i11, z11);
        this.f2896f = new byte[1];
        this.f2897g = new byte[16];
        this.f2898h = 0;
        this.f2899i = 0;
        this.f2900j = 0;
        this.f2901k = 0;
        this.f2902l = 0;
        this.f2903m = 0;
        this.f2904n = 0;
    }

    @Override // b80.AbstractC2906b
    /* renamed from: b */
    public void mo4035b(InputStream inputStream) throws IOException {
        m4041n0(m4040m0(inputStream));
    }

    /* renamed from: f0 */
    public final byte[] m4037f0(C32457k c32457k) throws IOException {
        if (c32457k.m132122c() != null) {
            C32447a c32447aM132122c = c32457k.m132122c();
            if (c32447aM132122c.m132099c() != null) {
                byte[] bArr = new byte[c32447aM132122c.m132099c().getSaltLength()];
                m4049q(bArr);
                return bArr;
            }
            throw new IOException("Invalid aes key strength in aes extra data record");
        }
        throw new IOException("invalid aes extra data record");
    }

    /* renamed from: n0 */
    public final void m4041n0(byte[] bArr) throws IOException {
        if (!m4047i().m132137r() || !CompressionMethod.DEFLATE.equals(C32760j0.m133219i(m4047i()))) {
            byte[] bArr2 = new byte[10];
            System.arraycopy(m4045g().m167162b(), 0, bArr2, 0, 10);
            if (Arrays.equals(bArr, bArr2)) {
            } else {
                throw new IOException("Reached end of data for this entry, but aes verification failed");
            }
        }
    }

    @Override // b80.AbstractC2906b, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // b80.AbstractC2906b, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        this.f2900j = i12;
        this.f2901k = i11;
        this.f2902l = 0;
        if (this.f2899i != 0) {
            m4043v(bArr, i11);
            int i13 = this.f2902l;
            if (i13 == i12) {
                return i13;
            }
        }
        if (this.f2900j < 16) {
            byte[] bArr2 = this.f2897g;
            int i14 = super.read(bArr2, 0, bArr2.length);
            this.f2904n = i14;
            this.f2898h = 0;
            if (i14 == -1) {
                this.f2899i = 0;
                int i15 = this.f2902l;
                if (i15 > 0) {
                    return i15;
                }
                return -1;
            }
            this.f2899i = i14;
            m4043v(bArr, this.f2901k);
            int i16 = this.f2902l;
            if (i16 == i12) {
                return i16;
            }
        }
        int i17 = this.f2901k;
        int i18 = this.f2900j;
        int i19 = super.read(bArr, i17, i18 - (i18 % 16));
        if (i19 == -1) {
            int i21 = this.f2902l;
            if (i21 > 0) {
                return i21;
            }
            return -1;
        }
        return i19 + this.f2902l;
    }
}
