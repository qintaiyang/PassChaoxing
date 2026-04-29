package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3940c2<T> extends C4176x2<T> {
    public C3940c2(String str, Class cls, int i11, long j11, String str2, Byte b11, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i11, j11, str2, b11, jSONSchema, field);
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: c */
    public void mo10711c(T t11, double d11) throws IllegalAccessException, IllegalArgumentException {
        mo10691i(t11, Byte.valueOf((byte) d11));
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: d */
    public void mo10712d(T t11, float f11) throws IllegalAccessException, IllegalArgumentException {
        mo10691i(t11, Byte.valueOf((byte) f11));
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: e */
    public void mo10689e(T t11, int i11) throws IllegalAccessException, IllegalArgumentException {
        mo10691i(t11, Byte.valueOf((byte) i11));
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: h */
    public void mo10690h(T t11, long j11) throws IllegalAccessException, IllegalArgumentException {
        mo10691i(t11, Byte.valueOf((byte) j11));
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: j */
    public void mo10713j(T t11, short s11) throws IllegalAccessException, IllegalArgumentException {
        mo10691i(t11, Byte.valueOf((byte) s11));
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return Byte.valueOf((byte) jSONReader.mo10167x2());
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException {
        Byte bValueOf;
        Integer numMo10164w2 = jSONReader.mo10164w2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11016h(numMo10164w2);
        }
        try {
            Field field = this.f8276h;
            if (numMo10164w2 == null) {
                bValueOf = null;
            } else {
                bValueOf = Byte.valueOf(numMo10164w2.byteValue());
            }
            field.set(t11, bValueOf);
        } catch (Exception e11) {
            throw new JSONException(jSONReader.mo10047K0("set " + this.f8270b + " error"), e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws IllegalAccessException, IllegalArgumentException {
        Byte bM11203s = C4271s0.m11203s(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(bM11203s);
        }
        try {
            this.f8276h.set(t11, bM11203s);
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }
}
