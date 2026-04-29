package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3936y implements InvocationHandler {

    /* renamed from: a */
    public InterfaceC3918g f7860a;

    /* renamed from: b */
    public Class<?> f7861b;

    /* renamed from: c */
    public C3937z f7862c;

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f7862c.m8587a(method, objArr);
    }

    public C3936y(InterfaceC3918g interfaceC3918g, Class<?> cls, C3937z c3937z) {
        this.f7860a = interfaceC3918g;
        this.f7861b = cls;
        this.f7862c = c3937z;
    }
}
