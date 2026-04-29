package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3926b0<T> extends C4165w2<T> {
    public C3926b0(String str, Type type, Class cls, int i11, long j11, String str2, Locale locale, BigInteger bigInteger, JSONSchema jSONSchema, Method method) {
        super(str, type, cls, i11, j11, str2, locale, bigInteger, jSONSchema, method, null, null);
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: e */
    public void mo10689e(T t11, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(i11);
        }
        try {
            this.f8275g.invoke(t11, BigInteger.valueOf(i11));
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: h */
    public void mo10690h(T t11, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(j11);
        }
        try {
            this.f8275g.invoke(t11, BigInteger.valueOf(j11));
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        BigInteger bigIntegerMo10107g2 = jSONReader.mo10107g2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(bigIntegerMo10107g2);
        }
        try {
            this.f8275g.invoke(t11, bigIntegerMo10107g2);
        } catch (Exception e11) {
            throw new JSONException(jSONReader.mo10047K0("set " + this.f8270b + " error"), e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        BigInteger bigIntegerM11200p = C4271s0.m11200p(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(bigIntegerM11200p);
        }
        try {
            this.f8275g.invoke(t11, bigIntegerM11200p);
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }
}
