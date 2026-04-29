package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3448f0<T> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final b1.a<T> f6363u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3448f0(String str, int i9, JSONSchema jSONSchema, Method method, b1.a<T> aVar) {
        Class cls = Boolean.TYPE;
        super(str, cls, cls, i9, 0L, null, null, null, jSONSchema, method, null);
        this.f6363u = aVar;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        this.f6363u.a(t9, jSONReader.mo6835j2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: k */
    public void mo7424k(T t9, boolean z9) {
        this.f6363u.a(t9, z9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return jSONReader.m6832i2();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        this.f6363u.a(t9, C3745s0.m7920r(obj));
    }
}
