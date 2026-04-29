package com.toofifi.mobile.utils;

import android.os.Build;
import com.huawei.hms.android.SystemUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30687c {

    /* renamed from: a */
    public static int f117352a = -1;

    /* renamed from: a */
    public static int m124460a() {
        if (f117352a == -1) {
            f117352a = Build.BRAND.equalsIgnoreCase("ADOC") ? 1 : 16;
        }
        return f117352a;
    }

    /* renamed from: b */
    public static boolean m124461b() throws Throwable {
        String strM124474b = C30690f.m124474b(SystemUtils.PRODUCT_BRAND);
        C30690f.m124474b("ro.product.board");
        return strM124474b != null && strM124474b.toLowerCase().contains("xiaomi");
    }
}
