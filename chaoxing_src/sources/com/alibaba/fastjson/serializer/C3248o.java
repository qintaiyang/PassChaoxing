package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson2.util.BeanUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C3248o {
    /* renamed from: a */
    public static InterfaceC3249p m6605a(final InterfaceC3249p interfaceC3249p, final InterfaceC3249p interfaceC3249p2) {
        return new InterfaceC3249p() { // from class: com.alibaba.fastjson.serializer.m
            /* renamed from: f */
            public final String m6603f(Object obj, String str, Object obj2) {
                return interfaceC3249p2.f(obj, interfaceC3249p.f(obj, str, obj2), obj2);
            }
        };
    }

    /* renamed from: d */
    public static InterfaceC3249p m6608d(final PropertyNamingStrategy propertyNamingStrategy) {
        return new InterfaceC3249p() { // from class: com.alibaba.fastjson.serializer.n
            /* renamed from: f */
            public final String m6604f(Object obj, String str, Object obj2) {
                return BeanUtils.m7817v(str, propertyNamingStrategy.name());
            }
        };
    }
}
