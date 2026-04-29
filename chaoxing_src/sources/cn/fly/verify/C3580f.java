package cn.fly.verify;

import cn.fly.commons.FLYVERIFY;

/* renamed from: cn.fly.verify.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3580f {

    /* renamed from: a */
    public static final int f6571a;

    static {
        int i11;
        int i12 = 0;
        for (String str : "13.7.6".split("\\.")) {
            try {
                i11 = Integer.parseInt(str);
            } catch (Throwable unused) {
                i11 = 0;
            }
            i12 = (i12 * 100) + i11;
        }
        f6571a = i12;
        C3634v.m9146a("FLYVERIFY", i12);
        new FLYVERIFY().init();
    }
}
