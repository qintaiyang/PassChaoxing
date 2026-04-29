package okio;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmOkio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmOkio.kt\nokio/InputStreamSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,239:1\n1#2:240\n86#3:241\n*S KotlinDebug\n*F\n+ 1 JvmOkio.kt\nokio/InputStreamSource\n*L\n92#1:241\n*E\n"})
/* renamed from: okio.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38185c0 implements InterfaceC38198g1 {

    /* renamed from: a */
    @NotNull
    public final InputStream f140972a;

    /* renamed from: b */
    @NotNull
    public final C38204i1 f140973b;

    public C38185c0(@NotNull InputStream input, @NotNull C38204i1 timeout) {
        C35645f0.m144276p(input, "input");
        C35645f0.m144276p(timeout, "timeout");
        this.f140972a = input;
        this.f140973b = timeout;
    }

    @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f140972a.close();
    }

    @Override // okio.InterfaceC38198g1
    public long read(@NotNull C38223l sink, long j11) throws IOException {
        C35645f0.m144276p(sink, "sink");
        if (j11 == 0) {
            return 0L;
        }
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        try {
            this.f140973b.throwIfReached();
            C38186c1 c38186c1M157652N0 = sink.m157652N0(1);
            int i11 = this.f140972a.read(c38186c1M157652N0.f140977a, c38186c1M157652N0.f140979c, (int) Math.min(j11, 8192 - c38186c1M157652N0.f140979c));
            if (i11 != -1) {
                c38186c1M157652N0.f140979c += i11;
                long j12 = i11;
                sink.m157646H0(sink.size() + j12);
                return j12;
            }
            if (c38186c1M157652N0.f140978b != c38186c1M157652N0.f140979c) {
                return -1L;
            }
            sink.f141074a = c38186c1M157652N0.m157266b();
            C38189d1.m157280d(c38186c1M157652N0);
            return -1L;
        } catch (AssertionError e11) {
            if (C38239s0.m157777l(e11)) {
                throw new IOException(e11);
            }
            throw e11;
        }
    }

    @Override // okio.InterfaceC38198g1
    @NotNull
    public C38204i1 timeout() {
        return this.f140973b;
    }

    @NotNull
    public String toString() {
        return "source(" + this.f140972a + ')';
    }
}
