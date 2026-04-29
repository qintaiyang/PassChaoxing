package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3548o<T> extends AbstractC3504k<T> {
    public C3548o(String str, Class cls, int i9, JSONSchema jSONSchema, Method method) {
        super(str, cls, cls, i9, 0L, null, null, null, jSONSchema, method, null);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: C */
    public boolean mo7601C() {
        return true;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) this.f6548g.invoke(t9, null);
            int i9 = 0;
            if (obj instanceof AtomicIntegerArray) {
                AtomicIntegerArray atomicIntegerArray2 = (AtomicIntegerArray) obj;
                while (i9 < atomicIntegerArray2.length()) {
                    atomicIntegerArray.set(i9, atomicIntegerArray2.get(i9));
                    i9++;
                }
                return;
            }
            List list = (List) obj;
            while (i9 < list.size()) {
                atomicIntegerArray.set(i9, C3745s0.m7897A(list.get(i9)));
                i9++;
            }
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        if (jSONReader.mo6857p1()) {
            return null;
        }
        return jSONReader.mo6809b2(Integer.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        if (!jSONReader.mo6875u2()) {
            try {
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) this.f6548g.invoke(t9, null);
                if (jSONReader.mo6837k1('[')) {
                    int i9 = 0;
                    while (!jSONReader.mo6837k1(']')) {
                        int iMo6885x2 = jSONReader.mo6885x2();
                        if (atomicIntegerArray != null && i9 < atomicIntegerArray.length()) {
                            atomicIntegerArray.set(i9, iMo6885x2);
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
