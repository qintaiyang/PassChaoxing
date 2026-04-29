package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Method;
import java.util.function.ObjDoubleConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3604t0<T> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final ObjDoubleConsumer<T> f6855u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3604t0(String str, int i9, Double d10, JSONSchema jSONSchema, Method method, ObjDoubleConsumer<T> objDoubleConsumer) {
        Class cls = Double.TYPE;
        super(str, cls, cls, i9, 0L, null, null, d10, jSONSchema, method, null);
        this.f6855u = objDoubleConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: c */
    public void mo7429c(T t9, double d10) {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7730d(d10);
        }
        this.f6855u.accept(t9, d10);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return Double.valueOf(jSONReader.mo6846m2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        double dMo6846m2 = jSONReader.mo6846m2();
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7730d(dMo6846m2);
        }
        this.f6855u.accept(t9, dMo6846m2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        double dM7925w = C3745s0.m7925w(obj);
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7730d(dM7925w);
        }
        this.f6855u.accept(t9, dM7925w);
    }
}
