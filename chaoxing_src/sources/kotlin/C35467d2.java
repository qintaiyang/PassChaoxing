package kotlin;

import j50.InterfaceC35063f;
import j50.InterfaceC35064g;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.p819ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38923h;
import y50.C41559c0;
import y50.C41580x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.5")
@InterfaceC38923h
/* renamed from: kotlin.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35467d2 implements Comparable<C35467d2> {

    /* renamed from: b */
    @NotNull
    public static final a f133504b = new a(null);

    /* renamed from: c */
    public static final short f133505c = 0;

    /* renamed from: d */
    public static final short f133506d = -1;

    /* renamed from: e */
    public static final int f133507e = 2;

    /* renamed from: f */
    public static final int f133508f = 16;

    /* renamed from: a */
    public final short f133509a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.d2$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @InterfaceC35063f
    /* renamed from: B */
    public static final long m143567B(short s11, long j11) {
        return C36760x1.m150955j(C36760x1.m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX) - j11);
    }

    @InterfaceC35063f
    /* renamed from: H */
    public static final long m143571H(short s11, long j11) {
        return C35699n1.m144627a(C36760x1.m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX), j11);
    }

    @InterfaceC35063f
    /* renamed from: M */
    public static final short m143574M(short s11, short s12) {
        return m143601j((short) (s11 | s12));
    }

    @InterfaceC35063f
    /* renamed from: O */
    public static final long m143576O(short s11, long j11) {
        return C36760x1.m150955j(C36760x1.m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX) + j11);
    }

    @InterfaceC35063f
    /* renamed from: W */
    public static final long m143582W(short s11, long j11) {
        return C35699n1.m144627a(C36760x1.m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX), j11);
    }

    @InterfaceC35063f
    /* renamed from: a */
    public static final short m143586a(short s11, short s12) {
        return m143601j((short) (s11 & s12));
    }

    @InterfaceC35063f
    /* renamed from: a0 */
    public static final long m143587a0(short s11, long j11) {
        return C36760x1.m150955j(C36760x1.m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX) * j11);
    }

    @InterfaceC35063f
    /* renamed from: d */
    public static final int m143592d(short s11, long j11) {
        return Long.compare(C36760x1.m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX) ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    @InterfaceC35063f
    /* renamed from: d0 */
    public static final byte m143593d0(short s11) {
        return (byte) s11;
    }

    @InterfaceC35063f
    /* renamed from: h0 */
    public static final long m143598h0(short s11) {
        return s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX;
    }

    @InterfaceC35063f
    /* renamed from: k0 */
    public static final byte m143604k0(short s11) {
        return C35705p1.m144704j((byte) s11);
    }

    @InterfaceC35063f
    /* renamed from: m0 */
    public static final long m143607m0(short s11) {
        return C36760x1.m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    @InterfaceC35063f
    /* renamed from: n */
    public static final long m143608n(short s11, long j11) {
        return C35702o1.m144654a(C36760x1.m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX), j11);
    }

    @InterfaceC35063f
    /* renamed from: p0 */
    public static final short m143612p0(short s11, short s12) {
        return m143601j((short) (s11 ^ s12));
    }

    @InterfaceC35063f
    /* renamed from: t */
    public static final long m143616t(short s11, long j11) {
        return C35702o1.m144654a(C36760x1.m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX), j11);
    }

    @InterfaceC35063f
    /* renamed from: z */
    public static final short m143622z(short s11) {
        return m143601j((short) (~s11));
    }

    @InterfaceC35063f
    /* renamed from: T */
    public static final C41580x m143579T(short s11, short s12) {
        return new C41580x(C36649t1.m149667j(s11 & f133506d), C36649t1.m149667j(s12 & f133506d), null);
    }

    /* renamed from: b */
    public static final /* synthetic */ C35467d2 m143588b(short s11) {
        return new C35467d2(s11);
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final short m143603k(short s11) {
        return m143601j((short) (s11 - 1));
    }

    /* renamed from: q */
    public static boolean m143613q(short s11, Object obj) {
        return (obj instanceof C35467d2) && s11 == ((C35467d2) obj).m143624o0();
    }

    /* renamed from: r */
    public static final boolean m143614r(short s11, short s12) {
        return s11 == s12;
    }

    @InterfaceC35063f
    /* renamed from: y */
    public static final short m143621y(short s11) {
        return m143601j((short) (s11 + 1));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C35467d2 c35467d2) {
        return C35645f0.m144280t(m143624o0() & f133506d, c35467d2.m143624o0() & f133506d);
    }

    public boolean equals(Object obj) {
        return m143613q(this.f133509a, obj);
    }

    public int hashCode() {
        return m143620x(this.f133509a);
    }

    /* renamed from: o0 */
    public final /* synthetic */ short m143624o0() {
        return this.f133509a;
    }

    @NotNull
    public String toString() {
        return m143602j0(this.f133509a);
    }

    @InterfaceC36762y0
    @InterfaceC35064g
    public /* synthetic */ C35467d2(short s11) {
        this.f133509a = s11;
    }

    @InterfaceC35063f
    /* renamed from: A */
    public static final int m143566A(short s11, byte b11) {
        return C36649t1.m149667j(C36649t1.m149667j(s11 & f133506d) - C36649t1.m149667j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: C */
    public static final int m143568C(short s11, int i11) {
        return C36649t1.m149667j(C36649t1.m149667j(s11 & f133506d) - i11);
    }

    @InterfaceC35063f
    /* renamed from: F */
    public static final int m143569F(short s11, short s12) {
        return C36649t1.m149667j(C36649t1.m149667j(s11 & f133506d) - C36649t1.m149667j(s12 & f133506d));
    }

    @InterfaceC35063f
    /* renamed from: G */
    public static final byte m143570G(short s11, byte b11) {
        return C35705p1.m144704j((byte) C35696m1.m144585a(C36649t1.m149667j(s11 & f133506d), C36649t1.m149667j(b11 & 255)));
    }

    @InterfaceC35063f
    /* renamed from: I */
    public static final int m143572I(short s11, int i11) {
        return C35696m1.m144585a(C36649t1.m149667j(s11 & f133506d), i11);
    }

    @InterfaceC35063f
    /* renamed from: L */
    public static final short m143573L(short s11, short s12) {
        return m143601j((short) C35696m1.m144585a(C36649t1.m149667j(s11 & f133506d), C36649t1.m149667j(s12 & f133506d)));
    }

    @InterfaceC35063f
    /* renamed from: N */
    public static final int m143575N(short s11, byte b11) {
        return C36649t1.m149667j(C36649t1.m149667j(s11 & f133506d) + C36649t1.m149667j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: P */
    public static final int m143577P(short s11, int i11) {
        return C36649t1.m149667j(C36649t1.m149667j(s11 & f133506d) + i11);
    }

    @InterfaceC35063f
    /* renamed from: R */
    public static final int m143578R(short s11, short s12) {
        return C36649t1.m149667j(C36649t1.m149667j(s11 & f133506d) + C36649t1.m149667j(s12 & f133506d));
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35063f
    /* renamed from: U */
    public static final C41580x m143580U(short s11, short s12) {
        return C41559c0.m168161V(C36649t1.m149667j(s11 & f133506d), C36649t1.m149667j(s12 & f133506d));
    }

    @InterfaceC35063f
    /* renamed from: V */
    public static final int m143581V(short s11, byte b11) {
        return C35696m1.m144585a(C36649t1.m149667j(s11 & f133506d), C36649t1.m149667j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: X */
    public static final int m143583X(short s11, int i11) {
        return C35696m1.m144585a(C36649t1.m149667j(s11 & f133506d), i11);
    }

    @InterfaceC35063f
    /* renamed from: Y */
    public static final int m143584Y(short s11, short s12) {
        return C35696m1.m144585a(C36649t1.m149667j(s11 & f133506d), C36649t1.m149667j(s12 & f133506d));
    }

    @InterfaceC35063f
    /* renamed from: Z */
    public static final int m143585Z(short s11, byte b11) {
        return C36649t1.m149667j(C36649t1.m149667j(s11 & f133506d) * C36649t1.m149667j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: b0 */
    public static final int m143589b0(short s11, int i11) {
        return C36649t1.m149667j(C36649t1.m149667j(s11 & f133506d) * i11);
    }

    @InterfaceC35063f
    /* renamed from: c */
    public static final int m143590c(short s11, byte b11) {
        return C35645f0.m144280t(s11 & f133506d, b11 & 255);
    }

    @InterfaceC35063f
    /* renamed from: c0 */
    public static final int m143591c0(short s11, short s12) {
        return C36649t1.m149667j(C36649t1.m149667j(s11 & f133506d) * C36649t1.m149667j(s12 & f133506d));
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final int m143594e(short s11, int i11) {
        return Integer.compare(C36649t1.m149667j(s11 & f133506d) ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
    }

    @InterfaceC35063f
    /* renamed from: e0 */
    public static final double m143595e0(short s11) {
        return C35633j2.m144217h(s11 & f133506d);
    }

    @InterfaceC35063f
    /* renamed from: f0 */
    public static final float m143596f0(short s11) {
        return (float) C35633j2.m144217h(s11 & f133506d);
    }

    @InterfaceC35063f
    /* renamed from: g0 */
    public static final int m143597g0(short s11) {
        return s11 & f133506d;
    }

    @InterfaceC35063f
    /* renamed from: i */
    public static int m143599i(short s11, short s12) {
        return C35645f0.m144280t(s11 & f133506d, s12 & f133506d);
    }

    @NotNull
    /* renamed from: j0 */
    public static String m143602j0(short s11) {
        return String.valueOf(s11 & f133506d);
    }

    @InterfaceC35063f
    /* renamed from: l0 */
    public static final int m143605l0(short s11) {
        return C36649t1.m149667j(s11 & f133506d);
    }

    @InterfaceC35063f
    /* renamed from: m */
    public static final int m143606m(short s11, byte b11) {
        return C35692l1.m144561a(C36649t1.m149667j(s11 & f133506d), C36649t1.m149667j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: o */
    public static final int m143610o(short s11, int i11) {
        return C35692l1.m144561a(C36649t1.m149667j(s11 & f133506d), i11);
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final int m143611p(short s11, short s12) {
        return C35692l1.m144561a(C36649t1.m149667j(s11 & f133506d), C36649t1.m149667j(s12 & f133506d));
    }

    @InterfaceC35063f
    /* renamed from: s */
    public static final int m143615s(short s11, byte b11) {
        return C35692l1.m144561a(C36649t1.m149667j(s11 & f133506d), C36649t1.m149667j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: u */
    public static final int m143617u(short s11, int i11) {
        return C35692l1.m144561a(C36649t1.m149667j(s11 & f133506d), i11);
    }

    @InterfaceC35063f
    /* renamed from: v */
    public static final int m143618v(short s11, short s12) {
        return C35692l1.m144561a(C36649t1.m149667j(s11 & f133506d), C36649t1.m149667j(s12 & f133506d));
    }

    @InterfaceC35063f
    /* renamed from: h */
    public final int m143623h(short s11) {
        return C35645f0.m144280t(m143624o0() & f133506d, s11 & f133506d);
    }

    @InterfaceC36762y0
    /* renamed from: w */
    public static /* synthetic */ void m143619w() {
    }

    @InterfaceC35063f
    /* renamed from: i0 */
    public static final short m143600i0(short s11) {
        return s11;
    }

    @InterfaceC36762y0
    @InterfaceC35064g
    /* renamed from: j */
    public static short m143601j(short s11) {
        return s11;
    }

    @InterfaceC35063f
    /* renamed from: n0 */
    public static final short m143609n0(short s11) {
        return s11;
    }

    /* renamed from: x */
    public static int m143620x(short s11) {
        return s11;
    }
}
