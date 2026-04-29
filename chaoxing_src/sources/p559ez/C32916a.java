package p559ez;

import androidx.annotation.IntRange;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ez.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32916a {

    /* renamed from: a */
    @IntRange(from = 0)
    public final long f126822a;

    /* renamed from: b */
    @IntRange(from = 0)
    public final long f126823b;

    /* renamed from: c */
    public final AtomicLong f126824c;

    public C32916a(long j11, long j12) {
        this(j11, j12, 0L);
    }

    public C32916a(long j11, long j12, @IntRange(from = 0) long j13) {
        if (j11 < 0 || ((j12 < 0 && j12 != -1) || j13 < 0)) {
            throw new IllegalArgumentException();
        }
        this.f126822a = j11;
        this.f126823b = j12;
        this.f126824c = new AtomicLong(j13);
    }

    /* renamed from: a */
    public C32916a m133858a() {
        return new C32916a(this.f126822a, this.f126823b, this.f126824c.get());
    }

    /* renamed from: b */
    public long m133859b() {
        return this.f126823b;
    }

    /* renamed from: c */
    public long m133860c() {
        return this.f126824c.get();
    }

    /* renamed from: d */
    public long m133861d() {
        return this.f126822a + this.f126824c.get();
    }

    /* renamed from: e */
    public long m133862e() {
        return (this.f126822a + this.f126823b) - 1;
    }

    /* renamed from: f */
    public long m133863f() {
        return this.f126822a;
    }

    /* renamed from: g */
    public void m133864g(@IntRange(from = 1) long j11) {
        this.f126824c.addAndGet(j11);
    }

    /* renamed from: h */
    public void m133865h() {
        this.f126824c.set(0L);
    }

    public String toString() {
        return "[" + this.f126822a + ", " + m133862e() + ")-current:" + this.f126824c;
    }
}
