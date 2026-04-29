package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import p037b1.InterfaceC2837b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.h2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4000h2<T> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final InterfaceC2837b<T> f8133u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4000h2(String str, int i11, JSONSchema jSONSchema, Method method, InterfaceC2837b<T> interfaceC2837b) {
        Class cls = Byte.TYPE;
        super(str, cls, cls, i11, 0L, null, null, null, jSONSchema, method, null);
        this.f8133u = interfaceC2837b;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: a */
    public void mo10831a(T t11, byte b11) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(b11);
        }
        this.f8133u.m3086a(t11, b11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return Byte.valueOf((byte) jSONReader.mo10167x2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        byte bMo10167x2 = (byte) jSONReader.mo10167x2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(bMo10167x2);
        }
        this.f8133u.m3086a(t11, bMo10167x2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        byte bM11204t = C4271s0.m11204t(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(bM11204t);
        }
        this.f8133u.m3086a(t11, bM11204t);
    }
}
