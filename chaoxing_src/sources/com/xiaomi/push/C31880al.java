package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.al */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31880al implements InterfaceC31877ai {

    /* renamed from: a */
    private Context f121955a;

    /* renamed from: a */
    private Class<?> f121956a;

    /* renamed from: a */
    private Object f121957a;

    /* renamed from: a */
    private Method f121958a = null;

    /* renamed from: b */
    private Method f121959b = null;

    /* renamed from: c */
    private Method f121960c = null;

    /* renamed from: d */
    private Method f121961d = null;

    /* renamed from: a */
    private void m128634a(Context context) {
        try {
            Class<?> clsM130597a = C32106r.m130597a(context, "com.android.id.impl.IdProviderImpl");
            this.f121956a = clsM130597a;
            this.f121957a = clsM130597a.newInstance();
            this.f121959b = this.f121956a.getMethod("getOAID", Context.class);
        } catch (Exception e11) {
            AbstractC31818b.m128229a("miui load class error", e11);
        }
    }

    public C31880al(Context context) {
        this.f121955a = context;
        m128634a(context);
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public boolean mo128618a() {
        return (this.f121956a == null || this.f121957a == null) ? false : true;
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public String mo128617a() {
        return m128633a(this.f121955a, this.f121959b);
    }

    /* renamed from: a */
    private String m128633a(Context context, Method method) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object obj = this.f121957a;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception e11) {
            AbstractC31818b.m128229a("miui invoke error", e11);
            return null;
        }
    }
}
