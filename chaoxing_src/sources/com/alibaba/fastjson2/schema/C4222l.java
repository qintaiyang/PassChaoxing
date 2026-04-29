package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4222l extends JSONSchema {

    /* renamed from: o */
    public final BigDecimal f8746o;

    /* renamed from: p */
    public final long f8747p;

    /* renamed from: q */
    public final boolean f8748q;

    /* renamed from: r */
    public final BigDecimal f8749r;

    /* renamed from: s */
    public final long f8750s;

    /* renamed from: t */
    public final boolean f8751t;

    /* renamed from: u */
    public final BigDecimal f8752u;

    /* renamed from: v */
    public final long f8753v;

    /* renamed from: w */
    public final boolean f8754w;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4222l.class == obj.getClass()) {
            C4222l c4222l = (C4222l) obj;
            if (Objects.equals(this.f8705a, c4222l.f8705a) && Objects.equals(this.f8706b, c4222l.f8706b) && Objects.equals(this.f8746o, c4222l.f8746o) && Boolean.valueOf(this.f8748q).equals(Boolean.valueOf(c4222l.f8748q)) && Objects.equals(this.f8749r, c4222l.f8749r) && Boolean.valueOf(this.f8751t).equals(Boolean.valueOf(c4222l.f8751t)) && Objects.equals(this.f8752u, c4222l.f8752u)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: C */
    public C35025o mo11005C(double d11) {
        BigDecimal bigDecimal = this.f8746o;
        if (bigDecimal != null) {
            long j11 = this.f8747p;
            if (j11 != Long.MIN_VALUE) {
                boolean z11 = this.f8748q;
                double d12 = j11;
                if (!z11 ? d11 < d12 : d11 <= d12) {
                    return new C35025o(false, z11 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", bigDecimal, Double.valueOf(d11));
                }
            } else {
                double dDoubleValue = bigDecimal.doubleValue();
                boolean z12 = this.f8748q;
                if (!z12 ? d11 < dDoubleValue : d11 <= dDoubleValue) {
                    return new C35025o(false, z12 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", this.f8746o, Double.valueOf(d11));
                }
            }
        }
        BigDecimal bigDecimal2 = this.f8749r;
        if (bigDecimal2 != null) {
            long j12 = this.f8750s;
            if (j12 != Long.MIN_VALUE) {
                boolean z13 = this.f8751t;
                double d13 = j12;
                if (!z13 ? d11 > d13 : d11 >= d13) {
                    return new C35025o(false, z13 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", bigDecimal2, Double.valueOf(d11));
                }
            } else {
                double dDoubleValue2 = bigDecimal2.doubleValue();
                boolean z14 = this.f8751t;
                if (!z14 ? d11 > dDoubleValue2 : d11 >= dDoubleValue2) {
                    return new C35025o(false, z14 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", this.f8749r, Double.valueOf(d11));
                }
            }
        }
        BigDecimal bigDecimal3 = this.f8752u;
        if (bigDecimal3 != null) {
            long j13 = this.f8753v;
            if (j13 != Long.MIN_VALUE && d11 % j13 != 0.0d) {
                return new C35025o(false, "multipleOf not match, expect multipleOf %s, but %s", bigDecimal3, Double.valueOf(d11));
            }
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d11);
            if (bigDecimalValueOf.divideAndRemainder(this.f8752u)[1].abs().compareTo(BigDecimal.ZERO) > 0) {
                return new C35025o(false, "multipleOf not match, expect multipleOf %s, but %s", this.f8752u, bigDecimalValueOf);
            }
        }
        return JSONSchema.f8695e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0081, code lost:
    
        if (r11 == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0083, code lost:
    
        r9 = "exclusiveMaximum not match, expect >= %s, but %s";
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0091, code lost:
    
        return new p670j1.C35025o(false, r9, r6, java.lang.Long.valueOf(r14));
     */
    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C35025o mo11006D(long j11) {
        BigDecimal bigDecimalValueOf;
        String str;
        BigDecimal bigDecimal = this.f8746o;
        if (bigDecimal != null) {
            long j12 = this.f8747p;
            if (j12 != Long.MIN_VALUE) {
                boolean z11 = this.f8748q;
                if (!z11 ? j11 < j12 : j11 <= j12) {
                    return new C35025o(false, z11 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", bigDecimal, Long.valueOf(j11));
                }
                bigDecimalValueOf = null;
            } else {
                bigDecimalValueOf = BigDecimal.valueOf(j11);
                if (!this.f8748q ? this.f8746o.compareTo(bigDecimalValueOf) > 0 : this.f8746o.compareTo(bigDecimalValueOf) >= 0) {
                    return new C35025o(false, this.f8748q ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", this.f8746o, Long.valueOf(j11));
                }
            }
        } else {
            bigDecimalValueOf = null;
        }
        BigDecimal bigDecimal2 = this.f8749r;
        if (bigDecimal2 != null) {
            long j13 = this.f8750s;
            str = "maximum not match, expect >= %s, but %s";
            if (j13 == Long.MIN_VALUE) {
                if (bigDecimalValueOf == null) {
                    bigDecimalValueOf = BigDecimal.valueOf(j11);
                }
                if (!this.f8751t ? this.f8749r.compareTo(bigDecimalValueOf) < 0 : this.f8749r.compareTo(bigDecimalValueOf) <= 0) {
                    return new C35025o(false, this.f8751t ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", this.f8749r, Long.valueOf(j11));
                }
            } else if ((r11 = this.f8751t)) {
            }
        }
        BigDecimal bigDecimal3 = this.f8752u;
        if (bigDecimal3 != null) {
            long j14 = this.f8753v;
            if (j14 != Long.MIN_VALUE && j11 % j14 != 0) {
                return new C35025o(false, "multipleOf not match, expect multipleOf %s, but %s", bigDecimal3, bigDecimalValueOf);
            }
            if (bigDecimalValueOf == null) {
                bigDecimalValueOf = BigDecimal.valueOf(j11);
            }
            if (bigDecimalValueOf.divideAndRemainder(this.f8752u)[1].abs().compareTo(BigDecimal.ZERO) > 0) {
                return new C35025o(false, "multipleOf not match, expect multipleOf %s, but %s", this.f8752u, Long.valueOf(j11));
            }
        }
        return JSONSchema.f8695e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: E */
    public C35025o mo11007E(Double d11) {
        return d11 == null ? JSONSchema.f8695e : mo11005C(d11.doubleValue());
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: F */
    public C35025o mo11008F(Float f11) {
        return f11 == null ? JSONSchema.f8695e : mo11005C(f11.doubleValue());
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: G */
    public C35025o mo11009G(Integer num) {
        return num == null ? JSONSchema.f8695e : mo11006D(num.longValue());
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: H */
    public C35025o mo11010H(Long l11) {
        return l11 == null ? JSONSchema.f8695e : mo11006D(l11.longValue());
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x008c, code lost:
    
        if (r6.f8751t == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x008e, code lost:
    
        r1 = "exclusiveMaximum not match, expect >= %s, but %s";
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0092, code lost:
    
        r1 = "maximum not match, expect >= %s, but %s";
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a0, code lost:
    
        return new p670j1.C35025o(false, r1, r6.f8749r, r7);
     */
    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C35025o mo11011I(Object obj) {
        BigDecimal bigDecimal;
        if (obj == null) {
            return this.f8754w ? JSONSchema.f8696f : JSONSchema.f8695e;
        }
        if (!(obj instanceof Number)) {
            return this.f8754w ? JSONSchema.f8700j : JSONSchema.f8695e;
        }
        Number number = (Number) obj;
        if ((number instanceof Byte) || (number instanceof Short) || (number instanceof Integer) || (number instanceof Long)) {
            return mo11006D(number.longValue());
        }
        if ((number instanceof Float) || (number instanceof Double)) {
            return mo11005C(number.doubleValue());
        }
        if (number instanceof BigInteger) {
            bigDecimal = new BigDecimal((BigInteger) number);
        } else {
            if (!(number instanceof BigDecimal)) {
                return new C35025o(false, "expect type %s, but %s", JSONSchema.Type.Number, obj.getClass());
            }
            bigDecimal = (BigDecimal) number;
        }
        BigDecimal bigDecimal2 = this.f8746o;
        if (bigDecimal2 != null && (!this.f8748q ? bigDecimal2.compareTo(bigDecimal) <= 0 : bigDecimal2.compareTo(bigDecimal) < 0)) {
            return new C35025o(false, this.f8748q ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", this.f8746o, obj);
        }
        BigDecimal bigDecimal3 = this.f8749r;
        if (bigDecimal3 != null) {
            if (this.f8751t) {
            }
        }
        BigDecimal bigDecimal4 = this.f8752u;
        return (bigDecimal4 == null || bigDecimal.divideAndRemainder(bigDecimal4)[1].abs().compareTo(BigDecimal.ZERO) <= 0) ? JSONSchema.f8695e : new C35025o(false, "multipleOf not match, expect multipleOf %s, but %s", this.f8752u, bigDecimal);
    }

    public int hashCode() {
        return Objects.hash(this.f8705a, this.f8706b, this.f8746o, Boolean.valueOf(this.f8748q), this.f8749r, Boolean.valueOf(this.f8751t), this.f8752u);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.Number;
    }

    public C4222l(JSONObject jSONObject) {
        super(jSONObject);
        this.f8754w = OPPOHomeBader.f139275e.equals(jSONObject.get("type"));
        Object obj = jSONObject.get("exclusiveMinimum");
        BigDecimal bigDecimal = jSONObject.getBigDecimal("minimum");
        Boolean bool = Boolean.TRUE;
        if (obj == bool) {
            this.f8746o = bigDecimal;
            this.f8748q = true;
        } else if (obj instanceof Number) {
            this.f8746o = jSONObject.getBigDecimal("exclusiveMinimum");
            this.f8748q = true;
        } else {
            this.f8746o = bigDecimal;
            this.f8748q = false;
        }
        BigDecimal bigDecimal2 = this.f8746o;
        if (bigDecimal2 != null && bigDecimal2.equals(BigDecimal.valueOf(bigDecimal2.longValue()))) {
            this.f8747p = this.f8746o.longValue();
        } else {
            this.f8747p = Long.MIN_VALUE;
        }
        BigDecimal bigDecimal3 = jSONObject.getBigDecimal("maximum");
        Object obj2 = jSONObject.get("exclusiveMaximum");
        if (obj2 == bool) {
            this.f8749r = bigDecimal3;
            this.f8751t = true;
        } else if (obj2 instanceof Number) {
            this.f8749r = jSONObject.getBigDecimal("exclusiveMaximum");
            this.f8751t = true;
        } else {
            this.f8749r = bigDecimal3;
            this.f8751t = false;
        }
        BigDecimal bigDecimal4 = this.f8749r;
        if (bigDecimal4 != null && bigDecimal4.equals(BigDecimal.valueOf(bigDecimal4.longValue()))) {
            this.f8750s = this.f8749r.longValue();
        } else {
            this.f8750s = Long.MIN_VALUE;
        }
        BigDecimal bigDecimal5 = jSONObject.getBigDecimal("multipleOf");
        this.f8752u = bigDecimal5;
        if (bigDecimal5 == null) {
            this.f8753v = Long.MIN_VALUE;
            return;
        }
        long jLongValue = bigDecimal5.longValue();
        if (bigDecimal5.equals(BigDecimal.valueOf(jLongValue))) {
            this.f8753v = jLongValue;
        } else {
            this.f8753v = Long.MIN_VALUE;
        }
    }
}
