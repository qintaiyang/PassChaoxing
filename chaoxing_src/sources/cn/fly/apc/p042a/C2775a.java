package cn.fly.apc.p042a;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import cn.fly.FlyACService;
import cn.fly.apc.C2774a;
import cn.fly.apc.C2781b;
import cn.fly.commons.C2870m;

/* renamed from: cn.fly.apc.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2775a {

    /* renamed from: a */
    private FlyACService f2914a;

    /* renamed from: b */
    private volatile boolean f2915b = false;

    /* renamed from: c */
    private final AbstractBinderC2778d f2916c = new AbstractBinderC2778d() { // from class: cn.fly.apc.a.a.1
        @Override // cn.fly.apc.p042a.AbstractBinderC2778d
        /* renamed from: a */
        public C2779e mo2881a(C2779e c2779e) throws RemoteException {
            C2774a c2774a;
            C2780f.m2902a().m2905b("APC msg received. msg: " + c2779e, new Object[0]);
            if (C2775a.this.f2915b) {
                C2780f.m2902a().m2905b("inited: " + C2781b.f2947a, new Object[0]);
                if (!C2781b.f2947a) {
                    C2775a.this.f2915b = false;
                    if (c2779e != null && (c2774a = c2779e.f2941a) != null) {
                        Bundle bundle = new Bundle();
                        int i9 = c2774a.f2908a;
                        if (i9 != 1001) {
                            if (i9 == 9004) {
                                bundle.putInt("acsActType", 2);
                            }
                        } else {
                            bundle.putInt("acsActType", 1);
                        }
                        bundle.putString(C2870m.m3590a("003l4gjgl"), c2779e.f2943c);
                        C2777c.m2888a().m2892a(bundle);
                    }
                }
            }
            return C2777c.m2888a().m2890a(c2779e);
        }
    };

    /* renamed from: b */
    public void m2879b() {
        this.f2915b = false;
    }

    /* renamed from: b */
    public boolean m2880b(Intent intent) {
        return this.f2914a.m2869a(intent);
    }

    public C2775a(FlyACService flyACService) {
        this.f2914a = flyACService;
    }

    /* renamed from: a */
    public void m2878a() {
        try {
            this.f2915b = true;
            C2781b.m2908a(this.f2914a.getApplicationContext());
        } catch (Throwable th) {
            C2780f.m2902a().m2904a(th);
        }
    }

    /* renamed from: a */
    public int m2876a(Intent intent, int i9, int i10) {
        return this.f2914a.m2868a(intent, i9, i10);
    }

    /* renamed from: a */
    public IBinder m2877a(Intent intent) {
        return this.f2916c;
    }
}
