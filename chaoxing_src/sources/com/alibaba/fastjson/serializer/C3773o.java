package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson2.util.BeanUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C3773o {
    /* renamed from: a */
    public static InterfaceC3774p m9889a(final InterfaceC3774p interfaceC3774p, final InterfaceC3774p interfaceC3774p2) {
        return new InterfaceC3774p() { // from class: com.alibaba.fastjson.serializer.m
            @Override // p002a1.InterfaceC0047v
            /* renamed from: f */
            public final String mo131f(Object obj, String str, Object obj2) {
                return interfaceC3774p2.mo131f(obj, interfaceC3774p.mo131f(obj, str, obj2), obj2);
            }
        };
    }

    /* renamed from: d */
    public static InterfaceC3774p m9892d(final PropertyNamingStrategy propertyNamingStrategy) {
        return new InterfaceC3774p() { // from class: com.alibaba.fastjson.serializer.n
            @Override // p002a1.InterfaceC0047v
            /* renamed from: f */
            public final String mo131f(Object obj, String str, Object obj2) {
                return BeanUtils.m11099v(str, propertyNamingStrategy.name());
            }
        };
    }
}
