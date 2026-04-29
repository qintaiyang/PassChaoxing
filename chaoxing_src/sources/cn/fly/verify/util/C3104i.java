package cn.fly.verify.util;

import cn.fly.FlySDK;
import cn.fly.verify.C3118v;

/* renamed from: cn.fly.verify.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3104i {
    /* renamed from: a */
    public static int m5777a() {
        try {
            int iIsAuth = FlySDK.isAuth();
            if (iIsAuth == 0) {
                C3118v.m5856a("privacy service unknow status");
                return 1;
            }
            if (iIsAuth == 1) {
                C3118v.m5856a("privacy service accepted");
                return 0;
            }
            if (iIsAuth != 2) {
                C3118v.m5856a("privacy service not accepted");
                return 2;
            }
            C3118v.m5856a("privacy service dont need be accepted");
            return 0;
        } catch (Throwable th) {
            C3118v.m5858a(th, "privacy service");
            return 0;
        }
    }

    /* renamed from: b */
    public static void m5778b() {
        if (C3105j.m5783b()) {
            FlySDK.submitPolicyGrantResult(null, true);
            C3105j.m5781a(false);
        }
    }
}
