package cn.fly.apc.p027a;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import cn.fly.FlyACService;
import cn.fly.apc.C2691a;
import cn.fly.apc.C2698b;
import cn.fly.commons.C2787m;

/* renamed from: cn.fly.apc.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2692a {

    /* renamed from: a */
    private FlyACService f2672a;

    /* renamed from: b */
    private volatile boolean f2673b = false;

    /* renamed from: c */
    private final AbstractBinderC2695d f2674c = new AbstractBinderC2695d() { // from class: cn.fly.apc.a.a.1
        @Override // cn.fly.apc.p027a.AbstractBinderC2695d
        /* renamed from: a */
        public C2696e mo2576a(C2696e c2696e) throws RemoteException {
            C2691a c2691a;
            C2697f.m2597a().m2600b("APC msg received. msg: " + c2696e, new Object[0]);
            if (C2692a.this.f2673b) {
                C2697f.m2597a().m2600b("inited: " + C2698b.f2705a, new Object[0]);
                if (!C2698b.f2705a) {
                    C2692a.this.f2673b = false;
                    if (c2696e != null && (c2691a = c2696e.f2699a) != null) {
                        Bundle bundle = new Bundle();
                        int i2 = c2691a.f2666a;
                        if (i2 != 1001) {
                            if (i2 == 9004) {
                                bundle.putInt("acsActType", 2);
                            }
                        } else {
                            bundle.putInt("acsActType", 1);
                        }
                        bundle.putString(C2787m.m3318a("003l4gjgl"), c2696e.f2701c);
                        C2694c.m2583a().m2587a(bundle);
                    }
                }
            }
            return C2694c.m2583a().m2585a(c2696e);
        }
    };

    /* renamed from: b */
    public void m2574b() {
        this.f2673b = false;
    }

    /* renamed from: b */
    public boolean m2575b(Intent intent) {
        return this.f2672a.m2564a(intent);
    }

    public C2692a(FlyACService flyACService) {
        this.f2672a = flyACService;
    }

    /* renamed from: a */
    public void m2573a() {
        try {
            this.f2673b = true;
            C2698b.m2603a(this.f2672a.getApplicationContext());
        } catch (Throwable th) {
            C2697f.m2597a().m2599a(th);
        }
    }

    /* renamed from: a */
    public int m2571a(Intent intent, int i2, int i3) {
        return this.f2672a.m2563a(intent, i2, i3);
    }

    /* renamed from: a */
    public IBinder m2572a(Intent intent) {
        return this.f2674c;
    }
}
