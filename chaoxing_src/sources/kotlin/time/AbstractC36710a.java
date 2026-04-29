package kotlin.time;

import kotlin.DeprecationLevel;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.InterfaceC36717d0;
import kotlin.time.InterfaceC36722g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
@InterfaceC36729n
@InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Using AbstractDoubleTimeSource is no longer recommended, use AbstractLongTimeSource instead.")
/* renamed from: kotlin.time.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36710a implements InterfaceC36717d0.c {

    /* renamed from: b */
    @NotNull
    public final DurationUnit f136585b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.a$a */
    public static final class a implements InterfaceC36722g {

        /* renamed from: a */
        public final double f136586a;

        /* renamed from: b */
        @NotNull
        public final AbstractC36710a f136587b;

        /* renamed from: c */
        public final long f136588c;

        public /* synthetic */ a(double d11, AbstractC36710a abstractC36710a, long j11, DefaultConstructorMarker defaultConstructorMarker) {
            this(d11, abstractC36710a, j11);
        }

        @Override // kotlin.time.InterfaceC36715c0
        @NotNull
        /* renamed from: g */
        public InterfaceC36722g mo150582g(long j11) {
            return InterfaceC36722g.a.m150643d(this, j11);
        }

        public a(double d11, AbstractC36710a timeSource, long j11) {
            C35645f0.m144276p(timeSource, "timeSource");
            this.f136586a = d11;
            this.f136587b = timeSource;
            this.f136588c = j11;
        }

        @Override // kotlin.time.InterfaceC36715c0
        /* renamed from: a */
        public long mo150578a() {
            return C36723h.m150661X(C36725j.m150776v(this.f136587b.m150576c() - this.f136586a, this.f136587b.m150575b()), this.f136588c);
        }

        @Override // kotlin.time.InterfaceC36722g
        public boolean equals(@Nullable Object obj) {
            return (obj instanceof a) && C35645f0.m144267g(this.f136587b, ((a) obj).f136587b) && C36723h.m150690q(mo150583l((InterfaceC36722g) obj), C36723h.f136619b.m150733T());
        }

        @Override // kotlin.time.InterfaceC36715c0
        @NotNull
        /* renamed from: f */
        public InterfaceC36722g mo150581f(long j11) {
            return new a(this.f136586a, this.f136587b, C36723h.m150662Y(this.f136588c, j11), null);
        }

        @Override // kotlin.time.InterfaceC36722g
        public int hashCode() {
            return C36723h.m150654O(C36723h.m150662Y(C36725j.m150776v(this.f136586a, this.f136587b.m150575b()), this.f136588c));
        }

        @Override // kotlin.time.InterfaceC36722g
        /* renamed from: l */
        public long mo150583l(@NotNull InterfaceC36722g other) {
            C35645f0.m144276p(other, "other");
            if (other instanceof a) {
                a aVar = (a) other;
                if (C35645f0.m144267g(this.f136587b, aVar.f136587b)) {
                    if (C36723h.m150690q(this.f136588c, aVar.f136588c) && C36723h.m150658U(this.f136588c)) {
                        return C36723h.f136619b.m150733T();
                    }
                    long jM150661X = C36723h.m150661X(this.f136588c, aVar.f136588c);
                    long jM150776v = C36725j.m150776v(this.f136586a - aVar.f136586a, this.f136587b.m150575b());
                    return C36723h.m150690q(jM150776v, C36723h.m150687n0(jM150661X)) ? C36723h.f136619b.m150733T() : C36723h.m150662Y(jM150776v, jM150661X);
                }
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + other);
        }

        @NotNull
        public String toString() {
            return "DoubleTimeMark(" + this.f136586a + C36728m.m150786h(this.f136587b.m150575b()) + " + " + ((Object) C36723h.m150680j0(this.f136588c)) + ", " + this.f136587b + ')';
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

    /* renamed from: c */
    public abstract double m150576c();

    public AbstractC36710a(@NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        this.f136585b = unit;
    }

    @Override // kotlin.time.InterfaceC36717d0
    @NotNull
    /* renamed from: a */
    public InterfaceC36722g mo150574a() {
        return new a(m150576c(), this, C36723h.f136619b.m150733T(), null);
    }

    @NotNull
    /* renamed from: b */
    public final DurationUnit m150575b() {
        return this.f136585b;
    }
}
