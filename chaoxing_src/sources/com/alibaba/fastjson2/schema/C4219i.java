package com.alibaba.fastjson2.schema;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4219i extends JSONSchema {

    /* renamed from: o */
    public final boolean f8736o;

    /* renamed from: p */
    public final long f8737p;

    /* renamed from: q */
    public final boolean f8738q;

    /* renamed from: r */
    public final long f8739r;

    /* renamed from: s */
    public final boolean f8740s;

    /* renamed from: t */
    public final long f8741t;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4219i.class == obj.getClass()) {
            C4219i c4219i = (C4219i) obj;
            if (Objects.equals(this.f8705a, c4219i.f8705a) && Objects.equals(this.f8706b, c4219i.f8706b) && Long.valueOf(this.f8737p).equals(Long.valueOf(c4219i.f8737p)) && Boolean.valueOf(this.f8738q).equals(Boolean.valueOf(c4219i.f8738q)) && Long.valueOf(this.f8739r).equals(Long.valueOf(c4219i.f8739r)) && Boolean.valueOf(this.f8740s).equals(Boolean.valueOf(c4219i.f8740s)) && Long.valueOf(this.f8741t).equals(Long.valueOf(c4219i.f8741t))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: D */
    public C35025o mo11006D(long j11) {
        boolean z11;
        boolean z12;
        long j12 = this.f8737p;
        if (j12 != Long.MIN_VALUE && (!(z12 = this.f8738q) ? j11 >= j12 : j11 > j12)) {
            return new C35025o(false, z12 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(j12), Long.valueOf(j11));
        }
        long j13 = this.f8739r;
        if (j13 != Long.MIN_VALUE && (!(z11 = this.f8740s) ? j11 <= j13 : j11 < j13)) {
            return new C35025o(false, z11 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(j13), Long.valueOf(j11));
        }
        long j14 = this.f8741t;
        return (j14 == 0 || j11 % j14 == 0) ? JSONSchema.f8695e : new C35025o(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j14), Long.valueOf(j11));
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: G */
    public C35025o mo11009G(Integer num) {
        boolean z11;
        boolean z12;
        if (num == null) {
            return this.f8736o ? JSONSchema.f8696f : JSONSchema.f8695e;
        }
        long jLongValue = num.longValue();
        long j11 = this.f8737p;
        if (j11 != Long.MIN_VALUE && (!(z12 = this.f8738q) ? jLongValue >= j11 : jLongValue > j11)) {
            return new C35025o(false, z12 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(j11), num);
        }
        long j12 = this.f8739r;
        if (j12 != Long.MIN_VALUE && (!(z11 = this.f8740s) ? jLongValue <= j12 : jLongValue < j12)) {
            return new C35025o(false, z11 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(j12), num);
        }
        long j13 = this.f8741t;
        return (j13 == 0 || jLongValue % j13 == 0) ? JSONSchema.f8695e : new C35025o(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j13), Long.valueOf(jLongValue));
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: H */
    public C35025o mo11010H(Long l11) {
        boolean z11;
        boolean z12;
        if (l11 == null) {
            return this.f8736o ? JSONSchema.f8696f : JSONSchema.f8695e;
        }
        long jLongValue = l11.longValue();
        long j11 = this.f8737p;
        if (j11 != Long.MIN_VALUE && (!(z12 = this.f8738q) ? jLongValue >= j11 : jLongValue > j11)) {
            return new C35025o(false, z12 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(j11), l11);
        }
        long j12 = this.f8739r;
        if (j12 != Long.MIN_VALUE && (!(z11 = this.f8740s) ? jLongValue <= j12 : jLongValue < j12)) {
            return new C35025o(false, z11 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(j12), l11);
        }
        long j13 = this.f8741t;
        return (j13 == 0 || jLongValue % j13 == 0) ? JSONSchema.f8695e : new C35025o(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j13), l11);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C35025o mo11011I(Object obj) {
        if (obj == null) {
            return this.f8736o ? JSONSchema.f8696f : JSONSchema.f8695e;
        }
        Class<?> cls = obj.getClass();
        if (cls != Byte.class && cls != Short.class && cls != Integer.class && cls != Long.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (obj instanceof BigDecimal) {
                BigDecimal bigDecimal = (BigDecimal) obj;
                if (bigDecimal.compareTo(new BigDecimal(bigDecimal.toBigInteger())) == 0) {
                    return JSONSchema.f8695e;
                }
            }
            return this.f8736o ? new C35025o(false, "expect type %s, but %s", JSONSchema.Type.Integer, cls) : JSONSchema.f8695e;
        }
        if (this.f8737p != Long.MIN_VALUE) {
            long jLongValue = ((Number) obj).longValue();
            boolean z11 = this.f8738q;
            long j11 = this.f8737p;
            if (!z11 ? jLongValue < j11 : jLongValue <= j11) {
                return new C35025o(false, z11 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(this.f8737p), obj);
            }
        }
        if (this.f8739r != Long.MIN_VALUE) {
            long jLongValue2 = ((Number) obj).longValue();
            boolean z12 = this.f8740s;
            long j12 = this.f8739r;
            if (!z12 ? jLongValue2 > j12 : jLongValue2 >= j12) {
                return new C35025o(false, z12 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(this.f8739r), obj);
            }
        }
        if (this.f8741t != 0) {
            Number number = (Number) obj;
            long jLongValue3 = number.longValue();
            long j13 = this.f8741t;
            if (jLongValue3 % j13 != 0) {
                return new C35025o(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j13), number);
            }
        }
        return JSONSchema.f8695e;
    }

    public int hashCode() {
        return Objects.hash(this.f8705a, this.f8706b, Long.valueOf(this.f8737p), Boolean.valueOf(this.f8738q), Long.valueOf(this.f8739r), Boolean.valueOf(this.f8740s), Long.valueOf(this.f8741t));
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.Integer;
    }

    public C4219i(JSONObject jSONObject) {
        super(jSONObject);
        this.f8736o = TypedValues.Custom.S_INT.equalsIgnoreCase(jSONObject.getString("type"));
        Object obj = jSONObject.get("exclusiveMinimum");
        long longValue = jSONObject.getLongValue("minimum", Long.MIN_VALUE);
        Boolean bool = Boolean.TRUE;
        if (obj == bool) {
            this.f8738q = true;
            this.f8737p = longValue;
        } else if (obj instanceof Number) {
            this.f8738q = true;
            this.f8737p = jSONObject.getLongValue("exclusiveMinimum");
        } else {
            this.f8737p = longValue;
            this.f8738q = false;
        }
        long longValue2 = jSONObject.getLongValue("maximum", Long.MIN_VALUE);
        Object obj2 = jSONObject.get("exclusiveMaximum");
        if (obj2 == bool) {
            this.f8740s = true;
            this.f8739r = longValue2;
        } else if (obj2 instanceof Number) {
            this.f8740s = true;
            this.f8739r = jSONObject.getLongValue("exclusiveMaximum");
        } else {
            this.f8740s = false;
            this.f8739r = longValue2;
        }
        this.f8741t = jSONObject.getLongValue("multipleOf", 0L);
    }
}
