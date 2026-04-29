package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3696l extends JSONSchema {

    /* renamed from: o */
    public final BigDecimal f7019o;

    /* renamed from: p */
    public final long f7020p;

    /* renamed from: q */
    public final boolean f7021q;

    /* renamed from: r */
    public final BigDecimal f7022r;

    /* renamed from: s */
    public final long f7023s;

    /* renamed from: t */
    public final boolean f7024t;

    /* renamed from: u */
    public final BigDecimal f7025u;

    /* renamed from: v */
    public final long f7026v;

    /* renamed from: w */
    public final boolean f7027w;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3696l.class == obj.getClass()) {
            C3696l c3696l = (C3696l) obj;
            if (Objects.equals(this.f6978a, c3696l.f6978a) && Objects.equals(this.f6979b, c3696l.f6979b) && Objects.equals(this.f7019o, c3696l.f7019o) && Boolean.valueOf(this.f7021q).equals(Boolean.valueOf(c3696l.f7021q)) && Objects.equals(this.f7022r, c3696l.f7022r) && Boolean.valueOf(this.f7024t).equals(Boolean.valueOf(c3696l.f7024t)) && Objects.equals(this.f7025u, c3696l.f7025u)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: C */
    public C6065o mo7723C(double d10) {
        BigDecimal bigDecimal = this.f7019o;
        if (bigDecimal != null) {
            long j9 = this.f7020p;
            if (j9 != Long.MIN_VALUE) {
                boolean z9 = this.f7021q;
                double d11 = j9;
                if (!z9 ? d10 < d11 : d10 <= d11) {
                    return new C6065o(false, z9 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", bigDecimal, Double.valueOf(d10));
                }
            } else {
                double dDoubleValue = bigDecimal.doubleValue();
                boolean z10 = this.f7021q;
                if (!z10 ? d10 < dDoubleValue : d10 <= dDoubleValue) {
                    return new C6065o(false, z10 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", this.f7019o, Double.valueOf(d10));
                }
            }
        }
        BigDecimal bigDecimal2 = this.f7022r;
        if (bigDecimal2 != null) {
            long j10 = this.f7023s;
            if (j10 != Long.MIN_VALUE) {
                boolean z11 = this.f7024t;
                double d12 = j10;
                if (!z11 ? d10 > d12 : d10 >= d12) {
                    return new C6065o(false, z11 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", bigDecimal2, Double.valueOf(d10));
                }
            } else {
                double dDoubleValue2 = bigDecimal2.doubleValue();
                boolean z12 = this.f7024t;
                if (!z12 ? d10 > dDoubleValue2 : d10 >= dDoubleValue2) {
                    return new C6065o(false, z12 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", this.f7022r, Double.valueOf(d10));
                }
            }
        }
        BigDecimal bigDecimal3 = this.f7025u;
        if (bigDecimal3 != null) {
            long j11 = this.f7026v;
            if (j11 != Long.MIN_VALUE && d10 % j11 != 0.0d) {
                return new C6065o(false, "multipleOf not match, expect multipleOf %s, but %s", bigDecimal3, Double.valueOf(d10));
            }
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d10);
            if (bigDecimalValueOf.divideAndRemainder(this.f7025u)[1].abs().compareTo(BigDecimal.ZERO) > 0) {
                return new C6065o(false, "multipleOf not match, expect multipleOf %s, but %s", this.f7025u, bigDecimalValueOf);
            }
        }
        return JSONSchema.f6968e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0081, code lost:
    
        if (r11 == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0083, code lost:
    
        r9 = "exclusiveMaximum not match, expect >= %s, but %s";
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0091, code lost:
    
        return new p243j1.C6065o(false, r9, r6, java.lang.Long.valueOf(r14));
     */
    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6065o mo7724D(long j9) {
        BigDecimal bigDecimalValueOf;
        String str;
        BigDecimal bigDecimal = this.f7019o;
        if (bigDecimal != null) {
            long j10 = this.f7020p;
            if (j10 != Long.MIN_VALUE) {
                boolean z9 = this.f7021q;
                if (!z9 ? j9 < j10 : j9 <= j10) {
                    return new C6065o(false, z9 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", bigDecimal, Long.valueOf(j9));
                }
                bigDecimalValueOf = null;
            } else {
                bigDecimalValueOf = BigDecimal.valueOf(j9);
                if (!this.f7021q ? this.f7019o.compareTo(bigDecimalValueOf) > 0 : this.f7019o.compareTo(bigDecimalValueOf) >= 0) {
                    return new C6065o(false, this.f7021q ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", this.f7019o, Long.valueOf(j9));
                }
            }
        } else {
            bigDecimalValueOf = null;
        }
        BigDecimal bigDecimal2 = this.f7022r;
        if (bigDecimal2 != null) {
            long j11 = this.f7023s;
            str = "maximum not match, expect >= %s, but %s";
            if (j11 == Long.MIN_VALUE) {
                if (bigDecimalValueOf == null) {
                    bigDecimalValueOf = BigDecimal.valueOf(j9);
                }
                if (!this.f7024t ? this.f7022r.compareTo(bigDecimalValueOf) < 0 : this.f7022r.compareTo(bigDecimalValueOf) <= 0) {
                    return new C6065o(false, this.f7024t ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", this.f7022r, Long.valueOf(j9));
                }
            } else if ((r11 = this.f7024t)) {
            }
        }
        BigDecimal bigDecimal3 = this.f7025u;
        if (bigDecimal3 != null) {
            long j12 = this.f7026v;
            if (j12 != Long.MIN_VALUE && j9 % j12 != 0) {
                return new C6065o(false, "multipleOf not match, expect multipleOf %s, but %s", bigDecimal3, bigDecimalValueOf);
            }
            if (bigDecimalValueOf == null) {
                bigDecimalValueOf = BigDecimal.valueOf(j9);
            }
            if (bigDecimalValueOf.divideAndRemainder(this.f7025u)[1].abs().compareTo(BigDecimal.ZERO) > 0) {
                return new C6065o(false, "multipleOf not match, expect multipleOf %s, but %s", this.f7025u, Long.valueOf(j9));
            }
        }
        return JSONSchema.f6968e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: E */
    public C6065o mo7725E(Double d10) {
        return d10 == null ? JSONSchema.f6968e : mo7723C(d10.doubleValue());
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: F */
    public C6065o mo7726F(Float f10) {
        return f10 == null ? JSONSchema.f6968e : mo7723C(f10.doubleValue());
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: G */
    public C6065o mo7727G(Integer num) {
        return num == null ? JSONSchema.f6968e : mo7724D(num.longValue());
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: H */
    public C6065o mo7728H(Long l9) {
        return l9 == null ? JSONSchema.f6968e : mo7724D(l9.longValue());
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x008c, code lost:
    
        if (r6.f7024t == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x008e, code lost:
    
        r1 = "exclusiveMaximum not match, expect >= %s, but %s";
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0092, code lost:
    
        r1 = "maximum not match, expect >= %s, but %s";
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a0, code lost:
    
        return new p243j1.C6065o(false, r1, r6.f7022r, r7);
     */
    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6065o mo7729I(Object obj) {
        BigDecimal bigDecimal;
        if (obj == null) {
            return this.f7027w ? JSONSchema.f6969f : JSONSchema.f6968e;
        }
        if (!(obj instanceof Number)) {
            return this.f7027w ? JSONSchema.f6973j : JSONSchema.f6968e;
        }
        Number number = (Number) obj;
        if ((number instanceof Byte) || (number instanceof Short) || (number instanceof Integer) || (number instanceof Long)) {
            return mo7724D(number.longValue());
        }
        if ((number instanceof Float) || (number instanceof Double)) {
            return mo7723C(number.doubleValue());
        }
        if (number instanceof BigInteger) {
            bigDecimal = new BigDecimal((BigInteger) number);
        } else {
            if (!(number instanceof BigDecimal)) {
                return new C6065o(false, "expect type %s, but %s", JSONSchema.Type.Number, obj.getClass());
            }
            bigDecimal = (BigDecimal) number;
        }
        BigDecimal bigDecimal2 = this.f7019o;
        if (bigDecimal2 != null && (!this.f7021q ? bigDecimal2.compareTo(bigDecimal) <= 0 : bigDecimal2.compareTo(bigDecimal) < 0)) {
            return new C6065o(false, this.f7021q ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", this.f7019o, obj);
        }
        BigDecimal bigDecimal3 = this.f7022r;
        if (bigDecimal3 != null) {
            if (this.f7024t) {
            }
        }
        BigDecimal bigDecimal4 = this.f7025u;
        return (bigDecimal4 == null || bigDecimal.divideAndRemainder(bigDecimal4)[1].abs().compareTo(BigDecimal.ZERO) <= 0) ? JSONSchema.f6968e : new C6065o(false, "multipleOf not match, expect multipleOf %s, but %s", this.f7025u, bigDecimal);
    }

    public int hashCode() {
        return Objects.hash(this.f6978a, this.f6979b, this.f7019o, Boolean.valueOf(this.f7021q), this.f7022r, Boolean.valueOf(this.f7024t), this.f7025u);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.Number;
    }

    public C3696l(JSONObject jSONObject) {
        super(jSONObject);
        this.f7027w = "number".equals(jSONObject.get("type"));
        Object obj = jSONObject.get("exclusiveMinimum");
        BigDecimal bigDecimal = jSONObject.getBigDecimal("minimum");
        Boolean bool = Boolean.TRUE;
        if (obj == bool) {
            this.f7019o = bigDecimal;
            this.f7021q = true;
        } else if (obj instanceof Number) {
            this.f7019o = jSONObject.getBigDecimal("exclusiveMinimum");
            this.f7021q = true;
        } else {
            this.f7019o = bigDecimal;
            this.f7021q = false;
        }
        BigDecimal bigDecimal2 = this.f7019o;
        if (bigDecimal2 != null && bigDecimal2.equals(BigDecimal.valueOf(bigDecimal2.longValue()))) {
            this.f7020p = this.f7019o.longValue();
        } else {
            this.f7020p = Long.MIN_VALUE;
        }
        BigDecimal bigDecimal3 = jSONObject.getBigDecimal("maximum");
        Object obj2 = jSONObject.get("exclusiveMaximum");
        if (obj2 == bool) {
            this.f7022r = bigDecimal3;
            this.f7024t = true;
        } else if (obj2 instanceof Number) {
            this.f7022r = jSONObject.getBigDecimal("exclusiveMaximum");
            this.f7024t = true;
        } else {
            this.f7022r = bigDecimal3;
            this.f7024t = false;
        }
        BigDecimal bigDecimal4 = this.f7022r;
        if (bigDecimal4 != null && bigDecimal4.equals(BigDecimal.valueOf(bigDecimal4.longValue()))) {
            this.f7023s = this.f7022r.longValue();
        } else {
            this.f7023s = Long.MIN_VALUE;
        }
        BigDecimal bigDecimal5 = jSONObject.getBigDecimal("multipleOf");
        this.f7025u = bigDecimal5;
        if (bigDecimal5 == null) {
            this.f7026v = Long.MIN_VALUE;
            return;
        }
        long jLongValue = bigDecimal5.longValue();
        if (bigDecimal5.equals(BigDecimal.valueOf(jLongValue))) {
            this.f7026v = jLongValue;
        } else {
            this.f7026v = Long.MIN_VALUE;
        }
    }
}
