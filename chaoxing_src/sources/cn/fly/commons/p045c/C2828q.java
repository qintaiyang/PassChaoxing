package cn.fly.commons.p045c;

import android.content.Context;
import cn.fly.commons.C2870m;
import cn.fly.commons.p045c.AbstractC2819h;
import cn.fly.tools.FlyLog;
import java.lang.reflect.Method;

/* renamed from: cn.fly.commons.c.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2828q extends AbstractC2819h {
    /* renamed from: a */
    private String m3346a(Context context, Object obj, Method method) {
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
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: b */
    public AbstractC2819h.b mo3306b() {
        Class<?> cls;
        Object objNewInstance;
        Method method = null;
        try {
            cls = Class.forName(C2870m.m3590a("034eOfmfhfnFfgJfeflfmfkfefnfkfefnfkfh:liHfnggfeinflfmfffkfeThUflggfhAli"));
            try {
                objNewInstance = cls.newInstance();
            } catch (Throwable th) {
                th = th;
                FlyLog.getInstance().m4629d(th);
                objNewInstance = null;
                if (cls != null) {
                    try {
                        method = cls.getMethod(C2870m.m3590a("007Cgl3hk:ijhfgghn"), Context.class);
                    } catch (Throwable th2) {
                        FlyLog.getInstance().m4629d(th2);
                    }
                }
                AbstractC2819h.b bVar = new AbstractC2819h.b();
                bVar.f3218a = m3346a(this.f3210a, objNewInstance, method);
                return bVar;
            }
        } catch (Throwable th3) {
            th = th3;
            cls = null;
        }
        if (cls != null && objNewInstance != null) {
            method = cls.getMethod(C2870m.m3590a("007Cgl3hk:ijhfgghn"), Context.class);
        }
        AbstractC2819h.b bVar2 = new AbstractC2819h.b();
        bVar2.f3218a = m3346a(this.f3210a, objNewInstance, method);
        return bVar2;
    }

    public C2828q(Context context) {
        super(context);
    }
}
