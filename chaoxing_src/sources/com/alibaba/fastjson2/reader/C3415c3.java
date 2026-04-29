package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3749u0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.c3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3415c3<T> extends C3650x2<T> {

    /* renamed from: w */
    public final boolean f6298w;

    /* renamed from: x */
    public final long f6299x;

    public C3415c3(String str, Class cls, int i9, long j9, String str2, String str3, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i9, j9, str2, str3, jSONSchema, field);
        this.f6298w = "trim".equals(str2) || (JSONReader.Feature.TrimString.mask & j9) != 0;
        this.f6299x = C3711b0.f7087h ? C3749u0.m7959a(field) : 0L;
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        String string = (obj == null || (obj instanceof String)) ? (String) obj : obj.toString();
        if (this.f6298w && string != null) {
            string = string.trim();
        }
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(string);
        }
        if (C3711b0.f7087h) {
            C3749u0.f7221a.putObject(t9, this.f6299x, string);
            return;
        }
        try {
            this.f6549h.set(t9, string);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (this.f6298w && strMo6819e3 != null) {
            strMo6819e3 = strMo6819e3.trim();
        }
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(strMo6819e3);
        }
        if (C3711b0.f7087h) {
            C3749u0.f7221a.putObject(t9, this.f6299x, strMo6819e3);
            return;
        }
        try {
            this.f6549h.set(t9, strMo6819e3);
        } catch (Exception e10) {
            throw new JSONException(jSONReader.mo6765K0("set " + this.f6543b + " error"), e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: L */
    public void mo7432L(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (this.f6298w && strMo6819e3 != null) {
            strMo6819e3 = strMo6819e3.trim();
        }
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(strMo6819e3);
        }
        mo7409i(t9, strMo6819e3);
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public String mo7405H(JSONReader jSONReader) {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (this.f6298w && strMo6819e3 != null) {
            return strMo6819e3.trim();
        }
        return strMo6819e3;
    }
}
