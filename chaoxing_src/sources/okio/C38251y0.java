package okio;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPeekSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekSource.kt\nokio/PeekSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
/* renamed from: okio.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38251y0 implements InterfaceC38198g1 {

    /* renamed from: a */
    @NotNull
    public final BufferedSource f141141a;

    /* renamed from: b */
    @NotNull
    public final C38223l f141142b;

    /* renamed from: c */
    @Nullable
    public C38186c1 f141143c;

    /* renamed from: d */
    public int f141144d;

    /* renamed from: e */
    public boolean f141145e;

    /* renamed from: f */
    public long f141146f;

    @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f141145e = true;
    }

    public C38251y0(@NotNull BufferedSource upstream) {
        C35645f0.m144276p(upstream, "upstream");
        this.f141141a = upstream;
        C38223l buffer = upstream.getBuffer();
        this.f141142b = buffer;
        C38186c1 c38186c1 = buffer.f141074a;
        this.f141143c = c38186c1;
        this.f141144d = c38186c1 != null ? c38186c1.f140978b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        if (r3 == r4.f140978b) goto L15;
     */
    @Override // okio.InterfaceC38198g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long read(@NotNull C38223l sink, long j11) {
        C38186c1 c38186c1;
        C35645f0.m144276p(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (this.f141145e) {
            throw new IllegalStateException("closed");
        }
        C38186c1 c38186c12 = this.f141143c;
        if (c38186c12 != null) {
            C38186c1 c38186c13 = this.f141142b.f141074a;
            if (c38186c12 == c38186c13) {
                int i11 = this.f141144d;
                C35645f0.m144273m(c38186c13);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (j11 == 0) {
            return 0L;
        }
        if (!this.f141141a.request(this.f141146f + 1)) {
            return -1L;
        }
        if (this.f141143c == null && (c38186c1 = this.f141142b.f141074a) != null) {
            this.f141143c = c38186c1;
            C35645f0.m144273m(c38186c1);
            this.f141144d = c38186c1.f140978b;
        }
        long jMin = Math.min(j11, this.f141142b.size() - this.f141146f);
        this.f141142b.m157679l0(sink, this.f141146f, jMin);
        this.f141146f += jMin;
        return jMin;
    }

    @Override // okio.InterfaceC38198g1
    @NotNull
    public C38204i1 timeout() {
        return this.f141141a.timeout();
    }
}
