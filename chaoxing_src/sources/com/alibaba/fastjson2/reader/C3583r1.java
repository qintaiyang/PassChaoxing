package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;
import java.util.function.ObjIntConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3583r1<T> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final ObjIntConsumer<T> f6774u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3583r1(String str, int i9, Integer num, JSONSchema jSONSchema, Method method, ObjIntConsumer<T> objIntConsumer) {
        Class cls = Integer.TYPE;
        super(str, cls, cls, i9, 0L, null, null, num, jSONSchema, method, null);
        this.f6774u = objIntConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: e */
    public void mo7407e(T t9, int i9) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(i9);
        }
        this.f6774u.accept(t9, i9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: h */
    public void mo7408h(T t9, long j9) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(j9);
        }
        this.f6774u.accept(t9, (int) j9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return Integer.valueOf(jSONReader.mo6885x2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        int iMo6885x2 = jSONReader.mo6885x2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(iMo6885x2);
        }
        this.f6774u.accept(t9, iMo6885x2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        int iM7897A = C3745s0.m7897A(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7731e(iM7897A);
        }
        this.f6774u.accept(t9, iM7897A);
    }
}
