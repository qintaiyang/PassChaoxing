package cn.fly.verify;

import cn.fly.commons.FLYVERIFY;

/* renamed from: cn.fly.verify.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3064f {

    /* renamed from: a */
    public static final int f4864a;

    static {
        int i9;
        int i10 = 0;
        for (String str : "13.7.6".split("\\.")) {
            try {
                i9 = Integer.parseInt(str);
            } catch (Throwable unused) {
                i9 = 0;
            }
            i10 = (i10 * 100) + i9;
        }
        f4864a = i10;
        C3118v.m5855a("FLYVERIFY", i10);
        new FLYVERIFY().init();
    }
}
