package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.i2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4011i2<T> extends C4165w2<T> {
    public C4011i2(String str, Type type, Class cls, int i11, long j11, String str2, Locale locale, Byte b11, JSONSchema jSONSchema, Method method) {
        super(str, type, cls, i11, j11, str2, locale, b11, jSONSchema, method, null, null);
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: h */
    public void mo10690h(T t11, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(j11);
        }
        try {
            this.f8275g.invoke(t11, Byte.valueOf((byte) j11));
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return Byte.valueOf((byte) jSONReader.mo10167x2());
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iMo10167x2 = jSONReader.mo10167x2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(iMo10167x2);
        }
        try {
            this.f8275g.invoke(t11, Byte.valueOf((byte) iMo10167x2));
        } catch (Exception e11) {
            throw new JSONException(jSONReader.mo10047K0("set " + this.f8270b + " error"), e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        byte bM11204t = C4271s0.m11204t(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(bM11204t);
        }
        try {
            this.f8275g.invoke(t11, Byte.valueOf(bM11204t));
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }
}
