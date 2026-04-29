package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import java.util.Locale;
import p037b1.InterfaceC2840e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4010i1<T> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final InterfaceC2840e<T> f8145u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4010i1(String str, int i11, long j11, String str2, Locale locale, Short sh2, JSONSchema jSONSchema, Method method, InterfaceC2840e<T> interfaceC2840e) {
        Class cls = Short.TYPE;
        super(str, cls, cls, i11, j11, str2, locale, sh2, jSONSchema, method, null);
        this.f8145u = interfaceC2840e;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: j */
    public void mo10713j(T t11, short s11) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(s11);
        }
        this.f8145u.m3089a(t11, s11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return Short.valueOf((short) jSONReader.mo10167x2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        short sMo10167x2 = (short) jSONReader.mo10167x2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(sMo10167x2);
        }
        this.f8145u.m3089a(t11, sMo10167x2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        short sM11184F = C4271s0.m11184F(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(sM11184F);
        }
        this.f8145u.m3089a(t11, sM11184F);
    }
}
