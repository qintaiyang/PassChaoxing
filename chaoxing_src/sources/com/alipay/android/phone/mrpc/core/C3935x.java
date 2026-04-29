package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3935x {

    /* renamed from: a */
    public InterfaceC3918g f7858a;

    /* renamed from: b */
    public C3937z f7859b = new C3937z(this);

    /* renamed from: a */
    public final InterfaceC3918g m8585a() {
        return this.f7858a;
    }

    /* renamed from: a */
    public final <T> T m8586a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C3936y(this.f7858a, cls, this.f7859b));
    }

    public C3935x(InterfaceC3918g interfaceC3918g) {
        this.f7858a = interfaceC3918g;
    }
}
