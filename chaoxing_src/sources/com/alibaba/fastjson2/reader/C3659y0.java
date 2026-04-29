package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3659y0<T> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final b1.d<T> f6944u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3659y0(String str, int i9, Float f10, JSONSchema jSONSchema, Method method, b1.d<T> dVar) {
        Class cls = Float.TYPE;
        super(str, cls, cls, i9, 0L, null, null, f10, jSONSchema, method, null);
        this.f6944u = dVar;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: d */
    public void mo7430d(T t9, float f10) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7730d(f10);
        }
        this.f6944u.a(t9, f10);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return Float.valueOf(jSONReader.mo6869s2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        float fMo6869s2 = jSONReader.mo6869s2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7730d(fMo6869s2);
        }
        this.f6944u.a(t9, fMo6869s2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        float fM7927y = C3745s0.m7927y(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7730d(fM7927y);
        }
        this.f6944u.a(t9, fM7927y);
    }
}
