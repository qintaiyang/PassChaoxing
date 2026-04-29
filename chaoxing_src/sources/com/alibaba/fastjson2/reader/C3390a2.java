package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;
import java.util.function.ObjLongConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3390a2<T> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final ObjLongConsumer<T> f6248u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3390a2(String str, int i9, Long l9, JSONSchema jSONSchema, Method method, ObjLongConsumer<T> objLongConsumer) {
        Class cls = Long.TYPE;
        super(str, cls, cls, i9, 0L, null, null, l9, jSONSchema, method, null);
        this.f6248u = objLongConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: e */
    public void mo7407e(T t9, int i9) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(i9);
        }
        this.f6248u.accept(t9, i9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: h */
    public void mo7408h(T t9, long j9) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(j9);
        }
        this.f6248u.accept(t9, j9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return Long.valueOf(jSONReader.mo6890z2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        long jMo6890z2 = jSONReader.mo6890z2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(jMo6890z2);
        }
        this.f6248u.accept(t9, jMo6890z2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        long jM7900D = C3745s0.m7900D(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(jM7900D);
        }
        this.f6248u.accept(t9, jM7900D);
    }
}
