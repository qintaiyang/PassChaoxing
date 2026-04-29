package com.vivo.push.cache;

import android.content.Context;
import com.vivo.push.util.C31802u;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.cache.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31649b {

    /* renamed from: a */
    private static volatile C31649b f121375a;

    /* renamed from: b */
    private InterfaceC31651d f121376b;

    /* renamed from: a */
    public static synchronized C31649b m127742a() {
        try {
            if (f121375a == null) {
                f121375a = new C31649b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f121375a;
    }

    private C31649b() {
    }

    /* renamed from: a */
    public final InterfaceC31651d m127743a(Context context) {
        InterfaceC31651d interfaceC31651d = this.f121376b;
        if (interfaceC31651d != null) {
            return interfaceC31651d;
        }
        try {
            Method method = ClientConfigManagerImpl.class.getMethod("getInstance", Context.class);
            C31802u.m128151d("ConfigManagerFactory", "createConfig success is ".concat("com.vivo.push.cache.ClientConfigManagerImpl"));
            InterfaceC31651d interfaceC31651d2 = (InterfaceC31651d) method.invoke(null, context);
            this.f121376b = interfaceC31651d2;
            return interfaceC31651d2;
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128144b("ConfigManagerFactory", "createConfig error", e11);
            return null;
        }
    }
}
