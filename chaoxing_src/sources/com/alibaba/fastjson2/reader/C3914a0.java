package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.Locale;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3914a0<T, V> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final BiConsumer<T, V> f7974u;

    public C3914a0(String str, Class<V> cls, int i11, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, BiConsumer<T, V> biConsumer) {
        super(str, cls, cls, i11, 0L, str2, locale, obj, jSONSchema, method, null);
        this.f7974u = biConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: e */
    public void mo10689e(T t11, int i11) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(i11);
        }
        this.f7974u.accept(t11, BigInteger.valueOf(i11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: h */
    public void mo10690h(T t11, long j11) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(j11);
        }
        this.f7974u.accept(t11, BigInteger.valueOf(j11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return jSONReader.mo10107g2();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        BigInteger bigIntegerMo10107g2 = jSONReader.mo10107g2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(bigIntegerMo10107g2);
        }
        this.f7974u.accept(t11, bigIntegerMo10107g2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        BigInteger bigIntegerM11200p = C4271s0.m11200p(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(bigIntegerM11200p);
        }
        this.f7974u.accept(t11, bigIntegerM11200p);
    }
}
