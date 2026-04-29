package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import java.util.function.ObjLongConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3916a2<T> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final ObjLongConsumer<T> f7975u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3916a2(String str, int i11, Long l11, JSONSchema jSONSchema, Method method, ObjLongConsumer<T> objLongConsumer) {
        Class cls = Long.TYPE;
        super(str, cls, cls, i11, 0L, null, null, l11, jSONSchema, method, null);
        this.f7975u = objLongConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: e */
    public void mo10689e(T t11, int i11) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(i11);
        }
        this.f7975u.accept(t11, i11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: h */
    public void mo10690h(T t11, long j11) {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(j11);
        }
        this.f7975u.accept(t11, j11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return Long.valueOf(jSONReader.mo10172z2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        long jMo10172z2 = jSONReader.mo10172z2();
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(jMo10172z2);
        }
        this.f7975u.accept(t11, jMo10172z2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        long jM11182D = C4271s0.m11182D(obj);
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11013e(jM11182D);
        }
        this.f7975u.accept(t11, jM11182D);
    }
}
