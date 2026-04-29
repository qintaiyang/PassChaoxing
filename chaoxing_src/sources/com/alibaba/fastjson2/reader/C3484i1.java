package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3484i1<T> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final b1.e<T> f6418u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3484i1(String str, int i9, long j9, String str2, Locale locale, Short sh, JSONSchema jSONSchema, Method method, b1.e<T> eVar) {
        Class cls = Short.TYPE;
        super(str, cls, cls, i9, j9, str2, locale, sh, jSONSchema, method, null);
        this.f6418u = eVar;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: j */
    public void mo7431j(T t9, short s9) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(s9);
        }
        this.f6418u.a(t9, s9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return Short.valueOf((short) jSONReader.mo6885x2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        short sMo6885x2 = (short) jSONReader.mo6885x2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(sMo6885x2);
        }
        this.f6418u.a(t9, sMo6885x2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        short sM7902F = C3745s0.m7902F(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(sM7902F);
        }
        this.f6418u.a(t9, sM7902F);
    }
}
