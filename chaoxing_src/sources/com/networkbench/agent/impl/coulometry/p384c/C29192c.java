package com.networkbench.agent.impl.coulometry.p384c;

import android.os.IBinder;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29192c implements InvocationHandler {

    /* renamed from: a */
    IBinder f110122a;

    /* renamed from: b */
    public IBinder f110123b;

    /* renamed from: c */
    Class<?> f110124c;

    /* renamed from: d */
    Class<?> f110125d;

    /* renamed from: e */
    private AbstractC29213g f110126e;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        return "queryLocalInterface".equals(method.getName()) ? Proxy.newProxyInstance(obj.getClass().getClassLoader(), new Class[]{this.f110125d}, new C29189b(this.f110122a, this.f110124c, this.f110126e, this.f110123b)) : method.invoke(this.f110122a, objArr);
    }

    public C29192c(IBinder iBinder, AbstractC29213g abstractC29213g) {
        this.f110122a = iBinder;
        this.f110126e = abstractC29213g;
        try {
            this.f110124c = Class.forName(abstractC29213g.m117249e() + "$Stub");
            this.f110125d = Class.forName(abstractC29213g.m117249e());
        } catch (ClassNotFoundException unused) {
        }
    }
}
