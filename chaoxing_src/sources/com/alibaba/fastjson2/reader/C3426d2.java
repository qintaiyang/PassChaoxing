package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3426d2<T, V> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final BiConsumer<T, V> f6320u;

    public C3426d2(String str, Class<V> cls, int i9, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, BiConsumer<T, V> biConsumer) {
        super(str, cls, cls, i9, 0L, str2, locale, obj, jSONSchema, method, null);
        this.f6320u = biConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return jSONReader.mo6882w2();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        Byte bValueOf;
        Integer numMo6882w2 = jSONReader.mo6882w2();
        if (numMo6882w2 == null) {
            bValueOf = null;
        } else {
            bValueOf = Byte.valueOf(numMo6882w2.byteValue());
        }
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(bValueOf);
        }
        this.f6320u.accept(t9, bValueOf);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        Byte bM7921s = C3745s0.m7921s(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(bM7921s);
        }
        this.f6320u.accept(t9, bM7921s);
    }
}
