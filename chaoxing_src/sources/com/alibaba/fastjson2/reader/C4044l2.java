package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.l2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4044l2<T, V> extends C4022j2<T, V> {

    /* renamed from: y */
    public final Supplier<List<V>> f8359y;

    /* renamed from: z */
    public final InterfaceC4144u3<V> f8360z;

    @Override // com.alibaba.fastjson2.reader.C4022j2
    /* renamed from: M */
    public Collection<V> mo10863M(JSONReader.C3837b c3837b) {
        return (Collection) this.f8359y.get();
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        this.f8658v.accept(t11, obj);
    }

    public C4044l2(Supplier<List<V>> supplier, InterfaceC4144u3<V> interfaceC4144u3, BiConsumer<T, List<V>> biConsumer, Type type, String str) {
        super(str, List.class, List.class, type, C4271s0.m11190f(type), 0, 0L, null, null, null, null, null, null, biConsumer);
        this.f8359y = supplier;
        this.f8360z = interfaceC4144u3;
    }
}
