package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.easydarwin.util.C38398C;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38926k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38201h1 {

    /* renamed from: a */
    public long f141003a;

    /* renamed from: b */
    public long f141004b;

    /* renamed from: c */
    public long f141005c;

    /* renamed from: d */
    public long f141006d;

    /* renamed from: e */
    @NotNull
    public final ReentrantLock f141007e;

    /* renamed from: f */
    @NotNull
    public final Condition f141008f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.h1$a */
    public static final class a extends AbstractC38242u {

        /* renamed from: a */
        public final /* synthetic */ C38201h1 f141009a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC38192e1 interfaceC38192e1, C38201h1 c38201h1) {
            super(interfaceC38192e1);
            this.f141009a = c38201h1;
        }

        @Override // okio.AbstractC38242u, okio.InterfaceC38192e1
        public void write(@NotNull C38223l source, long j11) throws IOException {
            C35645f0.m144276p(source, "source");
            while (j11 > 0) {
                try {
                    long jM157308l = this.f141009a.m157308l(j11);
                    super.write(source, jM157308l);
                    j11 -= jM157308l;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException("interrupted");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.h1$b */
    public static final class b extends AbstractC38244v {

        /* renamed from: h */
        public final /* synthetic */ C38201h1 f141010h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC38198g1 interfaceC38198g1, C38201h1 c38201h1) {
            super(interfaceC38198g1);
            this.f141010h = c38201h1;
        }

        @Override // okio.AbstractC38244v, okio.InterfaceC38198g1
        public long read(@NotNull C38223l sink, long j11) throws InterruptedIOException {
            C35645f0.m144276p(sink, "sink");
            try {
                return super.read(sink, this.f141010h.m157308l(j11));
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("interrupted");
            }
        }
    }

    public C38201h1(long j11) {
        this.f141003a = j11;
        this.f141005c = 8192L;
        this.f141006d = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f141007e = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        C35645f0.m144275o(conditionNewCondition, "newCondition(...)");
        this.f141008f = conditionNewCondition;
    }

    @InterfaceC38926k
    /* renamed from: b */
    public final void m157299b(long j11) {
        m157297e(this, j11, 0L, 0L, 6, null);
    }

    @InterfaceC38926k
    /* renamed from: c */
    public final void m157300c(long j11, long j12) {
        m157297e(this, j11, j12, 0L, 4, null);
    }

    /* renamed from: e */
    public static /* synthetic */ void m157297e(C38201h1 c38201h1, long j11, long j12, long j13, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j12 = c38201h1.f141005c;
        }
        long j14 = j12;
        if ((i11 & 4) != 0) {
            j13 = c38201h1.f141006d;
        }
        c38201h1.m157301d(j11, j14, j13);
    }

    /* renamed from: a */
    public final long m157298a(long j11, long j12) {
        if (this.f141004b == 0) {
            return j12;
        }
        long jMax = Math.max(this.f141003a - j11, 0L);
        long jM157305i = this.f141006d - m157305i(jMax);
        if (jM157305i >= j12) {
            this.f141003a = j11 + jMax + m157302f(j12);
            return j12;
        }
        long j13 = this.f141005c;
        if (jM157305i >= j13) {
            this.f141003a = j11 + m157302f(this.f141006d);
            return jM157305i;
        }
        long jMin = Math.min(j13, j12);
        long jM157302f = jMax + m157302f(jMin - this.f141006d);
        if (jM157302f != 0) {
            return -jM157302f;
        }
        this.f141003a = j11 + m157302f(this.f141006d);
        return jMin;
    }

    @InterfaceC38926k
    /* renamed from: d */
    public final void m157301d(long j11, long j12, long j13) {
        ReentrantLock reentrantLock = this.f141007e;
        reentrantLock.lock();
        try {
            if (j11 < 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (j12 <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (j13 < j12) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this.f141004b = j11;
            this.f141005c = j12;
            this.f141006d = j13;
            this.f141008f.signalAll();
            C35487h2 c35487h2 = C35487h2.f133515a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    /* renamed from: g */
    public final Condition m157303g() {
        return this.f141008f;
    }

    @NotNull
    /* renamed from: h */
    public final ReentrantLock m157304h() {
        return this.f141007e;
    }

    /* renamed from: i */
    public final long m157305i(long j11) {
        return (j11 * this.f141004b) / C38398C.NANOS_PER_SECOND;
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC38192e1 m157306j(@NotNull InterfaceC38192e1 sink) {
        C35645f0.m144276p(sink, "sink");
        return new a(sink, this);
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC38198g1 m157307k(@NotNull InterfaceC38198g1 source) {
        C35645f0.m144276p(source, "source");
        return new b(source, this);
    }

    /* renamed from: l */
    public final long m157308l(long j11) {
        if (j11 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ReentrantLock reentrantLock = this.f141007e;
        reentrantLock.lock();
        while (true) {
            try {
                long jM157298a = m157298a(System.nanoTime(), j11);
                if (jM157298a >= 0) {
                    return jM157298a;
                }
                this.f141008f.awaitNanos(-jM157298a);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* renamed from: f */
    public final long m157302f(long j11) {
        return (j11 * C38398C.NANOS_PER_SECOND) / this.f141004b;
    }

    public C38201h1() {
        this(System.nanoTime());
    }
}
