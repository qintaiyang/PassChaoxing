package y50;

import j50.InterfaceC35063f;
import java.util.NoSuchElementException;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.random.C35718d;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import y50.C41554a;
import y50.C41566j;
import y50.C41569m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_Ranges.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Ranges.kt\nkotlin/ranges/RangesKt___RangesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1572:1\n1#2:1573\n*E\n"})
/* renamed from: y50.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41577u extends C41576t {
    @NotNull
    /* renamed from: R1 */
    public static final C41558c m168301R1(char c11, char c12) {
        return C35645f0.m144280t(c12, 0) <= 0 ? C41558c.f150965e.m168139a() : new C41558c(c11, (char) (c12 - 1));
    }

    /* renamed from: A */
    public static final float m168248A(float f11, float f12) {
        return f11 > f12 ? f12 : f11;
    }

    @InterfaceC35332b1(version = "1.7")
    @Nullable
    /* renamed from: A0 */
    public static final Integer m168249A0(@NotNull C41566j c41566j) {
        C35645f0.m144276p(c41566j, "<this>");
        if (c41566j.isEmpty()) {
            return null;
        }
        return Integer.valueOf(c41566j.m168203d());
    }

    @NotNull
    /* renamed from: A1 */
    public static final C41554a m168250A1(@NotNull C41554a c41554a, int i11) {
        C35645f0.m144276p(c41554a, "<this>");
        C41576t.m168239a(i11 > 0, Integer.valueOf(i11));
        C41554a.a aVar = C41554a.f150955d;
        char cM168119d = c41554a.m168119d();
        char cM168120h = c41554a.m168120h();
        if (c41554a.m168121i() <= 0) {
            i11 = -i11;
        }
        return aVar.m168123a(cM168119d, cM168120h, i11);
    }

    /* renamed from: B */
    public static int m168251B(int i11, int i12) {
        return i11 > i12 ? i12 : i11;
    }

    @InterfaceC35332b1(version = "1.7")
    @Nullable
    /* renamed from: B0 */
    public static final Long m168252B0(@NotNull C41569m c41569m) {
        C35645f0.m144276p(c41569m, "<this>");
        if (c41569m.isEmpty()) {
            return null;
        }
        return Long.valueOf(c41569m.m168216d());
    }

    @NotNull
    /* renamed from: B1 */
    public static C41566j m168253B1(@NotNull C41566j c41566j, int i11) {
        C35645f0.m144276p(c41566j, "<this>");
        C41576t.m168239a(i11 > 0, Integer.valueOf(i11));
        C41566j.a aVar = C41566j.f150975d;
        int iM168203d = c41566j.m168203d();
        int iM168204h = c41566j.m168204h();
        if (c41566j.m168205i() <= 0) {
            i11 = -i11;
        }
        return aVar.m168207a(iM168203d, iM168204h, i11);
    }

    /* renamed from: C */
    public static long m168254C(long j11, long j12) {
        return j11 > j12 ? j12 : j11;
    }

    @InterfaceC38925j(name = "floatRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: C0 */
    public static final /* synthetic */ boolean m168255C0(InterfaceC41563g interfaceC41563g, byte b11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Float.valueOf(b11));
    }

    @NotNull
    /* renamed from: C1 */
    public static final C41569m m168256C1(@NotNull C41569m c41569m, long j11) {
        C35645f0.m144276p(c41569m, "<this>");
        C41576t.m168239a(j11 > 0, Long.valueOf(j11));
        C41569m.a aVar = C41569m.f150985d;
        long jM168216d = c41569m.m168216d();
        long jM168217h = c41569m.m168217h();
        if (c41569m.m168218i() <= 0) {
            j11 = -j11;
        }
        return aVar.m168220a(jM168216d, jM168217h, j11);
    }

    @NotNull
    /* renamed from: D */
    public static final <T extends Comparable<? super T>> T m168257D(@NotNull T t11, @NotNull T maximumValue) {
        C35645f0.m144276p(t11, "<this>");
        C35645f0.m144276p(maximumValue, "maximumValue");
        return t11.compareTo(maximumValue) > 0 ? maximumValue : t11;
    }

    @InterfaceC38925j(name = "floatRangeContains")
    /* renamed from: D0 */
    public static final boolean m168258D0(@NotNull InterfaceC41563g<Float> interfaceC41563g, double d11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Float.valueOf((float) d11));
    }

    @Nullable
    /* renamed from: D1 */
    public static final Byte m168259D1(double d11) {
        if (-128.0d > d11 || d11 > 127.0d) {
            return null;
        }
        return Byte.valueOf((byte) d11);
    }

    /* renamed from: E */
    public static final short m168260E(short s11, short s12) {
        return s11 > s12 ? s12 : s11;
    }

    @InterfaceC38925j(name = "floatRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: E0 */
    public static final /* synthetic */ boolean m168261E0(InterfaceC41563g interfaceC41563g, int i11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Float.valueOf(i11));
    }

    @Nullable
    /* renamed from: E1 */
    public static final Byte m168262E1(float f11) {
        if (-128.0f > f11 || f11 > 127.0f) {
            return null;
        }
        return Byte.valueOf((byte) f11);
    }

    /* renamed from: F */
    public static final byte m168263F(byte b11, byte b12, byte b13) {
        if (b12 <= b13) {
            return b11 < b12 ? b12 : b11 > b13 ? b13 : b11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) b13) + " is less than minimum " + ((int) b12) + '.');
    }

    @InterfaceC38925j(name = "floatRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: F0 */
    public static final /* synthetic */ boolean m168264F0(InterfaceC41563g interfaceC41563g, long j11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Float.valueOf(j11));
    }

    @Nullable
    /* renamed from: F1 */
    public static final Byte m168265F1(int i11) {
        if (-128 > i11 || i11 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) i11);
    }

    /* renamed from: G */
    public static final double m168266G(double d11, double d12, double d13) {
        if (d12 <= d13) {
            return d11 < d12 ? d12 : d11 > d13 ? d13 : d11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d13 + " is less than minimum " + d12 + '.');
    }

    @InterfaceC38925j(name = "floatRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: G0 */
    public static final /* synthetic */ boolean m168267G0(InterfaceC41563g interfaceC41563g, short s11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Float.valueOf(s11));
    }

    @Nullable
    /* renamed from: G1 */
    public static final Byte m168268G1(long j11) {
        if (-128 > j11 || j11 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) j11);
    }

    /* renamed from: H */
    public static final float m168269H(float f11, float f12, float f13) {
        if (f12 <= f13) {
            return f11 < f12 ? f12 : f11 > f13 ? f13 : f11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f13 + " is less than minimum " + f12 + '.');
    }

    @InterfaceC38925j(name = "intRangeContains")
    /* renamed from: H0 */
    public static final boolean m168270H0(@NotNull InterfaceC41563g<Integer> interfaceC41563g, byte b11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Integer.valueOf(b11));
    }

    @Nullable
    /* renamed from: H1 */
    public static final Byte m168271H1(short s11) {
        if (-128 > s11 || s11 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) s11);
    }

    /* renamed from: I */
    public static int m168272I(int i11, int i12, int i13) {
        if (i12 <= i13) {
            return i11 < i12 ? i12 : i11 > i13 ? i13 : i11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i13 + " is less than minimum " + i12 + '.');
    }

    @InterfaceC38925j(name = "intRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: I0 */
    public static final /* synthetic */ boolean m168273I0(InterfaceC41563g interfaceC41563g, double d11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Integer numM168274I1 = m168274I1(d11);
        if (numM168274I1 != null) {
            return interfaceC41563g.contains(numM168274I1);
        }
        return false;
    }

    @Nullable
    /* renamed from: I1 */
    public static final Integer m168274I1(double d11) {
        if (-2.147483648E9d > d11 || d11 > 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) d11);
    }

    /* renamed from: J */
    public static final int m168275J(int i11, @NotNull InterfaceC41563g<Integer> range) {
        C35645f0.m144276p(range, "range");
        if (range instanceof InterfaceC41562f) {
            return ((Number) m168287N(Integer.valueOf(i11), (InterfaceC41562f) range)).intValue();
        }
        if (!range.isEmpty()) {
            return i11 < ((Number) range.getStart()).intValue() ? ((Number) range.getStart()).intValue() : i11 > ((Number) range.getEndInclusive()).intValue() ? ((Number) range.getEndInclusive()).intValue() : i11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @InterfaceC38925j(name = "intRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: J0 */
    public static final /* synthetic */ boolean m168276J0(InterfaceC41563g interfaceC41563g, float f11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Integer numM168277J1 = m168277J1(f11);
        if (numM168277J1 != null) {
            return interfaceC41563g.contains(numM168277J1);
        }
        return false;
    }

    @Nullable
    /* renamed from: J1 */
    public static final Integer m168277J1(float f11) {
        if (-2.1474836E9f > f11 || f11 > 2.1474836E9f) {
            return null;
        }
        return Integer.valueOf((int) f11);
    }

    /* renamed from: K */
    public static long m168278K(long j11, long j12, long j13) {
        if (j12 <= j13) {
            return j11 < j12 ? j12 : j11 > j13 ? j13 : j11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j13 + " is less than minimum " + j12 + '.');
    }

    @InterfaceC38925j(name = "intRangeContains")
    /* renamed from: K0 */
    public static final boolean m168279K0(@NotNull InterfaceC41563g<Integer> interfaceC41563g, long j11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Integer numM168280K1 = m168280K1(j11);
        if (numM168280K1 != null) {
            return interfaceC41563g.contains(numM168280K1);
        }
        return false;
    }

    /* renamed from: L */
    public static long m168281L(long j11, @NotNull InterfaceC41563g<Long> range) {
        C35645f0.m144276p(range, "range");
        if (range instanceof InterfaceC41562f) {
            return ((Number) m168287N(Long.valueOf(j11), (InterfaceC41562f) range)).longValue();
        }
        if (!range.isEmpty()) {
            return j11 < ((Number) range.getStart()).longValue() ? ((Number) range.getStart()).longValue() : j11 > ((Number) range.getEndInclusive()).longValue() ? ((Number) range.getEndInclusive()).longValue() : j11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @InterfaceC38925j(name = "intRangeContains")
    /* renamed from: L0 */
    public static final boolean m168282L0(@NotNull InterfaceC41563g<Integer> interfaceC41563g, short s11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Integer.valueOf(s11));
    }

    @Nullable
    /* renamed from: L1 */
    public static final Long m168283L1(double d11) {
        if (-9.223372036854776E18d > d11 || d11 > 9.223372036854776E18d) {
            return null;
        }
        return Long.valueOf((long) d11);
    }

    @NotNull
    /* renamed from: M */
    public static final <T extends Comparable<? super T>> T m168284M(@NotNull T t11, @Nullable T t12, @Nullable T t13) {
        C35645f0.m144276p(t11, "<this>");
        if (t12 == null || t13 == null) {
            if (t12 != null && t11.compareTo(t12) < 0) {
                return t12;
            }
            if (t13 != null && t11.compareTo(t13) > 0) {
                return t13;
            }
        } else {
            if (t12.compareTo(t13) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t13 + " is less than minimum " + t12 + '.');
            }
            if (t11.compareTo(t12) < 0) {
                return t12;
            }
            if (t11.compareTo(t13) > 0) {
                return t13;
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "intRangeContains")
    /* renamed from: M0 */
    public static final boolean m168285M0(@NotNull InterfaceC41574r<Integer> interfaceC41574r, byte b11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        return interfaceC41574r.contains(Integer.valueOf(b11));
    }

    @Nullable
    /* renamed from: M1 */
    public static final Long m168286M1(float f11) {
        if (-9.223372E18f > f11 || f11 > 9.223372E18f) {
            return null;
        }
        return Long.valueOf((long) f11);
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: N */
    public static final <T extends Comparable<? super T>> T m168287N(@NotNull T t11, @NotNull InterfaceC41562f<T> range) {
        C35645f0.m144276p(t11, "<this>");
        C35645f0.m144276p(range, "range");
        if (!range.isEmpty()) {
            return (!range.mo168190a(t11, range.getStart()) || range.mo168190a(range.getStart(), t11)) ? (!range.mo168190a(range.getEndInclusive(), t11) || range.mo168190a(t11, range.getEndInclusive())) ? t11 : range.getEndInclusive() : range.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "intRangeContains")
    /* renamed from: N0 */
    public static final boolean m168288N0(@NotNull InterfaceC41574r<Integer> interfaceC41574r, long j11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        Integer numM168280K1 = m168280K1(j11);
        if (numM168280K1 != null) {
            return interfaceC41574r.contains(numM168280K1);
        }
        return false;
    }

    @Nullable
    /* renamed from: N1 */
    public static final Short m168289N1(double d11) {
        if (-32768.0d > d11 || d11 > 32767.0d) {
            return null;
        }
        return Short.valueOf((short) d11);
    }

    @NotNull
    /* renamed from: O */
    public static final <T extends Comparable<? super T>> T m168290O(@NotNull T t11, @NotNull InterfaceC41563g<T> range) {
        C35645f0.m144276p(t11, "<this>");
        C35645f0.m144276p(range, "range");
        if (range instanceof InterfaceC41562f) {
            return (T) m168287N(t11, (InterfaceC41562f) range);
        }
        if (!range.isEmpty()) {
            return t11.compareTo(range.getStart()) < 0 ? (T) range.getStart() : t11.compareTo(range.getEndInclusive()) > 0 ? (T) range.getEndInclusive() : t11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "intRangeContains")
    /* renamed from: O0 */
    public static final boolean m168291O0(@NotNull InterfaceC41574r<Integer> interfaceC41574r, short s11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        return interfaceC41574r.contains(Integer.valueOf(s11));
    }

    @Nullable
    /* renamed from: O1 */
    public static final Short m168292O1(float f11) {
        if (-32768.0f > f11 || f11 > 32767.0f) {
            return null;
        }
        return Short.valueOf((short) f11);
    }

    /* renamed from: P */
    public static final short m168293P(short s11, short s12, short s13) {
        if (s12 <= s13) {
            return s11 < s12 ? s12 : s11 > s13 ? s13 : s11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) s13) + " is less than minimum " + ((int) s12) + '.');
    }

    @InterfaceC35332b1(version = "1.7")
    /* renamed from: P0 */
    public static final char m168294P0(@NotNull C41554a c41554a) {
        C35645f0.m144276p(c41554a, "<this>");
        if (!c41554a.isEmpty()) {
            return c41554a.m168120h();
        }
        throw new NoSuchElementException("Progression " + c41554a + " is empty.");
    }

    @Nullable
    /* renamed from: P1 */
    public static final Short m168295P1(int i11) {
        if (-32768 > i11 || i11 >= 32768) {
            return null;
        }
        return Short.valueOf((short) i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: Q */
    public static final boolean m168296Q(C41558c c41558c, Character ch2) {
        C35645f0.m144276p(c41558c, "<this>");
        return ch2 != null && c41558c.m168135m(ch2.charValue());
    }

    @InterfaceC35332b1(version = "1.7")
    /* renamed from: Q0 */
    public static final int m168297Q0(@NotNull C41566j c41566j) {
        C35645f0.m144276p(c41566j, "<this>");
        if (!c41566j.isEmpty()) {
            return c41566j.m168204h();
        }
        throw new NoSuchElementException("Progression " + c41566j + " is empty.");
    }

    @Nullable
    /* renamed from: Q1 */
    public static final Short m168298Q1(long j11) {
        if (-32768 > j11 || j11 >= 32768) {
            return null;
        }
        return Short.valueOf((short) j11);
    }

    @InterfaceC35063f
    /* renamed from: R */
    public static final boolean m168299R(C41568l c41568l, byte b11) {
        C35645f0.m144276p(c41568l, "<this>");
        return m168270H0(c41568l, b11);
    }

    @InterfaceC35332b1(version = "1.7")
    /* renamed from: R0 */
    public static final long m168300R0(@NotNull C41569m c41569m) {
        C35645f0.m144276p(c41569m, "<this>");
        if (!c41569m.isEmpty()) {
            return c41569m.m168217h();
        }
        throw new NoSuchElementException("Progression " + c41569m + " is empty.");
    }

    @InterfaceC35063f
    /* renamed from: S */
    public static final boolean m168302S(C41568l c41568l, long j11) {
        C35645f0.m144276p(c41568l, "<this>");
        return m168279K0(c41568l, j11);
    }

    @InterfaceC35332b1(version = "1.7")
    @Nullable
    /* renamed from: S0 */
    public static final Character m168303S0(@NotNull C41554a c41554a) {
        C35645f0.m144276p(c41554a, "<this>");
        if (c41554a.isEmpty()) {
            return null;
        }
        return Character.valueOf(c41554a.m168120h());
    }

    @NotNull
    /* renamed from: S1 */
    public static final C41568l m168304S1(byte b11, byte b12) {
        return new C41568l(b11, b12 - 1);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: T */
    public static final boolean m168305T(C41568l c41568l, Integer num) {
        C35645f0.m144276p(c41568l, "<this>");
        return num != null && c41568l.m168211m(num.intValue());
    }

    @InterfaceC35332b1(version = "1.7")
    @Nullable
    /* renamed from: T0 */
    public static final Integer m168306T0(@NotNull C41566j c41566j) {
        C35645f0.m144276p(c41566j, "<this>");
        if (c41566j.isEmpty()) {
            return null;
        }
        return Integer.valueOf(c41566j.m168204h());
    }

    @NotNull
    /* renamed from: T1 */
    public static final C41568l m168307T1(byte b11, int i11) {
        return i11 <= Integer.MIN_VALUE ? C41568l.f150983e.m168215a() : new C41568l(b11, i11 - 1);
    }

    @InterfaceC35063f
    /* renamed from: U */
    public static final boolean m168308U(C41568l c41568l, short s11) {
        C35645f0.m144276p(c41568l, "<this>");
        return m168282L0(c41568l, s11);
    }

    @InterfaceC35332b1(version = "1.7")
    @Nullable
    /* renamed from: U0 */
    public static final Long m168309U0(@NotNull C41569m c41569m) {
        C35645f0.m144276p(c41569m, "<this>");
        if (c41569m.isEmpty()) {
            return null;
        }
        return Long.valueOf(c41569m.m168217h());
    }

    @NotNull
    /* renamed from: U1 */
    public static final C41568l m168310U1(byte b11, short s11) {
        return new C41568l(b11, s11 - 1);
    }

    @InterfaceC35063f
    /* renamed from: V */
    public static final boolean m168311V(C41571o c41571o, byte b11) {
        C35645f0.m144276p(c41571o, "<this>");
        return m168312V0(c41571o, b11);
    }

    @InterfaceC38925j(name = "longRangeContains")
    /* renamed from: V0 */
    public static final boolean m168312V0(@NotNull InterfaceC41563g<Long> interfaceC41563g, byte b11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Long.valueOf(b11));
    }

    @NotNull
    /* renamed from: V1 */
    public static final C41568l m168313V1(int i11, byte b11) {
        return new C41568l(i11, b11 - 1);
    }

    @InterfaceC35063f
    /* renamed from: W */
    public static final boolean m168314W(C41571o c41571o, int i11) {
        C35645f0.m144276p(c41571o, "<this>");
        return m168321Y0(c41571o, i11);
    }

    @InterfaceC38925j(name = "longRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: W0 */
    public static final /* synthetic */ boolean m168315W0(InterfaceC41563g interfaceC41563g, double d11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Long lM168283L1 = m168283L1(d11);
        if (lM168283L1 != null) {
            return interfaceC41563g.contains(lM168283L1);
        }
        return false;
    }

    @NotNull
    /* renamed from: W1 */
    public static C41568l m168316W1(int i11, int i12) {
        return i12 <= Integer.MIN_VALUE ? C41568l.f150983e.m168215a() : new C41568l(i11, i12 - 1);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: X */
    public static final boolean m168317X(C41571o c41571o, Long l11) {
        C35645f0.m144276p(c41571o, "<this>");
        return l11 != null && c41571o.m168224m(l11.longValue());
    }

    @InterfaceC38925j(name = "longRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: X0 */
    public static final /* synthetic */ boolean m168318X0(InterfaceC41563g interfaceC41563g, float f11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Long lM168286M1 = m168286M1(f11);
        if (lM168286M1 != null) {
            return interfaceC41563g.contains(lM168286M1);
        }
        return false;
    }

    @NotNull
    /* renamed from: X1 */
    public static final C41568l m168319X1(int i11, short s11) {
        return new C41568l(i11, s11 - 1);
    }

    @InterfaceC35063f
    /* renamed from: Y */
    public static final boolean m168320Y(C41571o c41571o, short s11) {
        C35645f0.m144276p(c41571o, "<this>");
        return m168324Z0(c41571o, s11);
    }

    @InterfaceC38925j(name = "longRangeContains")
    /* renamed from: Y0 */
    public static final boolean m168321Y0(@NotNull InterfaceC41563g<Long> interfaceC41563g, int i11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Long.valueOf(i11));
    }

    @NotNull
    /* renamed from: Y1 */
    public static final C41568l m168322Y1(short s11, byte b11) {
        return new C41568l(s11, b11 - 1);
    }

    @InterfaceC38925j(name = "doubleRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: Z */
    public static final /* synthetic */ boolean m168323Z(InterfaceC41563g interfaceC41563g, byte b11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Double.valueOf(b11));
    }

    @InterfaceC38925j(name = "longRangeContains")
    /* renamed from: Z0 */
    public static final boolean m168324Z0(@NotNull InterfaceC41563g<Long> interfaceC41563g, short s11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Long.valueOf(s11));
    }

    @NotNull
    /* renamed from: Z1 */
    public static final C41568l m168325Z1(short s11, int i11) {
        return i11 <= Integer.MIN_VALUE ? C41568l.f150983e.m168215a() : new C41568l(s11, i11 - 1);
    }

    @InterfaceC38925j(name = "doubleRangeContains")
    /* renamed from: a0 */
    public static final boolean m168326a0(@NotNull InterfaceC41563g<Double> interfaceC41563g, float f11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Double.valueOf(f11));
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "longRangeContains")
    /* renamed from: a1 */
    public static final boolean m168327a1(@NotNull InterfaceC41574r<Long> interfaceC41574r, byte b11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        return interfaceC41574r.contains(Long.valueOf(b11));
    }

    @NotNull
    /* renamed from: a2 */
    public static final C41568l m168328a2(short s11, short s12) {
        return new C41568l(s11, s12 - 1);
    }

    @InterfaceC38925j(name = "doubleRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: b0 */
    public static final /* synthetic */ boolean m168329b0(InterfaceC41563g interfaceC41563g, int i11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Double.valueOf(i11));
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "longRangeContains")
    /* renamed from: b1 */
    public static final boolean m168330b1(@NotNull InterfaceC41574r<Long> interfaceC41574r, int i11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        return interfaceC41574r.contains(Long.valueOf(i11));
    }

    @NotNull
    /* renamed from: b2 */
    public static final C41571o m168331b2(byte b11, long j11) {
        return j11 <= Long.MIN_VALUE ? C41571o.f150993e.m168228a() : new C41571o(b11, j11 - 1);
    }

    @InterfaceC38925j(name = "doubleRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: c0 */
    public static final /* synthetic */ boolean m168332c0(InterfaceC41563g interfaceC41563g, long j11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Double.valueOf(j11));
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "longRangeContains")
    /* renamed from: c1 */
    public static final boolean m168333c1(@NotNull InterfaceC41574r<Long> interfaceC41574r, short s11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        return interfaceC41574r.contains(Long.valueOf(s11));
    }

    @NotNull
    /* renamed from: c2 */
    public static final C41571o m168334c2(int i11, long j11) {
        return j11 <= Long.MIN_VALUE ? C41571o.f150993e.m168228a() : new C41571o(i11, j11 - 1);
    }

    @InterfaceC38925j(name = "doubleRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: d0 */
    public static final /* synthetic */ boolean m168335d0(InterfaceC41563g interfaceC41563g, short s11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Double.valueOf(s11));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: d1 */
    public static final char m168336d1(C41558c c41558c) {
        C35645f0.m144276p(c41558c, "<this>");
        return m168339e1(c41558c, Random.Default);
    }

    @NotNull
    /* renamed from: d2 */
    public static final C41571o m168337d2(long j11, byte b11) {
        return new C41571o(j11, b11 - 1);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "doubleRangeContains")
    /* renamed from: e0 */
    public static final boolean m168338e0(@NotNull InterfaceC41574r<Double> interfaceC41574r, float f11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        return interfaceC41574r.contains(Double.valueOf(f11));
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: e1 */
    public static final char m168339e1(@NotNull C41558c c41558c, @NotNull Random random) {
        C35645f0.m144276p(c41558c, "<this>");
        C35645f0.m144276p(random, "random");
        try {
            return (char) random.nextInt(c41558c.m168119d(), c41558c.m168120h() + 1);
        } catch (IllegalArgumentException e11) {
            throw new NoSuchElementException(e11.getMessage());
        }
    }

    @NotNull
    /* renamed from: e2 */
    public static final C41571o m168340e2(long j11, int i11) {
        return new C41571o(j11, i11 - 1);
    }

    @NotNull
    /* renamed from: f0 */
    public static final C41554a m168341f0(char c11, char c12) {
        return C41554a.f150955d.m168123a(c11, c12, -1);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: f1 */
    public static final int m168342f1(C41568l c41568l) {
        C35645f0.m144276p(c41568l, "<this>");
        return m168345g1(c41568l, Random.Default);
    }

    @NotNull
    /* renamed from: f2 */
    public static final C41571o m168343f2(long j11, long j12) {
        return j12 <= Long.MIN_VALUE ? C41571o.f150993e.m168228a() : new C41571o(j11, j12 - 1);
    }

    @NotNull
    /* renamed from: g0 */
    public static final C41566j m168344g0(byte b11, byte b12) {
        return C41566j.f150975d.m168207a(b11, b12, -1);
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: g1 */
    public static final int m168345g1(@NotNull C41568l c41568l, @NotNull Random random) {
        C35645f0.m144276p(c41568l, "<this>");
        C35645f0.m144276p(random, "random");
        try {
            return C35718d.m144762h(random, c41568l);
        } catch (IllegalArgumentException e11) {
            throw new NoSuchElementException(e11.getMessage());
        }
    }

    @NotNull
    /* renamed from: g2 */
    public static final C41571o m168346g2(long j11, short s11) {
        return new C41571o(j11, s11 - 1);
    }

    @NotNull
    /* renamed from: h0 */
    public static final C41566j m168347h0(byte b11, int i11) {
        return C41566j.f150975d.m168207a(b11, i11, -1);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: h1 */
    public static final long m168348h1(C41571o c41571o) {
        C35645f0.m144276p(c41571o, "<this>");
        return m168351i1(c41571o, Random.Default);
    }

    @NotNull
    /* renamed from: h2 */
    public static final C41571o m168349h2(short s11, long j11) {
        return j11 <= Long.MIN_VALUE ? C41571o.f150993e.m168228a() : new C41571o(s11, j11 - 1);
    }

    @NotNull
    /* renamed from: i0 */
    public static final C41566j m168350i0(byte b11, short s11) {
        return C41566j.f150975d.m168207a(b11, s11, -1);
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: i1 */
    public static final long m168351i1(@NotNull C41571o c41571o, @NotNull Random random) {
        C35645f0.m144276p(c41571o, "<this>");
        C35645f0.m144276p(random, "random");
        try {
            return C35718d.m144763i(random, c41571o);
        } catch (IllegalArgumentException e11) {
            throw new NoSuchElementException(e11.getMessage());
        }
    }

    @InterfaceC38925j(name = "byteRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: j */
    public static final /* synthetic */ boolean m168352j(InterfaceC41563g interfaceC41563g, double d11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Byte bM168259D1 = m168259D1(d11);
        if (bM168259D1 != null) {
            return interfaceC41563g.contains(bM168259D1);
        }
        return false;
    }

    @NotNull
    /* renamed from: j0 */
    public static final C41566j m168353j0(int i11, byte b11) {
        return C41566j.f150975d.m168207a(i11, b11, -1);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: j1 */
    public static final Character m168354j1(C41558c c41558c) {
        C35645f0.m144276p(c41558c, "<this>");
        return m168357k1(c41558c, Random.Default);
    }

    @InterfaceC38925j(name = "byteRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: k */
    public static final /* synthetic */ boolean m168355k(InterfaceC41563g interfaceC41563g, float f11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Byte bM168262E1 = m168262E1(f11);
        if (bM168262E1 != null) {
            return interfaceC41563g.contains(bM168262E1);
        }
        return false;
    }

    @NotNull
    /* renamed from: k0 */
    public static C41566j m168356k0(int i11, int i12) {
        return C41566j.f150975d.m168207a(i11, i12, -1);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: k1 */
    public static final Character m168357k1(@NotNull C41558c c41558c, @NotNull Random random) {
        C35645f0.m144276p(c41558c, "<this>");
        C35645f0.m144276p(random, "random");
        if (c41558c.isEmpty()) {
            return null;
        }
        return Character.valueOf((char) random.nextInt(c41558c.m168119d(), c41558c.m168120h() + 1));
    }

    @InterfaceC38925j(name = "byteRangeContains")
    /* renamed from: l */
    public static final boolean m168358l(@NotNull InterfaceC41563g<Byte> interfaceC41563g, int i11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Byte bM168265F1 = m168265F1(i11);
        if (bM168265F1 != null) {
            return interfaceC41563g.contains(bM168265F1);
        }
        return false;
    }

    @NotNull
    /* renamed from: l0 */
    public static final C41566j m168359l0(int i11, short s11) {
        return C41566j.f150975d.m168207a(i11, s11, -1);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: l1 */
    public static final Integer m168360l1(C41568l c41568l) {
        C35645f0.m144276p(c41568l, "<this>");
        return m168363m1(c41568l, Random.Default);
    }

    @InterfaceC38925j(name = "byteRangeContains")
    /* renamed from: m */
    public static final boolean m168361m(@NotNull InterfaceC41563g<Byte> interfaceC41563g, long j11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Byte bM168268G1 = m168268G1(j11);
        if (bM168268G1 != null) {
            return interfaceC41563g.contains(bM168268G1);
        }
        return false;
    }

    @NotNull
    /* renamed from: m0 */
    public static final C41566j m168362m0(short s11, byte b11) {
        return C41566j.f150975d.m168207a(s11, b11, -1);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: m1 */
    public static final Integer m168363m1(@NotNull C41568l c41568l, @NotNull Random random) {
        C35645f0.m144276p(c41568l, "<this>");
        C35645f0.m144276p(random, "random");
        if (c41568l.isEmpty()) {
            return null;
        }
        return Integer.valueOf(C35718d.m144762h(random, c41568l));
    }

    @InterfaceC38925j(name = "byteRangeContains")
    /* renamed from: n */
    public static final boolean m168364n(@NotNull InterfaceC41563g<Byte> interfaceC41563g, short s11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Byte bM168271H1 = m168271H1(s11);
        if (bM168271H1 != null) {
            return interfaceC41563g.contains(bM168271H1);
        }
        return false;
    }

    @NotNull
    /* renamed from: n0 */
    public static final C41566j m168365n0(short s11, int i11) {
        return C41566j.f150975d.m168207a(s11, i11, -1);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: n1 */
    public static final Long m168366n1(C41571o c41571o) {
        C35645f0.m144276p(c41571o, "<this>");
        return m168369o1(c41571o, Random.Default);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "byteRangeContains")
    /* renamed from: o */
    public static final boolean m168367o(@NotNull InterfaceC41574r<Byte> interfaceC41574r, int i11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        Byte bM168265F1 = m168265F1(i11);
        if (bM168265F1 != null) {
            return interfaceC41574r.contains(bM168265F1);
        }
        return false;
    }

    @NotNull
    /* renamed from: o0 */
    public static final C41566j m168368o0(short s11, short s12) {
        return C41566j.f150975d.m168207a(s11, s12, -1);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: o1 */
    public static final Long m168369o1(@NotNull C41571o c41571o, @NotNull Random random) {
        C35645f0.m144276p(c41571o, "<this>");
        C35645f0.m144276p(random, "random");
        if (c41571o.isEmpty()) {
            return null;
        }
        return Long.valueOf(C35718d.m144763i(random, c41571o));
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "byteRangeContains")
    /* renamed from: p */
    public static final boolean m168370p(@NotNull InterfaceC41574r<Byte> interfaceC41574r, long j11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        Byte bM168268G1 = m168268G1(j11);
        if (bM168268G1 != null) {
            return interfaceC41574r.contains(bM168268G1);
        }
        return false;
    }

    @NotNull
    /* renamed from: p0 */
    public static final C41569m m168371p0(byte b11, long j11) {
        return C41569m.f150985d.m168220a(b11, j11, -1L);
    }

    @NotNull
    /* renamed from: p1 */
    public static final C41554a m168372p1(@NotNull C41554a c41554a) {
        C35645f0.m144276p(c41554a, "<this>");
        return C41554a.f150955d.m168123a(c41554a.m168120h(), c41554a.m168119d(), -c41554a.m168121i());
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "byteRangeContains")
    /* renamed from: q */
    public static final boolean m168373q(@NotNull InterfaceC41574r<Byte> interfaceC41574r, short s11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        Byte bM168271H1 = m168271H1(s11);
        if (bM168271H1 != null) {
            return interfaceC41574r.contains(bM168271H1);
        }
        return false;
    }

    @NotNull
    /* renamed from: q0 */
    public static final C41569m m168374q0(int i11, long j11) {
        return C41569m.f150985d.m168220a(i11, j11, -1L);
    }

    @NotNull
    /* renamed from: q1 */
    public static final C41566j m168375q1(@NotNull C41566j c41566j) {
        C35645f0.m144276p(c41566j, "<this>");
        return C41566j.f150975d.m168207a(c41566j.m168204h(), c41566j.m168203d(), -c41566j.m168205i());
    }

    /* renamed from: r */
    public static final byte m168376r(byte b11, byte b12) {
        return b11 < b12 ? b12 : b11;
    }

    @NotNull
    /* renamed from: r0 */
    public static final C41569m m168377r0(long j11, byte b11) {
        return C41569m.f150985d.m168220a(j11, b11, -1L);
    }

    @NotNull
    /* renamed from: r1 */
    public static final C41569m m168378r1(@NotNull C41569m c41569m) {
        C35645f0.m144276p(c41569m, "<this>");
        return C41569m.f150985d.m168220a(c41569m.m168217h(), c41569m.m168216d(), -c41569m.m168218i());
    }

    /* renamed from: s */
    public static final double m168379s(double d11, double d12) {
        return d11 < d12 ? d12 : d11;
    }

    @NotNull
    /* renamed from: s0 */
    public static final C41569m m168380s0(long j11, int i11) {
        return C41569m.f150985d.m168220a(j11, i11, -1L);
    }

    @InterfaceC38925j(name = "shortRangeContains")
    /* renamed from: s1 */
    public static final boolean m168381s1(@NotNull InterfaceC41563g<Short> interfaceC41563g, byte b11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return interfaceC41563g.contains(Short.valueOf(b11));
    }

    /* renamed from: t */
    public static final float m168382t(float f11, float f12) {
        return f11 < f12 ? f12 : f11;
    }

    @NotNull
    /* renamed from: t0 */
    public static final C41569m m168383t0(long j11, long j12) {
        return C41569m.f150985d.m168220a(j11, j12, -1L);
    }

    @InterfaceC38925j(name = "shortRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: t1 */
    public static final /* synthetic */ boolean m168384t1(InterfaceC41563g interfaceC41563g, double d11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Short shM168289N1 = m168289N1(d11);
        if (shM168289N1 != null) {
            return interfaceC41563g.contains(shM168289N1);
        }
        return false;
    }

    /* renamed from: u */
    public static int m168385u(int i11, int i12) {
        return i11 < i12 ? i12 : i11;
    }

    @NotNull
    /* renamed from: u0 */
    public static final C41569m m168386u0(long j11, short s11) {
        return C41569m.f150985d.m168220a(j11, s11, -1L);
    }

    @InterfaceC38925j(name = "shortRangeContains")
    @InterfaceC35700o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @InterfaceC35703p(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    /* renamed from: u1 */
    public static final /* synthetic */ boolean m168387u1(InterfaceC41563g interfaceC41563g, float f11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Short shM168292O1 = m168292O1(f11);
        if (shM168292O1 != null) {
            return interfaceC41563g.contains(shM168292O1);
        }
        return false;
    }

    /* renamed from: v */
    public static long m168388v(long j11, long j12) {
        return j11 < j12 ? j12 : j11;
    }

    @NotNull
    /* renamed from: v0 */
    public static final C41569m m168389v0(short s11, long j11) {
        return C41569m.f150985d.m168220a(s11, j11, -1L);
    }

    @InterfaceC38925j(name = "shortRangeContains")
    /* renamed from: v1 */
    public static final boolean m168390v1(@NotNull InterfaceC41563g<Short> interfaceC41563g, int i11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Short shM168295P1 = m168295P1(i11);
        if (shM168295P1 != null) {
            return interfaceC41563g.contains(shM168295P1);
        }
        return false;
    }

    @NotNull
    /* renamed from: w */
    public static final <T extends Comparable<? super T>> T m168391w(@NotNull T t11, @NotNull T minimumValue) {
        C35645f0.m144276p(t11, "<this>");
        C35645f0.m144276p(minimumValue, "minimumValue");
        return t11.compareTo(minimumValue) < 0 ? minimumValue : t11;
    }

    @InterfaceC35332b1(version = "1.7")
    /* renamed from: w0 */
    public static final char m168392w0(@NotNull C41554a c41554a) {
        C35645f0.m144276p(c41554a, "<this>");
        if (!c41554a.isEmpty()) {
            return c41554a.m168119d();
        }
        throw new NoSuchElementException("Progression " + c41554a + " is empty.");
    }

    @InterfaceC38925j(name = "shortRangeContains")
    /* renamed from: w1 */
    public static final boolean m168393w1(@NotNull InterfaceC41563g<Short> interfaceC41563g, long j11) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        Short shM168298Q1 = m168298Q1(j11);
        if (shM168298Q1 != null) {
            return interfaceC41563g.contains(shM168298Q1);
        }
        return false;
    }

    /* renamed from: x */
    public static final short m168394x(short s11, short s12) {
        return s11 < s12 ? s12 : s11;
    }

    @InterfaceC35332b1(version = "1.7")
    /* renamed from: x0 */
    public static final int m168395x0(@NotNull C41566j c41566j) {
        C35645f0.m144276p(c41566j, "<this>");
        if (!c41566j.isEmpty()) {
            return c41566j.m168203d();
        }
        throw new NoSuchElementException("Progression " + c41566j + " is empty.");
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "shortRangeContains")
    /* renamed from: x1 */
    public static final boolean m168396x1(@NotNull InterfaceC41574r<Short> interfaceC41574r, byte b11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        return interfaceC41574r.contains(Short.valueOf(b11));
    }

    /* renamed from: y */
    public static final byte m168397y(byte b11, byte b12) {
        return b11 > b12 ? b12 : b11;
    }

    @InterfaceC35332b1(version = "1.7")
    /* renamed from: y0 */
    public static final long m168398y0(@NotNull C41569m c41569m) {
        C35645f0.m144276p(c41569m, "<this>");
        if (!c41569m.isEmpty()) {
            return c41569m.m168216d();
        }
        throw new NoSuchElementException("Progression " + c41569m + " is empty.");
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "shortRangeContains")
    /* renamed from: y1 */
    public static final boolean m168399y1(@NotNull InterfaceC41574r<Short> interfaceC41574r, int i11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        Short shM168295P1 = m168295P1(i11);
        if (shM168295P1 != null) {
            return interfaceC41574r.contains(shM168295P1);
        }
        return false;
    }

    /* renamed from: z */
    public static final double m168400z(double d11, double d12) {
        return d11 > d12 ? d12 : d11;
    }

    @InterfaceC35332b1(version = "1.7")
    @Nullable
    /* renamed from: z0 */
    public static final Character m168401z0(@NotNull C41554a c41554a) {
        C35645f0.m144276p(c41554a, "<this>");
        if (c41554a.isEmpty()) {
            return null;
        }
        return Character.valueOf(c41554a.m168119d());
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC38925j(name = "shortRangeContains")
    /* renamed from: z1 */
    public static final boolean m168402z1(@NotNull InterfaceC41574r<Short> interfaceC41574r, long j11) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        Short shM168298Q1 = m168298Q1(j11);
        if (shM168298Q1 != null) {
            return interfaceC41574r.contains(shM168298Q1);
        }
        return false;
    }

    @Nullable
    /* renamed from: K1 */
    public static final Integer m168280K1(long j11) {
        if (-2147483648L <= j11 && j11 < 2147483648L) {
            return Integer.valueOf((int) j11);
        }
        return null;
    }
}
