package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4175x1<T> extends C4176x2<T> {
    public C4175x1(String str, Class cls, int i11, long j11, String str2, long[] jArr, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i11, j11, str2, jArr, jSONSchema, field);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: C */
    public boolean mo10883C() {
        return true;
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        if (!jSONReader.mo10157u2()) {
            try {
                long[] jArr = (long[]) this.f8276h.get(t11);
                if (jSONReader.mo10119k1('[')) {
                    int i11 = 0;
                    while (!jSONReader.mo10119k1(']')) {
                        long jMo10172z2 = jSONReader.mo10172z2();
                        if (jArr != null && i11 < jArr.length) {
                            jArr[i11] = jMo10172z2;
                        }
                        i11++;
                    }
                }
            } catch (Exception e11) {
                throw new JSONException(jSONReader.mo10047K0("set " + this.f8270b + " error"), e11);
            }
        }
    }
}
