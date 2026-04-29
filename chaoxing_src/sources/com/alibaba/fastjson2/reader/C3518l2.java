package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.l2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3518l2<T, V> extends C3496j2<T, V> {

    /* renamed from: y */
    public final Supplier<List<V>> f6632y;

    /* renamed from: z */
    public final InterfaceC3618u3<V> f6633z;

    @Override // com.alibaba.fastjson2.reader.C3496j2
    /* renamed from: M */
    public Collection<V> mo7581M(JSONReader.C3311b c3311b) {
        return (Collection) this.f6632y.get();
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        this.f6931v.accept(t9, obj);
    }

    public C3518l2(Supplier<List<V>> supplier, InterfaceC3618u3<V> interfaceC3618u3, BiConsumer<T, List<V>> biConsumer, Type type, String str) {
        super(str, List.class, List.class, type, C3745s0.m7908f(type), 0, 0L, null, null, null, null, null, null, biConsumer);
        this.f6632y = supplier;
        this.f6633z = interfaceC3618u3;
    }
}
