package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.Locale;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4064n0<T> extends AbstractC3939c1<T> {

    /* renamed from: D */
    public final BiConsumer<T, Date> f8381D;

    public C4064n0(String str, Class cls, int i11, long j11, String str2, Locale locale, Date date, JSONSchema jSONSchema, Method method, BiConsumer<T, Date> biConsumer) {
        super(str, cls, cls, i11, j11, str2, locale, date, jSONSchema, method, null);
        this.f8381D = biConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3939c1
    /* renamed from: M */
    public void mo10709M(T t11, Date date) {
        this.f8381D.accept(t11, date);
    }
}
