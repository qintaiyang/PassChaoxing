package kotlin;

import j50.InterfaceC35063f;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35676v;
import kotlin.jvm.internal.C35682y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35701o0 extends C35698n0 {
    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: A0 */
    public static final float m144628A0(C35682y c35682y, int i11) {
        C35645f0.m144276p(c35682y, "<this>");
        return Float.intBitsToFloat(i11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: z0 */
    public static final double m144653z0(C35676v c35676v, long j11) {
        C35645f0.m144276p(c35676v, "<this>");
        return Double.longBitsToDouble(j11);
    }

    @InterfaceC35063f
    /* renamed from: B0 */
    public static final boolean m144629B0(double d11) {
        if (Math.abs(d11) <= Double.MAX_VALUE) {
            return true;
        }
        return false;
    }

    @InterfaceC35063f
    /* renamed from: C0 */
    public static final boolean m144630C0(float f11) {
        if (Math.abs(f11) <= Float.MAX_VALUE) {
            return true;
        }
        return false;
    }

    @InterfaceC35063f
    /* renamed from: D0 */
    public static final boolean m144631D0(double d11) {
        return Double.isInfinite(d11);
    }

    @InterfaceC35063f
    /* renamed from: E0 */
    public static final boolean m144632E0(float f11) {
        return Float.isInfinite(f11);
    }

    @InterfaceC35063f
    /* renamed from: F0 */
    public static final boolean m144633F0(double d11) {
        return Double.isNaN(d11);
    }

    @InterfaceC35063f
    /* renamed from: G0 */
    public static final boolean m144634G0(float f11) {
        return Float.isNaN(f11);
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: H0 */
    public static final int m144635H0(int i11, int i12) {
        return Integer.rotateLeft(i11, i12);
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: I0 */
    public static final long m144636I0(long j11, int i11) {
        return Long.rotateLeft(j11, i11);
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: J0 */
    public static final int m144637J0(int i11, int i12) {
        return Integer.rotateRight(i11, i12);
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: K0 */
    public static final long m144638K0(long j11, int i11) {
        return Long.rotateRight(j11, i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: L0 */
    public static final int m144639L0(int i11) {
        return Integer.highestOneBit(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: M0 */
    public static final long m144640M0(long j11) {
        return Long.highestOneBit(j11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: N0 */
    public static final int m144641N0(int i11) {
        return Integer.lowestOneBit(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: O0 */
    public static final long m144642O0(long j11) {
        return Long.lowestOneBit(j11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: P0 */
    public static final int m144643P0(float f11) {
        return Float.floatToIntBits(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: Q0 */
    public static final long m144644Q0(double d11) {
        return Double.doubleToLongBits(d11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: R0 */
    public static final int m144645R0(float f11) {
        return Float.floatToRawIntBits(f11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: S0 */
    public static final long m144646S0(double d11) {
        return Double.doubleToRawLongBits(d11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: t0 */
    public static final int m144647t0(int i11) {
        return Integer.numberOfLeadingZeros(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: u0 */
    public static final int m144648u0(long j11) {
        return Long.numberOfLeadingZeros(j11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: v0 */
    public static final int m144649v0(int i11) {
        return Integer.bitCount(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: w0 */
    public static final int m144650w0(long j11) {
        return Long.bitCount(j11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: x0 */
    public static final int m144651x0(int i11) {
        return Integer.numberOfTrailingZeros(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: y0 */
    public static final int m144652y0(long j11) {
        return Long.numberOfTrailingZeros(j11);
    }
}
