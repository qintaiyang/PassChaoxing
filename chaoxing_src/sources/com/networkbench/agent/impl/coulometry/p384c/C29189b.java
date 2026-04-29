package com.networkbench.agent.impl.coulometry.p384c;

import android.annotation.TargetApi;
import android.os.IBinder;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29189b implements InvocationHandler {

    /* renamed from: a */
    Object f110116a;

    /* renamed from: b */
    AbstractC29213g f110117b;

    /* renamed from: c */
    IBinder f110118c;

    @Override // java.lang.reflect.InvocationHandler
    @TargetApi(11)
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (this.f110118c != null && method.getName().equals("asBinder")) {
            return this.f110118c;
        }
        this.f110117b.m117248a(method, objArr);
        return method.invoke(this.f110116a, objArr);
    }

    public C29189b(IBinder iBinder, Class<?> cls, AbstractC29213g abstractC29213g, IBinder iBinder2) {
        this.f110117b = abstractC29213g;
        this.f110118c = iBinder2;
        try {
            this.f110116a = cls.getDeclaredMethod("asInterface", IBinder.class).invoke(null, iBinder);
        } catch (Throwable unused) {
        }
    }
}
