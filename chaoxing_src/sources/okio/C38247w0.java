package okio;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmOkio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmOkio.kt\nokio/OutputStreamSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,239:1\n86#2:240\n*S KotlinDebug\n*F\n+ 1 JvmOkio.kt\nokio/OutputStreamSink\n*L\n55#1:240\n*E\n"})
/* renamed from: okio.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38247w0 implements InterfaceC38192e1 {

    /* renamed from: a */
    @NotNull
    public final OutputStream f141126a;

    /* renamed from: b */
    @NotNull
    public final C38204i1 f141127b;

    public C38247w0(@NotNull OutputStream out, @NotNull C38204i1 timeout) {
        C35645f0.m144276p(out, "out");
        C35645f0.m144276p(timeout, "timeout");
        this.f141126a = out;
        this.f141127b = timeout;
    }

    @Override // okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f141126a.close();
    }

    @Override // okio.InterfaceC38192e1, java.io.Flushable
    public void flush() throws IOException {
        this.f141126a.flush();
    }

    @Override // okio.InterfaceC38192e1
    @NotNull
    public C38204i1 timeout() {
        return this.f141127b;
    }

    @NotNull
    public String toString() {
        return "sink(" + this.f141126a + ')';
    }

    @Override // okio.InterfaceC38192e1
    public void write(@NotNull C38223l source, long j11) throws IOException {
        C35645f0.m144276p(source, "source");
        C38202i.m157313e(source.size(), 0L, j11);
        while (j11 > 0) {
            this.f141127b.throwIfReached();
            C38186c1 c38186c1 = source.f141074a;
            C35645f0.m144273m(c38186c1);
            int iMin = (int) Math.min(j11, c38186c1.f140979c - c38186c1.f140978b);
            this.f141126a.write(c38186c1.f140977a, c38186c1.f140978b, iMin);
            c38186c1.f140978b += iMin;
            long j12 = iMin;
            j11 -= j12;
            source.m157646H0(source.size() - j12);
            if (c38186c1.f140978b == c38186c1.f140979c) {
                source.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
            }
        }
    }
}
