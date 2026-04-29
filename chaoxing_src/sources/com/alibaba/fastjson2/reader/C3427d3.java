package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3427d3<T, V> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final BiConsumer<T, V> f6321u;

    /* renamed from: v */
    public final String f6322v;

    /* renamed from: w */
    public final boolean f6323w;

    public C3427d3(String str, Class<V> cls, int i9, long j9, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, BiConsumer<T, V> biConsumer) {
        super(str, cls, cls, i9, j9, str2, locale, obj, jSONSchema, method, null);
        this.f6321u = biConsumer;
        this.f6322v = str2;
        this.f6323w = "trim".equals(str2) || (j9 & JSONReader.Feature.TrimString.mask) != 0;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        String string = ((obj instanceof String) || obj == null) ? (String) obj : obj.toString();
        if (this.f6323w && string != null) {
            string = string.trim();
        }
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(string);
        }
        this.f6321u.accept(t9, string);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return jSONReader.mo6819e3();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (this.f6323w && strMo6819e3 != null) {
            strMo6819e3 = strMo6819e3.trim();
        }
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(strMo6819e3);
        }
        this.f6321u.accept(t9, strMo6819e3);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: e */
    public void mo7407e(T t9, int i9) {
        mo7409i(t9, Integer.toString(i9));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: h */
    public void mo7408h(T t9, long j9) {
        mo7409i(t9, Long.toString(j9));
    }
}
