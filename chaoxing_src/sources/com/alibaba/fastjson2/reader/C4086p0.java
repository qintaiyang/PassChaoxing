package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4086p0<T> extends C4176x2<T> {
    public C4086p0(String str, Class cls, int i11, long j11, String str2, Double d11, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i11, j11, str2, d11, jSONSchema, field);
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return jSONReader.m10124l2();
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException {
        Double dM10124l2 = jSONReader.m10124l2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11014f(dM10124l2);
        }
        try {
            this.f8276h.set(t11, dM10124l2);
        } catch (Exception e11) {
            throw new JSONException(jSONReader.mo10047K0("set " + this.f8270b + " error"), e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws IllegalAccessException, IllegalArgumentException {
        Double dM11206v = C4271s0.m11206v(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11014f(dM11206v);
        }
        try {
            this.f8276h.set(t11, dM11206v);
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }
}
