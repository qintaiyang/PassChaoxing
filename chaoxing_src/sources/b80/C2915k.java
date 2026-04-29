package b80;

import a80.C0108b;
import d80.C32447a;
import d80.C32451e;
import d80.C32455i;
import d80.C32456j;
import d80.C32457k;
import d80.C32459m;
import e80.C32760j0;
import e80.InterfaceC32754g0;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b80.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C2915k extends InputStream {

    /* renamed from: a */
    public PushbackInputStream f2928a;

    /* renamed from: b */
    public AbstractC2907c f2929b;

    /* renamed from: c */
    public C0108b f2930c;

    /* renamed from: d */
    public char[] f2931d;

    /* renamed from: e */
    public InterfaceC32754g0 f2932e;

    /* renamed from: f */
    public C32457k f2933f;

    /* renamed from: g */
    public CRC32 f2934g;

    /* renamed from: h */
    public byte[] f2935h;

    /* renamed from: i */
    public boolean f2936i;

    /* renamed from: j */
    public C32459m f2937j;

    /* renamed from: k */
    public boolean f2938k;

    /* renamed from: l */
    public boolean f2939l;

    public C2915k(InputStream inputStream) {
        this(inputStream, (char[]) null, (Charset) null);
    }

    /* renamed from: h */
    public final boolean m4068h(List<C32455i> list) {
        if (list == null) {
            return false;
        }
        Iterator<C32455i> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().m132182d() == HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p0 */
    public final void m4077p0() {
        this.f2933f = null;
        this.f2934g.reset();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    /* renamed from: v */
    public C32457k m4082v() throws IOException {
        return m4064D(null, true);
    }

    public C2915k(InputStream inputStream, Charset charset) {
        this(inputStream, (char[]) null, charset);
    }

    /* renamed from: D */
    public C32457k m4064D(C32456j c32456j, boolean z11) throws IOException {
        InterfaceC32754g0 interfaceC32754g0;
        if (this.f2933f != null && z11) {
            m4075o0();
        }
        C32457k c32457kM522p = this.f2930c.m522p(this.f2928a, this.f2937j.m132211b());
        this.f2933f = c32457kM522p;
        if (c32457kM522p == null) {
            return null;
        }
        if (c32457kM522p.m132139t() && this.f2931d == null && (interfaceC32754g0 = this.f2932e) != null) {
            m4079q0(interfaceC32754g0.getPassword());
        }
        m4081s0(this.f2933f);
        this.f2934g.reset();
        if (c32456j != null) {
            this.f2933f.m132144y(c32456j.m132125f());
            this.f2933f.m132142w(c32456j.m132123d());
            this.f2933f.m132119K(c32456j.m132134o());
            this.f2933f.m132109A(c32456j.m132138s());
            this.f2936i = true;
        } else {
            this.f2936i = false;
        }
        this.f2929b = m4070i0(this.f2933f);
        this.f2939l = false;
        return this.f2933f;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f2938k) {
            return;
        }
        AbstractC2907c abstractC2907c = this.f2929b;
        if (abstractC2907c != null) {
            abstractC2907c.close();
        }
        this.f2938k = true;
    }

    /* renamed from: g */
    public final void m4067g() throws IOException {
        if (this.f2938k) {
            throw new IOException("Stream closed");
        }
    }

    /* renamed from: i */
    public final void m4069i() throws IOException {
        this.f2929b.mo4052h(this.f2928a);
        this.f2929b.mo4050a(this.f2928a);
        m4074n0();
        m4080r0();
        m4077p0();
        this.f2939l = true;
    }

    /* renamed from: i0 */
    public final AbstractC2907c m4070i0(C32457k c32457k) throws IOException {
        return m4066f0(m4065c0(new C2914j(this.f2928a, m4076p(c32457k)), c32457k), c32457k);
    }

    /* renamed from: j */
    public final int m4071j(C32447a c32447a) throws ZipException {
        if (c32447a == null || c32447a.m132099c() == null) {
            throw new ZipException("AesExtraDataRecord not found or invalid for Aes encrypted entry");
        }
        return c32447a.m132099c().getSaltLength() + 12;
    }

    /* renamed from: m0 */
    public final boolean m4073m0(String str) {
        return str.endsWith("/") || str.endsWith("\\");
    }

    /* renamed from: n0 */
    public final void m4074n0() throws IOException {
        if (!this.f2933f.m132137r() || this.f2936i) {
            return;
        }
        C32451e c32451eM516j = this.f2930c.m516j(this.f2928a, m4068h(this.f2933f.m132127h()));
        this.f2933f.m132142w(c32451eM516j.m132154c());
        this.f2933f.m132119K(c32451eM516j.m132156e());
        this.f2933f.m132144y(c32451eM516j.m132155d());
    }

    /* renamed from: o0 */
    public final void m4075o0() throws IOException {
        if (this.f2935h == null) {
            this.f2935h = new byte[512];
        }
        while (read(this.f2935h) != -1) {
        }
        this.f2939l = true;
    }

    /* renamed from: q0 */
    public void m4079q0(char[] cArr) {
        this.f2931d = cArr;
    }

    /* renamed from: r0 */
    public final void m4080r0() throws IOException {
        if ((this.f2933f.m132126g() == EncryptionMethod.AES && this.f2933f.m132122c().m132100d().equals(AesVersion.TWO)) || this.f2933f.m132125f() == this.f2934g.getValue()) {
            return;
        }
        ZipException.Type type = ZipException.Type.CHECKSUM_MISMATCH;
        if (m4072l0(this.f2933f)) {
            type = ZipException.Type.WRONG_PASSWORD;
        }
        throw new ZipException("Reached end of entry, but crc verification failed for " + this.f2933f.m132129j(), type);
    }

    public C2915k(InputStream inputStream, char[] cArr) {
        this(inputStream, cArr, (Charset) null);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        m4067g();
        return !this.f2939l ? 1 : 0;
    }

    /* renamed from: c0 */
    public final AbstractC2906b<?> m4065c0(C2914j c2914j, C32457k c32457k) throws IOException {
        if (!c32457k.m132139t()) {
            return new C2909e(c2914j, c32457k, this.f2931d, this.f2937j.m132210a());
        }
        if (c32457k.m132126g() == EncryptionMethod.AES) {
            return new C2905a(c2914j, c32457k, this.f2931d, this.f2937j.m132210a(), this.f2937j.m132212c());
        }
        if (c32457k.m132126g() == EncryptionMethod.ZIP_STANDARD) {
            return new C2916l(c2914j, c32457k, this.f2931d, this.f2937j.m132210a(), this.f2937j.m132212c());
        }
        throw new ZipException(String.format("Entry [%s] Strong Encryption not supported", c32457k.m132129j()), ZipException.Type.UNSUPPORTED_ENCRYPTION);
    }

    /* renamed from: f0 */
    public final AbstractC2907c m4066f0(AbstractC2906b<?> abstractC2906b, C32457k c32457k) throws ZipException {
        if (C32760j0.m133219i(c32457k) == CompressionMethod.DEFLATE) {
            return new C2908d(abstractC2906b, this.f2937j.m132210a());
        }
        return new C2913i(abstractC2906b);
    }

    /* renamed from: l0 */
    public final boolean m4072l0(C32457k c32457k) {
        if (c32457k.m132139t() && EncryptionMethod.ZIP_STANDARD.equals(c32457k.m132126g())) {
            return true;
        }
        return false;
    }

    /* renamed from: p */
    public final long m4076p(C32457k c32457k) throws ZipException {
        if (C32760j0.m133219i(c32457k).equals(CompressionMethod.STORE)) {
            return c32457k.m132134o();
        }
        if (c32457k.m132137r() && !this.f2936i) {
            return -1L;
        }
        return c32457k.m132123d() - m4078q(c32457k);
    }

    /* renamed from: q */
    public final int m4078q(C32457k c32457k) throws ZipException {
        if (!c32457k.m132139t()) {
            return 0;
        }
        if (c32457k.m132126g().equals(EncryptionMethod.AES)) {
            return m4071j(c32457k.m132122c());
        }
        if (!c32457k.m132126g().equals(EncryptionMethod.ZIP_STANDARD)) {
            return 0;
        }
        return 12;
    }

    /* renamed from: s0 */
    public final void m4081s0(C32457k c32457k) throws IOException {
        if (!m4073m0(c32457k.m132129j()) && c32457k.m132124e() == CompressionMethod.STORE && c32457k.m132134o() < 0) {
            throw new IOException("Invalid local file header for: " + c32457k.m132129j() + ". Uncompressed size has to be set for entry of compression type store which is not a directory");
        }
    }

    public C2915k(InputStream inputStream, InterfaceC32754g0 interfaceC32754g0) {
        this(inputStream, interfaceC32754g0, (Charset) null);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public C2915k(InputStream inputStream, char[] cArr, Charset charset) {
        this(inputStream, cArr, new C32459m(charset, 4096, true));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (this.f2938k) {
            throw new IOException("Stream closed");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("Negative read length");
        }
        if (i12 == 0) {
            return 0;
        }
        if (this.f2933f == null) {
            return -1;
        }
        try {
            int i13 = this.f2929b.read(bArr, i11, i12);
            if (i13 == -1) {
                m4069i();
                return i13;
            }
            this.f2934g.update(bArr, i11, i13);
            return i13;
        } catch (IOException e11) {
            if (m4072l0(this.f2933f)) {
                throw new ZipException(e11.getMessage(), e11.getCause(), ZipException.Type.WRONG_PASSWORD);
            }
            throw e11;
        }
    }

    public C2915k(InputStream inputStream, InterfaceC32754g0 interfaceC32754g0, Charset charset) {
        this(inputStream, interfaceC32754g0, new C32459m(charset, 4096, true));
    }

    public C2915k(InputStream inputStream, char[] cArr, C32459m c32459m) {
        this(inputStream, cArr, null, c32459m);
    }

    public C2915k(InputStream inputStream, InterfaceC32754g0 interfaceC32754g0, C32459m c32459m) {
        this(inputStream, null, interfaceC32754g0, c32459m);
    }

    public C2915k(InputStream inputStream, char[] cArr, InterfaceC32754g0 interfaceC32754g0, C32459m c32459m) {
        this.f2930c = new C0108b();
        this.f2934g = new CRC32();
        this.f2936i = false;
        this.f2938k = false;
        this.f2939l = false;
        if (c32459m.m132210a() >= 512) {
            this.f2928a = new PushbackInputStream(inputStream, c32459m.m132210a());
            this.f2931d = cArr;
            this.f2932e = interfaceC32754g0;
            this.f2937j = c32459m;
            return;
        }
        throw new IllegalArgumentException("Buffer size cannot be less than 512 bytes");
    }
}
