package kotlin.time;

import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.jvm.internal.InterfaceC35673t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.9")
@InterfaceC35673t0({"SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/TestTimeSource\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,210:1\n80#2:211\n80#2:212\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/TestTimeSource\n*L\n184#1:211\n191#1:212\n*E\n"})
@InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
/* renamed from: kotlin.time.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36713b0 extends AbstractC36714c {

    /* renamed from: d */
    public long f136592d;

    public C36713b0() {
        super(DurationUnit.NANOSECONDS);
        mo150574a();
    }

    @Override // kotlin.time.AbstractC36714c
    /* renamed from: g */
    public long mo150589g() {
        return this.f136592d;
    }

    /* renamed from: i */
    public final void m150590i(long j11) {
        throw new IllegalStateException("TestTimeSource will overflow if its reading " + this.f136592d + C36728m.m150786h(m150596e()) + " is advanced by " + ((Object) C36723h.m150680j0(j11)) + '.');
    }

    /* renamed from: j */
    public final void m150591j(long j11) {
        long jM150678i0 = C36723h.m150678i0(j11, m150596e());
        if (((jM150678i0 - 1) | 1) == Long.MAX_VALUE) {
            long jM150688o = C36723h.m150688o(j11, 2);
            if ((1 | (C36723h.m150678i0(jM150688o, m150596e()) - 1)) == Long.MAX_VALUE) {
                m150590i(j11);
                return;
            }
            long j12 = this.f136592d;
            try {
                m150591j(jM150688o);
                m150591j(C36723h.m150661X(j11, jM150688o));
                return;
            } catch (IllegalStateException e11) {
                this.f136592d = j12;
                throw e11;
            }
        }
        long j13 = this.f136592d;
        long j14 = j13 + jM150678i0;
        if ((jM150678i0 ^ j13) >= 0 && (j13 ^ j14) < 0) {
            m150590i(j11);
        }
        this.f136592d = j14;
    }
}
