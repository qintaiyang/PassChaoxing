package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import p037b1.InterfaceC2836a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3974f0<T> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final InterfaceC2836a<T> f8090u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3974f0(String str, int i11, JSONSchema jSONSchema, Method method, InterfaceC2836a<T> interfaceC2836a) {
        Class cls = Boolean.TYPE;
        super(str, cls, cls, i11, 0L, null, null, null, jSONSchema, method, null);
        this.f8090u = interfaceC2836a;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        this.f8090u.m3085a(t11, jSONReader.mo10117j2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: k */
    public void mo10706k(T t11, boolean z11) {
        this.f8090u.m3085a(t11, z11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return jSONReader.m10114i2();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        this.f8090u.m3085a(t11, C4271s0.m11202r(obj));
    }
}
