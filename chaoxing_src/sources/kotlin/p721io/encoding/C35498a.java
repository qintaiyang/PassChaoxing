package kotlin.p721io.encoding;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import m50.InterfaceC37660d;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37660d
/* renamed from: kotlin.io.encoding.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35498a extends OutputStream {

    /* renamed from: a */
    @NotNull
    public final OutputStream f133540a;

    /* renamed from: b */
    @NotNull
    public final Base64 f133541b;

    /* renamed from: c */
    public boolean f133542c;

    /* renamed from: d */
    public int f133543d;

    /* renamed from: e */
    @NotNull
    public final byte[] f133544e;

    /* renamed from: f */
    @NotNull
    public final byte[] f133545f;

    /* renamed from: g */
    public int f133546g;

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        m143787g();
        byte[] bArr = this.f133545f;
        int i12 = this.f133546g;
        int i13 = i12 + 1;
        this.f133546g = i13;
        bArr[i12] = (byte) i11;
        if (i13 == 3) {
            m143789i();
        }
    }

    public C35498a(@NotNull OutputStream output, @NotNull Base64 base64) {
        C35645f0.m144276p(output, "output");
        C35645f0.m144276p(base64, "base64");
        this.f133540a = output;
        this.f133541b = base64;
        this.f133543d = base64.m143762H() ? base64.m143759E() : -1;
        this.f133544e = new byte[1024];
        this.f133545f = new byte[3];
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f133542c) {
            return;
        }
        this.f133542c = true;
        if (this.f133546g != 0) {
            m143789i();
        }
        this.f133540a.close();
    }

    /* renamed from: g */
    public final void m143787g() throws IOException {
        if (this.f133542c) {
            throw new IOException("The output stream is closed.");
        }
    }

    /* renamed from: h */
    public final int m143788h(byte[] bArr, int i11, int i12) {
        int iMin = Math.min(3 - this.f133546g, i12 - i11);
        C35407q.m143091v0(bArr, this.f133545f, this.f133546g, i11, i11 + iMin);
        int i13 = this.f133546g + iMin;
        this.f133546g = i13;
        if (i13 == 3) {
            m143789i();
        }
        return iMin;
    }

    /* renamed from: i */
    public final void m143789i() {
        if (m143790j(this.f133545f, 0, this.f133546g) != 4) {
            throw new IllegalStateException("Check failed.");
        }
        this.f133546g = 0;
    }

    /* renamed from: j */
    public final int m143790j(byte[] bArr, int i11, int i12) throws IOException {
        int iM143779v = this.f133541b.m143779v(bArr, this.f133544e, 0, i11, i12);
        if (this.f133543d == 0) {
            this.f133540a.write(Base64.f133523f.m143784N());
            this.f133543d = this.f133541b.m143759E();
            if (iM143779v > this.f133541b.m143759E()) {
                throw new IllegalStateException("Check failed.");
            }
        }
        this.f133540a.write(this.f133544e, 0, iM143779v);
        this.f133543d -= iM143779v;
        return iM143779v;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m143787g();
        this.f133540a.flush();
    }

    @Override // java.io.OutputStream
    public void write(@NotNull byte[] source, int i11, int i12) throws IOException {
        int i13;
        C35645f0.m144276p(source, "source");
        m143787g();
        if (i11 < 0 || i12 < 0 || (i13 = i11 + i12) > source.length) {
            throw new IndexOutOfBoundsException("offset: " + i11 + ", length: " + i12 + ", source size: " + source.length);
        }
        if (i12 == 0) {
            return;
        }
        int i14 = this.f133546g;
        if (i14 < 3) {
            if (i14 != 0) {
                i11 += m143788h(source, i11, i13);
                if (this.f133546g != 0) {
                    return;
                }
            }
            while (i11 + 3 <= i13) {
                int iMin = Math.min((this.f133541b.m143762H() ? this.f133543d : this.f133544e.length) / 4, (i13 - i11) / 3);
                int i15 = (iMin * 3) + i11;
                if (m143790j(source, i11, i15) != iMin * 4) {
                    throw new IllegalStateException("Check failed.");
                }
                i11 = i15;
            }
            C35407q.m143091v0(source, this.f133545f, 0, i11, i13);
            this.f133546g = i13 - i11;
            return;
        }
        throw new IllegalStateException("Check failed.");
    }
}
