package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.Locale;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3538n0<T> extends AbstractC3413c1<T> {

    /* renamed from: D */
    public final BiConsumer<T, Date> f6654D;

    public C3538n0(String str, Class cls, int i9, long j9, String str2, Locale locale, Date date, JSONSchema jSONSchema, Method method, BiConsumer<T, Date> biConsumer) {
        super(str, cls, cls, i9, j9, str2, locale, date, jSONSchema, method, null);
        this.f6654D = biConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3413c1
    /* renamed from: M */
    public void mo7427M(T t9, Date date) {
        this.f6654D.accept(t9, date);
    }
}
