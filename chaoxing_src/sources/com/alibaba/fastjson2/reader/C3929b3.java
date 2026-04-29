package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Parameter;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.b3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3929b3<T> extends C4165w2<T> {

    /* renamed from: w */
    public final Parameter f7989w;

    /* renamed from: x */
    public final String f7990x;

    /* renamed from: y */
    public final long f7991y;

    public C3929b3(String str, Type type, Class cls, String str2, Parameter parameter, int i11, long j11, String str3, JSONSchema jSONSchema) {
        super(str, type, cls, i11, j11, str3, null, null, jSONSchema, null, null, null);
        this.f7990x = str2;
        this.f7991y = C4279x.m11246a(str2);
        this.f7989w = parameter;
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        throw new JSONException("UnsupportedOperationException");
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
    }
}
