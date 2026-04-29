package com.alibaba.fastjson2.schema;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3693i extends JSONSchema {

    /* renamed from: o */
    public final boolean f7009o;

    /* renamed from: p */
    public final long f7010p;

    /* renamed from: q */
    public final boolean f7011q;

    /* renamed from: r */
    public final long f7012r;

    /* renamed from: s */
    public final boolean f7013s;

    /* renamed from: t */
    public final long f7014t;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3693i.class == obj.getClass()) {
            C3693i c3693i = (C3693i) obj;
            if (Objects.equals(this.f6978a, c3693i.f6978a) && Objects.equals(this.f6979b, c3693i.f6979b) && Long.valueOf(this.f7010p).equals(Long.valueOf(c3693i.f7010p)) && Boolean.valueOf(this.f7011q).equals(Boolean.valueOf(c3693i.f7011q)) && Long.valueOf(this.f7012r).equals(Long.valueOf(c3693i.f7012r)) && Boolean.valueOf(this.f7013s).equals(Boolean.valueOf(c3693i.f7013s)) && Long.valueOf(this.f7014t).equals(Long.valueOf(c3693i.f7014t))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: D */
    public C6065o mo7724D(long j9) {
        boolean z9;
        boolean z10;
        long j10 = this.f7010p;
        if (j10 != Long.MIN_VALUE && (!(z10 = this.f7011q) ? j9 >= j10 : j9 > j10)) {
            return new C6065o(false, z10 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(j10), Long.valueOf(j9));
        }
        long j11 = this.f7012r;
        if (j11 != Long.MIN_VALUE && (!(z9 = this.f7013s) ? j9 <= j11 : j9 < j11)) {
            return new C6065o(false, z9 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(j11), Long.valueOf(j9));
        }
        long j12 = this.f7014t;
        return (j12 == 0 || j9 % j12 == 0) ? JSONSchema.f6968e : new C6065o(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j12), Long.valueOf(j9));
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: G */
    public C6065o mo7727G(Integer num) {
        boolean z9;
        boolean z10;
        if (num == null) {
            return this.f7009o ? JSONSchema.f6969f : JSONSchema.f6968e;
        }
        long jLongValue = num.longValue();
        long j9 = this.f7010p;
        if (j9 != Long.MIN_VALUE && (!(z10 = this.f7011q) ? jLongValue >= j9 : jLongValue > j9)) {
            return new C6065o(false, z10 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(j9), num);
        }
        long j10 = this.f7012r;
        if (j10 != Long.MIN_VALUE && (!(z9 = this.f7013s) ? jLongValue <= j10 : jLongValue < j10)) {
            return new C6065o(false, z9 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(j10), num);
        }
        long j11 = this.f7014t;
        return (j11 == 0 || jLongValue % j11 == 0) ? JSONSchema.f6968e : new C6065o(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j11), Long.valueOf(jLongValue));
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: H */
    public C6065o mo7728H(Long l9) {
        boolean z9;
        boolean z10;
        if (l9 == null) {
            return this.f7009o ? JSONSchema.f6969f : JSONSchema.f6968e;
        }
        long jLongValue = l9.longValue();
        long j9 = this.f7010p;
        if (j9 != Long.MIN_VALUE && (!(z10 = this.f7011q) ? jLongValue >= j9 : jLongValue > j9)) {
            return new C6065o(false, z10 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(j9), l9);
        }
        long j10 = this.f7012r;
        if (j10 != Long.MIN_VALUE && (!(z9 = this.f7013s) ? jLongValue <= j10 : jLongValue < j10)) {
            return new C6065o(false, z9 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(j10), l9);
        }
        long j11 = this.f7014t;
        return (j11 == 0 || jLongValue % j11 == 0) ? JSONSchema.f6968e : new C6065o(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j11), l9);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) {
        if (obj == null) {
            return this.f7009o ? JSONSchema.f6969f : JSONSchema.f6968e;
        }
        Class<?> cls = obj.getClass();
        if (cls != Byte.class && cls != Short.class && cls != Integer.class && cls != Long.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (obj instanceof BigDecimal) {
                BigDecimal bigDecimal = (BigDecimal) obj;
                if (bigDecimal.compareTo(new BigDecimal(bigDecimal.toBigInteger())) == 0) {
                    return JSONSchema.f6968e;
                }
            }
            return this.f7009o ? new C6065o(false, "expect type %s, but %s", JSONSchema.Type.Integer, cls) : JSONSchema.f6968e;
        }
        if (this.f7010p != Long.MIN_VALUE) {
            long jLongValue = ((Number) obj).longValue();
            boolean z9 = this.f7011q;
            long j9 = this.f7010p;
            if (!z9 ? jLongValue < j9 : jLongValue <= j9) {
                return new C6065o(false, z9 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(this.f7010p), obj);
            }
        }
        if (this.f7012r != Long.MIN_VALUE) {
            long jLongValue2 = ((Number) obj).longValue();
            boolean z10 = this.f7013s;
            long j10 = this.f7012r;
            if (!z10 ? jLongValue2 > j10 : jLongValue2 >= j10) {
                return new C6065o(false, z10 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(this.f7012r), obj);
            }
        }
        if (this.f7014t != 0) {
            Number number = (Number) obj;
            long jLongValue3 = number.longValue();
            long j11 = this.f7014t;
            if (jLongValue3 % j11 != 0) {
                return new C6065o(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j11), number);
            }
        }
        return JSONSchema.f6968e;
    }

    public int hashCode() {
        return Objects.hash(this.f6978a, this.f6979b, Long.valueOf(this.f7010p), Boolean.valueOf(this.f7011q), Long.valueOf(this.f7012r), Boolean.valueOf(this.f7013s), Long.valueOf(this.f7014t));
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.Integer;
    }

    public C3693i(JSONObject jSONObject) {
        super(jSONObject);
        this.f7009o = TypedValues.Custom.S_INT.equalsIgnoreCase(jSONObject.getString("type"));
        Object obj = jSONObject.get("exclusiveMinimum");
        long longValue = jSONObject.getLongValue("minimum", Long.MIN_VALUE);
        Boolean bool = Boolean.TRUE;
        if (obj == bool) {
            this.f7011q = true;
            this.f7010p = longValue;
        } else if (obj instanceof Number) {
            this.f7011q = true;
            this.f7010p = jSONObject.getLongValue("exclusiveMinimum");
        } else {
            this.f7010p = longValue;
            this.f7011q = false;
        }
        long longValue2 = jSONObject.getLongValue("maximum", Long.MIN_VALUE);
        Object obj2 = jSONObject.get("exclusiveMaximum");
        if (obj2 == bool) {
            this.f7013s = true;
            this.f7012r = longValue2;
        } else if (obj2 instanceof Number) {
            this.f7013s = true;
            this.f7012r = jSONObject.getLongValue("exclusiveMaximum");
        } else {
            this.f7013s = false;
            this.f7012r = longValue2;
        }
        this.f7014t = jSONObject.getLongValue("multipleOf", 0L);
    }
}
