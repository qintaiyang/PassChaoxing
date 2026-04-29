package okio.internal;

import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import okio.AbstractC38244v;
import okio.C38223l;
import okio.InterfaceC38198g1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.internal.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38214h extends AbstractC38244v {

    /* renamed from: h */
    public final long f141043h;

    /* renamed from: i */
    public final boolean f141044i;

    /* renamed from: j */
    public long f141045j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38214h(@NotNull InterfaceC38198g1 delegate, long j11, boolean z11) {
        super(delegate);
        C35645f0.m144276p(delegate, "delegate");
        this.f141043h = j11;
        this.f141044i = z11;
    }

    /* renamed from: a */
    public final void m157592a(C38223l c38223l, long j11) throws IOException {
        C38223l c38223l2 = new C38223l();
        c38223l2.mo157239X(c38223l);
        c38223l.write(c38223l2, j11);
        c38223l2.clear();
    }

    @Override // okio.AbstractC38244v, okio.InterfaceC38198g1
    public long read(@NotNull C38223l sink, long j11) throws IOException {
        C35645f0.m144276p(sink, "sink");
        long j12 = this.f141045j;
        long j13 = this.f141043h;
        if (j12 > j13) {
            j11 = 0;
        } else if (this.f141044i) {
            long j14 = j13 - j12;
            if (j14 == 0) {
                return -1L;
            }
            j11 = Math.min(j11, j14);
        }
        long j15 = super.read(sink, j11);
        if (j15 != -1) {
            this.f141045j += j15;
        }
        long j16 = this.f141045j;
        long j17 = this.f141043h;
        if ((j16 >= j17 || j15 != -1) && j16 <= j17) {
            return j15;
        }
        if (j15 > 0 && j16 > j17) {
            m157592a(sink, sink.size() - (this.f141045j - this.f141043h));
        }
        throw new IOException("expected " + this.f141043h + " bytes but got " + this.f141045j);
    }
}
