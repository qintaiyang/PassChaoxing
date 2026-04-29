package cn.fly.apc.p075a;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import cn.fly.FlyACService;
import cn.fly.apc.C3290a;
import cn.fly.apc.C3297b;
import cn.fly.commons.C3386m;

/* renamed from: cn.fly.apc.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3291a {

    /* renamed from: a */
    private FlyACService f4621a;

    /* renamed from: b */
    private volatile boolean f4622b = false;

    /* renamed from: c */
    private final AbstractBinderC3294d f4623c = new AbstractBinderC3294d() { // from class: cn.fly.apc.a.a.1
        @Override // cn.fly.apc.p075a.AbstractBinderC3294d
        /* renamed from: a */
        public C3295e mo6172a(C3295e c3295e) throws RemoteException {
            C3290a c3290a;
            C3296f.m6193a().m6196b("APC msg received. msg: " + c3295e, new Object[0]);
            if (C3291a.this.f4622b) {
                C3296f.m6193a().m6196b("inited: " + C3297b.f4654a, new Object[0]);
                if (!C3297b.f4654a) {
                    C3291a.this.f4622b = false;
                    if (c3295e != null && (c3290a = c3295e.f4648a) != null) {
                        Bundle bundle = new Bundle();
                        int i11 = c3290a.f4615a;
                        if (i11 != 1001) {
                            if (i11 == 9004) {
                                bundle.putInt("acsActType", 2);
                            }
                        } else {
                            bundle.putInt("acsActType", 1);
                        }
                        bundle.putString(C3386m.m6881a("003l4gjgl"), c3295e.f4650c);
                        C3293c.m6179a().m6183a(bundle);
                    }
                }
            }
            return C3293c.m6179a().m6181a(c3295e);
        }
    };

    /* renamed from: b */
    public void m6170b() {
        this.f4622b = false;
    }

    /* renamed from: b */
    public boolean m6171b(Intent intent) {
        return this.f4621a.m6160a(intent);
    }

    public C3291a(FlyACService flyACService) {
        this.f4621a = flyACService;
    }

    /* renamed from: a */
    public void m6169a() {
        try {
            this.f4622b = true;
            C3297b.m6199a(this.f4621a.getApplicationContext());
        } catch (Throwable th2) {
            C3296f.m6193a().m6195a(th2);
        }
    }

    /* renamed from: a */
    public int m6167a(Intent intent, int i11, int i12) {
        return this.f4621a.m6159a(intent, i11, i12);
    }

    /* renamed from: a */
    public IBinder m6168a(Intent intent) {
        return this.f4623c;
    }
}
