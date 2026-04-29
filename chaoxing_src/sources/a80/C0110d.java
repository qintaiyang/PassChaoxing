package a80;

import c80.C3157d;
import c80.C3161h;
import c80.InterfaceC3160g;
import d80.C32447a;
import d80.C32455i;
import d80.C32456j;
import d80.C32457k;
import d80.C32460n;
import d80.C32461o;
import d80.C32464r;
import e80.C32750e0;
import e80.C32756h0;
import e80.C32760j0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import okhttp3.internal.p819ws.WebSocketProtocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a80.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0110d {

    /* renamed from: d */
    public static final short f345d = 16;

    /* renamed from: e */
    public static final short f346e = 28;

    /* renamed from: f */
    public static final short f347f = 11;

    /* renamed from: a */
    public final C32756h0 f348a = new C32756h0();

    /* renamed from: b */
    public final byte[] f349b = new byte[8];

    /* renamed from: c */
    public final byte[] f350c = new byte[4];

    /* renamed from: p */
    public final void m553p(C32464r c32464r, C32456j c32456j, ByteArrayOutputStream byteArrayOutputStream, C32756h0 c32756h0, Charset charset) throws IOException {
        byte[] bArr;
        if (c32456j == null) {
            throw new ZipException("input parameters is null, cannot write local file header");
        }
        try {
            byte[] bArr2 = {0, 0};
            boolean zM546i = m546i(c32456j);
            c32756h0.m133200o(byteArrayOutputStream, (int) c32456j.m132249a().getValue());
            c32756h0.m133204s(byteArrayOutputStream, c32456j.m132194U());
            c32756h0.m133204s(byteArrayOutputStream, c32456j.m132135p());
            byteArrayOutputStream.write(c32456j.m132131l());
            c32756h0.m133204s(byteArrayOutputStream, c32456j.m132124e().getCode());
            c32756h0.m133203r(this.f349b, 0, c32456j.m132132m());
            byteArrayOutputStream.write(this.f349b, 0, 4);
            c32756h0.m133203r(this.f349b, 0, c32456j.m132125f());
            byteArrayOutputStream.write(this.f349b, 0, 4);
            if (zM546i) {
                c32756h0.m133203r(this.f349b, 0, 4294967295L);
                byteArrayOutputStream.write(this.f349b, 0, 4);
                byteArrayOutputStream.write(this.f349b, 0, 4);
                c32464r.m132253C(true);
                bArr = bArr2;
            } else {
                bArr = bArr2;
                c32756h0.m133203r(this.f349b, 0, c32456j.m132123d());
                byteArrayOutputStream.write(this.f349b, 0, 4);
                c32756h0.m133203r(this.f349b, 0, c32456j.m132134o());
                byteArrayOutputStream.write(this.f349b, 0, 4);
            }
            byte[] bArrM532b = new byte[0];
            if (C32760j0.m133220j(c32456j.m132129j())) {
                bArrM532b = C0109c.m532b(c32456j.m132129j(), charset);
            }
            c32756h0.m133204s(byteArrayOutputStream, bArrM532b.length);
            byte[] bArr3 = new byte[4];
            if (zM546i) {
                c32756h0.m133203r(this.f349b, 0, 4294967295L);
                System.arraycopy(this.f349b, 0, bArr3, 0, 4);
            } else {
                c32756h0.m133203r(this.f349b, 0, c32456j.m132193T());
                System.arraycopy(this.f349b, 0, bArr3, 0, 4);
            }
            c32756h0.m133204s(byteArrayOutputStream, m539b(c32456j, zM546i));
            String strM132190Q = c32456j.m132190Q();
            byte[] bArrM532b2 = new byte[0];
            if (C32760j0.m133220j(strM132190Q)) {
                bArrM532b2 = C0109c.m532b(strM132190Q, charset);
            }
            c32756h0.m133204s(byteArrayOutputStream, bArrM532b2.length);
            if (zM546i) {
                c32756h0.m133201p(this.f350c, 0, 65535);
                byteArrayOutputStream.write(this.f350c, 0, 2);
            } else {
                c32756h0.m133204s(byteArrayOutputStream, c32456j.m132188O());
            }
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(c32456j.m132189P());
            byteArrayOutputStream.write(bArr3);
            if (bArrM532b.length > 0) {
                byteArrayOutputStream.write(bArrM532b);
            }
            if (zM546i) {
                c32464r.m132253C(true);
                c32756h0.m133204s(byteArrayOutputStream, (int) HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue());
                c32756h0.m133204s(byteArrayOutputStream, 28);
                c32756h0.m133202q(byteArrayOutputStream, c32456j.m132134o());
                c32756h0.m133202q(byteArrayOutputStream, c32456j.m132123d());
                c32756h0.m133202q(byteArrayOutputStream, c32456j.m132193T());
                c32756h0.m133200o(byteArrayOutputStream, c32456j.m132188O());
            }
            if (c32456j.m132122c() != null) {
                C32447a c32447aM132122c = c32456j.m132122c();
                c32756h0.m133204s(byteArrayOutputStream, (int) c32447aM132122c.m132249a().getValue());
                c32756h0.m133204s(byteArrayOutputStream, c32447aM132122c.m132102f());
                c32756h0.m133204s(byteArrayOutputStream, c32447aM132122c.m132100d().getVersionNumber());
                byteArrayOutputStream.write(C0109c.m532b(c32447aM132122c.m132103g(), charset));
                byteArrayOutputStream.write(new byte[]{(byte) c32447aM132122c.m132099c().getRawCode()});
                c32756h0.m133204s(byteArrayOutputStream, c32447aM132122c.m132101e().getCode());
            }
            m555r(c32456j, byteArrayOutputStream);
            if (bArrM532b2.length > 0) {
                byteArrayOutputStream.write(bArrM532b2);
            }
        } catch (Exception e11) {
            throw new ZipException(e11);
        }
    }

    /* renamed from: a */
    public final C32461o m538a(C32464r c32464r, int i11, long j11) throws ZipException {
        C32461o c32461o = new C32461o();
        c32461o.m132250b(HeaderSignature.ZIP64_END_CENTRAL_DIRECTORY_RECORD);
        c32461o.m132234r(44L);
        if (c32464r.m132256b() != null && c32464r.m132256b().m132151b() != null && c32464r.m132256b().m132151b().size() > 0) {
            C32456j c32456j = c32464r.m132256b().m132151b().get(0);
            c32461o.m132237u(c32456j.m132194U());
            c32461o.m132238v(c32456j.m132135p());
        }
        c32461o.m132230n(c32464r.m132259e().m132165d());
        c32461o.m132231o(c32464r.m132259e().m132166e());
        long size = c32464r.m132256b().m132151b().size();
        c32461o.m132236t(c32464r.m132267o() ? m540c(c32464r.m132256b().m132151b(), c32464r.m132259e().m132165d()) : size);
        c32461o.m132235s(size);
        c32461o.m132233q(i11);
        c32461o.m132232p(j11);
        return c32461o;
    }

    /* renamed from: b */
    public final int m539b(C32456j c32456j, boolean z11) {
        int iM132183e = z11 ? 32 : 0;
        if (c32456j.m132122c() != null) {
            iM132183e += 11;
        }
        if (c32456j.m132127h() != null) {
            for (C32455i c32455i : c32456j.m132127h()) {
                if (c32455i.m132182d() != HeaderSignature.AES_EXTRA_DATA_RECORD.getValue() && c32455i.m132182d() != HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue()) {
                    iM132183e += c32455i.m132183e() + 4;
                }
            }
        }
        return iM132183e;
    }

    /* renamed from: c */
    public final long m540c(List<C32456j> list, int i11) throws ZipException {
        if (list == null) {
            throw new ZipException("file headers are null, cannot calculate number of entries on this disk");
        }
        Iterator<C32456j> it = list.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            if (it.next().m132188O() == i11) {
                i12++;
            }
        }
        return i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[Catch: all -> 0x00b9, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:5:0x0009, B:28:0x00a3, B:15:0x003f, B:18:0x004d, B:21:0x005b, B:27:0x008e, B:26:0x007f), top: B:48:0x0009 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m541d(C32464r c32464r, OutputStream outputStream, Charset charset) throws Throwable {
        Throwable th2;
        if (c32464r == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot finalize zip file");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m547j(c32464r, outputStream);
            long jM544g = m544g(c32464r);
            m550m(c32464r, byteArrayOutputStream, this.f348a, charset);
            int size = byteArrayOutputStream.size();
            if (c32464r.m132268p() || jM544g >= 4294967295L) {
                if (c32464r.m132264l() == null) {
                    c32464r.m132252B(new C32461o());
                }
                if (c32464r.m132263k() == null) {
                    c32464r.m132251A(new C32460n());
                }
                c32464r.m132263k().m132217g(size + jM544g);
                if (m545h(outputStream)) {
                    int iM543f = m543f(outputStream);
                    c32464r.m132263k().m132216f(iM543f);
                    c32464r.m132263k().m132218h(iM543f + 1);
                } else {
                    c32464r.m132263k().m132216f(0);
                    c32464r.m132263k().m132218h(1);
                }
                C32461o c32461oM538a = m538a(c32464r, size, jM544g);
                c32464r.m132252B(c32461oM538a);
                m557t(c32461oM538a, byteArrayOutputStream, this.f348a);
                m556s(c32464r.m132263k(), byteArrayOutputStream, this.f348a);
                try {
                    m551n(c32464r, size, jM544g, byteArrayOutputStream, this.f348a, charset);
                    m558u(c32464r, outputStream, byteArrayOutputStream.toByteArray(), charset);
                    byteArrayOutputStream.close();
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    byteArrayOutputStream.close();
                    throw th2;
                }
            }
            try {
                if (c32464r.m132256b().m132151b().size() >= 65535) {
                }
                m551n(c32464r, size, jM544g, byteArrayOutputStream, this.f348a, charset);
                m558u(c32464r, outputStream, byteArrayOutputStream.toByteArray(), charset);
                byteArrayOutputStream.close();
                return;
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        try {
            byteArrayOutputStream.close();
            throw th2;
        } catch (Throwable th6) {
            th2.addSuppressed(th6);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b A[Catch: all -> 0x008b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x008b, blocks: (B:5:0x0009, B:22:0x0075, B:15:0x003b, B:18:0x0049, B:21:0x0057), top: B:44:0x0009 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m542e(C32464r c32464r, OutputStream outputStream, Charset charset) throws Throwable {
        Throwable th2;
        if (c32464r == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot finalize zip file without validations");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            long jM544g = m544g(c32464r);
            m550m(c32464r, byteArrayOutputStream, this.f348a, charset);
            int size = byteArrayOutputStream.size();
            if (c32464r.m132268p() || jM544g >= 4294967295L) {
                if (c32464r.m132264l() == null) {
                    c32464r.m132252B(new C32461o());
                }
                if (c32464r.m132263k() == null) {
                    c32464r.m132251A(new C32460n());
                }
                c32464r.m132263k().m132217g(size + jM544g);
                C32461o c32461oM538a = m538a(c32464r, size, jM544g);
                c32464r.m132252B(c32461oM538a);
                m557t(c32461oM538a, byteArrayOutputStream, this.f348a);
                m556s(c32464r.m132263k(), byteArrayOutputStream, this.f348a);
                try {
                    m551n(c32464r, size, jM544g, byteArrayOutputStream, this.f348a, charset);
                    m558u(c32464r, outputStream, byteArrayOutputStream.toByteArray(), charset);
                    byteArrayOutputStream.close();
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    byteArrayOutputStream.close();
                    throw th2;
                }
            }
            try {
                if (c32464r.m132256b().m132151b().size() >= 65535) {
                }
                m551n(c32464r, size, jM544g, byteArrayOutputStream, this.f348a, charset);
                m558u(c32464r, outputStream, byteArrayOutputStream.toByteArray(), charset);
                byteArrayOutputStream.close();
                return;
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        try {
            byteArrayOutputStream.close();
            throw th2;
        } catch (Throwable th6) {
            th2.addSuppressed(th6);
            throw th2;
        }
    }

    /* renamed from: f */
    public final int m543f(OutputStream outputStream) {
        return outputStream instanceof C3161h ? ((C3161h) outputStream).mo5317h() : ((C3157d) outputStream).mo5317h();
    }

    /* renamed from: h */
    public final boolean m545h(OutputStream outputStream) {
        if (outputStream instanceof C3161h) {
            return ((C3161h) outputStream).m5332q();
        }
        if (outputStream instanceof C3157d) {
            return ((C3157d) outputStream).m5321q();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final void m547j(C32464r c32464r, OutputStream outputStream) throws IOException {
        int iMo5317h;
        if (outputStream instanceof InterfaceC3160g) {
            InterfaceC3160g interfaceC3160g = (InterfaceC3160g) outputStream;
            c32464r.m132259e().m132176o(interfaceC3160g.mo5316g());
            iMo5317h = interfaceC3160g.mo5317h();
        } else {
            iMo5317h = 0;
        }
        if (c32464r.m132268p()) {
            if (c32464r.m132264l() == null) {
                c32464r.m132252B(new C32461o());
            }
            if (c32464r.m132263k() == null) {
                c32464r.m132251A(new C32460n());
            }
            c32464r.m132264l().m132232p(c32464r.m132259e().m132168g());
            c32464r.m132263k().m132216f(iMo5317h);
            c32464r.m132263k().m132218h(iMo5317h + 1);
        }
        c32464r.m132259e().m132173l(iMo5317h);
        c32464r.m132259e().m132174m(iMo5317h);
    }

    /* renamed from: l */
    public void m549l(C32456j c32456j, C32464r c32464r, C3161h c3161h) throws IOException {
        C3161h c3161h2;
        boolean z11;
        String str;
        String str2;
        if (c32456j == null || c32464r == null) {
            throw new ZipException("invalid input parameters, cannot update local file header");
        }
        if (c32456j.m132188O() != c3161h.mo5317h()) {
            String parent = c32464r.m132265m().getParent();
            String strM133177u = C32750e0.m133177u(c32464r.m132265m().getName());
            if (parent != null) {
                str = parent + System.getProperty("file.separator");
            } else {
                str = "";
            }
            z11 = true;
            if (c32456j.m132188O() < 9) {
                str2 = str + strM133177u + ".z0" + (c32456j.m132188O() + 1);
            } else {
                str2 = str + strM133177u + ".z" + (c32456j.m132188O() + 1);
            }
            c3161h2 = new C3161h(new File(str2));
        } else {
            c3161h2 = c3161h;
            z11 = false;
        }
        long jMo5316g = c3161h2.mo5316g();
        c3161h2.m5333v(c32456j.m132193T() + 14);
        this.f348a.m133203r(this.f349b, 0, c32456j.m132125f());
        c3161h2.write(this.f349b, 0, 4);
        m548k(c3161h2, c32456j);
        if (z11) {
            c3161h2.close();
        } else {
            c3161h.m5333v(jMo5316g);
        }
    }

    /* renamed from: n */
    public final void m551n(C32464r c32464r, int i11, long j11, ByteArrayOutputStream byteArrayOutputStream, C32756h0 c32756h0, Charset charset) throws IOException {
        byte[] bArr = new byte[8];
        c32756h0.m133200o(byteArrayOutputStream, (int) HeaderSignature.END_OF_CENTRAL_DIRECTORY.getValue());
        c32756h0.m133204s(byteArrayOutputStream, c32464r.m132259e().m132165d());
        c32756h0.m133204s(byteArrayOutputStream, c32464r.m132259e().m132166e());
        long size = c32464r.m132256b().m132151b().size();
        long jM540c = c32464r.m132267o() ? m540c(c32464r.m132256b().m132151b(), c32464r.m132259e().m132165d()) : size;
        if (jM540c > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            jM540c = 65535;
        }
        c32756h0.m133204s(byteArrayOutputStream, (int) jM540c);
        if (size > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            size = 65535;
        }
        c32756h0.m133204s(byteArrayOutputStream, (int) size);
        c32756h0.m133200o(byteArrayOutputStream, i11);
        if (j11 > 4294967295L) {
            c32756h0.m133203r(bArr, 0, 4294967295L);
            byteArrayOutputStream.write(bArr, 0, 4);
        } else {
            c32756h0.m133203r(bArr, 0, j11);
            byteArrayOutputStream.write(bArr, 0, 4);
        }
        String strM132164c = c32464r.m132259e().m132164c();
        if (!C32760j0.m133220j(strM132164c)) {
            c32756h0.m133204s(byteArrayOutputStream, 0);
            return;
        }
        byte[] bArrM532b = C0109c.m532b(strM132164c, charset);
        c32756h0.m133204s(byteArrayOutputStream, bArrM532b.length);
        byteArrayOutputStream.write(bArrM532b);
    }

    /* renamed from: o */
    public void m552o(C32457k c32457k, OutputStream outputStream) throws IOException {
        if (c32457k == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot write extended local header");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            this.f348a.m133200o(byteArrayOutputStream, (int) HeaderSignature.EXTRA_DATA_RECORD.getValue());
            this.f348a.m133203r(this.f349b, 0, c32457k.m132125f());
            byteArrayOutputStream.write(this.f349b, 0, 4);
            if (c32457k.m132204P()) {
                this.f348a.m133202q(byteArrayOutputStream, c32457k.m132123d());
                this.f348a.m133202q(byteArrayOutputStream, c32457k.m132134o());
            } else {
                this.f348a.m133203r(this.f349b, 0, c32457k.m132123d());
                byteArrayOutputStream.write(this.f349b, 0, 4);
                this.f348a.m133203r(this.f349b, 0, c32457k.m132134o());
                byteArrayOutputStream.write(this.f349b, 0, 4);
            }
            outputStream.write(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.close();
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: q */
    public void m554q(C32464r c32464r, C32457k c32457k, OutputStream outputStream, Charset charset) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            this.f348a.m133200o(byteArrayOutputStream, (int) c32457k.m132249a().getValue());
            this.f348a.m133204s(byteArrayOutputStream, c32457k.m132135p());
            byteArrayOutputStream.write(c32457k.m132131l());
            this.f348a.m133204s(byteArrayOutputStream, c32457k.m132124e().getCode());
            this.f348a.m133203r(this.f349b, 0, c32457k.m132132m());
            byteArrayOutputStream.write(this.f349b, 0, 4);
            this.f348a.m133203r(this.f349b, 0, c32457k.m132125f());
            byteArrayOutputStream.write(this.f349b, 0, 4);
            boolean z11 = c32457k.m132123d() >= 4294967295L || c32457k.m132134o() >= 4294967295L;
            if (z11) {
                this.f348a.m133203r(this.f349b, 0, 4294967295L);
                byteArrayOutputStream.write(this.f349b, 0, 4);
                byteArrayOutputStream.write(this.f349b, 0, 4);
                c32464r.m132253C(true);
                c32457k.m132207S(true);
            } else {
                this.f348a.m133203r(this.f349b, 0, c32457k.m132123d());
                byteArrayOutputStream.write(this.f349b, 0, 4);
                this.f348a.m133203r(this.f349b, 0, c32457k.m132134o());
                byteArrayOutputStream.write(this.f349b, 0, 4);
                c32457k.m132207S(false);
            }
            byte[] bArrM532b = new byte[0];
            if (C32760j0.m133220j(c32457k.m132129j())) {
                bArrM532b = C0109c.m532b(c32457k.m132129j(), charset);
            }
            this.f348a.m133204s(byteArrayOutputStream, bArrM532b.length);
            int i11 = z11 ? 20 : 0;
            if (c32457k.m132122c() != null) {
                i11 += 11;
            }
            this.f348a.m133204s(byteArrayOutputStream, i11);
            if (bArrM532b.length > 0) {
                byteArrayOutputStream.write(bArrM532b);
            }
            if (z11) {
                this.f348a.m133204s(byteArrayOutputStream, (int) HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue());
                this.f348a.m133204s(byteArrayOutputStream, 16);
                this.f348a.m133202q(byteArrayOutputStream, c32457k.m132134o());
                this.f348a.m133202q(byteArrayOutputStream, c32457k.m132123d());
            }
            if (c32457k.m132122c() != null) {
                C32447a c32447aM132122c = c32457k.m132122c();
                this.f348a.m133204s(byteArrayOutputStream, (int) c32447aM132122c.m132249a().getValue());
                this.f348a.m133204s(byteArrayOutputStream, c32447aM132122c.m132102f());
                this.f348a.m133204s(byteArrayOutputStream, c32447aM132122c.m132100d().getVersionNumber());
                byteArrayOutputStream.write(C0109c.m532b(c32447aM132122c.m132103g(), charset));
                byteArrayOutputStream.write(new byte[]{(byte) c32447aM132122c.m132099c().getRawCode()});
                this.f348a.m133204s(byteArrayOutputStream, c32447aM132122c.m132101e().getCode());
            }
            outputStream.write(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.close();
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: s */
    public final void m556s(C32460n c32460n, ByteArrayOutputStream byteArrayOutputStream, C32756h0 c32756h0) throws IOException {
        c32756h0.m133200o(byteArrayOutputStream, (int) HeaderSignature.ZIP64_END_CENTRAL_DIRECTORY_LOCATOR.getValue());
        c32756h0.m133200o(byteArrayOutputStream, c32460n.m132213c());
        c32756h0.m133202q(byteArrayOutputStream, c32460n.m132214d());
        c32756h0.m133200o(byteArrayOutputStream, c32460n.m132215e());
    }

    /* renamed from: u */
    public final void m558u(C32464r c32464r, OutputStream outputStream, byte[] bArr, Charset charset) throws Throwable {
        if (bArr == null) {
            throw new ZipException("invalid buff to write as zip headers");
        }
        if ((outputStream instanceof C3157d) && ((C3157d) outputStream).m5315a(bArr.length)) {
            m541d(c32464r, outputStream, charset);
        } else {
            outputStream.write(bArr);
        }
    }

    /* renamed from: g */
    public final long m544g(C32464r c32464r) {
        if (c32464r.m132268p() && c32464r.m132264l() != null && c32464r.m132264l().m132222f() != -1) {
            return c32464r.m132264l().m132222f();
        }
        return c32464r.m132259e().m132168g();
    }

    /* renamed from: i */
    public final boolean m546i(C32456j c32456j) {
        if (c32456j.m132123d() < 4294967295L && c32456j.m132134o() < 4294967295L && c32456j.m132193T() < 4294967295L && c32456j.m132188O() < 65535) {
            return false;
        }
        return true;
    }

    /* renamed from: k */
    public final void m548k(C3161h c3161h, C32456j c32456j) throws IOException {
        if (c32456j.m132134o() >= 4294967295L) {
            this.f348a.m133203r(this.f349b, 0, 4294967295L);
            c3161h.write(this.f349b, 0, 4);
            c3161h.write(this.f349b, 0, 4);
            int iM132130k = c32456j.m132130k() + 8;
            if (c3161h.m5326D(iM132130k) == iM132130k) {
                this.f348a.m133202q(c3161h, c32456j.m132134o());
                this.f348a.m133202q(c3161h, c32456j.m132123d());
                return;
            } else {
                throw new ZipException("Unable to skip " + iM132130k + " bytes to update LFH");
            }
        }
        this.f348a.m133203r(this.f349b, 0, c32456j.m132123d());
        c3161h.write(this.f349b, 0, 4);
        this.f348a.m133203r(this.f349b, 0, c32456j.m132134o());
        c3161h.write(this.f349b, 0, 4);
    }

    /* renamed from: m */
    public final void m550m(C32464r c32464r, ByteArrayOutputStream byteArrayOutputStream, C32756h0 c32756h0, Charset charset) throws IOException {
        if (c32464r.m132256b() != null && c32464r.m132256b().m132151b() != null && c32464r.m132256b().m132151b().size() > 0) {
            Iterator<C32456j> it = c32464r.m132256b().m132151b().iterator();
            while (it.hasNext()) {
                m553p(c32464r, it.next(), byteArrayOutputStream, c32756h0, charset);
            }
        }
    }

    /* renamed from: r */
    public final void m555r(C32456j c32456j, OutputStream outputStream) throws IOException {
        if (c32456j.m132127h() != null && c32456j.m132127h().size() != 0) {
            for (C32455i c32455i : c32456j.m132127h()) {
                if (c32455i.m132182d() != HeaderSignature.AES_EXTRA_DATA_RECORD.getValue() && c32455i.m132182d() != HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue()) {
                    this.f348a.m133204s(outputStream, (int) c32455i.m132182d());
                    this.f348a.m133204s(outputStream, c32455i.m132183e());
                    if (c32455i.m132183e() > 0 && c32455i.m132181c() != null) {
                        outputStream.write(c32455i.m132181c());
                    }
                }
            }
        }
    }

    /* renamed from: t */
    public final void m557t(C32461o c32461o, ByteArrayOutputStream byteArrayOutputStream, C32756h0 c32756h0) throws IOException {
        c32756h0.m133200o(byteArrayOutputStream, (int) c32461o.m132249a().getValue());
        c32756h0.m133202q(byteArrayOutputStream, c32461o.m132224h());
        c32756h0.m133204s(byteArrayOutputStream, c32461o.m132227k());
        c32756h0.m133204s(byteArrayOutputStream, c32461o.m132228l());
        c32756h0.m133200o(byteArrayOutputStream, c32461o.m132220d());
        c32756h0.m133200o(byteArrayOutputStream, c32461o.m132221e());
        c32756h0.m133202q(byteArrayOutputStream, c32461o.m132226j());
        c32756h0.m133202q(byteArrayOutputStream, c32461o.m132225i());
        c32756h0.m133202q(byteArrayOutputStream, c32461o.m132223g());
        c32756h0.m133202q(byteArrayOutputStream, c32461o.m132222f());
    }
}
