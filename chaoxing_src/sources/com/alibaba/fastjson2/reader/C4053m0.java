package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Field;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4053m0<T> extends AbstractC3939c1<T> {
    public C4053m0(String str, Class cls, int i11, long j11, String str2, Locale locale, Date date, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i11, j11, str2, locale, date, jSONSchema, null, field);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3939c1
    /* renamed from: M */
    public void mo10709M(T t11, Date date) throws IllegalAccessException, IllegalArgumentException {
        try {
            this.f8276h.set(t11, date);
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }
}
