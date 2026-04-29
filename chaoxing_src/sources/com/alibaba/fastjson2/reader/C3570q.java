package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3570q<T> extends AbstractC3504k<T> {
    public C3570q(String str, Class cls, int i9, JSONSchema jSONSchema, Method method) {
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
            AtomicLongArray atomicLongArray = (AtomicLongArray) this.f6548g.invoke(t9, null);
            int i9 = 0;
            if (obj instanceof AtomicLongArray) {
                AtomicLongArray atomicLongArray2 = (AtomicLongArray) obj;
                while (i9 < atomicLongArray2.length()) {
                    atomicLongArray.set(i9, atomicLongArray2.get(i9));
                    i9++;
                }
                return;
            }
            List list = (List) obj;
            while (i9 < list.size()) {
                atomicLongArray.set(i9, C3745s0.m7897A(list.get(i9)));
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
        return jSONReader.mo6809b2(Long.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        if (!jSONReader.mo6875u2()) {
            try {
                AtomicLongArray atomicLongArray = (AtomicLongArray) this.f6548g.invoke(t9, null);
                if (jSONReader.mo6837k1('[')) {
                    int i9 = 0;
                    while (!jSONReader.mo6837k1(']')) {
                        long jMo6890z2 = jSONReader.mo6890z2();
                        if (atomicLongArray != null && i9 < atomicLongArray.length()) {
                            atomicLongArray.set(i9, jMo6890z2);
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
