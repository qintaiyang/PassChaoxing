package kotlin;

import androidx.collection.C0990a;
import j50.InterfaceC35063f;
import j50.InterfaceC35064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.p819ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38923h;
import y50.C41555a0;
import y50.C41559c0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.5")
@InterfaceC38923h
/* renamed from: kotlin.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36760x1 implements Comparable<C36760x1> {

    /* renamed from: b */
    @NotNull
    public static final a f136659b = new a(null);

    /* renamed from: c */
    public static final long f136660c = 0;

    /* renamed from: d */
    public static final long f136661d = -1;

    /* renamed from: e */
    public static final int f136662e = 8;

    /* renamed from: f */
    public static final int f136663f = 64;

    /* renamed from: a */
    public final long f136664a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.x1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @InterfaceC35063f
    /* renamed from: A */
    public static final long m150920A(long j11, byte b11) {
        return m150955j(j11 - m150955j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: B */
    public static final long m150921B(long j11, long j12) {
        return m150955j(j11 - j12);
    }

    @InterfaceC35063f
    /* renamed from: C */
    public static final long m150922C(long j11, int i11) {
        return m150955j(j11 - m150955j(i11 & 4294967295L));
    }

    @InterfaceC35063f
    /* renamed from: F */
    public static final long m150923F(long j11, short s11) {
        return m150955j(j11 - m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @InterfaceC35063f
    /* renamed from: G */
    public static final byte m150924G(long j11, byte b11) {
        return C35705p1.m144704j((byte) C35699n1.m144627a(j11, m150955j(b11 & 255)));
    }

    @InterfaceC35063f
    /* renamed from: I */
    public static final int m150926I(long j11, int i11) {
        return C36649t1.m149667j((int) C35699n1.m144627a(j11, m150955j(i11 & 4294967295L)));
    }

    @InterfaceC35063f
    /* renamed from: L */
    public static final short m150927L(long j11, short s11) {
        return C35467d2.m143601j((short) C35699n1.m144627a(j11, m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX)));
    }

    @InterfaceC35063f
    /* renamed from: M */
    public static final long m150928M(long j11, long j12) {
        return m150955j(j11 | j12);
    }

    @InterfaceC35063f
    /* renamed from: N */
    public static final long m150929N(long j11, byte b11) {
        return m150955j(j11 + m150955j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: O */
    public static final long m150930O(long j11, long j12) {
        return m150955j(j11 + j12);
    }

    @InterfaceC35063f
    /* renamed from: P */
    public static final long m150931P(long j11, int i11) {
        return m150955j(j11 + m150955j(i11 & 4294967295L));
    }

    @InterfaceC35063f
    /* renamed from: R */
    public static final long m150932R(long j11, short s11) {
        return m150955j(j11 + m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @InterfaceC35063f
    /* renamed from: V */
    public static final long m150935V(long j11, byte b11) {
        return C35699n1.m144627a(j11, m150955j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: X */
    public static final long m150937X(long j11, int i11) {
        return C35699n1.m144627a(j11, m150955j(i11 & 4294967295L));
    }

    @InterfaceC35063f
    /* renamed from: Y */
    public static final long m150938Y(long j11, short s11) {
        return C35699n1.m144627a(j11, m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @InterfaceC35063f
    /* renamed from: Z */
    public static final long m150939Z(long j11, int i11) {
        return m150955j(j11 << i11);
    }

    @InterfaceC35063f
    /* renamed from: a */
    public static final long m150940a(long j11, long j12) {
        return m150955j(j11 & j12);
    }

    @InterfaceC35063f
    /* renamed from: a0 */
    public static final long m150941a0(long j11, int i11) {
        return m150955j(j11 >>> i11);
    }

    @InterfaceC35063f
    /* renamed from: b0 */
    public static final long m150943b0(long j11, byte b11) {
        return m150955j(j11 * m150955j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: c */
    public static final int m150944c(long j11, byte b11) {
        return Long.compare(j11 ^ Long.MIN_VALUE, m150955j(b11 & 255) ^ Long.MIN_VALUE);
    }

    @InterfaceC35063f
    /* renamed from: d0 */
    public static final long m150946d0(long j11, int i11) {
        return m150955j(j11 * m150955j(i11 & 4294967295L));
    }

    @InterfaceC35063f
    /* renamed from: e0 */
    public static final long m150948e0(long j11, short s11) {
        return m150955j(j11 * m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @InterfaceC35063f
    /* renamed from: f0 */
    public static final byte m150949f0(long j11) {
        return (byte) j11;
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final int m150951h(long j11, int i11) {
        return Long.compare(j11 ^ Long.MIN_VALUE, m150955j(i11 & 4294967295L) ^ Long.MIN_VALUE);
    }

    @InterfaceC35063f
    /* renamed from: i */
    public static final int m150953i(long j11, short s11) {
        return Long.compare(j11 ^ Long.MIN_VALUE, m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX) ^ Long.MIN_VALUE);
    }

    @InterfaceC35063f
    /* renamed from: i0 */
    public static final int m150954i0(long j11) {
        return (int) j11;
    }

    @InterfaceC35063f
    /* renamed from: k0 */
    public static final short m150958k0(long j11) {
        return (short) j11;
    }

    @InterfaceC35063f
    /* renamed from: m */
    public static final long m150960m(long j11, byte b11) {
        return C35702o1.m144654a(j11, m150955j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: m0 */
    public static final byte m150961m0(long j11) {
        return C35705p1.m144704j((byte) j11);
    }

    @InterfaceC35063f
    /* renamed from: n0 */
    public static final int m150963n0(long j11) {
        return C36649t1.m149667j((int) j11);
    }

    @InterfaceC35063f
    /* renamed from: o */
    public static final long m150964o(long j11, int i11) {
        return C35702o1.m144654a(j11, m150955j(i11 & 4294967295L));
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final long m150966p(long j11, short s11) {
        return C35702o1.m144654a(j11, m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @InterfaceC35063f
    /* renamed from: p0 */
    public static final short m150967p0(long j11) {
        return C35467d2.m143601j((short) j11);
    }

    @InterfaceC35063f
    /* renamed from: r0 */
    public static final long m150970r0(long j11, long j12) {
        return m150955j(j11 ^ j12);
    }

    @InterfaceC35063f
    /* renamed from: s */
    public static final long m150971s(long j11, byte b11) {
        return C35702o1.m144654a(j11, m150955j(b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: u */
    public static final long m150973u(long j11, int i11) {
        return C35702o1.m144654a(j11, m150955j(i11 & 4294967295L));
    }

    @InterfaceC35063f
    /* renamed from: v */
    public static final long m150974v(long j11, short s11) {
        return C35702o1.m144654a(j11, m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @InterfaceC35063f
    /* renamed from: z */
    public static final long m150978z(long j11) {
        return m150955j(~j11);
    }

    @InterfaceC35063f
    /* renamed from: T */
    public static final C41555a0 m150933T(long j11, long j12) {
        return new C41555a0(j11, j12, null);
    }

    /* renamed from: b */
    public static final /* synthetic */ C36760x1 m150942b(long j11) {
        return new C36760x1(j11);
    }

    @InterfaceC35063f
    /* renamed from: c0 */
    public static final long m150945c0(long j11, long j12) {
        return m150955j(j11 * j12);
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final long m150957k(long j11) {
        return m150955j(j11 - 1);
    }

    @NotNull
    /* renamed from: l0 */
    public static String m150959l0(long j11) {
        return C35633j2.m144229t(j11, 10);
    }

    /* renamed from: q */
    public static boolean m150968q(long j11, Object obj) {
        return (obj instanceof C36760x1) && j11 == ((C36760x1) obj).m150980q0();
    }

    /* renamed from: r */
    public static final boolean m150969r(long j11, long j12) {
        return j11 == j12;
    }

    @InterfaceC35063f
    /* renamed from: y */
    public static final long m150977y(long j11) {
        return m150955j(j11 + 1);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C36760x1 c36760x1) {
        return C35633j2.m144223n(m150980q0(), c36760x1.m150980q0());
    }

    public boolean equals(Object obj) {
        return m150968q(this.f136664a, obj);
    }

    public int hashCode() {
        return m150976x(this.f136664a);
    }

    /* renamed from: q0 */
    public final /* synthetic */ long m150980q0() {
        return this.f136664a;
    }

    @NotNull
    public String toString() {
        return m150959l0(this.f136664a);
    }

    @InterfaceC36762y0
    @InterfaceC35064g
    public /* synthetic */ C36760x1(long j11) {
        this.f136664a = j11;
    }

    @InterfaceC35063f
    /* renamed from: H */
    public static final long m150925H(long j11, long j12) {
        return C35699n1.m144627a(j11, j12);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35063f
    /* renamed from: U */
    public static final C41555a0 m150934U(long j11, long j12) {
        return C41559c0.m168163X(j11, j12);
    }

    @InterfaceC35063f
    /* renamed from: W */
    public static final long m150936W(long j11, long j12) {
        return C35633j2.m144225p(j11, j12);
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static int m150947e(long j11, long j12) {
        return C35633j2.m144223n(j11, j12);
    }

    @InterfaceC35063f
    /* renamed from: g0 */
    public static final double m150950g0(long j11) {
        return C35633j2.m144226q(j11);
    }

    @InterfaceC35063f
    /* renamed from: h0 */
    public static final float m150952h0(long j11) {
        return (float) C35633j2.m144226q(j11);
    }

    @InterfaceC35063f
    /* renamed from: n */
    public static final long m150962n(long j11, long j12) {
        return C35633j2.m144224o(j11, j12);
    }

    @InterfaceC35063f
    /* renamed from: t */
    public static final long m150972t(long j11, long j12) {
        return C35702o1.m144654a(j11, j12);
    }

    /* renamed from: x */
    public static int m150976x(long j11) {
        return C0990a.m1535a(j11);
    }

    @InterfaceC35063f
    /* renamed from: d */
    public final int m150979d(long j11) {
        return C35633j2.m144223n(m150980q0(), j11);
    }

    @InterfaceC36762y0
    /* renamed from: w */
    public static /* synthetic */ void m150975w() {
    }

    @InterfaceC36762y0
    @InterfaceC35064g
    /* renamed from: j */
    public static long m150955j(long j11) {
        return j11;
    }

    @InterfaceC35063f
    /* renamed from: j0 */
    public static final long m150956j0(long j11) {
        return j11;
    }

    @InterfaceC35063f
    /* renamed from: o0 */
    public static final long m150965o0(long j11) {
        return j11;
    }
}
