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
public final class C3965e3<T> extends C4165w2<T> {

    /* renamed from: w */
    public final boolean f8073w;

    public C3965e3(String str, Type type, Class cls, int i11, long j11, String str2, Locale locale, String str3, JSONSchema jSONSchema, Method method) {
        super(str, type, cls, i11, j11, str2, locale, str3, jSONSchema, method, null, null);
        this.f8073w = "trim".equals(str2) || (j11 & JSONReader.Feature.TrimString.mask) != 0;
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String string = ((obj instanceof String) || obj == null) ? (String) obj : obj.toString();
        if (this.f8073w && string != null) {
            string = string.trim();
        }
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(string);
        }
        try {
            this.f8275g.invoke(t11, string);
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String strMo10101e3 = jSONReader.mo10101e3();
        if (this.f8073w && strMo10101e3 != null) {
            strMo10101e3 = strMo10101e3.trim();
        }
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(strMo10101e3);
        }
        try {
            this.f8275g.invoke(t11, strMo10101e3);
        } catch (Exception e11) {
            throw new JSONException(jSONReader.mo10047K0("set " + this.f8270b + " error"), e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public String mo10687H(JSONReader jSONReader) {
        String strMo10101e3 = jSONReader.mo10101e3();
        if (this.f8073w && strMo10101e3 != null) {
            return strMo10101e3.trim();
        }
        return strMo10101e3;
    }
}
