package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3690f extends JSONSchema {

    /* renamed from: o */
    public final long f7002o;

    public C3690f(long j9) {
        super(null, null);
        this.f7002o = j9;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) {
        if (obj == null) {
            return JSONSchema.f6968e;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger) || (obj instanceof AtomicInteger) || (obj instanceof AtomicLong)) {
            if (this.f7002o != ((Number) obj).longValue()) {
                return new C6065o(false, "const not match, expect %s, but %s", Long.valueOf(this.f7002o), obj);
            }
        } else if (obj instanceof BigDecimal) {
            if (((BigDecimal) obj).compareTo(BigDecimal.valueOf(this.f7002o)) != 0) {
                return new C6065o(false, "const not match, expect %s, but %s", Long.valueOf(this.f7002o), obj);
            }
        } else if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            long j9 = this.f7002o;
            if (j9 != fFloatValue) {
                return new C6065o(false, "const not match, expect %s, but %s", Long.valueOf(j9), obj);
            }
        } else {
            if (!(obj instanceof Double)) {
                return new C6065o(false, "const not match, expect %s, but %s", Long.valueOf(this.f7002o), obj);
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            long j10 = this.f7002o;
            if (j10 != dDoubleValue) {
                return new C6065o(false, "const not match, expect %s, but %s", Long.valueOf(j10), obj);
            }
        }
        return JSONSchema.f6968e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.Const;
    }
}
