package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4173x<T, V> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final BiConsumer<T, V> f8665u;

    public C4173x(String str, Class<V> cls, int i11, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, BiConsumer<T, V> biConsumer) {
        super(str, cls, cls, i11, 0L, str2, locale, obj, jSONSchema, method, null);
        this.f8665u = biConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: e */
    public void mo10689e(T t11, int i11) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(i11);
        }
        this.f8665u.accept(t11, BigDecimal.valueOf(i11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: h */
    public void mo10690h(T t11, long j11) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(j11);
        }
        this.f8665u.accept(t11, BigDecimal.valueOf(j11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return jSONReader.mo10103f2();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        BigDecimal bigDecimalMo10103f2 = jSONReader.mo10103f2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(bigDecimalMo10103f2);
        }
        this.f8665u.accept(t11, bigDecimalMo10103f2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        BigDecimal bigDecimalM11199o = C4271s0.m11199o(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(bigDecimalM11199o);
        }
        this.f8665u.accept(t11, bigDecimalM11199o);
    }
}
