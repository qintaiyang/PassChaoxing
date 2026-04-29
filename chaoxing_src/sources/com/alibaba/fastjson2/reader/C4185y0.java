package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import p037b1.InterfaceC2839d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4185y0<T> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final InterfaceC2839d<T> f8671u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4185y0(String str, int i11, Float f11, JSONSchema jSONSchema, Method method, InterfaceC2839d<T> interfaceC2839d) {
        Class cls = Float.TYPE;
        super(str, cls, cls, i11, 0L, null, null, f11, jSONSchema, method, null);
        this.f8671u = interfaceC2839d;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: d */
    public void mo10712d(T t11, float f11) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11012d(f11);
        }
        this.f8671u.m3088a(t11, f11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return Float.valueOf(jSONReader.mo10151s2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        float fMo10151s2 = jSONReader.mo10151s2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11012d(fMo10151s2);
        }
        this.f8671u.m3088a(t11, fMo10151s2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        float fM11209y = C4271s0.m11209y(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11012d(fM11209y);
        }
        this.f8671u.m3088a(t11, fM11209y);
    }
}
