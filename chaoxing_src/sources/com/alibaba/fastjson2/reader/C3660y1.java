package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3749u0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3660y1<T> extends C3650x2<T> {

    /* renamed from: w */
    public final long f6945w;

    public C3660y1(String str, Class cls, int i9, long j9, String str2, Long l9, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i9, j9, str2, l9, jSONSchema, field);
        this.f6945w = C3711b0.f7087h ? C3749u0.m7959a(field) : 0L;
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: c */
    public void mo7429c(T t9, double d10) throws IllegalAccessException, IllegalArgumentException {
        mo7409i(t9, Long.valueOf((long) d10));
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: d */
    public void mo7430d(T t9, float f10) throws IllegalAccessException, IllegalArgumentException {
        mo7409i(t9, Long.valueOf((long) f10));
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException {
        long jMo6890z2 = jSONReader.mo6890z2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(jMo6890z2);
        }
        if (C3711b0.f7087h) {
            C3749u0.f7221a.putLong(t9, this.f6945w, jMo6890z2);
            return;
        }
        try {
            this.f6549h.setLong(t9, jMo6890z2);
        } catch (Exception e10) {
            throw new JSONException(jSONReader.mo6765K0("set " + this.f6543b + " error"), e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: L */
    public void mo7432L(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException {
        mo7406I(jSONReader, t9);
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        long jM7900D = C3745s0.m7900D(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(jM7900D);
        }
        if (C3711b0.f7087h) {
            C3749u0.f7221a.putLong(t9, this.f6945w, jM7900D);
            return;
        }
        try {
            this.f6549h.setLong(t9, jM7900D);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }
}
