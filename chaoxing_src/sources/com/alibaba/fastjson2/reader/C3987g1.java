package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Parameter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3987g1<T> extends C3929b3<T> {
    public C3987g1(String str, Class cls, String str2, Parameter parameter, int i11, long j11, String str3, JSONSchema jSONSchema) {
        super(str, cls, cls, str2, parameter, i11, j11, str3, jSONSchema);
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        Integer numMo10164w2 = jSONReader.mo10164w2();
        if (numMo10164w2 == null) {
            return null;
        }
        return Short.valueOf(numMo10164w2.shortValue());
    }
}
