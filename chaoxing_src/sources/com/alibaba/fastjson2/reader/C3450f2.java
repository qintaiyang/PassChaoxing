package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Parameter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.f2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3450f2<T> extends C3403b3<T> {
    public C3450f2(String str, Class cls, String str2, Parameter parameter, int i9, long j9, String str3, JSONSchema jSONSchema) {
        super(str, cls, cls, str2, parameter, i9, j9, str3, jSONSchema);
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        Integer numMo6882w2 = jSONReader.mo6882w2();
        if (numMo6882w2 == null) {
            return null;
        }
        return Byte.valueOf(numMo6882w2.byteValue());
    }
}
