package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Parameter;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.b3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3403b3<T> extends C3639w2<T> {

    /* renamed from: w */
    public final Parameter f6262w;

    /* renamed from: x */
    public final String f6263x;

    /* renamed from: y */
    public final long f6264y;

    public C3403b3(String str, Type type, Class cls, String str2, Parameter parameter, int i9, long j9, String str3, JSONSchema jSONSchema) {
        super(str, type, cls, i9, j9, str3, null, null, jSONSchema, null, null, null);
        this.f6263x = str2;
        this.f6264y = C3753x.m7964a(str2);
        this.f6262w = parameter;
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        throw new JSONException("UnsupportedOperationException");
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
    }
}
