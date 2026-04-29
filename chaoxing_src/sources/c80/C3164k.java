package c80;

import a80.C0107a;
import a80.C0110d;
import d80.C32456j;
import d80.C32457k;
import d80.C32459m;
import d80.C32464r;
import e80.C32750e0;
import e80.C32756h0;
import e80.C32760j0;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.zip.CRC32;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c80.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3164k extends OutputStream {

    /* renamed from: a */
    public C3157d f3801a;

    /* renamed from: b */
    public char[] f3802b;

    /* renamed from: c */
    public C32464r f3803c;

    /* renamed from: d */
    public AbstractC3156c f3804d;

    /* renamed from: e */
    public C32456j f3805e;

    /* renamed from: f */
    public C32457k f3806f;

    /* renamed from: g */
    public C0107a f3807g;

    /* renamed from: h */
    public C0110d f3808h;

    /* renamed from: i */
    public CRC32 f3809i;

    /* renamed from: j */
    public C32756h0 f3810j;

    /* renamed from: k */
    public long f3811k;

    /* renamed from: l */
    public C32459m f3812l;

    /* renamed from: m */
    public boolean f3813m;

    /* renamed from: n */
    public boolean f3814n;

    public C3164k(OutputStream outputStream) throws IOException {
        this(outputStream, null, null);
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        write(new byte[]{(byte) i11});
    }

    public C3164k(OutputStream outputStream, Charset charset) throws IOException {
        this(outputStream, null, charset);
    }

    /* renamed from: a */
    public final ZipParameters m5337a(ZipParameters zipParameters) {
        ZipParameters zipParameters2 = new ZipParameters(zipParameters);
        if (C32750e0.m133151A(zipParameters.m156091k())) {
            zipParameters2.m156080P(false);
            zipParameters2.m156105y(CompressionMethod.STORE);
            zipParameters2.m156065A(false);
            zipParameters2.m156068D(0L);
        }
        if (zipParameters.m156092l() <= 0) {
            zipParameters2.m156073I(System.currentTimeMillis());
        }
        return zipParameters2;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (!this.f3814n) {
            m5340g();
        }
        this.f3803c.m132259e().m132176o(this.f3801a.m5318i());
        this.f3808h.m541d(this.f3803c, this.f3801a, this.f3812l.m132211b());
        this.f3801a.close();
        this.f3813m = true;
    }

    /* renamed from: g */
    public C32456j m5340g() throws IOException {
        this.f3804d.mo5313g();
        long jM5314h = this.f3804d.m5314h();
        this.f3805e.m132142w(jM5314h);
        this.f3806f.m132142w(jM5314h);
        this.f3805e.m132119K(this.f3811k);
        this.f3806f.m132119K(this.f3811k);
        if (m5343i0(this.f3805e)) {
            this.f3805e.m132144y(this.f3809i.getValue());
            this.f3806f.m132144y(this.f3809i.getValue());
        }
        this.f3803c.m132260f().add(this.f3806f);
        this.f3803c.m132256b().m132151b().add(this.f3805e);
        if (this.f3806f.m132137r()) {
            this.f3808h.m552o(this.f3806f, this.f3801a);
        }
        reset();
        this.f3814n = true;
        return this.f3805e;
    }

    /* renamed from: h */
    public final void m5341h() throws IOException {
        if (this.f3813m) {
            throw new IOException("Stream is closed");
        }
    }

    /* renamed from: i */
    public final void m5342i(ZipParameters zipParameters) throws IOException {
        C32456j c32456jM503d = this.f3807g.m503d(zipParameters, this.f3801a.m5321q(), this.f3801a.mo5317h(), this.f3812l.m132211b(), this.f3810j);
        this.f3805e = c32456jM503d;
        c32456jM503d.m132200a0(this.f3801a.m5319j());
        C32457k c32457kM505f = this.f3807g.m505f(this.f3805e);
        this.f3806f = c32457kM505f;
        this.f3808h.m554q(this.f3803c, c32457kM505f, this.f3801a, this.f3812l.m132211b());
    }

    /* renamed from: l0 */
    public final void m5345l0() throws IOException {
        if (this.f3801a.m5321q()) {
            this.f3810j.m133200o(this.f3801a, (int) HeaderSignature.SPLIT_ZIP.getValue());
        }
    }

    /* renamed from: q */
    public final AbstractC3156c m5347q(ZipParameters zipParameters) throws IOException {
        return m5346p(m5344j(new C3163j(this.f3801a), zipParameters), zipParameters);
    }

    public final void reset() throws IOException {
        this.f3811k = 0L;
        this.f3809i.reset();
        this.f3804d.close();
    }

    /* renamed from: v */
    public final C32464r m5348v(C32464r c32464r, C3157d c3157d) {
        if (c32464r == null) {
            c32464r = new C32464r();
        }
        if (c3157d.m5321q()) {
            c32464r.m132276x(true);
            c32464r.m132277y(c3157d.m5320p());
        }
        return c32464r;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public C3164k(OutputStream outputStream, char[] cArr) throws IOException {
        this(outputStream, cArr, null);
    }

    /* renamed from: D */
    public void m5336D(ZipParameters zipParameters) throws IOException {
        m5339f0(zipParameters);
        ZipParameters zipParametersM5337a = m5337a(zipParameters);
        m5342i(zipParametersM5337a);
        this.f3804d = m5347q(zipParametersM5337a);
        this.f3814n = false;
    }

    /* renamed from: c0 */
    public void m5338c0(String str) throws IOException {
        m5341h();
        this.f3803c.m132259e().m132172k(str);
    }

    /* renamed from: f0 */
    public final void m5339f0(ZipParameters zipParameters) {
        if (!C32760j0.m133221k(zipParameters.m156091k())) {
            if (zipParameters.m156084d() == CompressionMethod.STORE && zipParameters.m156088h() < 0 && !C32750e0.m133151A(zipParameters.m156091k()) && zipParameters.m156101u()) {
                throw new IllegalArgumentException("uncompressed size should be set for zip entries of compression type store");
            }
            return;
        }
        throw new IllegalArgumentException("fileNameInZip is null or empty");
    }

    /* renamed from: i0 */
    public final boolean m5343i0(C32456j c32456j) {
        if (c32456j.m132139t() && c32456j.m132126g().equals(EncryptionMethod.AES)) {
            return c32456j.m132122c().m132100d().equals(AesVersion.ONE);
        }
        return true;
    }

    /* renamed from: j */
    public final AbstractC3155b<?> m5344j(C3163j c3163j, ZipParameters zipParameters) throws IOException {
        if (!zipParameters.m156095o()) {
            return new C3159f(c3163j, zipParameters, null);
        }
        char[] cArr = this.f3802b;
        if (cArr != null && cArr.length != 0) {
            if (zipParameters.m156086f() == EncryptionMethod.AES) {
                return new C3154a(c3163j, zipParameters, this.f3802b, this.f3812l.m132212c());
            }
            if (zipParameters.m156086f() == EncryptionMethod.ZIP_STANDARD) {
                return new C3165l(c3163j, zipParameters, this.f3802b, this.f3812l.m132212c());
            }
            EncryptionMethod encryptionMethodM156086f = zipParameters.m156086f();
            EncryptionMethod encryptionMethod = EncryptionMethod.ZIP_STANDARD_VARIANT_STRONG;
            if (encryptionMethodM156086f == encryptionMethod) {
                throw new ZipException(encryptionMethod + " encryption method is not supported");
            }
            throw new ZipException("Invalid encryption method");
        }
        throw new ZipException("password not set");
    }

    /* renamed from: p */
    public final AbstractC3156c m5346p(AbstractC3155b<?> abstractC3155b, ZipParameters zipParameters) {
        if (zipParameters.m156084d() == CompressionMethod.DEFLATE) {
            return new C3158e(abstractC3155b, zipParameters.m156083c(), this.f3812l.m132210a());
        }
        return new C3162i(abstractC3155b);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        m5341h();
        this.f3809i.update(bArr, i11, i12);
        this.f3804d.write(bArr, i11, i12);
        this.f3811k += i12;
    }

    public C3164k(OutputStream outputStream, char[] cArr, Charset charset) throws IOException {
        this(outputStream, cArr, new C32459m(charset, 4096, true), new C32464r());
    }

    public C3164k(OutputStream outputStream, char[] cArr, C32459m c32459m, C32464r c32464r) throws IOException {
        this.f3807g = new C0107a();
        this.f3808h = new C0110d();
        this.f3809i = new CRC32();
        this.f3810j = new C32756h0();
        this.f3811k = 0L;
        this.f3814n = true;
        if (c32459m.m132210a() >= 512) {
            C3157d c3157d = new C3157d(outputStream);
            this.f3801a = c3157d;
            this.f3802b = cArr;
            this.f3812l = c32459m;
            this.f3803c = m5348v(c32464r, c3157d);
            this.f3813m = false;
            m5345l0();
            return;
        }
        throw new IllegalArgumentException("Buffer size cannot be less than 512 bytes");
    }
}
