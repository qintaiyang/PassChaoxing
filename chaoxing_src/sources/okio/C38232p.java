package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeflaterSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeflaterSink.kt\nokio/DeflaterSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,163:1\n86#2:164\n*S KotlinDebug\n*F\n+ 1 DeflaterSink.kt\nokio/DeflaterSink\n*L\n58#1:164\n*E\n"})
/* renamed from: okio.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38232p implements InterfaceC38192e1 {

    /* renamed from: a */
    @NotNull
    public final InterfaceC38226m f141096a;

    /* renamed from: b */
    @NotNull
    public final Deflater f141097b;

    /* renamed from: c */
    public boolean f141098c;

    public C38232p(@NotNull InterfaceC38226m sink, @NotNull Deflater deflater) {
        C35645f0.m144276p(sink, "sink");
        C35645f0.m144276p(deflater, "deflater");
        this.f141096a = sink;
        this.f141097b = deflater;
    }

    @Override // okio.InterfaceC38192e1, java.io.Flushable
    public void flush() throws IOException {
        m157716a(true);
        this.f141096a.flush();
    }

    /* renamed from: a */
    public final void m157716a(boolean z11) throws IOException {
        C38186c1 c38186c1M157652N0;
        int iDeflate;
        C38223l buffer = this.f141096a.getBuffer();
        while (true) {
            c38186c1M157652N0 = buffer.m157652N0(1);
            if (z11) {
                try {
                    Deflater deflater = this.f141097b;
                    byte[] bArr = c38186c1M157652N0.f140977a;
                    int i11 = c38186c1M157652N0.f140979c;
                    iDeflate = deflater.deflate(bArr, i11, 8192 - i11, 2);
                } catch (NullPointerException e11) {
                    throw new IOException("Deflater already closed", e11);
                }
            } else {
                Deflater deflater2 = this.f141097b;
                byte[] bArr2 = c38186c1M157652N0.f140977a;
                int i12 = c38186c1M157652N0.f140979c;
                iDeflate = deflater2.deflate(bArr2, i12, 8192 - i12);
            }
            if (iDeflate > 0) {
                c38186c1M157652N0.f140979c += iDeflate;
                buffer.m157646H0(buffer.size() + iDeflate);
                this.f141096a.mo157237T();
            } else if (this.f141097b.needsInput()) {
                break;
            }
        }
        if (c38186c1M157652N0.f140978b == c38186c1M157652N0.f140979c) {
            buffer.f141074a = c38186c1M157652N0.m157266b();
            C38189d1.m157280d(c38186c1M157652N0);
        }
    }

    @Override // okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f141098c) {
            return;
        }
        try {
            m157717g();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f141097b.end();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        try {
            this.f141096a.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        this.f141098c = true;
        if (th != null) {
            throw th;
        }
    }

    /* renamed from: g */
    public final void m157717g() throws IOException {
        this.f141097b.finish();
        m157716a(false);
    }

    @Override // okio.InterfaceC38192e1
    @NotNull
    public C38204i1 timeout() {
        return this.f141096a.timeout();
    }

    @NotNull
    public String toString() {
        return "DeflaterSink(" + this.f141096a + ')';
    }

    @Override // okio.InterfaceC38192e1
    public void write(@NotNull C38223l source, long j11) throws IOException {
        C35645f0.m144276p(source, "source");
        C38202i.m157313e(source.size(), 0L, j11);
        while (j11 > 0) {
            C38186c1 c38186c1 = source.f141074a;
            C35645f0.m144273m(c38186c1);
            int iMin = (int) Math.min(j11, c38186c1.f140979c - c38186c1.f140978b);
            this.f141097b.setInput(c38186c1.f140977a, c38186c1.f140978b, iMin);
            m157716a(false);
            long j12 = iMin;
            source.m157646H0(source.size() - j12);
            int i11 = c38186c1.f140978b + iMin;
            c38186c1.f140978b = i11;
            if (i11 == c38186c1.f140979c) {
                source.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
            }
            j11 -= j12;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C38232p(@NotNull InterfaceC38192e1 sink, @NotNull Deflater deflater) {
        this(C38239s0.m157769d(sink), deflater);
        C35645f0.m144276p(sink, "sink");
        C35645f0.m144276p(deflater, "deflater");
    }
}
