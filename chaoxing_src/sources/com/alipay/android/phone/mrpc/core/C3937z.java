package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.p077a.C3906d;
import com.alipay.android.phone.mrpc.core.p077a.C3907e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3937z {

    /* renamed from: a */
    public static final ThreadLocal<Object> f7863a = new ThreadLocal<>();

    /* renamed from: b */
    public static final ThreadLocal<Map<String, Object>> f7864b = new ThreadLocal<>();

    /* renamed from: c */
    public byte f7865c = 0;

    /* renamed from: d */
    public AtomicInteger f7866d = new AtomicInteger();

    /* renamed from: e */
    public C3935x f7867e;

    public C3937z(C3935x c3935x) {
        this.f7867e = c3935x;
    }

    /* renamed from: a */
    public final Object m8587a(Method method, Object[] objArr) {
        boolean z9;
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalThreadStateException("can't in main thread call rpc .");
        }
        OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
        if (method.getAnnotation(ResetCookie.class) != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        Type genericReturnType = method.getGenericReturnType();
        method.getAnnotations();
        ThreadLocal<Object> threadLocal = f7863a;
        threadLocal.set(null);
        ThreadLocal<Map<String, Object>> threadLocal2 = f7864b;
        threadLocal2.set(null);
        if (operationType != null) {
            String strValue = operationType.value();
            int iIncrementAndGet = this.f7866d.incrementAndGet();
            try {
                if (this.f7865c == 0) {
                    C3907e c3907e = new C3907e(iIncrementAndGet, strValue, objArr);
                    if (threadLocal2.get() != null) {
                        c3907e.mo8510a(threadLocal2.get());
                    }
                    byte[] bArr = (byte[]) new C3921j(this.f7867e.m8585a(), method, iIncrementAndGet, strValue, c3907e.mo8511a(), z9).mo8536a();
                    threadLocal2.set(null);
                    Object objMo8509a = new C3906d(genericReturnType, bArr).mo8509a();
                    if (genericReturnType != Void.TYPE) {
                        threadLocal.set(objMo8509a);
                    }
                }
                return threadLocal.get();
            } catch (RpcException e10) {
                e10.setOperationType(strValue);
                throw e10;
            }
        }
        throw new IllegalStateException("OperationType must be set.");
    }
}
