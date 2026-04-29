package cn.fly.verify.util;

import cn.fly.FlySDK;
import cn.fly.verify.C3634v;

/* renamed from: cn.fly.verify.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3620i {
    /* renamed from: a */
    public static int m9068a() {
        try {
            int iIsAuth = FlySDK.isAuth();
            if (iIsAuth == 0) {
                C3634v.m9147a("privacy service unknow status");
                return 1;
            }
            if (iIsAuth == 1) {
                C3634v.m9147a("privacy service accepted");
                return 0;
            }
            if (iIsAuth != 2) {
                C3634v.m9147a("privacy service not accepted");
                return 2;
            }
            C3634v.m9147a("privacy service dont need be accepted");
            return 0;
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "privacy service");
            return 0;
        }
    }

    /* renamed from: b */
    public static void m9069b() {
        if (C3621j.m9074b()) {
            FlySDK.submitPolicyGrantResult(null, true);
            C3621j.m9072a(false);
        }
    }
}
