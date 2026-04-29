package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.C35467d2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nGzipSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 4 GzipSource.kt\nokio/-GzipSourceExtensions\n+ 5 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,220:1\n1#2:221\n62#3:222\n62#3:224\n62#3:226\n62#3:227\n62#3:228\n62#3:230\n62#3:232\n202#4:223\n202#4:225\n202#4:229\n202#4:231\n89#5:233\n*S KotlinDebug\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n*L\n105#1:222\n107#1:224\n119#1:226\n120#1:227\n122#1:228\n133#1:230\n144#1:232\n106#1:223\n117#1:225\n130#1:229\n141#1:231\n187#1:233\n*E\n"})
/* renamed from: okio.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38250y implements InterfaceC38198g1 {

    /* renamed from: a */
    public byte f141136a;

    /* renamed from: b */
    @NotNull
    public final C38183b1 f141137b;

    /* renamed from: c */
    @NotNull
    public final Inflater f141138c;

    /* renamed from: d */
    @NotNull
    public final C38182b0 f141139d;

    /* renamed from: e */
    @NotNull
    public final CRC32 f141140e;

    public C38250y(@NotNull InterfaceC38198g1 source) {
        C35645f0.m144276p(source, "source");
        C38183b1 c38183b1 = new C38183b1(source);
        this.f141137b = c38183b1;
        Inflater inflater = new Inflater(true);
        this.f141138c = inflater;
        this.f141139d = new C38182b0((BufferedSource) c38183b1, inflater);
        this.f141140e = new CRC32();
    }

    /* renamed from: a */
    public final void m157897a(String str, int i11, int i12) throws IOException {
        if (i12 == i11) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i12), Integer.valueOf(i11)}, 3));
        C35645f0.m144275o(str2, "format(this, *args)");
        throw new IOException(str2);
    }

    @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f141139d.close();
    }

    /* renamed from: g */
    public final void m157898g() throws IOException {
        this.f141137b.mo157150b0(10L);
        byte bM157685s0 = this.f141137b.f140968b.m157685s0(3L);
        boolean z11 = ((bM157685s0 >> 1) & 1) == 1;
        if (z11) {
            m157900i(this.f141137b.f140968b, 0L, 10L);
        }
        m157897a("ID1ID2", 8075, this.f141137b.readShort());
        this.f141137b.skip(8L);
        if (((bM157685s0 >> 2) & 1) == 1) {
            this.f141137b.mo157150b0(2L);
            if (z11) {
                m157900i(this.f141137b.f140968b, 0L, 2L);
            }
            long jMo157162r = this.f141137b.f140968b.mo157162r() & C35467d2.f133506d;
            this.f141137b.mo157150b0(jMo157162r);
            if (z11) {
                m157900i(this.f141137b.f140968b, 0L, jMo157162r);
            }
            this.f141137b.skip(jMo157162r);
        }
        if (((bM157685s0 >> 3) & 1) == 1) {
            long jMo157165x = this.f141137b.mo157165x((byte) 0);
            if (jMo157165x == -1) {
                throw new EOFException();
            }
            if (z11) {
                m157900i(this.f141137b.f140968b, 0L, jMo157165x + 1);
            }
            this.f141137b.skip(jMo157165x + 1);
        }
        if (((bM157685s0 >> 4) & 1) == 1) {
            long jMo157165x2 = this.f141137b.mo157165x((byte) 0);
            if (jMo157165x2 == -1) {
                throw new EOFException();
            }
            if (z11) {
                m157900i(this.f141137b.f140968b, 0L, jMo157165x2 + 1);
            }
            this.f141137b.skip(jMo157165x2 + 1);
        }
        if (z11) {
            m157897a("FHCRC", this.f141137b.mo157162r(), (short) this.f141140e.getValue());
            this.f141140e.reset();
        }
    }

    /* renamed from: h */
    public final void m157899h() throws IOException {
        m157897a("CRC", this.f141137b.mo157157h0(), (int) this.f141140e.getValue());
        m157897a("ISIZE", this.f141137b.mo157157h0(), (int) this.f141138c.getBytesWritten());
    }

    /* renamed from: i */
    public final void m157900i(C38223l c38223l, long j11, long j12) {
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        while (true) {
            int i11 = c38186c1.f140979c;
            int i12 = c38186c1.f140978b;
            if (j11 < i11 - i12) {
                break;
            }
            j11 -= i11 - i12;
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
        }
        while (j12 > 0) {
            int iMin = (int) Math.min(c38186c1.f140979c - r7, j12);
            this.f141140e.update(c38186c1.f140977a, (int) (c38186c1.f140978b + j11), iMin);
            j12 -= iMin;
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            j11 = 0;
        }
    }

    @Override // okio.InterfaceC38198g1
    public long read(@NotNull C38223l sink, long j11) throws DataFormatException, IOException {
        C38250y c38250y;
        C35645f0.m144276p(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (j11 == 0) {
            return 0L;
        }
        if (this.f141136a == 0) {
            m157898g();
            this.f141136a = (byte) 1;
        }
        if (this.f141136a == 1) {
            long size = sink.size();
            long j12 = this.f141139d.read(sink, j11);
            if (j12 != -1) {
                m157900i(sink, size, j12);
                return j12;
            }
            c38250y = this;
            c38250y.f141136a = (byte) 2;
        } else {
            c38250y = this;
        }
        if (c38250y.f141136a == 2) {
            m157899h();
            c38250y.f141136a = (byte) 3;
            if (!c38250y.f141137b.mo157153d0()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // okio.InterfaceC38198g1
    @NotNull
    public C38204i1 timeout() {
        return this.f141137b.timeout();
    }
}
