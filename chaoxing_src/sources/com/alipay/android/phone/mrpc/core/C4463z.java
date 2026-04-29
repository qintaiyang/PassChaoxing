package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.p110a.C4432d;
import com.alipay.android.phone.mrpc.core.p110a.C4433e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4463z {

    /* renamed from: a */
    public static final ThreadLocal<Object> f9590a = new ThreadLocal<>();

    /* renamed from: b */
    public static final ThreadLocal<Map<String, Object>> f9591b = new ThreadLocal<>();

    /* renamed from: c */
    public byte f9592c = 0;

    /* renamed from: d */
    public AtomicInteger f9593d = new AtomicInteger();

    /* renamed from: e */
    public C4461x f9594e;

    public C4463z(C4461x c4461x) {
        this.f9594e = c4461x;
    }

    /* renamed from: a */
    public final Object m11869a(Method method, Object[] objArr) {
        boolean z11;
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalThreadStateException("can't in main thread call rpc .");
        }
        OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
        if (method.getAnnotation(ResetCookie.class) != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Type genericReturnType = method.getGenericReturnType();
        method.getAnnotations();
        ThreadLocal<Object> threadLocal = f9590a;
        threadLocal.set(null);
        ThreadLocal<Map<String, Object>> threadLocal2 = f9591b;
        threadLocal2.set(null);
        if (operationType != null) {
            String strValue = operationType.value();
            int iIncrementAndGet = this.f9593d.incrementAndGet();
            try {
                if (this.f9592c == 0) {
                    C4433e c4433e = new C4433e(iIncrementAndGet, strValue, objArr);
                    if (threadLocal2.get() != null) {
                        c4433e.mo11792a(threadLocal2.get());
                    }
                    byte[] bArr = (byte[]) new C4447j(this.f9594e.m11867a(), method, iIncrementAndGet, strValue, c4433e.mo11793a(), z11).mo11818a();
                    threadLocal2.set(null);
                    Object objMo11791a = new C4432d(genericReturnType, bArr).mo11791a();
                    if (genericReturnType != Void.TYPE) {
                        threadLocal.set(objMo11791a);
                    }
                }
                return threadLocal.get();
            } catch (RpcException e11) {
                e11.setOperationType(strValue);
                throw e11;
            }
        }
        throw new IllegalStateException("OperationType must be set.");
    }
}
