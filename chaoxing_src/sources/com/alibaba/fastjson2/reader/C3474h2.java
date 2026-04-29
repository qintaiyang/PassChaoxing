package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.h2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3474h2<T> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final b1.b<T> f6406u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3474h2(String str, int i9, JSONSchema jSONSchema, Method method, b1.b<T> bVar) {
        Class cls = Byte.TYPE;
        super(str, cls, cls, i9, 0L, null, null, null, jSONSchema, method, null);
        this.f6406u = bVar;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: a */
    public void mo7549a(T t9, byte b2) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(b2);
        }
        this.f6406u.a(t9, b2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return Byte.valueOf((byte) jSONReader.mo6885x2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        byte bMo6885x2 = (byte) jSONReader.mo6885x2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(bMo6885x2);
        }
        this.f6406u.a(t9, bMo6885x2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        byte bM7922t = C3745s0.m7922t(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(bM7922t);
        }
        this.f6406u.a(t9, bM7922t);
    }
}
