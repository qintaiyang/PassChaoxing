package kotlin;

import j50.InterfaceC35063f;
import j50.InterfaceC35064g;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38923h;
import y50.C41559c0;
import y50.C41580x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.5")
@InterfaceC38923h
/* renamed from: kotlin.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35705p1 implements Comparable<C35705p1> {

    /* renamed from: b */
    @NotNull
    public static final a f133761b = new a(null);

    /* renamed from: c */
    public static final byte f133762c = 0;

    /* renamed from: d */
    public static final byte f133763d = -1;

    /* renamed from: e */
    public static final int f133764e = 1;

    /* renamed from: f */
    public static final int f133765f = 8;

    /* renamed from: a */
    public final byte f133766a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.p1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @InterfaceC35063f
    /* renamed from: B */
    public static final long m144670B(byte b11, long j11) {
        return C36760x1.m150955j(C36760x1.m150955j(b11 & 255) - j11);
    }

    @InterfaceC35063f
    /* renamed from: H */
    public static final long m144674H(byte b11, long j11) {
        return C35699n1.m144627a(C36760x1.m150955j(b11 & 255), j11);
    }

    @InterfaceC35063f
    /* renamed from: M */
    public static final byte m144677M(byte b11, byte b12) {
        return m144704j((byte) (b11 | b12));
    }

    @InterfaceC35063f
    /* renamed from: O */
    public static final long m144679O(byte b11, long j11) {
        return C36760x1.m150955j(C36760x1.m150955j(b11 & 255) + j11);
    }

    @InterfaceC35063f
    /* renamed from: W */
    public static final long m144685W(byte b11, long j11) {
        return C35699n1.m144627a(C36760x1.m150955j(b11 & 255), j11);
    }

    @InterfaceC35063f
    /* renamed from: a */
    public static final byte m144689a(byte b11, byte b12) {
        return m144704j((byte) (b11 & b12));
    }

    @InterfaceC35063f
    /* renamed from: a0 */
    public static final long m144690a0(byte b11, long j11) {
        return C36760x1.m150955j(C36760x1.m150955j(b11 & 255) * j11);
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final int m144696e(byte b11, long j11) {
        return Long.compare(C36760x1.m150955j(b11 & 255) ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    @InterfaceC35063f
    /* renamed from: h0 */
    public static final long m144701h0(byte b11) {
        return b11 & 255;
    }

    @InterfaceC35063f
    /* renamed from: i0 */
    public static final short m144703i0(byte b11) {
        return (short) (b11 & 255);
    }

    @InterfaceC35063f
    /* renamed from: m0 */
    public static final long m144710m0(byte b11) {
        return C36760x1.m150955j(b11 & 255);
    }

    @InterfaceC35063f
    /* renamed from: n */
    public static final long m144711n(byte b11, long j11) {
        return C35702o1.m144654a(C36760x1.m150955j(b11 & 255), j11);
    }

    @InterfaceC35063f
    /* renamed from: n0 */
    public static final short m144712n0(byte b11) {
        return C35467d2.m143601j((short) (b11 & 255));
    }

    @InterfaceC35063f
    /* renamed from: p0 */
    public static final byte m144715p0(byte b11, byte b12) {
        return m144704j((byte) (b11 ^ b12));
    }

    @InterfaceC35063f
    /* renamed from: t */
    public static final long m144719t(byte b11, long j11) {
        return C35702o1.m144654a(C36760x1.m150955j(b11 & 255), j11);
    }

    @InterfaceC35063f
    /* renamed from: z */
    public static final byte m144725z(byte b11) {
        return m144704j((byte) (~b11));
    }

    @InterfaceC35063f
    /* renamed from: A */
    public static final int m144669A(byte b11, byte b12) {
        return C36649t1.m149667j(C36649t1.m149667j(b11 & 255) - C36649t1.m149667j(b12 & 255));
    }

    @InterfaceC35063f
    /* renamed from: C */
    public static final int m144671C(byte b11, int i11) {
        return C36649t1.m149667j(C36649t1.m149667j(b11 & 255) - i11);
    }

    @InterfaceC35063f
    /* renamed from: F */
    public static final int m144672F(byte b11, short s11) {
        return C36649t1.m149667j(C36649t1.m149667j(b11 & 255) - C36649t1.m149667j(s11 & C35467d2.f133506d));
    }

    @InterfaceC35063f
    /* renamed from: G */
    public static final byte m144673G(byte b11, byte b12) {
        return m144704j((byte) C35696m1.m144585a(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(b12 & 255)));
    }

    @InterfaceC35063f
    /* renamed from: I */
    public static final int m144675I(byte b11, int i11) {
        return C35696m1.m144585a(C36649t1.m149667j(b11 & 255), i11);
    }

    @InterfaceC35063f
    /* renamed from: L */
    public static final short m144676L(byte b11, short s11) {
        return C35467d2.m143601j((short) C35696m1.m144585a(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(s11 & C35467d2.f133506d)));
    }

    @InterfaceC35063f
    /* renamed from: N */
    public static final int m144678N(byte b11, byte b12) {
        return C36649t1.m149667j(C36649t1.m149667j(b11 & 255) + C36649t1.m149667j(b12 & 255));
    }

    @InterfaceC35063f
    /* renamed from: P */
    public static final int m144680P(byte b11, int i11) {
        return C36649t1.m149667j(C36649t1.m149667j(b11 & 255) + i11);
    }

    @InterfaceC35063f
    /* renamed from: R */
    public static final int m144681R(byte b11, short s11) {
        return C36649t1.m149667j(C36649t1.m149667j(b11 & 255) + C36649t1.m149667j(s11 & C35467d2.f133506d));
    }

    @InterfaceC35063f
    /* renamed from: T */
    public static final C41580x m144682T(byte b11, byte b12) {
        return new C41580x(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(b12 & 255), null);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35063f
    /* renamed from: U */
    public static final C41580x m144683U(byte b11, byte b12) {
        return C41559c0.m168161V(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(b12 & 255));
    }

    @InterfaceC35063f
    /* renamed from: V */
    public static final int m144684V(byte b11, byte b12) {
        return C35696m1.m144585a(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(b12 & 255));
    }

    @InterfaceC35063f
    /* renamed from: X */
    public static final int m144686X(byte b11, int i11) {
        return C35696m1.m144585a(C36649t1.m149667j(b11 & 255), i11);
    }

    @InterfaceC35063f
    /* renamed from: Y */
    public static final int m144687Y(byte b11, short s11) {
        return C35696m1.m144585a(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(s11 & C35467d2.f133506d));
    }

    @InterfaceC35063f
    /* renamed from: Z */
    public static final int m144688Z(byte b11, byte b12) {
        return C36649t1.m149667j(C36649t1.m149667j(b11 & 255) * C36649t1.m149667j(b12 & 255));
    }

    /* renamed from: b */
    public static final /* synthetic */ C35705p1 m144691b(byte b11) {
        return new C35705p1(b11);
    }

    @InterfaceC35063f
    /* renamed from: b0 */
    public static final int m144692b0(byte b11, int i11) {
        return C36649t1.m149667j(C36649t1.m149667j(b11 & 255) * i11);
    }

    @InterfaceC35063f
    /* renamed from: c0 */
    public static final int m144693c0(byte b11, short s11) {
        return C36649t1.m149667j(C36649t1.m149667j(b11 & 255) * C36649t1.m149667j(s11 & C35467d2.f133506d));
    }

    @InterfaceC35063f
    /* renamed from: d */
    public static int m144694d(byte b11, byte b12) {
        return C35645f0.m144280t(b11 & 255, b12 & 255);
    }

    @InterfaceC35063f
    /* renamed from: e0 */
    public static final double m144697e0(byte b11) {
        return C35633j2.m144217h(b11 & 255);
    }

    @InterfaceC35063f
    /* renamed from: f0 */
    public static final float m144698f0(byte b11) {
        return (float) C35633j2.m144217h(b11 & 255);
    }

    @InterfaceC35063f
    /* renamed from: g0 */
    public static final int m144699g0(byte b11) {
        return b11 & 255;
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final int m144700h(byte b11, int i11) {
        return Integer.compare(C36649t1.m149667j(b11 & 255) ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
    }

    @InterfaceC35063f
    /* renamed from: i */
    public static final int m144702i(byte b11, short s11) {
        return C35645f0.m144280t(b11 & 255, s11 & C35467d2.f133506d);
    }

    @NotNull
    /* renamed from: j0 */
    public static String m144705j0(byte b11) {
        return String.valueOf(b11 & 255);
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final byte m144706k(byte b11) {
        return m144704j((byte) (b11 - 1));
    }

    @InterfaceC35063f
    /* renamed from: l0 */
    public static final int m144708l0(byte b11) {
        return C36649t1.m149667j(b11 & 255);
    }

    @InterfaceC35063f
    /* renamed from: m */
    public static final int m144709m(byte b11, byte b12) {
        return C35692l1.m144561a(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(b12 & 255));
    }

    @InterfaceC35063f
    /* renamed from: o */
    public static final int m144713o(byte b11, int i11) {
        return C35692l1.m144561a(C36649t1.m149667j(b11 & 255), i11);
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final int m144714p(byte b11, short s11) {
        return C35692l1.m144561a(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(s11 & C35467d2.f133506d));
    }

    /* renamed from: q */
    public static boolean m144716q(byte b11, Object obj) {
        return (obj instanceof C35705p1) && b11 == ((C35705p1) obj).m144727o0();
    }

    /* renamed from: r */
    public static final boolean m144717r(byte b11, byte b12) {
        return b11 == b12;
    }

    @InterfaceC35063f
    /* renamed from: s */
    public static final int m144718s(byte b11, byte b12) {
        return C35692l1.m144561a(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(b12 & 255));
    }

    @InterfaceC35063f
    /* renamed from: u */
    public static final int m144720u(byte b11, int i11) {
        return C35692l1.m144561a(C36649t1.m149667j(b11 & 255), i11);
    }

    @InterfaceC35063f
    /* renamed from: v */
    public static final int m144721v(byte b11, short s11) {
        return C35692l1.m144561a(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(s11 & C35467d2.f133506d));
    }

    @InterfaceC35063f
    /* renamed from: y */
    public static final byte m144724y(byte b11) {
        return m144704j((byte) (b11 + 1));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C35705p1 c35705p1) {
        return C35645f0.m144280t(m144727o0() & 255, c35705p1.m144727o0() & 255);
    }

    public boolean equals(Object obj) {
        return m144716q(this.f133766a, obj);
    }

    public int hashCode() {
        return m144723x(this.f133766a);
    }

    /* renamed from: o0 */
    public final /* synthetic */ byte m144727o0() {
        return this.f133766a;
    }

    @NotNull
    public String toString() {
        return m144705j0(this.f133766a);
    }

    @InterfaceC36762y0
    @InterfaceC35064g
    public /* synthetic */ C35705p1(byte b11) {
        this.f133766a = b11;
    }

    @InterfaceC35063f
    /* renamed from: c */
    public final int m144726c(byte b11) {
        return C35645f0.m144280t(m144727o0() & 255, b11 & 255);
    }

    @InterfaceC36762y0
    /* renamed from: w */
    public static /* synthetic */ void m144722w() {
    }

    @InterfaceC35063f
    /* renamed from: d0 */
    public static final byte m144695d0(byte b11) {
        return b11;
    }

    @InterfaceC36762y0
    @InterfaceC35064g
    /* renamed from: j */
    public static byte m144704j(byte b11) {
        return b11;
    }

    @InterfaceC35063f
    /* renamed from: k0 */
    public static final byte m144707k0(byte b11) {
        return b11;
    }

    /* renamed from: x */
    public static int m144723x(byte b11) {
        return b11;
    }
}
