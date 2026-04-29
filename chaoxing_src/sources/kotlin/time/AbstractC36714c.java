package kotlin.time;

import androidx.collection.C0990a;
import kotlin.C35485h0;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35477f0;
import kotlin.InterfaceC35689k2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.time.InterfaceC36717d0;
import kotlin.time.InterfaceC36722g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import v50.C40659d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.9")
@InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
/* renamed from: kotlin.time.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36714c implements InterfaceC36717d0.c {

    /* renamed from: b */
    @NotNull
    public final DurationUnit f136593b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC35477f0 f136594c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,210:1\n80#2:211\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n*L\n67#1:211\n*E\n"})
    /* renamed from: kotlin.time.c$a */
    public static final class a implements InterfaceC36722g {

        /* renamed from: a */
        public final long f136595a;

        /* renamed from: b */
        @NotNull
        public final AbstractC36714c f136596b;

        /* renamed from: c */
        public final long f136597c;

        public /* synthetic */ a(long j11, AbstractC36714c abstractC36714c, long j12, DefaultConstructorMarker defaultConstructorMarker) {
            this(j11, abstractC36714c, j12);
        }

        @Override // kotlin.time.InterfaceC36715c0
        @NotNull
        /* renamed from: g */
        public InterfaceC36722g mo150582g(long j11) {
            return InterfaceC36722g.a.m150643d(this, j11);
        }

        public a(long j11, AbstractC36714c timeSource, long j12) {
            C35645f0.m144276p(timeSource, "timeSource");
            this.f136595a = j11;
            this.f136596b = timeSource;
            this.f136597c = j12;
        }

        @Override // kotlin.time.InterfaceC36715c0
        /* renamed from: a */
        public long mo150578a() {
            return C36723h.m150661X(C36739x.m150832h(this.f136596b.m150595d(), this.f136595a, this.f136596b.m150596e()), this.f136597c);
        }

        @Override // kotlin.time.InterfaceC36722g
        public boolean equals(@Nullable Object obj) {
            return (obj instanceof a) && C35645f0.m144267g(this.f136596b, ((a) obj).f136596b) && C36723h.m150690q(mo150583l((InterfaceC36722g) obj), C36723h.f136619b.m150733T());
        }

        @Override // kotlin.time.InterfaceC36715c0
        @NotNull
        /* renamed from: f */
        public InterfaceC36722g mo150581f(long j11) {
            DurationUnit durationUnitM150596e = this.f136596b.m150596e();
            if (C36723h.m150658U(j11)) {
                return new a(C36739x.m150828d(this.f136595a, durationUnitM150596e, j11), this.f136596b, C36723h.f136619b.m150733T(), null);
            }
            long jM150685m0 = C36723h.m150685m0(j11, durationUnitM150596e);
            long jM150662Y = C36723h.m150662Y(C36723h.m150661X(j11, jM150685m0), this.f136597c);
            long jM150828d = C36739x.m150828d(this.f136595a, durationUnitM150596e, jM150685m0);
            long jM150685m02 = C36723h.m150685m0(jM150662Y, durationUnitM150596e);
            long jM150828d2 = C36739x.m150828d(jM150828d, durationUnitM150596e, jM150685m02);
            long jM150661X = C36723h.m150661X(jM150662Y, jM150685m02);
            long jM150699z = C36723h.m150699z(jM150661X);
            if (jM150828d2 != 0 && jM150699z != 0 && (jM150828d2 ^ jM150699z) < 0) {
                long jM150777w = C36725j.m150777w(C40659d.m165459V(jM150699z), durationUnitM150596e);
                jM150828d2 = C36739x.m150828d(jM150828d2, durationUnitM150596e, jM150777w);
                jM150661X = C36723h.m150661X(jM150661X, jM150777w);
            }
            if ((1 | (jM150828d2 - 1)) == Long.MAX_VALUE) {
                jM150661X = C36723h.f136619b.m150733T();
            }
            return new a(jM150828d2, this.f136596b, jM150661X, null);
        }

        @Override // kotlin.time.InterfaceC36722g
        public int hashCode() {
            return (C36723h.m150654O(this.f136597c) * 37) + C0990a.m1535a(this.f136595a);
        }

        @Override // kotlin.time.InterfaceC36722g
        /* renamed from: l */
        public long mo150583l(@NotNull InterfaceC36722g other) {
            C35645f0.m144276p(other, "other");
            if (other instanceof a) {
                a aVar = (a) other;
                if (C35645f0.m144267g(this.f136596b, aVar.f136596b)) {
                    return C36723h.m150662Y(C36739x.m150832h(this.f136595a, aVar.f136595a, this.f136596b.m150596e()), C36723h.m150661X(this.f136597c, aVar.f136597c));
                }
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + other);
        }

        @NotNull
        public String toString() {
            return "LongTimeMark(" + this.f136595a + C36728m.m150786h(this.f136596b.m150596e()) + " + " + ((Object) C36723h.m150680j0(this.f136597c)) + ", " + this.f136596b + ')';
        }

        @Override // java.lang.Comparable
        /* renamed from: Q */
        public int compareTo(@NotNull InterfaceC36722g interfaceC36722g) {
            return InterfaceC36722g.a.m150640a(this, interfaceC36722g);
        }

        @Override // kotlin.time.InterfaceC36715c0
        /* renamed from: b */
        public boolean mo150579b() {
            return InterfaceC36722g.a.m150641b(this);
        }

        @Override // kotlin.time.InterfaceC36715c0
        /* renamed from: c */
        public boolean mo150580c() {
            return InterfaceC36722g.a.m150642c(this);
        }
    }

    /* renamed from: g */
    public abstract long mo150589g();

    public AbstractC36714c(@NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        this.f136593b = unit;
        this.f136594c = C35485h0.m143661c(new InterfaceC39199a() { // from class: kotlin.time.b
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return Long.valueOf(AbstractC36714c.m150594h(this.f136591a));
            }
        });
    }

    @Override // kotlin.time.InterfaceC36717d0
    @NotNull
    /* renamed from: a */
    public InterfaceC36722g mo150574a() {
        return new a(m150595d(), this, C36723h.f136619b.m150733T(), null);
    }

    @NotNull
    /* renamed from: e */
    public final DurationUnit m150596e() {
        return this.f136593b;
    }

    /* renamed from: f */
    public final long m150597f() {
        return ((Number) this.f136594c.getValue()).longValue();
    }

    /* renamed from: h */
    public static final long m150594h(AbstractC36714c abstractC36714c) {
        return abstractC36714c.mo150589g();
    }

    /* renamed from: d */
    public final long m150595d() {
        return mo150589g() - m150597f();
    }
}
