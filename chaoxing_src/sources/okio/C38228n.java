package okio;

import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCipherSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CipherSink.kt\nokio/CipherSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,148:1\n1#2:149\n86#3:150\n*S KotlinDebug\n*F\n+ 1 CipherSink.kt\nokio/CipherSink\n*L\n47#1:150\n*E\n"})
/* renamed from: okio.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38228n implements InterfaceC38192e1 {

    /* renamed from: a */
    @NotNull
    public final InterfaceC38226m f141085a;

    /* renamed from: b */
    @NotNull
    public final Cipher f141086b;

    /* renamed from: c */
    public final int f141087c;

    /* renamed from: d */
    public boolean f141088d;

    public C38228n(@NotNull InterfaceC38226m sink, @NotNull Cipher cipher) {
        C35645f0.m144276p(sink, "sink");
        C35645f0.m144276p(cipher, "cipher");
        this.f141085a = sink;
        this.f141086b = cipher;
        int blockSize = cipher.getBlockSize();
        this.f141087c = blockSize;
        if (blockSize > 0) {
            return;
        }
        throw new IllegalArgumentException(("Block cipher required " + cipher).toString());
    }

    @Override // okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f141088d) {
            return;
        }
        this.f141088d = true;
        Throwable thM157706g = m157706g();
        try {
            this.f141085a.close();
        } catch (Throwable th2) {
            if (thM157706g == null) {
                thM157706g = th2;
            }
        }
        if (thM157706g != null) {
            throw thM157706g;
        }
    }

    @Override // okio.InterfaceC38192e1, java.io.Flushable
    public void flush() throws IOException {
        this.f141085a.flush();
    }

    /* renamed from: g */
    public final Throwable m157706g() {
        int outputSize = this.f141086b.getOutputSize(0);
        Throwable th2 = null;
        if (outputSize == 0) {
            return null;
        }
        if (outputSize > 8192) {
            try {
                InterfaceC38226m interfaceC38226m = this.f141085a;
                byte[] bArrDoFinal = this.f141086b.doFinal();
                C35645f0.m144275o(bArrDoFinal, "doFinal(...)");
                interfaceC38226m.write(bArrDoFinal);
                return null;
            } catch (Throwable th3) {
                return th3;
            }
        }
        C38223l buffer = this.f141085a.getBuffer();
        C38186c1 c38186c1M157652N0 = buffer.m157652N0(outputSize);
        try {
            int iDoFinal = this.f141086b.doFinal(c38186c1M157652N0.f140977a, c38186c1M157652N0.f140979c);
            c38186c1M157652N0.f140979c += iDoFinal;
            buffer.m157646H0(buffer.size() + iDoFinal);
        } catch (Throwable th4) {
            th2 = th4;
        }
        if (c38186c1M157652N0.f140978b == c38186c1M157652N0.f140979c) {
            buffer.f141074a = c38186c1M157652N0.m157266b();
            C38189d1.m157280d(c38186c1M157652N0);
        }
        return th2;
    }

    @NotNull
    /* renamed from: h */
    public final Cipher m157707h() {
        return this.f141086b;
    }

    /* renamed from: i */
    public final int m157708i(C38223l c38223l, long j11) throws IOException, ShortBufferException {
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        int iMin = (int) Math.min(j11, c38186c1.f140979c - c38186c1.f140978b);
        C38223l buffer = this.f141085a.getBuffer();
        int outputSize = this.f141086b.getOutputSize(iMin);
        int i11 = iMin;
        while (outputSize > 8192) {
            int i12 = this.f141087c;
            if (i11 <= i12) {
                InterfaceC38226m interfaceC38226m = this.f141085a;
                byte[] bArrUpdate = this.f141086b.update(c38223l.mo157149a0(j11));
                C35645f0.m144275o(bArrUpdate, "update(...)");
                interfaceC38226m.write(bArrUpdate);
                return (int) j11;
            }
            i11 -= i12;
            outputSize = this.f141086b.getOutputSize(i11);
        }
        C38186c1 c38186c1M157652N0 = buffer.m157652N0(outputSize);
        int iUpdate = this.f141086b.update(c38186c1.f140977a, c38186c1.f140978b, i11, c38186c1M157652N0.f140977a, c38186c1M157652N0.f140979c);
        c38186c1M157652N0.f140979c += iUpdate;
        buffer.m157646H0(buffer.size() + iUpdate);
        if (c38186c1M157652N0.f140978b == c38186c1M157652N0.f140979c) {
            buffer.f141074a = c38186c1M157652N0.m157266b();
            C38189d1.m157280d(c38186c1M157652N0);
        }
        this.f141085a.mo157237T();
        c38223l.m157646H0(c38223l.size() - i11);
        int i13 = c38186c1.f140978b + i11;
        c38186c1.f140978b = i13;
        if (i13 == c38186c1.f140979c) {
            c38223l.f141074a = c38186c1.m157266b();
            C38189d1.m157280d(c38186c1);
        }
        return i11;
    }

    @Override // okio.InterfaceC38192e1
    @NotNull
    public C38204i1 timeout() {
        return this.f141085a.timeout();
    }

    @Override // okio.InterfaceC38192e1
    public void write(@NotNull C38223l source, long j11) throws IOException {
        C35645f0.m144276p(source, "source");
        C38202i.m157313e(source.size(), 0L, j11);
        if (this.f141088d) {
            throw new IllegalStateException("closed");
        }
        long jM157708i = j11;
        while (jM157708i > 0) {
            jM157708i -= m157708i(source, jM157708i);
        }
    }
}
