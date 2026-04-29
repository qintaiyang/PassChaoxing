package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4096q<T> extends AbstractC4030k<T> {
    public C4096q(String str, Class cls, int i11, JSONSchema jSONSchema, Method method) {
        super(str, cls, cls, i11, 0L, null, null, null, jSONSchema, method, null);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: C */
    public boolean mo10883C() {
        return true;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            AtomicLongArray atomicLongArray = (AtomicLongArray) this.f8275g.invoke(t11, null);
            int i11 = 0;
            if (obj instanceof AtomicLongArray) {
                AtomicLongArray atomicLongArray2 = (AtomicLongArray) obj;
                while (i11 < atomicLongArray2.length()) {
                    atomicLongArray.set(i11, atomicLongArray2.get(i11));
                    i11++;
                }
                return;
            }
            List list = (List) obj;
            while (i11 < list.size()) {
                atomicLongArray.set(i11, C4271s0.m11179A(list.get(i11)));
                i11++;
            }
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        if (jSONReader.mo10139p1()) {
            return null;
        }
        return jSONReader.mo10091b2(Long.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        if (!jSONReader.mo10157u2()) {
            try {
                AtomicLongArray atomicLongArray = (AtomicLongArray) this.f8275g.invoke(t11, null);
                if (jSONReader.mo10119k1('[')) {
                    int i11 = 0;
                    while (!jSONReader.mo10119k1(']')) {
                        long jMo10172z2 = jSONReader.mo10172z2();
                        if (atomicLongArray != null && i11 < atomicLongArray.length()) {
                            atomicLongArray.set(i11, jMo10172z2);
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
