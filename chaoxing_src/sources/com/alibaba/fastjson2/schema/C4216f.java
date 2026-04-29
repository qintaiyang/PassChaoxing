package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4216f extends JSONSchema {

    /* renamed from: o */
    public final long f8729o;

    public C4216f(long j11) {
        super(null, null);
        this.f8729o = j11;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C35025o mo11011I(Object obj) {
        if (obj == null) {
            return JSONSchema.f8695e;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger) || (obj instanceof AtomicInteger) || (obj instanceof AtomicLong)) {
            if (this.f8729o != ((Number) obj).longValue()) {
                return new C35025o(false, "const not match, expect %s, but %s", Long.valueOf(this.f8729o), obj);
            }
        } else if (obj instanceof BigDecimal) {
            if (((BigDecimal) obj).compareTo(BigDecimal.valueOf(this.f8729o)) != 0) {
                return new C35025o(false, "const not match, expect %s, but %s", Long.valueOf(this.f8729o), obj);
            }
        } else if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            long j11 = this.f8729o;
            if (j11 != fFloatValue) {
                return new C35025o(false, "const not match, expect %s, but %s", Long.valueOf(j11), obj);
            }
        } else {
            if (!(obj instanceof Double)) {
                return new C35025o(false, "const not match, expect %s, but %s", Long.valueOf(this.f8729o), obj);
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            long j12 = this.f8729o;
            if (j12 != dDoubleValue) {
                return new C35025o(false, "const not match, expect %s, but %s", Long.valueOf(j12), obj);
            }
        }
        return JSONSchema.f8695e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.Const;
    }
}
