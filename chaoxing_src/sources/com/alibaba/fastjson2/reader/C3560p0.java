package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3560p0<T> extends C3650x2<T> {
    public C3560p0(String str, Class cls, int i9, long j9, String str2, Double d10, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i9, j9, str2, d10, jSONSchema, field);
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return jSONReader.m6842l2();
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException {
        Double dM6842l2 = jSONReader.m6842l2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7732f(dM6842l2);
        }
        try {
            this.f6549h.set(t9, dM6842l2);
        } catch (Exception e10) {
            throw new JSONException(jSONReader.mo6765K0("set " + this.f6543b + " error"), e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        Double dM7924v = C3745s0.m7924v(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7732f(dM7924v);
        }
        try {
            this.f6549h.set(t9, dM7924v);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }
}
