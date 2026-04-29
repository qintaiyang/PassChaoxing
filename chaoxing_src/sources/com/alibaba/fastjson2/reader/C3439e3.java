package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.e3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3439e3<T> extends C3639w2<T> {

    /* renamed from: w */
    public final boolean f6346w;

    public C3439e3(String str, Type type, Class cls, int i9, long j9, String str2, Locale locale, String str3, JSONSchema jSONSchema, Method method) {
        super(str, type, cls, i9, j9, str2, locale, str3, jSONSchema, method, null, null);
        this.f6346w = "trim".equals(str2) || (j9 & JSONReader.Feature.TrimString.mask) != 0;
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String string = ((obj instanceof String) || obj == null) ? (String) obj : obj.toString();
        if (this.f6346w && string != null) {
            string = string.trim();
        }
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(string);
        }
        try {
            this.f6548g.invoke(t9, string);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (this.f6346w && strMo6819e3 != null) {
            strMo6819e3 = strMo6819e3.trim();
        }
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(strMo6819e3);
        }
        try {
            this.f6548g.invoke(t9, strMo6819e3);
        } catch (Exception e10) {
            throw new JSONException(jSONReader.mo6765K0("set " + this.f6543b + " error"), e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public String mo7405H(JSONReader jSONReader) {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (this.f6346w && strMo6819e3 != null) {
            return strMo6819e3.trim();
        }
        return strMo6819e3;
    }
}
