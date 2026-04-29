package kotlin.time;

import androidx.collection.C0990a;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.time.C36723h;
import org.easydarwin.util.C38398C;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p836bp.Year;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/Instant\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Instant.kt\nkotlin/time/InstantKt\n+ 4 Duration.kt\nkotlin/time/Duration\n*L\n1#1,864:1\n1#2:865\n803#3,14:866\n786#3,6:880\n803#3,14:886\n786#3,6:900\n786#3,6:907\n548#4:906\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/Instant\n*L\n150#1:866,14\n153#1:880,6\n161#1:886,14\n164#1:900,6\n188#1:907,6\n184#1:906\n*E\n"})
@InterfaceC36729n
@InterfaceC35332b1(version = "2.1")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Instant implements Comparable<Instant>, Serializable {
    private final long epochSeconds;
    private final int nanosecondsOfSecond;

    @NotNull
    public static final C36708a Companion = new C36708a(null);

    @NotNull
    private static final Instant MIN = new Instant(C36737v.f136635c, 0);

    @NotNull
    private static final Instant MAX = new Instant(C36737v.f136636d, Year.MAX_VALUE);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/Instant$Companion\n+ 2 Instant.kt\nkotlin/time/InstantKt\n*L\n1#1,864:1\n786#2,6:865\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/Instant$Companion\n*L\n312#1:865,6\n*E\n"})
    /* renamed from: kotlin.time.Instant$a */
    public static final class C36708a {
        public /* synthetic */ C36708a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: b */
        public final Instant m150565b(long j11, int i11) {
            return m150566c(j11, i11);
        }

        public C36708a() {
        }

        /* renamed from: d */
        public static /* synthetic */ Instant m150563d(C36708a c36708a, long j11, long j12, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j12 = 0;
            }
            return c36708a.m150566c(j11, j12);
        }

        @NotNull
        /* renamed from: a */
        public final Instant m150564a(long j11) {
            long j12 = j11 / 1000;
            if ((j11 ^ 1000) < 0 && j12 * 1000 != j11) {
                j12--;
            }
            long j13 = j11 % 1000;
            return j12 < C36737v.f136635c ? m150570h() : j12 > C36737v.f136636d ? m150569g() : m150565b(j12, (int) ((j13 + (1000 & (((j13 ^ 1000) & ((-j13) | j13)) >> 63))) * 1000000));
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use Clock.System.now() instead", replaceWith = @InterfaceC36765z0(expression = "Clock.System.now()", imports = {"kotlin.time.Clock"}))
        @NotNull
        /* renamed from: i */
        public final Instant m150571i() {
            throw new NotImplementedError(null, 1, null);
        }

        @NotNull
        /* renamed from: j */
        public final Instant m150572j(@NotNull CharSequence input) {
            C35645f0.m144276p(input, "input");
            return C36737v.m150811r(input).toInstant();
        }

        @InterfaceC35332b1(version = "2.2")
        @Nullable
        /* renamed from: k */
        public final Instant m150573k(@NotNull CharSequence input) {
            C35645f0.m144276p(input, "input");
            return C36737v.m150811r(input).mo150820a();
        }

        @NotNull
        /* renamed from: c */
        public final Instant m150566c(long j11, long j12) {
            long j13 = j12 / C38398C.NANOS_PER_SECOND;
            if ((j12 ^ C38398C.NANOS_PER_SECOND) < 0 && j13 * C38398C.NANOS_PER_SECOND != j12) {
                j13--;
            }
            long j14 = j11 + j13;
            if ((j11 ^ j14) < 0 && (j13 ^ j11) >= 0) {
                C36708a c36708a = Instant.Companion;
                if (j11 > 0) {
                    return c36708a.m150569g();
                }
                return c36708a.m150570h();
            }
            if (j14 < C36737v.f136635c) {
                return m150570h();
            }
            if (j14 > C36737v.f136636d) {
                return m150569g();
            }
            long j15 = j12 % C38398C.NANOS_PER_SECOND;
            return new Instant(j14, (int) (j15 + ((((j15 ^ C38398C.NANOS_PER_SECOND) & ((-j15) | j15)) >> 63) & C38398C.NANOS_PER_SECOND)));
        }

        @NotNull
        /* renamed from: g */
        public final Instant m150569g() {
            return Instant.MAX;
        }

        @NotNull
        /* renamed from: h */
        public final Instant m150570h() {
            return Instant.MIN;
        }

        @NotNull
        /* renamed from: e */
        public final Instant m150567e() {
            return m150565b(C36737v.f136634b, 0);
        }

        @NotNull
        /* renamed from: f */
        public final Instant m150568f() {
            return m150565b(C36737v.f136633a, Year.MAX_VALUE);
        }
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Instant other) {
        C35645f0.m144276p(other, "other");
        int iM144281u = C35645f0.m144281u(this.epochSeconds, other.epochSeconds);
        return iM144281u != 0 ? iM144281u : C35645f0.m144280t(this.nanosecondsOfSecond, other.nanosecondsOfSecond);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        return this.epochSeconds == instant.epochSeconds && this.nanosecondsOfSecond == instant.nanosecondsOfSecond;
    }

    public final long getEpochSeconds() {
        return this.epochSeconds;
    }

    public final int getNanosecondsOfSecond() {
        return this.nanosecondsOfSecond;
    }

    public int hashCode() {
        return C0990a.m1535a(this.epochSeconds) + (this.nanosecondsOfSecond * 51);
    }

    /* renamed from: minus-UwyO8pc, reason: not valid java name */
    public final long m170518minusUwyO8pc(@NotNull Instant other) {
        C35645f0.m144276p(other, "other");
        C36723h.a aVar = C36723h.f136619b;
        return C36723h.m150662Y(C36725j.m150778x(this.epochSeconds - other.epochSeconds, DurationUnit.SECONDS), C36725j.m150777w(this.nanosecondsOfSecond - other.nanosecondsOfSecond, DurationUnit.NANOSECONDS));
    }

    public final long toEpochMilliseconds() {
        long j11 = this.epochSeconds;
        long j12 = 1000;
        if (j11 >= 0) {
            if (j11 != 1) {
                if (j11 != 0) {
                    long j13 = j11 * 1000;
                    if (j13 / 1000 != j11) {
                        return Long.MAX_VALUE;
                    }
                    j12 = j13;
                } else {
                    j12 = 0;
                }
            }
            long j14 = this.nanosecondsOfSecond / 1000000;
            long j15 = j12 + j14;
            if ((j12 ^ j15) >= 0 || (j14 ^ j12) < 0) {
                return j15;
            }
            return Long.MAX_VALUE;
        }
        long j16 = j11 + 1;
        if (j16 != 1) {
            if (j16 != 0) {
                long j17 = j16 * 1000;
                if (j17 / 1000 != j16) {
                    return Long.MIN_VALUE;
                }
                j12 = j17;
            } else {
                j12 = 0;
            }
        }
        long j18 = (this.nanosecondsOfSecond / 1000000) - 1000;
        long j19 = j12 + j18;
        if ((j12 ^ j19) >= 0 || (j18 ^ j12) < 0) {
            return j19;
        }
        return Long.MIN_VALUE;
    }

    public Instant(long j11, int i11) {
        this.epochSeconds = j11;
        this.nanosecondsOfSecond = i11;
        if (C36737v.f136635c <= j11 && j11 < 31556889864403200L) {
        } else {
            throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
        }
    }

    private final Object writeReplace() {
        return C36730o.m150788b(this);
    }

    @NotNull
    /* renamed from: minus-LRDsOJo, reason: not valid java name */
    public final Instant m170517minusLRDsOJo(long j11) {
        return m170519plusLRDsOJo(C36723h.m150687n0(j11));
    }

    @NotNull
    /* renamed from: plus-LRDsOJo, reason: not valid java name */
    public final Instant m170519plusLRDsOJo(long j11) {
        long jM150644A = C36723h.m150644A(j11);
        int iM150648G = C36723h.m150648G(j11);
        if (jM150644A == 0 && iM150648G == 0) {
            return this;
        }
        long j12 = this.epochSeconds;
        long j13 = j12 + jM150644A;
        if ((j12 ^ j13) < 0 && (jM150644A ^ j12) >= 0) {
            if (C36723h.m150660W(j11)) {
                return MAX;
            }
            return MIN;
        }
        return Companion.m150565b(j13, this.nanosecondsOfSecond + iM150648G);
    }

    @NotNull
    public String toString() {
        return C36737v.m150803j(this);
    }
}
