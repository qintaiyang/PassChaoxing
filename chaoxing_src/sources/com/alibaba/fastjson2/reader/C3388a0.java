package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.Locale;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3388a0<T, V> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final BiConsumer<T, V> f6247u;

    public C3388a0(String str, Class<V> cls, int i9, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, BiConsumer<T, V> biConsumer) {
        super(str, cls, cls, i9, 0L, str2, locale, obj, jSONSchema, method, null);
        this.f6247u = biConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: e */
    public void mo7407e(T t9, int i9) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(i9);
        }
        this.f6247u.accept(t9, BigInteger.valueOf(i9));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: h */
    public void mo7408h(T t9, long j9) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(j9);
        }
        this.f6247u.accept(t9, BigInteger.valueOf(j9));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return jSONReader.mo6825g2();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        BigInteger bigIntegerMo6825g2 = jSONReader.mo6825g2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(bigIntegerMo6825g2);
        }
        this.f6247u.accept(t9, bigIntegerMo6825g2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        BigInteger bigIntegerM7918p = C3745s0.m7918p(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(bigIntegerM7918p);
        }
        this.f6247u.accept(t9, bigIntegerM7918p);
    }
}
