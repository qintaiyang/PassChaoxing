package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3953d3<T, V> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final BiConsumer<T, V> f8048u;

    /* renamed from: v */
    public final String f8049v;

    /* renamed from: w */
    public final boolean f8050w;

    public C3953d3(String str, Class<V> cls, int i11, long j11, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, BiConsumer<T, V> biConsumer) {
        super(str, cls, cls, i11, j11, str2, locale, obj, jSONSchema, method, null);
        this.f8048u = biConsumer;
        this.f8049v = str2;
        this.f8050w = "trim".equals(str2) || (j11 & JSONReader.Feature.TrimString.mask) != 0;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        String string = ((obj instanceof String) || obj == null) ? (String) obj : obj.toString();
        if (this.f8050w && string != null) {
            string = string.trim();
        }
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(string);
        }
        this.f8048u.accept(t11, string);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return jSONReader.mo10101e3();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        String strMo10101e3 = jSONReader.mo10101e3();
        if (this.f8050w && strMo10101e3 != null) {
            strMo10101e3 = strMo10101e3.trim();
        }
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(strMo10101e3);
        }
        this.f8048u.accept(t11, strMo10101e3);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: e */
    public void mo10689e(T t11, int i11) {
        mo10691i(t11, Integer.toString(i11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: h */
    public void mo10690h(T t11, long j11) {
        mo10691i(t11, Long.toString(j11));
    }
}
