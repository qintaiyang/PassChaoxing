package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3749u0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3561p1<T> extends C3650x2<T> {

    /* renamed from: w */
    public final long f6692w;

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: c */
    public void mo7429c(T t9, double d10) throws IllegalAccessException, IllegalArgumentException {
        mo7409i(t9, Integer.valueOf((int) d10));
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: d */
    public void mo7430d(T t9, float f10) throws IllegalAccessException, IllegalArgumentException {
        mo7409i(t9, Integer.valueOf((int) f10));
    }

    public C3561p1(String str, Class cls, int i9, String str2, Integer num, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i9, 0L, str2, num, jSONSchema, field);
        this.f6692w = C3711b0.f7087h ? C3749u0.m7959a(field) : 0L;
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: h */
    public void mo7408h(T t9, long j9) throws IllegalAccessException, IllegalArgumentException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(j9);
        }
        int i9 = (int) j9;
        if (C3711b0.f7087h) {
            C3749u0.f7221a.putInt(t9, this.f6692w, i9);
            return;
        }
        try {
            this.f6549h.setInt(t9, i9);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return Integer.valueOf(jSONReader.mo6885x2());
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException {
        int iMo6885x2 = jSONReader.mo6885x2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(iMo6885x2);
        }
        if (C3711b0.f7087h) {
            C3749u0.f7221a.putInt(t9, this.f6692w, iMo6885x2);
            return;
        }
        try {
            this.f6549h.setInt(t9, iMo6885x2);
        } catch (Exception e10) {
            throw new JSONException(jSONReader.mo6765K0("set " + this.f6543b + " error"), e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: L */
    public void mo7432L(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException {
        mo7407e(t9, jSONReader.mo6885x2());
    }

    @Override // com.alibaba.fastjson2.reader.C3650x2, com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        int iM7897A = C3745s0.m7897A(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(iM7897A);
        }
        if (C3711b0.f7087h) {
            C3749u0.f7221a.putInt(t9, this.f6692w, iM7897A);
            return;
        }
        try {
            this.f6549h.setInt(t9, iM7897A);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }
}
