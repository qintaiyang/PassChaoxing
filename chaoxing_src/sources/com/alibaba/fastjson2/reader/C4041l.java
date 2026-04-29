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
public class C4041l<T> extends C4165w2<T> {
    public C4041l(Type type, Class cls, int i11, long j11, String str, JSONSchema jSONSchema, Method method) {
        super("$$any$$", type, cls, i11, j11, str, null, null, jSONSchema, method, null, null);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: C */
    public boolean mo10883C() {
        return true;
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        if (this.f8657u == null) {
            this.f8657u = jSONReader.m10153t0().m10186l(this.f8272d);
        }
        mo10691i(t11, jSONReader.mo10062S0() ? this.f8657u.mo9751K(jSONReader, this.f8272d, this.f8270b, this.f8273e) : this.f8657u.mo9758e(jSONReader, this.f8272d, this.f8270b, this.f8273e));
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: n */
    public void mo10887n(Object obj, String str, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f8275g.invoke(obj, str, obj2);
        } catch (Exception unused) {
            throw new JSONException("any set error");
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: y */
    public InterfaceC4144u3 mo10895y(JSONReader jSONReader) {
        if (this.f8288t != null) {
            return this.f8288t;
        }
        InterfaceC4144u3 interfaceC4144u3M10028B0 = jSONReader.m10028B0(this.f8272d);
        this.f8288t = interfaceC4144u3M10028B0;
        return interfaceC4144u3M10028B0;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: G */
    public void mo10885G(JSONReader jSONReader, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f8275g.invoke(obj, jSONReader.mo10156u0(), mo10895y(jSONReader).mo9758e(jSONReader, this.f8272d, this.f8270b, 0L));
        } catch (Exception e11) {
            throw new JSONException(jSONReader.mo10047K0("any set error"), e11);
        }
    }
}
