package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4275u0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4186y1<T> extends C4176x2<T> {

    /* renamed from: w */
    public final long f8672w;

    public C4186y1(String str, Class cls, int i11, long j11, String str2, Long l11, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i11, j11, str2, l11, jSONSchema, field);
        this.f8672w = C4237b0.f8814h ? C4275u0.m11241a(field) : 0L;
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: c */
    public void mo10711c(T t11, double d11) throws IllegalAccessException, IllegalArgumentException {
        mo10691i(t11, Long.valueOf((long) d11));
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: d */
    public void mo10712d(T t11, float f11) throws IllegalAccessException, IllegalArgumentException {
        mo10691i(t11, Long.valueOf((long) f11));
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException {
        long jMo10172z2 = jSONReader.mo10172z2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(jMo10172z2);
        }
        if (C4237b0.f8814h) {
            C4275u0.f8948a.putLong(t11, this.f8672w, jMo10172z2);
            return;
        }
        try {
            this.f8276h.setLong(t11, jMo10172z2);
        } catch (Exception e11) {
            throw new JSONException(jSONReader.mo10047K0("set " + this.f8270b + " error"), e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: L */
    public void mo10714L(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException {
        mo10688I(jSONReader, t11);
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws IllegalAccessException, IllegalArgumentException {
        long jM11182D = C4271s0.m11182D(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(jM11182D);
        }
        if (C4237b0.f8814h) {
            C4275u0.f8948a.putLong(t11, this.f8672w, jM11182D);
            return;
        }
        try {
            this.f8276h.setLong(t11, jM11182D);
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }
}
