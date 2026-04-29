package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4009i0<T> extends C4176x2<T> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C4009i0(String str, int i11, long j11, String str2, Character ch2, JSONSchema jSONSchema, Field field) {
        Class cls = Character.TYPE;
        super(str, cls, cls, i11, j11, str2, ch2, jSONSchema, field);
    }

    @Override // com.alibaba.fastjson2.reader.C4176x2, com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws IllegalAccessException, IllegalArgumentException {
        char cCharValue;
        if (obj instanceof String) {
            cCharValue = ((String) obj).charAt(0);
        } else {
            if (!(obj instanceof Character)) {
                throw new JSONException("cast to char error");
            }
            cCharValue = ((Character) obj).charValue();
        }
        mo10862b(t11, cCharValue);
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        String strMo10101e3 = jSONReader.mo10101e3();
        char cCharAt = 0;
        if (strMo10101e3 != null && !strMo10101e3.isEmpty()) {
            cCharAt = strMo10101e3.charAt(0);
        }
        return Character.valueOf(cCharAt);
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException {
        char cMo10120k2 = jSONReader.mo10120k2();
        if (cMo10120k2 == 0 && jSONReader.wasNull()) {
            return;
        }
        mo10862b(t11, cMo10120k2);
    }
}
