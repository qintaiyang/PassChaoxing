package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4275u0;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.y2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4187y2 extends C4176x2 {

    /* renamed from: w */
    public final long f8673w;

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(Object obj, Object obj2) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(obj2);
        }
        C4275u0.f8948a.putObject(obj, this.f8673w, obj2);
    }

    public C4187y2(String str, Type type, Class cls, int i11, long j11, String str2, Object obj, JSONSchema jSONSchema, Field field) {
        super(str, type, cls, i11, j11, str2, obj, jSONSchema, field);
        this.f8673w = C4275u0.m11241a(field);
    }
}
