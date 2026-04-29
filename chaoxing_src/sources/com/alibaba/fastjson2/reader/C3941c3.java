package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4275u0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.c3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3941c3<T> extends C4176x2<T> {

    /* renamed from: w */
    public final boolean f8025w;

    /* renamed from: x */
    public final long f8026x;

    public C3941c3(String str, Class cls, int i11, long j11, String str2, String str3, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i11, j11, str2, str3, jSONSchema, field);
        this.f8025w = "trim".equals(str2) || (JSONReader.Feature.TrimString.mask & j11) != 0;
        this.f8026x = C4237b0.f8814h ? C4275u0.m11241a(field) : 0L;
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws IllegalAccessException, IllegalArgumentException {
        String string = (obj == null || (obj instanceof String)) ? (String) obj : obj.toString();
        if (this.f8025w && string != null) {
            string = string.trim();
        }
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(string);
        }
        if (C4237b0.f8814h) {
            C4275u0.f8948a.putObject(t11, this.f8026x, string);
            return;
        }
        try {
            this.f8276h.set(t11, string);
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException {
        String strMo10101e3 = jSONReader.mo10101e3();
        if (this.f8025w && strMo10101e3 != null) {
            strMo10101e3 = strMo10101e3.trim();
        }
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(strMo10101e3);
        }
        if (C4237b0.f8814h) {
            C4275u0.f8948a.putObject(t11, this.f8026x, strMo10101e3);
            return;
        }
        try {
            this.f8276h.set(t11, strMo10101e3);
        } catch (Exception e11) {
            throw new JSONException(jSONReader.mo10047K0("set " + this.f8270b + " error"), e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: L */
    public void mo10714L(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException {
        String strMo10101e3 = jSONReader.mo10101e3();
        if (this.f8025w && strMo10101e3 != null) {
            strMo10101e3 = strMo10101e3.trim();
        }
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(strMo10101e3);
        }
        mo10691i(t11, strMo10101e3);
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public String mo10687H(JSONReader jSONReader) {
        String strMo10101e3 = jSONReader.mo10101e3();
        if (this.f8025w && strMo10101e3 != null) {
            return strMo10101e3.trim();
        }
        return strMo10101e3;
    }
}
