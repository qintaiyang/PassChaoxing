package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3581r<T> extends AbstractC3504k<T> {
    public C3581r(String str, Class cls, int i9, JSONSchema jSONSchema, Method method) {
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
            ((AtomicLong) this.f6548g.invoke(t9, null)).set(((Number) obj).longValue());
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        long jMo6890z2 = jSONReader.mo6890z2();
        if (jSONReader.wasNull()) {
            return null;
        }
        return new AtomicLong(jMo6890z2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        mo7409i(t9, jSONReader.mo6888y2());
    }
}
