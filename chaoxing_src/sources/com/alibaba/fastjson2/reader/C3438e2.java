package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3438e2<T> extends C3639w2<T> {
    public C3438e2(String str, Type type, Class cls, int i9, long j9, String str2, Locale locale, Byte b2, JSONSchema jSONSchema, Method method) {
        super(str, type, cls, i9, j9, str2, locale, b2, jSONSchema, method, null, null);
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return jSONReader.mo6882w2();
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Byte bValueOf;
        Integer numMo6882w2 = jSONReader.mo6882w2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7734h(numMo6882w2);
        }
        try {
            Method method = this.f6548g;
            if (numMo6882w2 == null) {
                bValueOf = null;
            } else {
                bValueOf = Byte.valueOf(numMo6882w2.byteValue());
            }
            method.invoke(t9, bValueOf);
        } catch (Exception e10) {
            throw new JSONException(jSONReader.mo6765K0("set " + this.f6543b + " error"), e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Byte bM7921s = C3745s0.m7921s(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(bM7921s);
        }
        try {
            this.f6548g.invoke(t9, bM7921s);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }
}
