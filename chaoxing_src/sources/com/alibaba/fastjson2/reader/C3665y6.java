package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.function.LongFunction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.y6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3665y6<T> extends AbstractC3398aa<T> {

    /* renamed from: c */
    public final LongFunction<T> f6951c;

    public C3665y6(Class<T> cls, LongFunction longFunction) {
        super(cls);
        this.f6951c = longFunction;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public /* bridge */ /* synthetic */ Object mo6462I(long j9) {
        return super.mo6462I(j9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public T mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (!jSONReader.mo6857p1()) {
            return (T) this.f6951c.apply(jSONReader.mo6885x2());
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (!jSONReader.mo6857p1()) {
            return (T) this.f6951c.apply(jSONReader.mo6885x2());
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public /* bridge */ /* synthetic */ Class mo6471f() {
        return super.mo6471f();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public /* bridge */ /* synthetic */ AbstractC3504k mo6474k(long j9) {
        return super.mo6474k(j9);
    }
}
