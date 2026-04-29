package a80;

import b80.C2911g;
import d80.AbstractC32448b;
import d80.C32447a;
import d80.C32450d;
import d80.C32451e;
import d80.C32452f;
import d80.C32453g;
import d80.C32455i;
import d80.C32456j;
import d80.C32457k;
import d80.C32459m;
import d80.C32460n;
import d80.C32461o;
import d80.C32462p;
import d80.C32464r;
import e80.C32741a;
import e80.C32752f0;
import e80.C32756h0;
import e80.C32760j0;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0108b {

    /* renamed from: a */
    public C32464r f342a;

    /* renamed from: b */
    public final C32756h0 f343b = new C32756h0();

    /* renamed from: c */
    public final byte[] f344c = new byte[4];

    /* renamed from: b */
    public boolean m508b(byte[] bArr, String str) {
        byte b11 = bArr[0];
        if (b11 != 0 && C32741a.m133140a(b11, 4)) {
            return true;
        }
        byte b12 = bArr[3];
        if (b12 == 0 || !C32741a.m133140a(b12, 6)) {
            return str != null && (str.endsWith("/") || str.endsWith("\\"));
        }
        return true;
    }

    /* renamed from: f */
    public final C32447a m512f(List<C32455i> list, C32756h0 c32756h0) throws ZipException {
        if (list == null) {
            return null;
        }
        for (C32455i c32455i : list) {
            if (c32455i != null) {
                long jM132182d = c32455i.m132182d();
                HeaderSignature headerSignature = HeaderSignature.AES_EXTRA_DATA_RECORD;
                if (jM132182d == headerSignature.getValue()) {
                    byte[] bArrM132181c = c32455i.m132181c();
                    if (bArrM132181c == null || bArrM132181c.length != 7) {
                        throw new ZipException("corrupt AES extra data records");
                    }
                    C32447a c32447a = new C32447a();
                    c32447a.m132250b(headerSignature);
                    c32447a.m132107k(c32455i.m132183e());
                    byte[] bArrM132181c2 = c32455i.m132181c();
                    c32447a.m132105i(AesVersion.getFromVersionNumber(c32756h0.m133198m(bArrM132181c2, 0)));
                    byte[] bArr = new byte[2];
                    System.arraycopy(bArrM132181c2, 2, bArr, 0, 2);
                    c32447a.m132108l(new String(bArr));
                    c32447a.m132104h(AesKeyStrength.getAesKeyStrengthFromRawCode(bArrM132181c2[4] & 255));
                    c32447a.m132106j(CompressionMethod.getCompressionMethodFromCode(c32756h0.m133198m(bArrM132181c2, 5)));
                    return c32447a;
                }
            }
        }
        return null;
    }

    /* renamed from: l */
    public final List<C32455i> m518l(InputStream inputStream, int i11) throws IOException {
        if (i11 < 4) {
            if (i11 <= 0) {
                return null;
            }
            inputStream.skip(i11);
            return null;
        }
        byte[] bArr = new byte[i11];
        C32760j0.m133222l(inputStream, bArr);
        try {
            return m511e(bArr, i11);
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    /* renamed from: m */
    public final List<C32455i> m519m(RandomAccessFile randomAccessFile, int i11) throws IOException {
        if (i11 < 4) {
            if (i11 <= 0) {
                return null;
            }
            randomAccessFile.skipBytes(i11);
            return null;
        }
        byte[] bArr = new byte[i11];
        randomAccessFile.read(bArr);
        try {
            return m511e(bArr, i11);
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    /* renamed from: v */
    public final String m528v(RandomAccessFile randomAccessFile, int i11, Charset charset) throws IOException {
        if (i11 <= 0) {
            return null;
        }
        try {
            byte[] bArr = new byte[i11];
            randomAccessFile.readFully(bArr);
            if (charset == null) {
                charset = C32752f0.f126360x;
            }
            return C0109c.m531a(bArr, false, charset);
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public final List<C32455i> m511e(byte[] bArr, int i11) {
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        while (i12 < i11) {
            C32455i c32455i = new C32455i();
            c32455i.m132185g(this.f343b.m133198m(bArr, i12));
            int iM133198m = this.f343b.m133198m(bArr, i12 + 2);
            c32455i.m132186h(iM133198m);
            int i13 = i12 + 4;
            if (iM133198m > 0) {
                byte[] bArr2 = new byte[iM133198m];
                System.arraycopy(bArr, i13, bArr2, 0, iM133198m);
                c32455i.m132184f(bArr2);
            }
            i12 = i13 + iM133198m;
            arrayList.add(c32455i);
        }
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }

    /* renamed from: i */
    public final C32450d m515i(RandomAccessFile randomAccessFile, C32756h0 c32756h0, Charset charset) throws IOException {
        C32450d c32450d = new C32450d();
        ArrayList arrayList = new ArrayList();
        long jM536f = C0109c.m536f(this.f342a);
        long jM507a = m507a(this.f342a);
        randomAccessFile.seek(jM536f);
        int i11 = 2;
        byte[] bArr = new byte[2];
        byte[] bArr2 = new byte[4];
        int i12 = 0;
        int i13 = 0;
        while (i13 < jM507a) {
            C32456j c32456j = new C32456j();
            byte[] bArr3 = bArr2;
            long jM133188c = c32756h0.m133188c(randomAccessFile);
            HeaderSignature headerSignature = HeaderSignature.CENTRAL_DIRECTORY;
            if (jM133188c != headerSignature.getValue()) {
                throw new ZipException("Expected central directory entry not found (#" + (i13 + 1) + ")");
            }
            c32456j.m132250b(headerSignature);
            c32456j.m132201b0(c32756h0.m133197l(randomAccessFile));
            c32456j.m132120L(c32756h0.m133197l(randomAccessFile));
            byte[] bArr4 = new byte[i11];
            randomAccessFile.readFully(bArr4);
            c32456j.m132110B(C32741a.m133140a(bArr4[i12], i12));
            c32456j.m132145z(C32741a.m133140a(bArr4[i12], 3));
            c32456j.m132116H(C32741a.m133140a(bArr4[1], 3));
            c32456j.m132117I((byte[]) bArr4.clone());
            c32456j.m132143x(CompressionMethod.getCompressionMethodFromCode(c32756h0.m133197l(randomAccessFile)));
            c32456j.m132118J(c32756h0.m133188c(randomAccessFile));
            randomAccessFile.readFully(bArr3);
            byte[] bArr5 = bArr;
            c32456j.m132144y(c32756h0.m133195j(bArr3, i12));
            c32456j.m132142w(c32756h0.m133194i(randomAccessFile, 4));
            c32456j.m132119K(c32756h0.m133194i(randomAccessFile, 4));
            int iM133197l = c32756h0.m133197l(randomAccessFile);
            c32456j.m132115G(iM133197l);
            c32456j.m132113E(c32756h0.m133197l(randomAccessFile));
            int iM133197l2 = c32756h0.m133197l(randomAccessFile);
            c32456j.m132198Y(iM133197l2);
            c32456j.m132195V(c32756h0.m133197l(randomAccessFile));
            randomAccessFile.readFully(bArr5);
            c32456j.m132199Z((byte[]) bArr5.clone());
            randomAccessFile.readFully(bArr3);
            c32456j.m132196W((byte[]) bArr3.clone());
            randomAccessFile.readFully(bArr3);
            long j11 = jM507a;
            c32456j.m132200a0(c32756h0.m133195j(bArr3, 0));
            if (iM133197l <= 0) {
                throw new ZipException("Invalid entry name in file header");
            }
            byte[] bArr6 = new byte[iM133197l];
            randomAccessFile.readFully(bArr6);
            c32456j.m132114F(C0109c.m531a(bArr6, c32456j.m132140u(), charset));
            c32456j.m132109A(m508b(c32456j.m132189P(), c32456j.m132129j()));
            m521o(randomAccessFile, c32456j);
            m526t(c32456j, c32756h0);
            m513g(c32456j, c32756h0);
            if (iM133197l2 > 0) {
                byte[] bArr7 = new byte[iM133197l2];
                randomAccessFile.readFully(bArr7);
                c32456j.m132197X(C0109c.m531a(bArr7, c32456j.m132140u(), charset));
            }
            if (c32456j.m132139t()) {
                if (c32456j.m132122c() != null) {
                    c32456j.m132111C(EncryptionMethod.AES);
                } else {
                    c32456j.m132111C(EncryptionMethod.ZIP_STANDARD);
                }
            }
            arrayList.add(c32456j);
            i13++;
            bArr2 = bArr3;
            bArr = bArr5;
            jM507a = j11;
            i11 = 2;
            i12 = 0;
        }
        c32450d.m132153d(arrayList);
        C32452f c32452f = new C32452f();
        long jM133188c2 = c32756h0.m133188c(randomAccessFile);
        HeaderSignature headerSignature2 = HeaderSignature.DIGITAL_SIGNATURE;
        if (jM133188c2 == headerSignature2.getValue()) {
            c32452f.m132250b(headerSignature2);
            c32452f.m132163f(c32756h0.m133197l(randomAccessFile));
            if (c32452f.m132161d() > 0) {
                byte[] bArr8 = new byte[c32452f.m132161d()];
                randomAccessFile.readFully(bArr8);
                c32452f.m132162e(new String(bArr8));
            }
        }
        return c32450d;
    }

    /* renamed from: j */
    public C32451e m516j(InputStream inputStream, boolean z11) throws IOException {
        C32451e c32451e = new C32451e();
        byte[] bArr = new byte[4];
        C32760j0.m133222l(inputStream, bArr);
        long jM133195j = this.f343b.m133195j(bArr, 0);
        HeaderSignature headerSignature = HeaderSignature.EXTRA_DATA_RECORD;
        if (jM133195j == headerSignature.getValue()) {
            c32451e.m132250b(headerSignature);
            C32760j0.m133222l(inputStream, bArr);
            c32451e.m132158g(this.f343b.m133195j(bArr, 0));
        } else {
            c32451e.m132158g(jM133195j);
        }
        if (z11) {
            c32451e.m132157f(this.f343b.m133191f(inputStream));
            c32451e.m132159h(this.f343b.m133191f(inputStream));
            return c32451e;
        }
        c32451e.m132157f(this.f343b.m133187b(inputStream));
        c32451e.m132159h(this.f343b.m133187b(inputStream));
        return c32451e;
    }

    /* renamed from: p */
    public C32457k m522p(InputStream inputStream, Charset charset) throws IOException {
        C32457k c32457k = new C32457k();
        byte[] bArr = new byte[4];
        int iM133187b = this.f343b.m133187b(inputStream);
        if (iM133187b == HeaderSignature.TEMPORARY_SPANNING_MARKER.getValue()) {
            iM133187b = this.f343b.m133187b(inputStream);
        }
        long j11 = iM133187b;
        HeaderSignature headerSignature = HeaderSignature.LOCAL_FILE_HEADER;
        if (j11 != headerSignature.getValue()) {
            return null;
        }
        c32457k.m132250b(headerSignature);
        c32457k.m132120L(this.f343b.m133196k(inputStream));
        byte[] bArr2 = new byte[2];
        if (C32760j0.m133222l(inputStream, bArr2) != 2) {
            throw new ZipException("Could not read enough bytes for generalPurposeFlags");
        }
        c32457k.m132110B(C32741a.m133140a(bArr2[0], 0));
        c32457k.m132145z(C32741a.m133140a(bArr2[0], 3));
        boolean z11 = true;
        c32457k.m132116H(C32741a.m133140a(bArr2[1], 3));
        c32457k.m132117I((byte[]) bArr2.clone());
        c32457k.m132143x(CompressionMethod.getCompressionMethodFromCode(this.f343b.m133196k(inputStream)));
        c32457k.m132118J(this.f343b.m133187b(inputStream));
        C32760j0.m133222l(inputStream, bArr);
        c32457k.m132144y(this.f343b.m133195j(bArr, 0));
        c32457k.m132142w(this.f343b.m133192g(inputStream, 4));
        c32457k.m132119K(this.f343b.m133192g(inputStream, 4));
        int iM133196k = this.f343b.m133196k(inputStream);
        c32457k.m132115G(iM133196k);
        c32457k.m132113E(this.f343b.m133196k(inputStream));
        if (iM133196k <= 0) {
            throw new ZipException("Invalid entry name in local file header");
        }
        byte[] bArr3 = new byte[iM133196k];
        C32760j0.m133222l(inputStream, bArr3);
        String strM531a = C0109c.m531a(bArr3, c32457k.m132140u(), charset);
        c32457k.m132114F(strM531a);
        if (!strM531a.endsWith("/") && !strM531a.endsWith("\\")) {
            z11 = false;
        }
        c32457k.m132109A(z11);
        m520n(inputStream, c32457k);
        m527u(c32457k, this.f343b);
        m513g(c32457k, this.f343b);
        if (c32457k.m132139t() && c32457k.m132126g() != EncryptionMethod.AES) {
            if (C32741a.m133140a(c32457k.m132131l()[0], 6)) {
                c32457k.m132111C(EncryptionMethod.ZIP_STANDARD_VARIANT_STRONG);
                return c32457k;
            }
            c32457k.m132111C(EncryptionMethod.ZIP_STANDARD);
        }
        return c32457k;
    }

    /* renamed from: q */
    public final C32461o m523q(RandomAccessFile randomAccessFile, C32756h0 c32756h0) throws IOException {
        if (this.f342a.m132263k() == null) {
            throw new ZipException("invalid zip64 end of central directory locator");
        }
        long jM132214d = this.f342a.m132263k().m132214d();
        if (jM132214d < 0) {
            throw new ZipException("invalid offset for start of end of central directory record");
        }
        randomAccessFile.seek(jM132214d);
        C32461o c32461o = new C32461o();
        long jM133188c = c32756h0.m133188c(randomAccessFile);
        HeaderSignature headerSignature = HeaderSignature.ZIP64_END_CENTRAL_DIRECTORY_RECORD;
        if (jM133188c != headerSignature.getValue()) {
            throw new ZipException("invalid signature for zip64 end of central directory record");
        }
        c32461o.m132250b(headerSignature);
        c32461o.m132234r(c32756h0.m133193h(randomAccessFile));
        c32461o.m132237u(c32756h0.m133197l(randomAccessFile));
        c32461o.m132238v(c32756h0.m133197l(randomAccessFile));
        c32461o.m132230n(c32756h0.m133188c(randomAccessFile));
        c32461o.m132231o(c32756h0.m133188c(randomAccessFile));
        c32461o.m132236t(c32756h0.m133193h(randomAccessFile));
        c32461o.m132235s(c32756h0.m133193h(randomAccessFile));
        c32461o.m132233q(c32756h0.m133193h(randomAccessFile));
        c32461o.m132232p(c32756h0.m133193h(randomAccessFile));
        long jM132224h = c32461o.m132224h() - 44;
        if (jM132224h > 0) {
            byte[] bArr = new byte[(int) jM132224h];
            randomAccessFile.readFully(bArr);
            c32461o.m132229m(bArr);
        }
        return c32461o;
    }

    /* renamed from: r */
    public final C32460n m524r(RandomAccessFile randomAccessFile, C32756h0 c32756h0, long j11) throws IOException {
        C32460n c32460n = new C32460n();
        m530x(randomAccessFile, j11);
        long jM133188c = c32756h0.m133188c(randomAccessFile);
        HeaderSignature headerSignature = HeaderSignature.ZIP64_END_CENTRAL_DIRECTORY_LOCATOR;
        if (jM133188c != headerSignature.getValue()) {
            this.f342a.m132253C(false);
            return null;
        }
        this.f342a.m132253C(true);
        c32460n.m132250b(headerSignature);
        c32460n.m132216f(c32756h0.m133188c(randomAccessFile));
        c32460n.m132217g(c32756h0.m133193h(randomAccessFile));
        c32460n.m132218h(c32756h0.m133188c(randomAccessFile));
        return c32460n;
    }

    /* renamed from: u */
    public final void m527u(C32457k c32457k, C32756h0 c32756h0) throws ZipException {
        C32462p c32462pM525s;
        if (c32457k == null) {
            throw new ZipException("file header is null in reading Zip64 Extended Info");
        }
        if (c32457k.m132127h() == null || c32457k.m132127h().size() <= 0 || (c32462pM525s = m525s(c32457k.m132127h(), c32756h0, c32457k.m132134o(), c32457k.m132123d(), 0L, 0)) == null) {
            return;
        }
        c32457k.m132121M(c32462pM525s);
        if (c32462pM525s.m132243g() != -1) {
            c32457k.m132119K(c32462pM525s.m132243g());
        }
        if (c32462pM525s.m132239c() != -1) {
            c32457k.m132142w(c32462pM525s.m132239c());
        }
    }

    /* renamed from: w */
    public final void m529w(RandomAccessFile randomAccessFile, long j11) throws IOException {
        if (randomAccessFile instanceof C2911g) {
            ((C2911g) randomAccessFile).m4060i(j11);
        } else {
            randomAccessFile.seek(j11);
        }
    }

    /* renamed from: x */
    public final void m530x(RandomAccessFile randomAccessFile, long j11) throws IOException {
        m529w(randomAccessFile, j11 - 20);
    }

    /* renamed from: a */
    public final long m507a(C32464r c32464r) {
        if (c32464r.m132268p()) {
            return c32464r.m132264l().m132225i();
        }
        return c32464r.m132259e().m132170i();
    }

    /* renamed from: c */
    public final long m509c(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length();
        if (length >= 22) {
            long j11 = length - 22;
            m529w(randomAccessFile, j11);
            if (this.f343b.m133188c(randomAccessFile) == HeaderSignature.END_OF_CENTRAL_DIRECTORY.getValue()) {
                return j11;
            }
            return m510d(randomAccessFile);
        }
        throw new ZipException("Zip file size less than size of zip headers. Probably not a zip file.");
    }

    /* renamed from: d */
    public final long m510d(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length() - 22;
        long length2 = 65536;
        if (randomAccessFile.length() < 65536) {
            length2 = randomAccessFile.length();
        }
        while (length2 > 0 && length > 0) {
            length--;
            m529w(randomAccessFile, length);
            if (this.f343b.m133188c(randomAccessFile) == HeaderSignature.END_OF_CENTRAL_DIRECTORY.getValue()) {
                return length;
            }
            length2--;
        }
        throw new ZipException("Zip headers not found. Probably not a zip file");
    }

    /* renamed from: g */
    public final void m513g(AbstractC32448b abstractC32448b, C32756h0 c32756h0) throws ZipException {
        C32447a c32447aM512f;
        if (abstractC32448b.m132127h() != null && abstractC32448b.m132127h().size() > 0 && (c32447aM512f = m512f(abstractC32448b.m132127h(), c32756h0)) != null) {
            abstractC32448b.m132141v(c32447aM512f);
            abstractC32448b.m132111C(EncryptionMethod.AES);
        }
    }

    /* renamed from: h */
    public C32464r m514h(RandomAccessFile randomAccessFile, C32459m c32459m) throws IOException {
        if (randomAccessFile.length() >= 22) {
            C32464r c32464r = new C32464r();
            this.f342a = c32464r;
            try {
                c32464r.m132273u(m517k(randomAccessFile, this.f343b, c32459m));
                if (this.f342a.m132259e().m132170i() == 0) {
                    return this.f342a;
                }
                C32464r c32464r2 = this.f342a;
                c32464r2.m132251A(m524r(randomAccessFile, this.f343b, c32464r2.m132259e().m132167f()));
                if (this.f342a.m132268p()) {
                    this.f342a.m132252B(m523q(randomAccessFile, this.f343b));
                    if (this.f342a.m132264l() != null && this.f342a.m132264l().m132220d() > 0) {
                        this.f342a.m132276x(true);
                    } else {
                        this.f342a.m132276x(false);
                    }
                }
                this.f342a.m132270r(m515i(randomAccessFile, this.f343b, c32459m.m132211b()));
                return this.f342a;
            } catch (ZipException e11) {
                throw e11;
            } catch (IOException e12) {
                e12.printStackTrace();
                throw new ZipException("Zip headers not found. Probably not a zip file or a corrupted zip file", e12);
            }
        }
        throw new ZipException("Zip file size less than minimum expected zip file size. Probably not a zip file or a corrupted zip file");
    }

    /* renamed from: k */
    public final C32453g m517k(RandomAccessFile randomAccessFile, C32756h0 c32756h0, C32459m c32459m) throws IOException {
        long jM509c = m509c(randomAccessFile);
        m529w(randomAccessFile, 4 + jM509c);
        C32453g c32453g = new C32453g();
        c32453g.m132250b(HeaderSignature.END_OF_CENTRAL_DIRECTORY);
        c32453g.m132173l(c32756h0.m133197l(randomAccessFile));
        c32453g.m132174m(c32756h0.m133197l(randomAccessFile));
        c32453g.m132179r(c32756h0.m133197l(randomAccessFile));
        c32453g.m132178q(c32756h0.m133197l(randomAccessFile));
        c32453g.m132177p(c32756h0.m133188c(randomAccessFile));
        c32453g.m132175n(jM509c);
        randomAccessFile.readFully(this.f344c);
        boolean z11 = false;
        c32453g.m132176o(c32756h0.m133195j(this.f344c, 0));
        c32453g.m132172k(m528v(randomAccessFile, c32756h0.m133197l(randomAccessFile), c32459m.m132211b()));
        C32464r c32464r = this.f342a;
        if (c32453g.m132165d() > 0) {
            z11 = true;
        }
        c32464r.m132276x(z11);
        return c32453g;
    }

    /* renamed from: n */
    public final void m520n(InputStream inputStream, C32457k c32457k) throws IOException {
        int iM132128i = c32457k.m132128i();
        if (iM132128i <= 0) {
            return;
        }
        c32457k.m132112D(m518l(inputStream, iM132128i));
    }

    /* renamed from: o */
    public final void m521o(RandomAccessFile randomAccessFile, C32456j c32456j) throws IOException {
        int iM132128i = c32456j.m132128i();
        if (iM132128i <= 0) {
            return;
        }
        c32456j.m132112D(m519m(randomAccessFile, iM132128i));
    }

    /* renamed from: s */
    public final C32462p m525s(List<C32455i> list, C32756h0 c32756h0, long j11, long j12, long j13, int i11) {
        for (C32455i c32455i : list) {
            if (c32455i != null && HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue() == c32455i.m132182d()) {
                C32462p c32462p = new C32462p();
                byte[] bArrM132181c = c32455i.m132181c();
                if (c32455i.m132183e() <= 0) {
                    return null;
                }
                int i12 = 0;
                if (c32455i.m132183e() > 0 && j11 == 4294967295L) {
                    c32462p.m132248l(c32756h0.m133195j(bArrM132181c, 0));
                    i12 = 8;
                }
                if (i12 < c32455i.m132183e() && j12 == 4294967295L) {
                    c32462p.m132244h(c32756h0.m133195j(bArrM132181c, i12));
                    i12 += 8;
                }
                if (i12 < c32455i.m132183e() && j13 == 4294967295L) {
                    c32462p.m132246j(c32756h0.m133195j(bArrM132181c, i12));
                    i12 += 8;
                }
                if (i12 < c32455i.m132183e() && i11 == 65535) {
                    c32462p.m132245i(c32756h0.m133190e(bArrM132181c, i12));
                }
                return c32462p;
            }
        }
        return null;
    }

    /* renamed from: t */
    public final void m526t(C32456j c32456j, C32756h0 c32756h0) {
        C32462p c32462pM525s;
        if (c32456j.m132127h() != null && c32456j.m132127h().size() > 0 && (c32462pM525s = m525s(c32456j.m132127h(), c32756h0, c32456j.m132134o(), c32456j.m132123d(), c32456j.m132193T(), c32456j.m132188O())) != null) {
            c32456j.m132121M(c32462pM525s);
            if (c32462pM525s.m132243g() != -1) {
                c32456j.m132119K(c32462pM525s.m132243g());
            }
            if (c32462pM525s.m132239c() != -1) {
                c32456j.m132142w(c32462pM525s.m132239c());
            }
            if (c32462pM525s.m132241e() != -1) {
                c32456j.m132200a0(c32462pM525s.m132241e());
            }
            if (c32462pM525s.m132240d() != -1) {
                c32456j.m132195V(c32462pM525s.m132240d());
            }
        }
    }
}
