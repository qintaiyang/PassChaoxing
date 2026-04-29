package c50;

import j50.InterfaceC35063f;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c50.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3133h extends C3132g {
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: K */
    public static final byte m5201K(byte b11, @NotNull byte... other) {
        C35645f0.m144276p(other, "other");
        for (byte b12 : other) {
            b11 = (byte) Math.max((int) b11, (int) b12);
        }
        return b11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: N */
    public static final double m5204N(double d11, @NotNull double... other) {
        C35645f0.m144276p(other, "other");
        for (double d12 : other) {
            d11 = Math.max(d11, d12);
        }
        return d11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Q */
    public static final float m5207Q(float f11, @NotNull float... other) {
        C35645f0.m144276p(other, "other");
        for (float f12 : other) {
            f11 = Math.max(f11, f12);
        }
        return f11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: T */
    public static final int m5210T(int i11, @NotNull int... other) {
        C35645f0.m144276p(other, "other");
        for (int i12 : other) {
            i11 = Math.max(i11, i12);
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: W */
    public static final long m5213W(long j11, @NotNull long... other) {
        C35645f0.m144276p(other, "other");
        for (long j12 : other) {
            j11 = Math.max(j11, j12);
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: X */
    public static <T extends Comparable<? super T>> T m5214X(@NotNull T a11, @NotNull T b11) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        return a11.compareTo(b11) >= 0 ? a11 : b11;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: Y */
    public static final <T extends Comparable<? super T>> T m5215Y(@NotNull T a11, @NotNull T b11, @NotNull T c11) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        C35645f0.m144276p(c11, "c");
        return (T) m5214X(a11, m5214X(b11, c11));
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: Z */
    public static final <T extends Comparable<? super T>> T m5216Z(@NotNull T a11, @NotNull T... other) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(other, "other");
        for (T t11 : other) {
            a11 = (T) m5214X(a11, t11);
        }
        return a11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: c0 */
    public static final short m5219c0(short s11, @NotNull short... other) {
        C35645f0.m144276p(other, "other");
        for (short s12 : other) {
            s11 = (short) Math.max((int) s11, (int) s12);
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: f0 */
    public static final byte m5222f0(byte b11, @NotNull byte... other) {
        C35645f0.m144276p(other, "other");
        for (byte b12 : other) {
            b11 = (byte) Math.min((int) b11, (int) b12);
        }
        return b11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: i0 */
    public static final double m5225i0(double d11, @NotNull double... other) {
        C35645f0.m144276p(other, "other");
        for (double d12 : other) {
            d11 = Math.min(d11, d12);
        }
        return d11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: l0 */
    public static final float m5228l0(float f11, @NotNull float... other) {
        C35645f0.m144276p(other, "other");
        for (float f12 : other) {
            f11 = Math.min(f11, f12);
        }
        return f11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: o0 */
    public static final int m5231o0(int i11, @NotNull int... other) {
        C35645f0.m144276p(other, "other");
        for (int i12 : other) {
            i11 = Math.min(i11, i12);
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: r0 */
    public static final long m5234r0(long j11, @NotNull long... other) {
        C35645f0.m144276p(other, "other");
        for (long j12 : other) {
            j11 = Math.min(j11, j12);
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: s0 */
    public static final <T extends Comparable<? super T>> T m5235s0(@NotNull T a11, @NotNull T b11) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        return a11.compareTo(b11) <= 0 ? a11 : b11;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: t0 */
    public static final <T extends Comparable<? super T>> T m5236t0(@NotNull T a11, @NotNull T b11, @NotNull T c11) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        C35645f0.m144276p(c11, "c");
        return (T) m5235s0(a11, m5235s0(b11, c11));
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: u0 */
    public static final <T extends Comparable<? super T>> T m5237u0(@NotNull T a11, @NotNull T... other) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(other, "other");
        for (T t11 : other) {
            a11 = (T) m5235s0(a11, t11);
        }
        return a11;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: x0 */
    public static final short m5240x0(short s11, @NotNull short... other) {
        C35645f0.m144276p(other, "other");
        for (short s12 : other) {
            s11 = (short) Math.min((int) s11, (int) s12);
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: I */
    public static final byte m5199I(byte b11, byte b12) {
        return (byte) Math.max((int) b11, (int) b12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: J */
    public static final byte m5200J(byte b11, byte b12, byte b13) {
        return (byte) Math.max((int) b11, Math.max((int) b12, (int) b13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: L */
    public static final double m5202L(double d11, double d12) {
        return Math.max(d11, d12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: M */
    public static final double m5203M(double d11, double d12, double d13) {
        return Math.max(d11, Math.max(d12, d13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: O */
    public static final float m5205O(float f11, float f12) {
        return Math.max(f11, f12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: P */
    public static final float m5206P(float f11, float f12, float f13) {
        return Math.max(f11, Math.max(f12, f13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: R */
    public static final int m5208R(int i11, int i12) {
        return Math.max(i11, i12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: S */
    public static final int m5209S(int i11, int i12, int i13) {
        return Math.max(i11, Math.max(i12, i13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: U */
    public static final long m5211U(long j11, long j12) {
        return Math.max(j11, j12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: V */
    public static final long m5212V(long j11, long j12, long j13) {
        return Math.max(j11, Math.max(j12, j13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: a0 */
    public static final short m5217a0(short s11, short s12) {
        return (short) Math.max((int) s11, (int) s12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: b0 */
    public static final short m5218b0(short s11, short s12, short s13) {
        return (short) Math.max((int) s11, Math.max((int) s12, (int) s13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: d0 */
    public static final byte m5220d0(byte b11, byte b12) {
        return (byte) Math.min((int) b11, (int) b12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: e0 */
    public static final byte m5221e0(byte b11, byte b12, byte b13) {
        return (byte) Math.min((int) b11, Math.min((int) b12, (int) b13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: g0 */
    public static final double m5223g0(double d11, double d12) {
        return Math.min(d11, d12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: h0 */
    public static final double m5224h0(double d11, double d12, double d13) {
        return Math.min(d11, Math.min(d12, d13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: j0 */
    public static final float m5226j0(float f11, float f12) {
        return Math.min(f11, f12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: k0 */
    public static final float m5227k0(float f11, float f12, float f13) {
        return Math.min(f11, Math.min(f12, f13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: m0 */
    public static final int m5229m0(int i11, int i12) {
        return Math.min(i11, i12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: n0 */
    public static final int m5230n0(int i11, int i12, int i13) {
        return Math.min(i11, Math.min(i12, i13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: p0 */
    public static final long m5232p0(long j11, long j12) {
        return Math.min(j11, j12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: q0 */
    public static final long m5233q0(long j11, long j12, long j13) {
        return Math.min(j11, Math.min(j12, j13));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: v0 */
    public static final short m5238v0(short s11, short s12) {
        return (short) Math.min((int) s11, (int) s12);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: w0 */
    public static final short m5239w0(short s11, short s12, short s13) {
        return (short) Math.min((int) s11, Math.min((int) s12, (int) s13));
    }
}
