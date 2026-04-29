package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3749u0;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.k2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3507k2<T> extends C3496j2<T, Object> {

    /* renamed from: y */
    public final long f6562y;

    public C3507k2(String str, Type type, Class cls, Type type2, Class cls2, int i9, long j9, String str2, Locale locale, Collection collection, JSONSchema jSONSchema, Field field) {
        super(str, type, cls, type2, cls2, i9, j9, str2, locale, collection, jSONSchema, null, field, null);
        this.f6562y = C3749u0.m7959a(field);
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(Object obj, Object obj2) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(obj2);
        }
        C3749u0.f7221a.putObject(obj, this.f6562y, obj2);
    }
}
