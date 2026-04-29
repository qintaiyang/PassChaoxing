package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.z2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3672z2<T, U> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final InterfaceC3618u3<U> f6955u;

    /* renamed from: v */
    public final BiConsumer<T, U> f6956v;

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return jSONReader.mo6786U1(this.f6545d);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        throw new JSONException("UnsupportedOperationException");
    }

    /* renamed from: M */
    public InterfaceC3618u3 m7709M(JSONReader.C3311b c3311b) {
        return this.f6955u;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        this.f6956v.accept(t9, obj);
    }

    public C3672z2(InterfaceC3618u3<U> interfaceC3618u3, BiConsumer<T, U> biConsumer, Type type, String str) {
        super(str, type);
        this.f6955u = interfaceC3618u3;
        this.f6956v = biConsumer;
    }
}
