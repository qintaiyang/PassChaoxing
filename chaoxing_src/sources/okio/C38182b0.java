package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInflaterSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InflaterSource.kt\nokio/InflaterSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,147:1\n1#2:148\n86#3:149\n*S KotlinDebug\n*F\n+ 1 InflaterSource.kt\nokio/InflaterSource\n*L\n73#1:149\n*E\n"})
/* renamed from: okio.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38182b0 implements InterfaceC38198g1 {

    /* renamed from: a */
    @NotNull
    public final BufferedSource f140963a;

    /* renamed from: b */
    @NotNull
    public final Inflater f140964b;

    /* renamed from: c */
    public int f140965c;

    /* renamed from: d */
    public boolean f140966d;

    public C38182b0(@NotNull BufferedSource source, @NotNull Inflater inflater) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(inflater, "inflater");
        this.f140963a = source;
        this.f140964b = inflater;
    }

    /* renamed from: a */
    public final long m157249a(@NotNull C38223l sink, long j11) throws DataFormatException, IOException {
        C35645f0.m144276p(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (this.f140966d) {
            throw new IllegalStateException("closed");
        }
        if (j11 == 0) {
            return 0L;
        }
        try {
            C38186c1 c38186c1M157652N0 = sink.m157652N0(1);
            int iMin = (int) Math.min(j11, 8192 - c38186c1M157652N0.f140979c);
            m157250g();
            int iInflate = this.f140964b.inflate(c38186c1M157652N0.f140977a, c38186c1M157652N0.f140979c, iMin);
            m157251h();
            if (iInflate > 0) {
                c38186c1M157652N0.f140979c += iInflate;
                long j12 = iInflate;
                sink.m157646H0(sink.size() + j12);
                return j12;
            }
            if (c38186c1M157652N0.f140978b == c38186c1M157652N0.f140979c) {
                sink.f141074a = c38186c1M157652N0.m157266b();
                C38189d1.m157280d(c38186c1M157652N0);
            }
            return 0L;
        } catch (DataFormatException e11) {
            throw new IOException(e11);
        }
    }

    @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f140966d) {
            return;
        }
        this.f140964b.end();
        this.f140966d = true;
        this.f140963a.close();
    }

    /* renamed from: g */
    public final boolean m157250g() throws IOException {
        if (!this.f140964b.needsInput()) {
            return false;
        }
        if (this.f140963a.mo157153d0()) {
            return true;
        }
        C38186c1 c38186c1 = this.f140963a.getBuffer().f141074a;
        C35645f0.m144273m(c38186c1);
        int i11 = c38186c1.f140979c;
        int i12 = c38186c1.f140978b;
        int i13 = i11 - i12;
        this.f140965c = i13;
        this.f140964b.setInput(c38186c1.f140977a, i12, i13);
        return false;
    }

    /* renamed from: h */
    public final void m157251h() throws IOException {
        int i11 = this.f140965c;
        if (i11 == 0) {
            return;
        }
        int remaining = i11 - this.f140964b.getRemaining();
        this.f140965c -= remaining;
        this.f140963a.skip(remaining);
    }

    @Override // okio.InterfaceC38198g1
    public long read(@NotNull C38223l sink, long j11) throws DataFormatException, IOException {
        C35645f0.m144276p(sink, "sink");
        do {
            long jM157249a = m157249a(sink, j11);
            if (jM157249a > 0) {
                return jM157249a;
            }
            if (this.f140964b.finished() || this.f140964b.needsDictionary()) {
                return -1L;
            }
        } while (!this.f140963a.mo157153d0());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // okio.InterfaceC38198g1
    @NotNull
    public C38204i1 timeout() {
        return this.f140963a.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C38182b0(@NotNull InterfaceC38198g1 source, @NotNull Inflater inflater) {
        this(C38239s0.m157770e(source), inflater);
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(inflater, "inflater");
    }
}
