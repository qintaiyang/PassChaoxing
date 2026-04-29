package cn.fly.verify.util;

import cn.fly.verify.C3118v;

/* renamed from: cn.fly.verify.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3099d {
    /* renamed from: a */
    public static int m5735a() {
        int iM5785a = C3107l.m5785a();
        C3118v.m5856a("operatorInt: " + iM5785a);
        if (iM5785a == 1) {
            return 1;
        }
        if (iM5785a == 2) {
            return 2;
        }
        return iM5785a == 3 ? 3 : 10;
    }

    /* renamed from: a */
    public static int m5736a(String str) {
        if ("CMCC".equals(str)) {
            return 1;
        }
        if ("CUCC".equals(str)) {
            return 2;
        }
        return "CTCC".equals(str) ? 3 : 10;
    }
}
