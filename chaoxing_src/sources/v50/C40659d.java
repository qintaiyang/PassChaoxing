package v50;

import j50.InterfaceC35063f;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC36742u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v50.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C40659d extends C40658c {
    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: B */
    public static final float m165419B(float f11) {
        return (float) Math.cos(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: B0 */
    public static final float m165420B0(float f11, float f12) {
        return Math.nextAfter(f11, f12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: D */
    public static final float m165423D(float f11) {
        return (float) Math.cosh(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: F */
    public static final float m165427F(float f11) {
        return (float) Math.exp(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: F0 */
    public static final double m165428F0(double d11, int i11) {
        return Math.pow(d11, i11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: G0 */
    public static final float m165430G0(float f11, float f12) {
        return (float) Math.pow(f11, f12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: H */
    public static final float m165431H(float f11) {
        return (float) Math.expm1(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: H0 */
    public static final float m165432H0(float f11, int i11) {
        return (float) Math.pow(f11, i11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: J */
    public static final float m165435J(float f11) {
        return (float) Math.floor(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: J0 */
    public static final float m165436J0(float f11) {
        return (float) Math.rint(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: N0 */
    public static final long m165444N0(float f11) {
        return m165442M0(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: R0 */
    public static final float m165452R0(float f11) {
        return (float) Math.sin(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: T0 */
    public static final float m165456T0(float f11) {
        return (float) Math.sinh(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: V0 */
    public static final float m165460V0(float f11) {
        return (float) Math.sqrt(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: X0 */
    public static final float m165464X0(float f11) {
        return (float) Math.tan(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: Z0 */
    public static final float m165468Z0(float f11) {
        return (float) Math.tanh(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: d */
    public static final float m165476d(float f11, float f12) {
        return (float) Math.IEEEremainder(f11, f12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: d1 */
    public static final double m165478d1(double d11, int i11) {
        return Math.copySign(d11, i11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: f0 */
    public static final float m165483f0(float f11, float f12) {
        return (float) Math.hypot(f11, f12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: f1 */
    public static final float m165484f1(float f11, int i11) {
        return Math.copySign(f11, i11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: h0 */
    public static final float m165488h0(float f11) {
        return (float) Math.log(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: j */
    public static final float m165491j(float f11) {
        return (float) Math.acos(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: j0 */
    public static final float m165492j0(float f11) {
        return (float) Math.log1p(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: l */
    public static final float m165495l(float f11) {
        return (float) m165493k(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: l0 */
    public static final float m165496l0(float f11, float f12) {
        if (f12 <= 0.0f || f12 == 1.0f) {
            return Float.NaN;
        }
        return (float) (Math.log(f11) / Math.log(f12));
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: n */
    public static final float m165499n(float f11) {
        return (float) Math.asin(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: n0 */
    public static final float m165500n0(float f11) {
        return (float) Math.log10(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: p */
    public static final float m165503p(float f11) {
        return (float) m165501o(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: p0 */
    public static final float m165504p0(float f11) {
        return (float) (Math.log(f11) / C40656a.f148280b);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: r */
    public static final float m165507r(float f11) {
        return (float) Math.atan(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: t */
    public static final float m165511t(float f11, float f12) {
        return (float) Math.atan2(f11, f12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: v */
    public static final float m165515v(float f11) {
        return (float) m165513u(f11);
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35063f
    /* renamed from: x */
    public static final float m165519x(float f11) {
        return (float) Math.cbrt(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: z */
    public static final float m165523z(float f11) {
        return (float) Math.ceil(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: k */
    public static final double m165493k(double d11) {
        if (d11 < 1.0d) {
            return Double.NaN;
        }
        if (d11 > C40656a.f148284f) {
            return Math.log(d11) + C40656a.f148280b;
        }
        double d12 = 1;
        double d13 = d11 - d12;
        if (d13 >= C40656a.f148283e) {
            return Math.log(d11 + Math.sqrt((d11 * d11) - d12));
        }
        double dSqrt = Math.sqrt(d13);
        if (dSqrt >= C40656a.f148282d) {
            dSqrt -= ((dSqrt * dSqrt) * dSqrt) / 12;
        }
        return Math.sqrt(2.0d) * dSqrt;
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: k0 */
    public static final double m165494k0(double d11, double d12) {
        if (d12 <= 0.0d || d12 == 1.0d) {
            return Double.NaN;
        }
        return Math.log(d11) / Math.log(d12);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: o */
    public static final double m165501o(double d11) {
        double d12 = C40656a.f148283e;
        if (d11 < d12) {
            return d11 <= (-d12) ? -m165501o(-d11) : Math.abs(d11) >= C40656a.f148282d ? d11 - (((d11 * d11) * d11) / 6) : d11;
        }
        if (d11 <= C40656a.f148285g) {
            return Math.log(d11 + Math.sqrt((d11 * d11) + 1));
        }
        if (d11 > C40656a.f148284f) {
            return Math.log(d11) + C40656a.f148280b;
        }
        double d13 = d11 * 2;
        return Math.log(d13 + (1 / d13));
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: y0 */
    public static final double m165522y0(double d11) {
        return Math.nextAfter(d11, Double.NEGATIVE_INFINITY);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: z0 */
    public static final float m165524z0(float f11) {
        return Math.nextAfter(f11, Double.NEGATIVE_INFINITY);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: A */
    public static final double m165417A(double d11) {
        return Math.cos(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: A0 */
    public static final double m165418A0(double d11, double d12) {
        return Math.nextAfter(d11, d12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: C */
    public static final double m165421C(double d11) {
        return Math.cosh(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: C0 */
    public static final double m165422C0(double d11) {
        return Math.nextUp(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: D0 */
    public static final float m165424D0(float f11) {
        return Math.nextUp(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: E */
    public static final double m165425E(double d11) {
        return Math.exp(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: E0 */
    public static final double m165426E0(double d11, double d12) {
        return Math.pow(d11, d12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: G */
    public static final double m165429G(double d11) {
        return Math.expm1(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: I */
    public static final double m165433I(double d11) {
        return Math.floor(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: I0 */
    public static final double m165434I0(double d11) {
        return Math.rint(d11);
    }

    /* renamed from: K */
    public static final double m165437K(double d11) {
        return Math.abs(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: K0 */
    public static int m165438K0(double d11) {
        if (!Double.isNaN(d11)) {
            if (d11 > 2.147483647E9d) {
                return Integer.MAX_VALUE;
            }
            if (d11 < -2.147483648E9d) {
                return Integer.MIN_VALUE;
            }
            return (int) Math.round(d11);
        }
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    /* renamed from: L */
    public static final float m165439L(float f11) {
        return Math.abs(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: L0 */
    public static final int m165440L0(float f11) {
        if (!Float.isNaN(f11)) {
            return Math.round(f11);
        }
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    /* renamed from: M */
    public static final int m165441M(int i11) {
        return Math.abs(i11);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: M0 */
    public static long m165442M0(double d11) {
        if (!Double.isNaN(d11)) {
            return Math.round(d11);
        }
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    /* renamed from: N */
    public static final long m165443N(long j11) {
        return Math.abs(j11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: O0 */
    public static final double m165446O0(double d11) {
        return Math.signum(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: P0 */
    public static final float m165448P0(float f11) {
        return Math.signum(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: Q0 */
    public static final double m165450Q0(double d11) {
        return Math.sin(d11);
    }

    /* renamed from: S */
    public static final double m165453S(double d11) {
        return Math.signum(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: S0 */
    public static final double m165454S0(double d11) {
        return Math.sinh(d11);
    }

    /* renamed from: T */
    public static final float m165455T(float f11) {
        return Math.signum(f11);
    }

    /* renamed from: U */
    public static int m165457U(int i11) {
        return Integer.signum(i11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: U0 */
    public static final double m165458U0(double d11) {
        return Math.sqrt(d11);
    }

    /* renamed from: V */
    public static int m165459V(long j11) {
        return Long.signum(j11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: W0 */
    public static final double m165462W0(double d11) {
        return Math.tan(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: Y0 */
    public static final double m165466Y0(double d11) {
        return Math.tanh(d11);
    }

    /* renamed from: a0 */
    public static final double m165469a0(double d11) {
        return Math.ulp(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: a1 */
    public static final double m165470a1(double d11) {
        if (!Double.isNaN(d11) && !Double.isInfinite(d11)) {
            if (d11 > 0.0d) {
                return Math.floor(d11);
            }
            return Math.ceil(d11);
        }
        return d11;
    }

    /* renamed from: b0 */
    public static final float m165471b0(float f11) {
        return Math.ulp(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: b1 */
    public static final float m165472b1(float f11) {
        double dCeil;
        if (!Float.isNaN(f11) && !Float.isInfinite(f11)) {
            if (f11 > 0.0f) {
                dCeil = Math.floor(f11);
            } else {
                dCeil = Math.ceil(f11);
            }
            return (float) dCeil;
        }
        return f11;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: c */
    public static final double m165473c(double d11, double d12) {
        return Math.IEEEremainder(d11, d12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: c1 */
    public static final double m165475c1(double d11, double d12) {
        return Math.copySign(d11, d12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: e */
    public static final double m165479e(double d11) {
        return Math.abs(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: e0 */
    public static final double m165480e0(double d11, double d12) {
        return Math.hypot(d11, d12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: e1 */
    public static final float m165481e1(float f11, float f12) {
        return Math.copySign(f11, f12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: f */
    public static final float m165482f(float f11) {
        return Math.abs(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: g */
    public static final int m165485g(int i11) {
        return Math.abs(i11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: g0 */
    public static final double m165486g0(double d11) {
        return Math.log(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: h */
    public static final long m165487h(long j11) {
        return Math.abs(j11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: i */
    public static final double m165489i(double d11) {
        return Math.acos(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: i0 */
    public static final double m165490i0(double d11) {
        return Math.log1p(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: m */
    public static final double m165497m(double d11) {
        return Math.asin(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: m0 */
    public static final double m165498m0(double d11) {
        return Math.log10(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: o0 */
    public static final double m165502o0(double d11) {
        return Math.log(d11) / C40656a.f148280b;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: q */
    public static final double m165505q(double d11) {
        return Math.atan(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: q0 */
    public static final double m165506q0(double d11, double d12) {
        return Math.max(d11, d12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: r0 */
    public static final float m165508r0(float f11, float f12) {
        return Math.max(f11, f12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: s */
    public static final double m165509s(double d11, double d12) {
        return Math.atan2(d11, d12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: s0 */
    public static final int m165510s0(int i11, int i12) {
        return Math.max(i11, i12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: t0 */
    public static final long m165512t0(long j11, long j12) {
        return Math.max(j11, j12);
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: u */
    public static final double m165513u(double d11) {
        if (Math.abs(d11) < C40656a.f148283e) {
            if (Math.abs(d11) > C40656a.f148282d) {
                return d11 + (((d11 * d11) * d11) / 3);
            }
            return d11;
        }
        double d12 = 1;
        return Math.log((d12 + d11) / (d12 - d11)) / 2;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: u0 */
    public static final double m165514u0(double d11, double d12) {
        return Math.min(d11, d12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: v0 */
    public static final float m165516v0(float f11, float f12) {
        return Math.min(f11, f12);
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35063f
    /* renamed from: w */
    public static final double m165517w(double d11) {
        return Math.cbrt(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: w0 */
    public static final int m165518w0(int i11, int i12) {
        return Math.min(i11, i12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: x0 */
    public static final long m165520x0(long j11, long j12) {
        return Math.min(j11, j12);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: y */
    public static final double m165521y(double d11) {
        return Math.ceil(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: O */
    public static /* synthetic */ void m165445O(double d11) {
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: P */
    public static /* synthetic */ void m165447P(float f11) {
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: Q */
    public static /* synthetic */ void m165449Q(int i11) {
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: R */
    public static /* synthetic */ void m165451R(long j11) {
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: W */
    public static /* synthetic */ void m165461W(double d11) {
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: X */
    public static /* synthetic */ void m165463X(float f11) {
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: Y */
    public static /* synthetic */ void m165465Y(int i11) {
    }

    @InterfaceC35332b1(version = "1.2")
    /* renamed from: Z */
    public static /* synthetic */ void m165467Z(long j11) {
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: c0 */
    public static /* synthetic */ void m165474c0(double d11) {
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: d0 */
    public static /* synthetic */ void m165477d0(float f11) {
    }
}
