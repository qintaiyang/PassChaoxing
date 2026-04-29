package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.z2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4198z2<T, U> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final InterfaceC4144u3<U> f8682u;

    /* renamed from: v */
    public final BiConsumer<T, U> f8683v;

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return jSONReader.mo10068U1(this.f8272d);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        throw new JSONException("UnsupportedOperationException");
    }

    /* renamed from: M */
    public InterfaceC4144u3 m10991M(JSONReader.C3837b c3837b) {
        return this.f8682u;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        this.f8683v.accept(t11, obj);
    }

    public C4198z2(InterfaceC4144u3<U> interfaceC4144u3, BiConsumer<T, U> biConsumer, Type type, String str) {
        super(str, type);
        this.f8682u = interfaceC4144u3;
        this.f8683v = biConsumer;
    }
}
