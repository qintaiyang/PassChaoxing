package kotlin;

import j50.InterfaceC35063f;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35691l0 {
    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: l */
    public static final BigDecimal m144556l(int i11) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(i11);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        return bigDecimalValueOf;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: a */
    public static final BigDecimal m144545a(BigDecimal bigDecimal) {
        C35645f0.m144276p(bigDecimal, "<this>");
        BigDecimal bigDecimalSubtract = bigDecimal.subtract(BigDecimal.ONE);
        C35645f0.m144275o(bigDecimalSubtract, "subtract(...)");
        return bigDecimalSubtract;
    }

    @InterfaceC35063f
    /* renamed from: b */
    public static final BigDecimal m144546b(BigDecimal bigDecimal, BigDecimal other) {
        C35645f0.m144276p(bigDecimal, "<this>");
        C35645f0.m144276p(other, "other");
        BigDecimal bigDecimalDivide = bigDecimal.divide(other, RoundingMode.HALF_EVEN);
        C35645f0.m144275o(bigDecimalDivide, "divide(...)");
        return bigDecimalDivide;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: c */
    public static final BigDecimal m144547c(BigDecimal bigDecimal) {
        C35645f0.m144276p(bigDecimal, "<this>");
        BigDecimal bigDecimalAdd = bigDecimal.add(BigDecimal.ONE);
        C35645f0.m144275o(bigDecimalAdd, "add(...)");
        return bigDecimalAdd;
    }

    @InterfaceC35063f
    /* renamed from: d */
    public static final BigDecimal m144548d(BigDecimal bigDecimal, BigDecimal other) {
        C35645f0.m144276p(bigDecimal, "<this>");
        C35645f0.m144276p(other, "other");
        BigDecimal bigDecimalSubtract = bigDecimal.subtract(other);
        C35645f0.m144275o(bigDecimalSubtract, "subtract(...)");
        return bigDecimalSubtract;
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final BigDecimal m144549e(BigDecimal bigDecimal, BigDecimal other) {
        C35645f0.m144276p(bigDecimal, "<this>");
        C35645f0.m144276p(other, "other");
        BigDecimal bigDecimalAdd = bigDecimal.add(other);
        C35645f0.m144275o(bigDecimalAdd, "add(...)");
        return bigDecimalAdd;
    }

    @InterfaceC35063f
    /* renamed from: f */
    public static final BigDecimal m144550f(BigDecimal bigDecimal, BigDecimal other) {
        C35645f0.m144276p(bigDecimal, "<this>");
        C35645f0.m144276p(other, "other");
        BigDecimal bigDecimalRemainder = bigDecimal.remainder(other);
        C35645f0.m144275o(bigDecimalRemainder, "remainder(...)");
        return bigDecimalRemainder;
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final BigDecimal m144551g(BigDecimal bigDecimal, BigDecimal other) {
        C35645f0.m144276p(bigDecimal, "<this>");
        C35645f0.m144276p(other, "other");
        BigDecimal bigDecimalMultiply = bigDecimal.multiply(other);
        C35645f0.m144275o(bigDecimalMultiply, "multiply(...)");
        return bigDecimalMultiply;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: h */
    public static final BigDecimal m144552h(double d11) {
        return new BigDecimal(String.valueOf(d11));
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: i */
    public static final BigDecimal m144553i(double d11, MathContext mathContext) {
        C35645f0.m144276p(mathContext, "mathContext");
        return new BigDecimal(String.valueOf(d11), mathContext);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: j */
    public static final BigDecimal m144554j(float f11) {
        return new BigDecimal(String.valueOf(f11));
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: k */
    public static final BigDecimal m144555k(float f11, MathContext mathContext) {
        C35645f0.m144276p(mathContext, "mathContext");
        return new BigDecimal(String.valueOf(f11), mathContext);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: m */
    public static final BigDecimal m144557m(int i11, MathContext mathContext) {
        C35645f0.m144276p(mathContext, "mathContext");
        return new BigDecimal(i11, mathContext);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: o */
    public static final BigDecimal m144559o(long j11, MathContext mathContext) {
        C35645f0.m144276p(mathContext, "mathContext");
        return new BigDecimal(j11, mathContext);
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final BigDecimal m144560p(BigDecimal bigDecimal) {
        C35645f0.m144276p(bigDecimal, "<this>");
        BigDecimal bigDecimalNegate = bigDecimal.negate();
        C35645f0.m144275o(bigDecimalNegate, "negate(...)");
        return bigDecimalNegate;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: n */
    public static final BigDecimal m144558n(long j11) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(j11);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        return bigDecimalValueOf;
    }
}
