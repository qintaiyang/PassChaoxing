package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import java.util.function.ObjDoubleConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4130t0<T> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final ObjDoubleConsumer<T> f8582u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4130t0(String str, int i11, Double d11, JSONSchema jSONSchema, Method method, ObjDoubleConsumer<T> objDoubleConsumer) {
        Class cls = Double.TYPE;
        super(str, cls, cls, i11, 0L, null, null, d11, jSONSchema, method, null);
        this.f8582u = objDoubleConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: c */
    public void mo10711c(T t11, double d11) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11012d(d11);
        }
        this.f8582u.accept(t11, d11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return Double.valueOf(jSONReader.mo10128m2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        double dMo10128m2 = jSONReader.mo10128m2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11012d(dMo10128m2);
        }
        this.f8582u.accept(t11, dMo10128m2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        double dM11207w = C4271s0.m11207w(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11012d(dM11207w);
        }
        this.f8582u.accept(t11, dM11207w);
    }
}
