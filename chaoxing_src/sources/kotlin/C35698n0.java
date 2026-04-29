package kotlin;

import j50.InterfaceC35063f;
import j50.InterfaceC35064g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35698n0 extends C35695m0 {
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: S */
    public static final long m144600S(byte b11, long j11) {
        long j12 = b11;
        long j13 = j12 / j11;
        return ((j12 ^ j11) >= 0 || j11 * j13 == j12) ? j13 : j13 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: T */
    public static final long m144601T(int i11, long j11) {
        long j12 = i11;
        long j13 = j12 / j11;
        return ((j12 ^ j11) >= 0 || j11 * j13 == j12) ? j13 : j13 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: U */
    public static final long m144602U(long j11, byte b11) {
        long j12 = b11;
        long j13 = j11 / j12;
        return ((j11 ^ j12) >= 0 || j12 * j13 == j11) ? j13 : j13 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: V */
    public static final long m144603V(long j11, int i11) {
        long j12 = i11;
        long j13 = j11 / j12;
        return ((j11 ^ j12) >= 0 || j12 * j13 == j11) ? j13 : j13 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: X */
    public static final long m144605X(long j11, short s11) {
        long j12 = s11;
        long j13 = j11 / j12;
        return ((j11 ^ j12) >= 0 || j12 * j13 == j11) ? j13 : j13 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: Y */
    public static final long m144606Y(short s11, long j11) {
        long j12 = s11;
        long j13 = j12 / j11;
        return ((j12 ^ j11) >= 0 || j11 * j13 == j12) ? j13 : j13 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: Z */
    public static final byte m144607Z(byte b11, byte b12) {
        int i11 = b11 % b12;
        return (byte) (i11 + (b12 & (((i11 ^ b12) & ((-i11) | i11)) >> 31)));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: a0 */
    public static final byte m144608a0(int i11, byte b11) {
        int i12 = i11 % b11;
        return (byte) (i12 + (b11 & (((i12 ^ b11) & ((-i12) | i12)) >> 31)));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: b0 */
    public static final byte m144609b0(long j11, byte b11) {
        long j12 = j11 % b11;
        return (byte) (j12 + (r0 & (((j12 ^ r0) & ((-j12) | j12)) >> 63)));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: c0 */
    public static final byte m144610c0(short s11, byte b11) {
        int i11 = s11 % b11;
        return (byte) (i11 + (b11 & (((i11 ^ b11) & ((-i11) | i11)) >> 31)));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: d0 */
    public static final double m144611d0(double d11, double d12) {
        double d13 = d11 % d12;
        return (d13 == 0.0d || Math.signum(d13) == Math.signum(d12)) ? d13 : d13 + d12;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: e0 */
    public static final double m144612e0(double d11, float f11) {
        double d12 = f11;
        double d13 = d11 % d12;
        return (d13 == 0.0d || Math.signum(d13) == Math.signum(d12)) ? d13 : d13 + d12;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: f0 */
    public static final double m144613f0(float f11, double d11) {
        double d12 = f11 % d11;
        return (d12 == 0.0d || Math.signum(d12) == Math.signum(d11)) ? d12 : d12 + d11;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: g0 */
    public static final float m144614g0(float f11, float f12) {
        float f13 = f11 % f12;
        return (f13 == 0.0f || Math.signum(f13) == Math.signum(f12)) ? f13 : f13 + f12;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: h0 */
    public static final int m144615h0(byte b11, int i11) {
        int i12 = b11 % i11;
        return i12 + (i11 & (((i12 ^ i11) & ((-i12) | i12)) >> 31));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: i0 */
    public static final int m144616i0(int i11, int i12) {
        int i13 = i11 % i12;
        return i13 + (i12 & (((i13 ^ i12) & ((-i13) | i13)) >> 31));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: j0 */
    public static final int m144617j0(long j11, int i11) {
        long j12 = i11;
        long j13 = j11 % j12;
        return (int) (j13 + (j12 & (((j13 ^ j12) & ((-j13) | j13)) >> 63)));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: k0 */
    public static final int m144618k0(short s11, int i11) {
        int i12 = s11 % i11;
        return i12 + (i11 & (((i12 ^ i11) & ((-i12) | i12)) >> 31));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: l0 */
    public static final long m144619l0(byte b11, long j11) {
        long j12 = b11 % j11;
        return j12 + (j11 & (((j12 ^ j11) & ((-j12) | j12)) >> 63));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: m0 */
    public static final long m144620m0(int i11, long j11) {
        long j12 = i11 % j11;
        return j12 + (j11 & (((j12 ^ j11) & ((-j12) | j12)) >> 63));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: n0 */
    public static final long m144621n0(long j11, long j12) {
        long j13 = j11 % j12;
        return j13 + (j12 & (((j13 ^ j12) & ((-j13) | j13)) >> 63));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: o0 */
    public static final long m144622o0(short s11, long j11) {
        long j12 = s11 % j11;
        return j12 + (j11 & (((j12 ^ j11) & ((-j12) | j12)) >> 63));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: p0 */
    public static final short m144623p0(byte b11, short s11) {
        int i11 = b11 % s11;
        return (short) (i11 + (s11 & (((i11 ^ s11) & ((-i11) | i11)) >> 31)));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: q0 */
    public static final short m144624q0(int i11, short s11) {
        int i12 = i11 % s11;
        return (short) (i12 + (s11 & (((i12 ^ s11) & ((-i12) | i12)) >> 31)));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: r0 */
    public static final short m144625r0(long j11, short s11) {
        long j12 = j11 % s11;
        return (short) (j12 + (r0 & (((j12 ^ r0) & ((-j12) | j12)) >> 63)));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: s0 */
    public static final short m144626s0(short s11, short s12) {
        int i11 = s11 % s12;
        return (short) (i11 + (s12 & (((i11 ^ s12) & ((-i11) | i11)) >> 31)));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: J */
    public static final int m144591J(byte b11, byte b12) {
        int i11 = b11 / b12;
        return ((b11 ^ b12) >= 0 || b12 * i11 == b11) ? i11 : i11 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: K */
    public static final int m144592K(byte b11, int i11) {
        int i12 = b11 / i11;
        return ((b11 ^ i11) >= 0 || i11 * i12 == b11) ? i12 : i12 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: L */
    public static final int m144593L(byte b11, short s11) {
        int i11 = b11 / s11;
        return ((b11 ^ s11) >= 0 || s11 * i11 == b11) ? i11 : i11 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: M */
    public static final int m144594M(int i11, byte b11) {
        int i12 = i11 / b11;
        return ((i11 ^ b11) >= 0 || b11 * i12 == i11) ? i12 : i12 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: N */
    public static final int m144595N(int i11, int i12) {
        int i13 = i11 / i12;
        return ((i11 ^ i12) >= 0 || i12 * i13 == i11) ? i13 : i13 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: O */
    public static final int m144596O(int i11, short s11) {
        int i12 = i11 / s11;
        return ((i11 ^ s11) >= 0 || s11 * i12 == i11) ? i12 : i12 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: P */
    public static final int m144597P(short s11, byte b11) {
        int i11 = s11 / b11;
        return ((s11 ^ b11) >= 0 || b11 * i11 == s11) ? i11 : i11 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: Q */
    public static final int m144598Q(short s11, int i11) {
        int i12 = s11 / i11;
        return ((s11 ^ i11) >= 0 || i11 * i12 == s11) ? i12 : i12 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: R */
    public static final int m144599R(short s11, short s12) {
        int i11 = s11 / s12;
        return ((s11 ^ s12) >= 0 || s12 * i11 == s11) ? i11 : i11 - 1;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35064g
    @InterfaceC35063f
    /* renamed from: W */
    public static final long m144604W(long j11, long j12) {
        long j13 = j11 / j12;
        return ((j11 ^ j12) >= 0 || j12 * j13 == j11) ? j13 : j13 - 1;
    }
}
