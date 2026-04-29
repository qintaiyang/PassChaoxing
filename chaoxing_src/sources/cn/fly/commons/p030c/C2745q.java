package cn.fly.commons.p030c;

import android.content.Context;
import cn.fly.commons.C2787m;
import cn.fly.commons.p030c.AbstractC2736h;
import cn.fly.tools.FlyLog;
import java.lang.reflect.Method;

/* renamed from: cn.fly.commons.c.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2745q extends AbstractC2736h {
    /* renamed from: a */
    private String m3067a(Context context, Object obj, Method method) {
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: b */
    public AbstractC2736h.b mo3027b() {
        Class<?> cls;
        Object objNewInstance;
        Method method = null;
        try {
            cls = Class.forName(C2787m.m3318a("034eOfmfhfnFfgJfeflfmfkfefnfkfefnfkfh:liHfnggfeinflfmfffkfeThUflggfhAli"));
            try {
                objNewInstance = cls.newInstance();
            } catch (Throwable th) {
                th = th;
                FlyLog.getInstance().d(th);
                objNewInstance = null;
                if (cls != null) {
                    try {
                        method = cls.getMethod(C2787m.m3318a("007Cgl3hk:ijhfgghn"), Context.class);
                    } catch (Throwable th2) {
                        FlyLog.getInstance().d(th2);
                    }
                }
                AbstractC2736h.b bVar = new AbstractC2736h.b();
                bVar.f2976a = m3067a(this.f2968a, objNewInstance, method);
                return bVar;
            }
        } catch (Throwable th3) {
            th = th3;
            cls = null;
        }
        if (cls != null && objNewInstance != null) {
            method = cls.getMethod(C2787m.m3318a("007Cgl3hk:ijhfgghn"), Context.class);
        }
        AbstractC2736h.b bVar2 = new AbstractC2736h.b();
        bVar2.f2976a = m3067a(this.f2968a, objNewInstance, method);
        return bVar2;
    }

    public C2745q(Context context) {
        super(context);
    }
}
