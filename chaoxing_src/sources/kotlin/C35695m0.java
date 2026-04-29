package kotlin;

import j50.InterfaceC35063f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35695m0 extends C35691l0 {
    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: F */
    public static final BigInteger m144571F(int i11) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(i11);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        return bigIntegerValueOf;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: A */
    public static final BigInteger m144566A(BigInteger bigInteger, int i11) {
        C35645f0.m144276p(bigInteger, "<this>");
        BigInteger bigIntegerShiftRight = bigInteger.shiftRight(i11);
        C35645f0.m144275o(bigIntegerShiftRight, "shiftRight(...)");
        return bigIntegerShiftRight;
    }

    @InterfaceC35063f
    /* renamed from: B */
    public static final BigInteger m144567B(BigInteger bigInteger, BigInteger other) {
        C35645f0.m144276p(bigInteger, "<this>");
        C35645f0.m144276p(other, "other");
        BigInteger bigIntegerMultiply = bigInteger.multiply(other);
        C35645f0.m144275o(bigIntegerMultiply, "multiply(...)");
        return bigIntegerMultiply;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: C */
    public static final BigDecimal m144568C(BigInteger bigInteger) {
        C35645f0.m144276p(bigInteger, "<this>");
        return new BigDecimal(bigInteger);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: D */
    public static final BigDecimal m144569D(BigInteger bigInteger, int i11, MathContext mathContext) {
        C35645f0.m144276p(bigInteger, "<this>");
        C35645f0.m144276p(mathContext, "mathContext");
        return new BigDecimal(bigInteger, i11, mathContext);
    }

    /* renamed from: E */
    public static /* synthetic */ BigDecimal m144570E(BigInteger bigInteger, int i11, MathContext mathContext, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        if ((i12 & 2) != 0) {
            mathContext = MathContext.UNLIMITED;
            C35645f0.m144275o(mathContext, "UNLIMITED");
        }
        C35645f0.m144276p(bigInteger, "<this>");
        C35645f0.m144276p(mathContext, "mathContext");
        return new BigDecimal(bigInteger, i11, mathContext);
    }

    @InterfaceC35063f
    /* renamed from: H */
    public static final BigInteger m144573H(BigInteger bigInteger) {
        C35645f0.m144276p(bigInteger, "<this>");
        BigInteger bigIntegerNegate = bigInteger.negate();
        C35645f0.m144275o(bigIntegerNegate, "negate(...)");
        return bigIntegerNegate;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: I */
    public static final BigInteger m144574I(BigInteger bigInteger, BigInteger other) {
        C35645f0.m144276p(bigInteger, "<this>");
        C35645f0.m144276p(other, "other");
        BigInteger bigIntegerXor = bigInteger.xor(other);
        C35645f0.m144275o(bigIntegerXor, "xor(...)");
        return bigIntegerXor;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: q */
    public static final BigInteger m144575q(BigInteger bigInteger, BigInteger other) {
        C35645f0.m144276p(bigInteger, "<this>");
        C35645f0.m144276p(other, "other");
        BigInteger bigIntegerAnd = bigInteger.and(other);
        C35645f0.m144275o(bigIntegerAnd, "and(...)");
        return bigIntegerAnd;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: r */
    public static final BigInteger m144576r(BigInteger bigInteger) {
        C35645f0.m144276p(bigInteger, "<this>");
        BigInteger bigIntegerSubtract = bigInteger.subtract(BigInteger.ONE);
        C35645f0.m144275o(bigIntegerSubtract, "subtract(...)");
        return bigIntegerSubtract;
    }

    @InterfaceC35063f
    /* renamed from: s */
    public static final BigInteger m144577s(BigInteger bigInteger, BigInteger other) {
        C35645f0.m144276p(bigInteger, "<this>");
        C35645f0.m144276p(other, "other");
        BigInteger bigIntegerDivide = bigInteger.divide(other);
        C35645f0.m144275o(bigIntegerDivide, "divide(...)");
        return bigIntegerDivide;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: t */
    public static final BigInteger m144578t(BigInteger bigInteger) {
        C35645f0.m144276p(bigInteger, "<this>");
        BigInteger bigIntegerAdd = bigInteger.add(BigInteger.ONE);
        C35645f0.m144275o(bigIntegerAdd, "add(...)");
        return bigIntegerAdd;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: u */
    public static final BigInteger m144579u(BigInteger bigInteger) {
        C35645f0.m144276p(bigInteger, "<this>");
        BigInteger bigIntegerNot = bigInteger.not();
        C35645f0.m144275o(bigIntegerNot, "not(...)");
        return bigIntegerNot;
    }

    @InterfaceC35063f
    /* renamed from: v */
    public static final BigInteger m144580v(BigInteger bigInteger, BigInteger other) {
        C35645f0.m144276p(bigInteger, "<this>");
        C35645f0.m144276p(other, "other");
        BigInteger bigIntegerSubtract = bigInteger.subtract(other);
        C35645f0.m144275o(bigIntegerSubtract, "subtract(...)");
        return bigIntegerSubtract;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: w */
    public static final BigInteger m144581w(BigInteger bigInteger, BigInteger other) {
        C35645f0.m144276p(bigInteger, "<this>");
        C35645f0.m144276p(other, "other");
        BigInteger bigIntegerOr = bigInteger.or(other);
        C35645f0.m144275o(bigIntegerOr, "or(...)");
        return bigIntegerOr;
    }

    @InterfaceC35063f
    /* renamed from: x */
    public static final BigInteger m144582x(BigInteger bigInteger, BigInteger other) {
        C35645f0.m144276p(bigInteger, "<this>");
        C35645f0.m144276p(other, "other");
        BigInteger bigIntegerAdd = bigInteger.add(other);
        C35645f0.m144275o(bigIntegerAdd, "add(...)");
        return bigIntegerAdd;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: y */
    public static final BigInteger m144583y(BigInteger bigInteger, BigInteger other) {
        C35645f0.m144276p(bigInteger, "<this>");
        C35645f0.m144276p(other, "other");
        BigInteger bigIntegerRemainder = bigInteger.remainder(other);
        C35645f0.m144275o(bigIntegerRemainder, "remainder(...)");
        return bigIntegerRemainder;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: z */
    public static final BigInteger m144584z(BigInteger bigInteger, int i11) {
        C35645f0.m144276p(bigInteger, "<this>");
        BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(i11);
        C35645f0.m144275o(bigIntegerShiftLeft, "shiftLeft(...)");
        return bigIntegerShiftLeft;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: G */
    public static final BigInteger m144572G(long j11) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j11);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        return bigIntegerValueOf;
    }
}
