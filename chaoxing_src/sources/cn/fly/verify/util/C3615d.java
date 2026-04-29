package cn.fly.verify.util;

import cn.fly.verify.C3634v;

/* renamed from: cn.fly.verify.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3615d {
    /* renamed from: a */
    public static int m9026a() {
        int iM9076a = C3623l.m9076a();
        C3634v.m9147a("operatorInt: " + iM9076a);
        if (iM9076a == 1) {
            return 1;
        }
        if (iM9076a == 2) {
            return 2;
        }
        return iM9076a == 3 ? 3 : 10;
    }

    /* renamed from: a */
    public static int m9027a(String str) {
        if ("CMCC".equals(str)) {
            return 1;
        }
        if ("CUCC".equals(str)) {
            return 2;
        }
        return "CTCC".equals(str) ? 3 : 10;
    }
}
