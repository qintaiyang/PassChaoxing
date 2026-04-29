package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3506k1<T> extends C3650x2<T> {
    public C3506k1(String str, Class cls, int i9, long j9, String str2, Integer num, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i9, j9, str2, num, jSONSchema, field);
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: c */
    public void mo7429c(T t9, double d10) throws IllegalAccessException, IllegalArgumentException {
        mo7409i(t9, Integer.valueOf((int) d10));
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: d */
    public void mo7430d(T t9, float f10) throws IllegalAccessException, IllegalArgumentException {
        mo7409i(t9, Integer.valueOf((int) f10));
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return jSONReader.mo6882w2();
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException {
        Integer numMo6882w2 = jSONReader.mo6882w2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7734h(numMo6882w2);
        }
        try {
            this.f6549h.set(t9, numMo6882w2);
        } catch (Exception e10) {
            throw new JSONException(jSONReader.mo6765K0("set " + this.f6543b + " error"), e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        Integer numM7898B = C3745s0.m7898B(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7734h(numM7898B);
        }
        if (obj == null && (this.f6546e & JSONReader.Feature.IgnoreSetNullValue.mask) != 0) {
            return;
        }
        try {
            this.f6549h.set(t9, numM7898B);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }
}
