package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3550o1<T> extends C3650x2<T> {
    public C3550o1(String str, Class cls, int i9, long j9, String str2, int[] iArr, JSONSchema jSONSchema, Field field) {
        super(str, cls, cls, i9, j9, str2, iArr, jSONSchema, field);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: C */
    public boolean mo7601C() {
        return true;
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        if (!jSONReader.mo6875u2()) {
            try {
                int[] iArr = (int[]) this.f6549h.get(t9);
                if (jSONReader.mo6837k1('[')) {
                    int i9 = 0;
                    while (!jSONReader.mo6837k1(']')) {
                        int iMo6885x2 = jSONReader.mo6885x2();
                        if (iArr != null && i9 < iArr.length) {
                            iArr[i9] = iMo6885x2;
                        }
                        i9++;
                    }
                }
            } catch (Exception e10) {
                throw new JSONException(jSONReader.mo6765K0("set " + this.f6543b + " error"), e10);
            }
        }
    }
}
