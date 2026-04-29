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
public class C4066n2<T> extends C4165w2<T> {
    public C4066n2(String str, Type type, Class cls, int i11, long j11, String str2, JSONSchema jSONSchema, Method method) {
        super(str, type, cls, i11, j11, str2, null, null, jSONSchema, method, null, null);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: C */
    public boolean mo10883C() {
        return true;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: G */
    public void mo10885G(JSONReader jSONReader, Object obj) {
        try {
            ((Map) this.f8275g.invoke(obj, null)).put(jSONReader.mo10156u0(), mo10895y(jSONReader).mo9758e(jSONReader, m10896z(), this.f8270b, 0L));
        } catch (Exception e11) {
            throw new JSONException(jSONReader.mo10047K0("set " + this.f8270b + " error"), e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        if (this.f8657u == null) {
            this.f8657u = jSONReader.m10153t0().m10186l(this.f8272d);
        }
        mo10691i(t11, jSONReader.mo10062S0() ? this.f8657u.mo9751K(jSONReader, m10896z(), this.f8270b, this.f8273e) : this.f8657u.mo9758e(jSONReader, m10896z(), this.f8270b, this.f8273e));
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            Map map = (Map) this.f8275g.invoke(t11, null);
            if (map == Collections.EMPTY_MAP || map == null || "java.util.Collections$UnmodifiableMap".equals(map.getClass().getName())) {
                return;
            }
            JSONSchema jSONSchema = this.f8279k;
            if (jSONSchema != null) {
                jSONSchema.m11018j(obj);
            }
            map.putAll((Map) obj);
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: n */
    public void mo10887n(Object obj, String str, Object obj2) {
        try {
            ((Map) this.f8275g.invoke(obj, null)).put(str, obj2);
        } catch (Exception unused) {
            throw new JSONException("set " + this.f8270b + " error");
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: y */
    public InterfaceC4144u3 mo10895y(JSONReader jSONReader) throws NoSuchMethodException, SecurityException {
        if (this.f8288t != null) {
            return this.f8288t;
        }
        InterfaceC4144u3 interfaceC4144u3Mo10708B = mo10708B(jSONReader);
        if (interfaceC4144u3Mo10708B instanceof C3935b9) {
            C4128s9 c4128s9 = C4128s9.f8580c;
            this.f8288t = c4128s9;
            return c4128s9;
        }
        if (!(interfaceC4144u3Mo10708B instanceof C3971e9)) {
            return C4018i9.f8196c;
        }
        InterfaceC4144u3 interfaceC4144u3M10028B0 = jSONReader.m10028B0(((C3971e9) interfaceC4144u3Mo10708B).f8083e);
        this.f8288t = interfaceC4144u3M10028B0;
        return interfaceC4144u3M10028B0;
    }
}
