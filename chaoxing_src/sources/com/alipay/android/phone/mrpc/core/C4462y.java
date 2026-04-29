package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4462y implements InvocationHandler {

    /* renamed from: a */
    public InterfaceC4444g f9587a;

    /* renamed from: b */
    public Class<?> f9588b;

    /* renamed from: c */
    public C4463z f9589c;

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f9589c.m11869a(method, objArr);
    }

    public C4462y(InterfaceC4444g interfaceC4444g, Class<?> cls, C4463z c4463z) {
        this.f9587a = interfaceC4444g;
        this.f9588b = cls;
        this.f9589c = c4463z;
    }
}
