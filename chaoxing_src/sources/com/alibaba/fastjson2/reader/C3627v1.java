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
/* renamed from: com.alibaba.fastjson2.reader.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3627v1<T> extends C3639w2<T> {
    public C3627v1(String str, Type type, Class cls, int i9, long j9, String str2, Locale locale, Long l9, JSONSchema jSONSchema, Method method) {
        super(str, type, cls, i9, j9, str2, locale, l9, jSONSchema, method, null, null);
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Long lMo6888y2 = jSONReader.mo6888y2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7735i(lMo6888y2);
        }
        try {
            this.f6548g.invoke(t9, lMo6888y2);
        } catch (Exception e10) {
            throw new JSONException(jSONReader.mo6765K0("set " + this.f6543b + " error"), e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Long lM7899C = C3745s0.m7899C(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7735i(lM7899C);
        }
        try {
            this.f6548g.invoke(t9, lM7899C);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }
}
