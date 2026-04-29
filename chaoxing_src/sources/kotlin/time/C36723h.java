package kotlin.time;

import androidx.collection.C0990a;
import androidx.exifinterface.media.ExifInterface;
import c50.C3133h;
import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import io.noties.markwon.ext.latex.C34207e;
import j50.InterfaceC35063f;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36680l0;
import kotlinx.coroutines.C37111o1;
import kotlinx.coroutines.channels.BufferedChannelKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38923h;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import q50.InterfaceC39216r;
import q50.InterfaceC39217s;
import v50.C40659d;
import y50.C41571o;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1062:1\n37#1:1063\n37#1:1064\n37#1:1065\n37#1:1066\n37#1:1067\n500#1:1068\n517#1:1076\n170#2,6:1069\n1#3:1075\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n*L\n38#1:1063\n39#1:1064\n274#1:1065\n294#1:1066\n478#1:1067\n727#1:1068\n818#1:1076\n769#1:1069,6\n*E\n"})
@InterfaceC38923h
@InterfaceC35332b1(version = "1.6")
/* renamed from: kotlin.time.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36723h implements Comparable<C36723h> {

    /* renamed from: b */
    @NotNull
    public static final a f136619b = new a(null);

    /* renamed from: c */
    public static final long f136620c = m150681k(0);

    /* renamed from: d */
    public static final long f136621d = C36725j.m150764j(4611686018427387903L);

    /* renamed from: e */
    public static final long f136622e = C36725j.m150764j(-4611686018427387903L);

    /* renamed from: a */
    public final long f136623a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: A */
        public final long m150723A(double d11) {
            return C36725j.m150776v(d11, DurationUnit.MINUTES);
        }

        /* renamed from: B */
        public final long m150724B(int i11) {
            return C36725j.m150777w(i11, DurationUnit.MINUTES);
        }

        /* renamed from: C */
        public final long m150725C(long j11) {
            return C36725j.m150778x(j11, DurationUnit.MINUTES);
        }

        /* renamed from: H */
        public final long m150727H(double d11) {
            return C36725j.m150776v(d11, DurationUnit.NANOSECONDS);
        }

        /* renamed from: I */
        public final long m150728I(int i11) {
            return C36725j.m150777w(i11, DurationUnit.NANOSECONDS);
        }

        /* renamed from: J */
        public final long m150729J(long j11) {
            return C36725j.m150778x(j11, DurationUnit.NANOSECONDS);
        }

        /* renamed from: N */
        public final long m150730N(double d11) {
            return C36725j.m150776v(d11, DurationUnit.SECONDS);
        }

        /* renamed from: O */
        public final long m150731O(int i11) {
            return C36725j.m150777w(i11, DurationUnit.SECONDS);
        }

        /* renamed from: P */
        public final long m150732P(long j11) {
            return C36725j.m150778x(j11, DurationUnit.SECONDS);
        }

        /* renamed from: U */
        public final long m150734U(@NotNull String value) {
            C35645f0.m144276p(value, "value");
            try {
                return C36725j.m150770p(value, false);
            } catch (IllegalArgumentException e11) {
                throw new IllegalArgumentException("Invalid duration string format: '" + value + "'.", e11);
            }
        }

        /* renamed from: V */
        public final long m150735V(@NotNull String value) {
            C35645f0.m144276p(value, "value");
            try {
                return C36725j.m150770p(value, true);
            } catch (IllegalArgumentException e11) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e11);
            }
        }

        @Nullable
        /* renamed from: W */
        public final C36723h m150736W(@NotNull String value) {
            C35645f0.m144276p(value, "value");
            try {
                return C36723h.m150676h(C36725j.m150770p(value, true));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @Nullable
        /* renamed from: X */
        public final C36723h m150737X(@NotNull String value) {
            C35645f0.m144276p(value, "value");
            try {
                return C36723h.m150676h(C36725j.m150770p(value, false));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @InterfaceC36729n
        /* renamed from: a */
        public final double m150738a(double d11, @NotNull DurationUnit sourceUnit, @NotNull DurationUnit targetUnit) {
            C35645f0.m144276p(sourceUnit, "sourceUnit");
            C35645f0.m144276p(targetUnit, "targetUnit");
            return C36727l.m150779a(d11, sourceUnit, targetUnit);
        }

        /* renamed from: b */
        public final long m150739b(double d11) {
            return C36725j.m150776v(d11, DurationUnit.DAYS);
        }

        /* renamed from: c */
        public final long m150740c(int i11) {
            return C36725j.m150777w(i11, DurationUnit.DAYS);
        }

        /* renamed from: d */
        public final long m150741d(long j11) {
            return C36725j.m150778x(j11, DurationUnit.DAYS);
        }

        /* renamed from: h */
        public final long m150742h(double d11) {
            return C36725j.m150776v(d11, DurationUnit.HOURS);
        }

        /* renamed from: i */
        public final long m150743i(int i11) {
            return C36725j.m150777w(i11, DurationUnit.HOURS);
        }

        /* renamed from: j */
        public final long m150744j(long j11) {
            return C36725j.m150778x(j11, DurationUnit.HOURS);
        }

        /* renamed from: o */
        public final long m150746o(double d11) {
            return C36725j.m150776v(d11, DurationUnit.MICROSECONDS);
        }

        /* renamed from: p */
        public final long m150747p(int i11) {
            return C36725j.m150777w(i11, DurationUnit.MICROSECONDS);
        }

        /* renamed from: q */
        public final long m150748q(long j11) {
            return C36725j.m150778x(j11, DurationUnit.MICROSECONDS);
        }

        /* renamed from: u */
        public final long m150749u(double d11) {
            return C36725j.m150776v(d11, DurationUnit.MILLISECONDS);
        }

        /* renamed from: v */
        public final long m150750v(int i11) {
            return C36725j.m150777w(i11, DurationUnit.MILLISECONDS);
        }

        /* renamed from: w */
        public final long m150751w(long j11) {
            return C36725j.m150778x(j11, DurationUnit.MILLISECONDS);
        }

        /* renamed from: G */
        public final long m150726G() {
            return C36723h.f136622e;
        }

        /* renamed from: T */
        public final long m150733T() {
            return C36723h.f136620c;
        }

        /* renamed from: n */
        public final long m150745n() {
            return C36723h.f136621d;
        }

        @InterfaceC35063f
        /* renamed from: D */
        public static /* synthetic */ void m150702D(double d11) {
        }

        @InterfaceC35063f
        /* renamed from: E */
        public static /* synthetic */ void m150703E(int i11) {
        }

        @InterfaceC35063f
        /* renamed from: F */
        public static /* synthetic */ void m150704F(long j11) {
        }

        @InterfaceC35063f
        /* renamed from: K */
        public static /* synthetic */ void m150705K(double d11) {
        }

        @InterfaceC35063f
        /* renamed from: L */
        public static /* synthetic */ void m150706L(int i11) {
        }

        @InterfaceC35063f
        /* renamed from: M */
        public static /* synthetic */ void m150707M(long j11) {
        }

        @InterfaceC35063f
        /* renamed from: Q */
        public static /* synthetic */ void m150708Q(double d11) {
        }

        @InterfaceC35063f
        /* renamed from: R */
        public static /* synthetic */ void m150709R(int i11) {
        }

        @InterfaceC35063f
        /* renamed from: S */
        public static /* synthetic */ void m150710S(long j11) {
        }

        @InterfaceC35063f
        /* renamed from: e */
        public static /* synthetic */ void m150711e(double d11) {
        }

        @InterfaceC35063f
        /* renamed from: f */
        public static /* synthetic */ void m150712f(int i11) {
        }

        @InterfaceC35063f
        /* renamed from: g */
        public static /* synthetic */ void m150713g(long j11) {
        }

        @InterfaceC35063f
        /* renamed from: k */
        public static /* synthetic */ void m150714k(double d11) {
        }

        @InterfaceC35063f
        /* renamed from: l */
        public static /* synthetic */ void m150715l(int i11) {
        }

        @InterfaceC35063f
        /* renamed from: m */
        public static /* synthetic */ void m150716m(long j11) {
        }

        @InterfaceC35063f
        /* renamed from: r */
        public static /* synthetic */ void m150717r(double d11) {
        }

        @InterfaceC35063f
        /* renamed from: s */
        public static /* synthetic */ void m150718s(int i11) {
        }

        @InterfaceC35063f
        /* renamed from: t */
        public static /* synthetic */ void m150719t(long j11) {
        }

        @InterfaceC35063f
        /* renamed from: x */
        public static /* synthetic */ void m150720x(double d11) {
        }

        @InterfaceC35063f
        /* renamed from: y */
        public static /* synthetic */ void m150721y(int i11) {
        }

        @InterfaceC35063f
        /* renamed from: z */
        public static /* synthetic */ void m150722z(long j11) {
        }
    }

    /* renamed from: M */
    public static final int m150652M(long j11) {
        return ((int) j11) & 1;
    }

    /* renamed from: N */
    public static final long m150653N(long j11) {
        return j11 >> 1;
    }

    /* renamed from: R */
    public static final boolean m150656R(long j11) {
        return (((int) j11) & 1) == 1;
    }

    /* renamed from: T */
    public static final boolean m150657T(long j11) {
        return (((int) j11) & 1) == 0;
    }

    /* renamed from: A */
    public static final long m150644A(long j11) {
        return m150678i0(j11, DurationUnit.SECONDS);
    }

    /* renamed from: U */
    public static final boolean m150658U(long j11) {
        return j11 == f136621d || j11 == f136622e;
    }

    /* renamed from: V */
    public static final boolean m150659V(long j11) {
        return j11 < 0;
    }

    /* renamed from: W */
    public static final boolean m150660W(long j11) {
        return j11 > 0;
    }

    /* renamed from: b0 */
    public static final <T> T m150667b0(long j11, @NotNull InterfaceC39214p<? super Long, ? super Integer, ? extends T> action) {
        C35645f0.m144276p(action, "action");
        return action.invoke(Long.valueOf(m150644A(j11)), Integer.valueOf(m150648G(j11)));
    }

    /* renamed from: c0 */
    public static final <T> T m150669c0(long j11, @NotNull InterfaceC39215q<? super Long, ? super Integer, ? super Integer, ? extends T> action) {
        C35645f0.m144276p(action, "action");
        return action.invoke(Long.valueOf(m150698y(j11)), Integer.valueOf(m150650I(j11)), Integer.valueOf(m150648G(j11)));
    }

    /* renamed from: d0 */
    public static final <T> T m150671d0(long j11, @NotNull InterfaceC39216r<? super Long, ? super Integer, ? super Integer, ? super Integer, ? extends T> action) {
        C35645f0.m144276p(action, "action");
        return action.invoke(Long.valueOf(m150695v(j11)), Integer.valueOf(m150646C(j11)), Integer.valueOf(m150650I(j11)), Integer.valueOf(m150648G(j11)));
    }

    /* renamed from: e0 */
    public static final <T> T m150673e0(long j11, @NotNull InterfaceC39217s<? super Long, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> action) {
        C35645f0.m144276p(action, "action");
        return action.invoke(Long.valueOf(m150694u(j11)), Integer.valueOf(m150693t(j11)), Integer.valueOf(m150646C(j11)), Integer.valueOf(m150650I(j11)), Integer.valueOf(m150648G(j11)));
    }

    /* renamed from: f0 */
    public static final double m150674f0(long j11, @NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        if (j11 == f136621d) {
            return Double.POSITIVE_INFINITY;
        }
        if (j11 == f136622e) {
            return Double.NEGATIVE_INFINITY;
        }
        return C36727l.m150779a(m150653N(j11), m150651L(j11), unit);
    }

    /* renamed from: g0 */
    public static final int m150675g0(long j11, @NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        return (int) C41577u.m168278K(m150678i0(j11, unit), -2147483648L, 2147483647L);
    }

    /* renamed from: h */
    public static final /* synthetic */ C36723h m150676h(long j11) {
        return new C36723h(j11);
    }

    @NotNull
    /* renamed from: h0 */
    public static final String m150677h0(long j11) {
        StringBuilder sb2 = new StringBuilder();
        if (m150659V(j11)) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jM150691r = m150691r(j11);
        long jM150695v = m150695v(jM150691r);
        int iM150646C = m150646C(jM150691r);
        int iM150650I = m150650I(jM150691r);
        int iM150648G = m150648G(jM150691r);
        long j12 = m150658U(j11) ? 9999999999999L : jM150695v;
        boolean z11 = false;
        boolean z12 = j12 != 0;
        boolean z13 = (iM150650I == 0 && iM150648G == 0) ? false : true;
        if (iM150646C != 0 || (z13 && z12)) {
            z11 = true;
        }
        if (z12) {
            sb2.append(j12);
            sb2.append('H');
        }
        if (z11) {
            sb2.append(iM150646C);
            sb2.append('M');
        }
        if (z13 || (!z12 && !z11)) {
            m150672e(j11, sb2, iM150650I, iM150648G, 9, ExifInterface.LATITUDE_SOUTH, true);
        }
        return sb2.toString();
    }

    /* renamed from: i0 */
    public static final long m150678i0(long j11, @NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        if (j11 == f136621d) {
            return Long.MAX_VALUE;
        }
        if (j11 == f136622e) {
            return Long.MIN_VALUE;
        }
        return C36727l.m150780b(m150653N(j11), m150651L(j11), unit);
    }

    /* renamed from: j */
    public static int m150679j(long j11, long j12) {
        long j13 = j11 ^ j12;
        if (j13 < 0 || (((int) j13) & 1) == 0) {
            return C35645f0.m144281u(j11, j12);
        }
        int i11 = (((int) j11) & 1) - (((int) j12) & 1);
        return m150659V(j11) ? -i11 : i11;
    }

    @NotNull
    /* renamed from: j0 */
    public static String m150680j0(long j11) {
        if (j11 == 0) {
            return "0s";
        }
        if (j11 == f136621d) {
            return "Infinity";
        }
        if (j11 == f136622e) {
            return "-Infinity";
        }
        boolean zM150659V = m150659V(j11);
        StringBuilder sb2 = new StringBuilder();
        if (zM150659V) {
            sb2.append('-');
        }
        long jM150691r = m150691r(j11);
        long jM150694u = m150694u(jM150691r);
        int iM150693t = m150693t(jM150691r);
        int iM150646C = m150646C(jM150691r);
        int iM150650I = m150650I(jM150691r);
        int iM150648G = m150648G(jM150691r);
        int i11 = 0;
        boolean z11 = jM150694u != 0;
        boolean z12 = iM150693t != 0;
        boolean z13 = iM150646C != 0;
        boolean z14 = (iM150650I == 0 && iM150648G == 0) ? false : true;
        if (z11) {
            sb2.append(jM150694u);
            sb2.append('d');
            i11 = 1;
        }
        if (z12 || (z11 && (z13 || z14))) {
            int i12 = i11 + 1;
            if (i11 > 0) {
                sb2.append(C34207e.f129636e);
            }
            sb2.append(iM150693t);
            sb2.append('h');
            i11 = i12;
        }
        if (z13 || (z14 && (z12 || z11))) {
            int i13 = i11 + 1;
            if (i11 > 0) {
                sb2.append(C34207e.f129636e);
            }
            sb2.append(iM150646C);
            sb2.append('m');
            i11 = i13;
        }
        if (z14) {
            int i14 = i11 + 1;
            if (i11 > 0) {
                sb2.append(C34207e.f129636e);
            }
            if (iM150650I != 0 || z11 || z12 || z13) {
                m150672e(j11, sb2, iM150650I, iM150648G, 9, "s", false);
            } else if (iM150648G >= 1000000) {
                m150672e(j11, sb2, iM150648G / 1000000, iM150648G % 1000000, 6, NBSSpanMetricUnit.Millisecond, false);
            } else if (iM150648G >= 1000) {
                m150672e(j11, sb2, iM150648G / 1000, iM150648G % 1000, 3, "us", false);
            } else {
                sb2.append(iM150648G);
                sb2.append(NotificationStyle.NOTIFICATION_STYLE);
            }
            i11 = i14;
        }
        if (zM150659V && i11 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    @NotNull
    /* renamed from: k0 */
    public static final String m150682k0(long j11, @NotNull DurationUnit unit, int i11) {
        C35645f0.m144276p(unit, "unit");
        if (i11 < 0) {
            throw new IllegalArgumentException(("decimals must be not negative, but was " + i11).toString());
        }
        double dM150674f0 = m150674f0(j11, unit);
        if (Double.isInfinite(dM150674f0)) {
            return String.valueOf(dM150674f0);
        }
        return C36724i.m150753b(dM150674f0, C41577u.m168251B(i11, 12)) + C36728m.m150786h(unit);
    }

    /* renamed from: l0 */
    public static /* synthetic */ String m150683l0(long j11, DurationUnit durationUnit, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m150682k0(j11, durationUnit, i11);
    }

    /* renamed from: m0 */
    public static final long m150685m0(long j11, @NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        DurationUnit durationUnitM150651L = m150651L(j11);
        if (unit.compareTo(durationUnitM150651L) <= 0 || m150658U(j11)) {
            return j11;
        }
        return C36725j.m150778x(m150653N(j11) - (m150653N(j11) % C36727l.m150780b(1L, unit, durationUnitM150651L)), durationUnitM150651L);
    }

    /* renamed from: o */
    public static final long m150688o(long j11, int i11) {
        if (i11 == 0) {
            if (m150660W(j11)) {
                return f136621d;
            }
            if (m150659V(j11)) {
                return f136622e;
            }
            throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
        }
        if (m150657T(j11)) {
            return C36725j.m150766l(m150653N(j11) / i11);
        }
        if (m150658U(j11)) {
            return m150665a0(j11, C40659d.m165457U(i11));
        }
        long j12 = i11;
        long jM150653N = m150653N(j11) / j12;
        if (-4611686018426L > jM150653N || jM150653N >= 4611686018427L) {
            return C36725j.m150764j(jM150653N);
        }
        return C36725j.m150766l(C36725j.m150768n(jM150653N) + (C36725j.m150768n(m150653N(j11) - (jM150653N * j12)) / j12));
    }

    /* renamed from: p */
    public static boolean m150689p(long j11, Object obj) {
        return (obj instanceof C36723h) && j11 == ((C36723h) obj).m150701o0();
    }

    /* renamed from: q */
    public static final boolean m150690q(long j11, long j12) {
        return j11 == j12;
    }

    /* renamed from: u */
    public static final long m150694u(long j11) {
        return m150678i0(j11, DurationUnit.DAYS);
    }

    /* renamed from: v */
    public static final long m150695v(long j11) {
        return m150678i0(j11, DurationUnit.HOURS);
    }

    /* renamed from: w */
    public static final long m150696w(long j11) {
        return m150678i0(j11, DurationUnit.MICROSECONDS);
    }

    /* renamed from: y */
    public static final long m150698y(long j11) {
        return m150678i0(j11, DurationUnit.MINUTES);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C36723h c36723h) {
        return m150700i(c36723h.m150701o0());
    }

    public boolean equals(Object obj) {
        return m150689p(this.f136623a, obj);
    }

    public int hashCode() {
        return m150654O(this.f136623a);
    }

    /* renamed from: i */
    public int m150700i(long j11) {
        return m150679j(this.f136623a, j11);
    }

    /* renamed from: o0 */
    public final /* synthetic */ long m150701o0() {
        return this.f136623a;
    }

    @NotNull
    public String toString() {
        return m150680j0(this.f136623a);
    }

    public /* synthetic */ C36723h(long j11) {
        this.f136623a = j11;
    }

    /* renamed from: C */
    public static final int m150646C(long j11) {
        if (m150658U(j11)) {
            return 0;
        }
        return (int) (m150698y(j11) % 60);
    }

    /* renamed from: G */
    public static final int m150648G(long j11) {
        long jM150653N;
        if (m150658U(j11)) {
            return 0;
        }
        if (m150656R(j11)) {
            jM150653N = C36725j.m150768n(m150653N(j11) % 1000);
        } else {
            jM150653N = m150653N(j11) % 1000000000;
        }
        return (int) jM150653N;
    }

    /* renamed from: I */
    public static final int m150650I(long j11) {
        if (m150658U(j11)) {
            return 0;
        }
        return (int) (m150644A(j11) % 60);
    }

    /* renamed from: L */
    public static final DurationUnit m150651L(long j11) {
        if (m150657T(j11)) {
            return DurationUnit.NANOSECONDS;
        }
        return DurationUnit.MILLISECONDS;
    }

    /* renamed from: O */
    public static int m150654O(long j11) {
        return C0990a.m1535a(j11);
    }

    /* renamed from: P */
    public static final boolean m150655P(long j11) {
        return !m150658U(j11);
    }

    /* renamed from: X */
    public static final long m150661X(long j11, long j12) {
        return m150662Y(j11, m150687n0(j12));
    }

    /* renamed from: Y */
    public static final long m150662Y(long j11, long j12) {
        if (m150658U(j11)) {
            if (!m150655P(j12) && (j12 ^ j11) < 0) {
                throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
            }
            return j11;
        }
        if (m150658U(j12)) {
            return j12;
        }
        if ((((int) j11) & 1) == (((int) j12) & 1)) {
            long jM150653N = m150653N(j11) + m150653N(j12);
            return m150657T(j11) ? C36725j.m150767m(jM150653N) : C36725j.m150765k(jM150653N);
        }
        if (m150656R(j11)) {
            return m150670d(j11, m150653N(j11), m150653N(j12));
        }
        return m150670d(j11, m150653N(j12), m150653N(j11));
    }

    /* renamed from: Z */
    public static final long m150663Z(long j11, double d11) {
        int iM165438K0 = C40659d.m165438K0(d11);
        if (iM165438K0 == d11) {
            return m150665a0(j11, iM165438K0);
        }
        DurationUnit durationUnitM150651L = m150651L(j11);
        return C36725j.m150776v(m150674f0(j11, durationUnitM150651L) * d11, durationUnitM150651L);
    }

    /* renamed from: a0 */
    public static final long m150665a0(long j11, int i11) {
        if (m150658U(j11)) {
            if (i11 != 0) {
                if (i11 > 0) {
                    return j11;
                }
                return m150687n0(j11);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i11 == 0) {
            return f136620c;
        }
        long jM150653N = m150653N(j11);
        long j12 = i11;
        long j13 = jM150653N * j12;
        if (m150657T(j11)) {
            if (-2147483647L <= jM150653N && jM150653N < 2147483648L) {
                return C36725j.m150766l(j13);
            }
            if (j13 / j12 == jM150653N) {
                return C36725j.m150767m(j13);
            }
            long jM150769o = C36725j.m150769o(jM150653N);
            long j14 = jM150769o * j12;
            long jM150769o2 = C36725j.m150769o((jM150653N - C36725j.m150768n(jM150769o)) * j12) + j14;
            if (j14 / j12 == jM150769o && (jM150769o2 ^ j14) >= 0) {
                return C36725j.m150764j(C41577u.m168281L(jM150769o2, new C41571o(-4611686018427387903L, 4611686018427387903L)));
            }
            if (C40659d.m165459V(jM150653N) * C40659d.m165457U(i11) > 0) {
                return f136621d;
            }
            return f136622e;
        }
        if (j13 / j12 == jM150653N) {
            return C36725j.m150764j(C41577u.m168281L(j13, new C41571o(-4611686018427387903L, 4611686018427387903L)));
        }
        if (C40659d.m165459V(jM150653N) * C40659d.m165457U(i11) > 0) {
            return f136621d;
        }
        return f136622e;
    }

    /* renamed from: d */
    public static final long m150670d(long j11, long j12, long j13) {
        long jM150769o = C36725j.m150769o(j13);
        long j14 = j12 + jM150769o;
        if (-4611686018426L > j14 || j14 >= 4611686018427L) {
            return C36725j.m150764j(C41577u.m168278K(j14, -4611686018427387903L, 4611686018427387903L));
        }
        return C36725j.m150766l(C36725j.m150768n(j14) + (j13 - C36725j.m150768n(jM150769o)));
    }

    /* renamed from: e */
    public static final void m150672e(long j11, StringBuilder sb2, int i11, int i12, int i13, String str, boolean z11) {
        sb2.append(i11);
        if (i12 != 0) {
            sb2.append('.');
            String strM150206m4 = C36680l0.m150206m4(String.valueOf(i12), i13, '0');
            int i14 = -1;
            int length = strM150206m4.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i15 = length - 1;
                    if (strM150206m4.charAt(length) != '0') {
                        i14 = length;
                        break;
                    } else if (i15 < 0) {
                        break;
                    } else {
                        length = i15;
                    }
                }
            }
            int i16 = i14 + 1;
            if (!z11 && i16 < 3) {
                sb2.append((CharSequence) strM150206m4, 0, i16);
                C35645f0.m144275o(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strM150206m4, 0, ((i14 + 3) / 3) * 3);
                C35645f0.m144275o(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    /* renamed from: k */
    public static long m150681k(long j11) {
        if (C36724i.m150754c()) {
            if (m150657T(j11)) {
                long jM150653N = m150653N(j11);
                if (-4611686018426999999L <= jM150653N && jM150653N < 4611686018427000000L) {
                    return j11;
                }
                throw new AssertionError(m150653N(j11) + " ns is out of nanoseconds range");
            }
            long jM150653N2 = m150653N(j11);
            if (-4611686018427387903L <= jM150653N2 && jM150653N2 < BufferedChannelKt.f136748H) {
                long jM150653N3 = m150653N(j11);
                if (-4611686018426L > jM150653N3 || jM150653N3 >= 4611686018427L) {
                    return j11;
                }
                throw new AssertionError(m150653N(j11) + " ms is denormalized");
            }
            throw new AssertionError(m150653N(j11) + " ms is out of milliseconds range");
        }
        return j11;
    }

    /* renamed from: m */
    public static final double m150684m(long j11, long j12) {
        DurationUnit durationUnit = (DurationUnit) C3133h.m5214X(m150651L(j11), m150651L(j12));
        return m150674f0(j11, durationUnit) / m150674f0(j12, durationUnit);
    }

    /* renamed from: n */
    public static final long m150686n(long j11, double d11) {
        int iM165438K0 = C40659d.m165438K0(d11);
        if (iM165438K0 == d11 && iM165438K0 != 0) {
            return m150688o(j11, iM165438K0);
        }
        DurationUnit durationUnitM150651L = m150651L(j11);
        return C36725j.m150776v(m150674f0(j11, durationUnitM150651L) / d11, durationUnitM150651L);
    }

    /* renamed from: n0 */
    public static final long m150687n0(long j11) {
        return C36725j.m150763i(-m150653N(j11), ((int) j11) & 1);
    }

    /* renamed from: r */
    public static final long m150691r(long j11) {
        if (m150659V(j11)) {
            return m150687n0(j11);
        }
        return j11;
    }

    /* renamed from: t */
    public static final int m150693t(long j11) {
        if (m150658U(j11)) {
            return 0;
        }
        return (int) (m150695v(j11) % 24);
    }

    /* renamed from: x */
    public static final long m150697x(long j11) {
        if (m150656R(j11) && m150655P(j11)) {
            return m150653N(j11);
        }
        return m150678i0(j11, DurationUnit.MILLISECONDS);
    }

    /* renamed from: z */
    public static final long m150699z(long j11) {
        long jM150653N = m150653N(j11);
        if (m150657T(j11)) {
            return jM150653N;
        }
        if (jM150653N > C37111o1.f137303f) {
            return Long.MAX_VALUE;
        }
        if (jM150653N >= -9223372036854L) {
            return C36725j.m150768n(jM150653N);
        }
        return Long.MIN_VALUE;
    }

    @InterfaceC36762y0
    /* renamed from: B */
    public static /* synthetic */ void m150645B() {
    }

    @InterfaceC36762y0
    /* renamed from: F */
    public static /* synthetic */ void m150647F() {
    }

    @InterfaceC36762y0
    /* renamed from: H */
    public static /* synthetic */ void m150649H() {
    }

    @InterfaceC36762y0
    /* renamed from: s */
    public static /* synthetic */ void m150692s() {
    }
}
