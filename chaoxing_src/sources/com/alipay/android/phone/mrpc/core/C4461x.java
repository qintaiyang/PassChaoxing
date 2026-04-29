package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4461x {

    /* renamed from: a */
    public InterfaceC4444g f9585a;

    /* renamed from: b */
    public C4463z f9586b = new C4463z(this);

    /* renamed from: a */
    public final InterfaceC4444g m11867a() {
        return this.f9585a;
    }

    /* renamed from: a */
    public final <T> T m11868a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C4462y(this.f9585a, cls, this.f9586b));
    }

    public C4461x(InterfaceC4444g interfaceC4444g) {
        this.f9585a = interfaceC4444g;
    }
}
