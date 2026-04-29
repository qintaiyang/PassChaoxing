package kotlin.time;

import anet.channel.util.ErrorConstant;
import io.noties.markwon.ext.latex.C34207e;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36729n
/* renamed from: kotlin.time.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36721f0 {

    /* renamed from: h */
    @NotNull
    public static final a f136611h = new a(null);

    /* renamed from: a */
    public final int f136612a;

    /* renamed from: b */
    public final int f136613b;

    /* renamed from: c */
    public final int f136614c;

    /* renamed from: d */
    public final int f136615d;

    /* renamed from: e */
    public final int f136616e;

    /* renamed from: f */
    public final int f136617f;

    /* renamed from: g */
    public final int f136618g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.f0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C36721f0 m150639a(@NotNull Instant instant) {
            long j11;
            C35645f0.m144276p(instant, "instant");
            long epochSeconds = instant.getEpochSeconds();
            long j12 = epochSeconds / 86400;
            if ((epochSeconds ^ 86400) < 0 && j12 * 86400 != epochSeconds) {
                j12--;
            }
            long j13 = epochSeconds % 86400;
            int i11 = (int) (j13 + (86400 & (((j13 ^ 86400) & ((-j13) | j13)) >> 63)));
            long j14 = (j12 + C36737v.f136638f) - 60;
            if (j14 < 0) {
                long j15 = C36737v.f136637e;
                long j16 = ((j14 + 1) / j15) - 1;
                j11 = 400 * j16;
                j14 += (-j16) * j15;
            } else {
                j11 = 0;
            }
            long j17 = 400;
            long j18 = ((j17 * j14) + 591) / C36737v.f136637e;
            long j19 = 365;
            long j21 = 4;
            long j22 = 100;
            long j23 = j14 - ((((j19 * j18) + (j18 / j21)) - (j18 / j22)) + (j18 / j17));
            if (j23 < 0) {
                j18--;
                j23 = j14 - ((((j19 * j18) + (j18 / j21)) - (j18 / j22)) + (j18 / j17));
            }
            int i12 = (int) j23;
            int i13 = ((i12 * 5) + 2) / 153;
            int i14 = i11 / 3600;
            int i15 = i11 - (i14 * 3600);
            int i16 = i15 / 60;
            return new C36721f0((int) (j18 + j11 + (i13 / 10)), ((i13 + 2) % 12) + 1, (i12 - (((i13 * 306) + 5) / 10)) + 1, i14, i16, i15 - (i16 * 60), instant.getNanosecondsOfSecond());
        }
    }

    /* renamed from: a */
    public final int m150631a() {
        return this.f136614c;
    }

    /* renamed from: b */
    public final int m150632b() {
        return this.f136615d;
    }

    /* renamed from: c */
    public final int m150633c() {
        return this.f136616e;
    }

    /* renamed from: d */
    public final int m150634d() {
        return this.f136613b;
    }

    /* renamed from: e */
    public final int m150635e() {
        return this.f136618g;
    }

    /* renamed from: f */
    public final int m150636f() {
        return this.f136617f;
    }

    /* renamed from: g */
    public final int m150637g() {
        return this.f136612a;
    }

    /* renamed from: h */
    public final <T> T m150638h(int i11, @NotNull InterfaceC39214p<? super Long, ? super Integer, ? extends T> buildInstant) {
        C35645f0.m144276p(buildInstant, "buildInstant");
        long jM150637g = m150637g();
        long j11 = 365 * jM150637g;
        long jM150634d = (jM150637g >= 0 ? j11 + (((3 + jM150637g) / 4) - ((99 + jM150637g) / 100)) + ((jM150637g + 399) / 400) : j11 - (((jM150637g / (-4)) - (jM150637g / (-100))) + (jM150637g / ErrorConstant.ERROR_CONN_TIME_OUT))) + (((m150634d() * 367) - 362) / 12) + (m150631a() - 1);
        if (m150634d() > 2) {
            jM150634d = !C36737v.m150809p(m150637g()) ? jM150634d - 2 : (-1) + jM150634d;
        }
        return buildInstant.invoke(Long.valueOf((((jM150634d - C36737v.f136638f) * 86400) + (((m150632b() * 3600) + (m150633c() * 60)) + m150636f())) - i11), Integer.valueOf(m150635e()));
    }

    @NotNull
    public String toString() {
        return "UnboundLocalDateTime(" + this.f136612a + '-' + this.f136613b + '-' + this.f136614c + C34207e.f129636e + this.f136615d + ':' + this.f136616e + ':' + this.f136617f + '.' + this.f136618g + ')';
    }

    public C36721f0(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f136612a = i11;
        this.f136613b = i12;
        this.f136614c = i13;
        this.f136615d = i14;
        this.f136616e = i15;
        this.f136617f = i16;
        this.f136618g = i17;
    }
}
