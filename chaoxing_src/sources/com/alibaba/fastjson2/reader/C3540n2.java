package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.n2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3540n2<T> extends C3639w2<T> {
    public C3540n2(String str, Type type, Class cls, int i9, long j9, String str2, JSONSchema jSONSchema, Method method) {
        super(str, type, cls, i9, j9, str2, null, null, jSONSchema, method, null, null);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: C */
    public boolean mo7601C() {
        return true;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: G */
    public void mo7603G(JSONReader jSONReader, Object obj) {
        try {
            ((Map) this.f6548g.invoke(obj, null)).put(jSONReader.mo6874u0(), mo7613y(jSONReader).mo6470e(jSONReader, m7614z(), this.f6543b, 0L));
        } catch (Exception e10) {
            throw new JSONException(jSONReader.mo6765K0("set " + this.f6543b + " error"), e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        if (this.f6930u == null) {
            this.f6930u = jSONReader.m6871t0().m6904l(this.f6545d);
        }
        mo7409i(t9, jSONReader.mo6780S0() ? this.f6930u.mo6463K(jSONReader, m7614z(), this.f6543b, this.f6546e) : this.f6930u.mo6470e(jSONReader, m7614z(), this.f6543b, this.f6546e));
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            Map map = (Map) this.f6548g.invoke(t9, null);
            if (map == Collections.EMPTY_MAP || map == null || "java.util.Collections$UnmodifiableMap".equals(map.getClass().getName())) {
                return;
            }
            JSONSchema jSONSchema = this.f6552k;
            if (jSONSchema != null) {
                jSONSchema.m7736j(obj);
            }
            map.putAll((Map) obj);
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: n */
    public void mo7605n(Object obj, String str, Object obj2) {
        try {
            ((Map) this.f6548g.invoke(obj, null)).put(str, obj2);
        } catch (Exception unused) {
            throw new JSONException("set " + this.f6543b + " error");
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: y */
    public InterfaceC3618u3 mo7613y(JSONReader jSONReader) throws NoSuchMethodException, SecurityException {
        if (this.f6561t != null) {
            return this.f6561t;
        }
        InterfaceC3618u3 interfaceC3618u3Mo7426B = mo7426B(jSONReader);
        if (interfaceC3618u3Mo7426B instanceof C3409b9) {
            C3602s9 c3602s9 = C3602s9.f6853c;
            this.f6561t = c3602s9;
            return c3602s9;
        }
        if (!(interfaceC3618u3Mo7426B instanceof C3445e9)) {
            return C3492i9.f6469c;
        }
        InterfaceC3618u3 interfaceC3618u3M6746B0 = jSONReader.m6746B0(((C3445e9) interfaceC3618u3Mo7426B).f6356e);
        this.f6561t = interfaceC3618u3M6746B0;
        return interfaceC3618u3M6746B0;
    }
}
