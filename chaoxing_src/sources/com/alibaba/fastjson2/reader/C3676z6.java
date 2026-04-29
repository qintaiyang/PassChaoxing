package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.z6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3676z6<T> extends AbstractC3398aa<T> {

    /* renamed from: c */
    public final Function<String, T> f6960c;

    public C3676z6(Class<T> cls, Function<String, T> function) {
        super(cls);
        this.f6960c = function;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public /* bridge */ /* synthetic */ Object mo6462I(long j9) {
        return super.mo6462I(j9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public T mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (strMo6819e3 != null && !strMo6819e3.isEmpty()) {
            return (T) this.f6960c.apply(strMo6819e3);
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (strMo6819e3 != null) {
            return (T) this.f6960c.apply(strMo6819e3);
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
