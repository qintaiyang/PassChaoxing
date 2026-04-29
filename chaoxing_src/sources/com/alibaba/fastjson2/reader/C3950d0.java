package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3950d0<T, V> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final BiConsumer<T, V> f8046u;

    public C3950d0(String str, Class<V> cls, int i11, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, BiConsumer<T, V> biConsumer) {
        super(str, cls, cls, i11, 0L, str2, locale, obj, jSONSchema, method, null);
        this.f8046u = biConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return jSONReader.m10114i2();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        this.f8046u.accept(t11, jSONReader.m10114i2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        this.f8046u.accept(t11, C4271s0.m11201q(obj));
    }
}
