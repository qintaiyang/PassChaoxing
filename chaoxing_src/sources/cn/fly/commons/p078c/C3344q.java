package cn.fly.commons.p078c;

import android.content.Context;
import cn.fly.commons.C3386m;
import cn.fly.commons.p078c.AbstractC3335h;
import cn.fly.tools.FlyLog;
import java.lang.reflect.Method;

/* renamed from: cn.fly.commons.c.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3344q extends AbstractC3335h {
    /* renamed from: a */
    private String m6637a(Context context, Object obj, Method method) {
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: b */
    public AbstractC3335h.b mo6597b() {
        Class<?> cls;
        Object objNewInstance;
        Method method = null;
        try {
            cls = Class.forName(C3386m.m6881a("034eOfmfhfnFfgJfeflfmfkfefnfkfefnfkfh:liHfnggfeinflfmfffkfeThUflggfhAli"));
            try {
                objNewInstance = cls.newInstance();
            } catch (Throwable th2) {
                th = th2;
                FlyLog.getInstance().m7920d(th);
                objNewInstance = null;
                if (cls != null) {
                    try {
                        method = cls.getMethod(C3386m.m6881a("007Cgl3hk:ijhfgghn"), Context.class);
                    } catch (Throwable th3) {
                        FlyLog.getInstance().m7920d(th3);
                    }
                }
                AbstractC3335h.b bVar = new AbstractC3335h.b();
                bVar.f4925a = m6637a(this.f4917a, objNewInstance, method);
                return bVar;
            }
        } catch (Throwable th4) {
            th = th4;
            cls = null;
        }
        if (cls != null && objNewInstance != null) {
            method = cls.getMethod(C3386m.m6881a("007Cgl3hk:ijhfgghn"), Context.class);
        }
        AbstractC3335h.b bVar2 = new AbstractC3335h.b();
        bVar2.f4925a = m6637a(this.f4917a, objNewInstance, method);
        return bVar2;
    }

    public C3344q(Context context) {
        super(context);
    }
}
