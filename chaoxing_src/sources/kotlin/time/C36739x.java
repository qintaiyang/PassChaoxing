package kotlin.time;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.time.C36723h;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nlongSaturatedMath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,81:1\n80#1:82\n80#1:83\n80#1:84\n80#1:85\n80#1:86\n80#1:87\n*S KotlinDebug\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n14#1:82\n17#1:83\n36#1:84\n46#1:85\n53#1:86\n57#1:87\n*E\n"})
/* renamed from: kotlin.time.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36739x {
    /* renamed from: e */
    public static final long m150829e(long j11, DurationUnit durationUnit, long j12) {
        long jM150688o = C36723h.m150688o(j12, 2);
        long jM150678i0 = C36723h.m150678i0(jM150688o, durationUnit);
        return (1 | (jM150678i0 - 1)) == Long.MAX_VALUE ? jM150678i0 : m150828d(m150828d(j11, durationUnit, jM150688o), durationUnit, C36723h.m150661X(j12, jM150688o));
    }

    /* renamed from: b */
    public static final long m150826b(long j11) {
        C36723h.a aVar = C36723h.f136619b;
        return j11 < 0 ? aVar.m150726G() : aVar.m150745n();
    }

    /* renamed from: c */
    public static final boolean m150827c(long j11) {
        return ((j11 - 1) | 1) == Long.MAX_VALUE;
    }

    /* renamed from: d */
    public static final long m150828d(long j11, @NotNull DurationUnit unit, long j12) {
        C35645f0.m144276p(unit, "unit");
        long jM150678i0 = C36723h.m150678i0(j12, unit);
        if (((j11 - 1) | 1) == Long.MAX_VALUE) {
            return m150825a(j11, j12, jM150678i0);
        }
        if (((jM150678i0 - 1) | 1) == Long.MAX_VALUE) {
            return m150829e(j11, unit, j12);
        }
        long j13 = j11 + jM150678i0;
        return ((j11 ^ j13) & (jM150678i0 ^ j13)) < 0 ? j11 < 0 ? Long.MIN_VALUE : Long.MAX_VALUE : j13;
    }

    /* renamed from: f */
    public static final long m150830f(long j11, long j12, @NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        return (1 | (j12 - 1)) == Long.MAX_VALUE ? C36723h.m150687n0(m150826b(j12)) : m150831g(j11, j12, unit);
    }

    /* renamed from: g */
    public static final long m150831g(long j11, long j12, DurationUnit durationUnit) {
        long j13 = j11 - j12;
        if (((j13 ^ j11) & (~(j13 ^ j12))) >= 0) {
            return C36725j.m150778x(j13, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return C36723h.m150687n0(m150826b(j13));
        }
        long jM150780b = C36727l.m150780b(1L, durationUnit2, durationUnit);
        long j14 = (j11 / jM150780b) - (j12 / jM150780b);
        long j15 = (j11 % jM150780b) - (j12 % jM150780b);
        C36723h.a aVar = C36723h.f136619b;
        return C36723h.m150662Y(C36725j.m150778x(j14, durationUnit2), C36725j.m150778x(j15, durationUnit));
    }

    /* renamed from: h */
    public static final long m150832h(long j11, long j12, @NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        return ((j12 - 1) | 1) == Long.MAX_VALUE ? j11 == j12 ? C36723h.f136619b.m150733T() : C36723h.m150687n0(m150826b(j12)) : (1 | (j11 - 1)) == Long.MAX_VALUE ? m150826b(j11) : m150831g(j11, j12, unit);
    }

    /* renamed from: a */
    public static final long m150825a(long j11, long j12, long j13) {
        if (C36723h.m150658U(j12) && (j11 ^ j13) < 0) {
            throw new IllegalArgumentException("Summing infinities of different signs");
        }
        return j11;
    }
}
