package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3515l<T> extends C3639w2<T> {
    public C3515l(Type type, Class cls, int i9, long j9, String str, JSONSchema jSONSchema, Method method) {
        super("$$any$$", type, cls, i9, j9, str, null, null, jSONSchema, method, null, null);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: C */
    public boolean mo7601C() {
        return true;
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        if (this.f6930u == null) {
            this.f6930u = jSONReader.m6871t0().m6904l(this.f6545d);
        }
        mo7409i(t9, jSONReader.mo6780S0() ? this.f6930u.mo6463K(jSONReader, this.f6545d, this.f6543b, this.f6546e) : this.f6930u.mo6470e(jSONReader, this.f6545d, this.f6543b, this.f6546e));
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: n */
    public void mo7605n(Object obj, String str, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f6548g.invoke(obj, str, obj2);
        } catch (Exception unused) {
            throw new JSONException("any set error");
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: y */
    public InterfaceC3618u3 mo7613y(JSONReader jSONReader) {
        if (this.f6561t != null) {
            return this.f6561t;
        }
        InterfaceC3618u3 interfaceC3618u3M6746B0 = jSONReader.m6746B0(this.f6545d);
        this.f6561t = interfaceC3618u3M6746B0;
        return interfaceC3618u3M6746B0;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: G */
    public void mo7603G(JSONReader jSONReader, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f6548g.invoke(obj, jSONReader.mo6874u0(), mo7613y(jSONReader).mo6470e(jSONReader, this.f6545d, this.f6543b, 0L));
        } catch (Exception e10) {
            throw new JSONException(jSONReader.mo6765K0("any set error"), e10);
        }
    }
}
