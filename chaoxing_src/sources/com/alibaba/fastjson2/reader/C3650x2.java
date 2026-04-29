package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.x2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3650x2<T> extends C3639w2<T> {
    public C3650x2(String str, Type type, Class cls, int i9, long j9, String str2, Object obj, JSONSchema jSONSchema, Field field) {
        super(str, type == null ? field.getType() : type, cls, i9, j9, str2, null, obj, jSONSchema, null, field, null);
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: a */
    public void mo7549a(T t9, byte b2) throws IllegalAccessException, IllegalArgumentException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(b2);
        }
        try {
            this.f6549h.setByte(t9, b2);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: b */
    public void mo7580b(T t9, char c10) throws IllegalAccessException, IllegalArgumentException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(c10);
        }
        try {
            this.f6549h.setChar(t9, c10);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: c */
    public void mo7429c(T t9, double d10) throws IllegalAccessException, IllegalArgumentException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7730d(d10);
        }
        try {
            this.f6549h.setDouble(t9, d10);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: d */
    public void mo7430d(T t9, float f10) throws IllegalAccessException, IllegalArgumentException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7730d(f10);
        }
        try {
            this.f6549h.setFloat(t9, f10);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: e */
    public void mo7407e(T t9, int i9) throws IllegalAccessException, IllegalArgumentException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(i9);
        }
        try {
            this.f6549h.setInt(t9, i9);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: h */
    public void mo7408h(T t9, long j9) throws IllegalAccessException, IllegalArgumentException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(j9);
        }
        try {
            this.f6549h.setLong(t9, j9);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(obj);
        }
        if (obj != null || (this.f6546e & JSONReader.Feature.IgnoreSetNullValue.mask) == 0) {
            try {
                this.f6549h.set(t9, obj);
            } catch (Exception e10) {
                throw new JSONException("set " + this.f6543b + " error", e10);
            }
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: j */
    public void mo7431j(T t9, short s9) throws IllegalAccessException, IllegalArgumentException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(s9);
        }
        try {
            this.f6549h.setShort(t9, s9);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: k */
    public void mo7424k(T t9, boolean z9) throws IllegalAccessException, IllegalArgumentException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(Boolean.valueOf(z9));
        }
        try {
            this.f6549h.setBoolean(t9, z9);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }
}
