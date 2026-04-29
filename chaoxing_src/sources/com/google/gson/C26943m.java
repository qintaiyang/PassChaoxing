package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26943m extends AbstractC26866i {

    /* renamed from: a */
    public final Object f101488a;

    public C26943m(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f101488a = bool;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C26943m.class != obj.getClass()) {
            return false;
        }
        C26943m c26943m = (C26943m) obj;
        if (this.f101488a == null) {
            return c26943m.f101488a == null;
        }
        if (m108277E(this) && m108277E(c26943m)) {
            return mo108025t().longValue() == c26943m.mo108025t().longValue();
        }
        Object obj2 = this.f101488a;
        if (!(obj2 instanceof Number) || !(c26943m.f101488a instanceof Number)) {
            return obj2.equals(c26943m.f101488a);
        }
        double dDoubleValue = mo108025t().doubleValue();
        double dDoubleValue2 = c26943m.mo108025t().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    /* renamed from: E */
    public static boolean m108277E(C26943m c26943m) {
        Object obj = c26943m.f101488a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    /* renamed from: C */
    public boolean m108279C() {
        return this.f101488a instanceof Boolean;
    }

    /* renamed from: F */
    public boolean m108280F() {
        return this.f101488a instanceof Number;
    }

    /* renamed from: G */
    public boolean m108281G() {
        return this.f101488a instanceof String;
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: c */
    public BigDecimal mo108016c() {
        Object obj = this.f101488a;
        return obj instanceof BigDecimal ? (BigDecimal) obj : new BigDecimal(mo108027w());
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: d */
    public BigInteger mo108017d() {
        Object obj = this.f101488a;
        return obj instanceof BigInteger ? (BigInteger) obj : new BigInteger(mo108027w());
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f101488a == null) {
            return 31;
        }
        if (m108277E(this)) {
            jDoubleToLongBits = mo108025t().longValue();
        } else {
            Object obj = this.f101488a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(mo108025t().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: t */
    public Number mo108025t() {
        Object obj = this.f101488a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new LazilyParsedNumber((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: w */
    public String mo108027w() {
        Object obj = this.f101488a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (m108280F()) {
            return mo108025t().toString();
        }
        if (m108279C()) {
            return ((Boolean) this.f101488a).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f101488a.getClass());
    }

    public C26943m(Number number) {
        Objects.requireNonNull(number);
        this.f101488a = number;
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: e */
    public boolean mo108018e() {
        if (m108279C()) {
            return ((Boolean) this.f101488a).booleanValue();
        }
        return Boolean.parseBoolean(mo108027w());
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: f */
    public byte mo108019f() {
        if (m108280F()) {
            return mo108025t().byteValue();
        }
        return Byte.parseByte(mo108027w());
    }

    @Override // com.google.gson.AbstractC26866i
    @Deprecated
    /* renamed from: h */
    public char mo108020h() {
        String strMo108027w = mo108027w();
        if (!strMo108027w.isEmpty()) {
            return strMo108027w.charAt(0);
        }
        throw new UnsupportedOperationException("String value is empty");
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: i */
    public double mo108021i() {
        if (m108280F()) {
            return mo108025t().doubleValue();
        }
        return Double.parseDouble(mo108027w());
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: k */
    public float mo108022k() {
        if (m108280F()) {
            return mo108025t().floatValue();
        }
        return Float.parseFloat(mo108027w());
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: l */
    public int mo108023l() {
        if (m108280F()) {
            return mo108025t().intValue();
        }
        return Integer.parseInt(mo108027w());
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: s */
    public long mo108024s() {
        if (m108280F()) {
            return mo108025t().longValue();
        }
        return Long.parseLong(mo108027w());
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: u */
    public short mo108026u() {
        if (m108280F()) {
            return mo108025t().shortValue();
        }
        return Short.parseShort(mo108027w());
    }

    public C26943m(String str) {
        Objects.requireNonNull(str);
        this.f101488a = str;
    }

    public C26943m(Character ch2) {
        Objects.requireNonNull(ch2);
        this.f101488a = ch2.toString();
    }

    @Override // com.google.gson.AbstractC26866i
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public C26943m mo108015a() {
        return this;
    }
}
