package com.alipay.apmobilesecuritysdk.p081d;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p319q2.C6671a;
import p340s2.C7172a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3943a {
    /* renamed from: a */
    public static synchronized Map<String, String> m8605a(Context context, Map<String, String> map) {
        HashMap map2;
        String strM22032c = C6671a.m22032c(map, "appchannel", "");
        map2 = new HashMap();
        map2.put("AA1", context.getPackageName());
        C7172a.m23998b();
        map2.put("AA2", C7172a.m23997a(context));
        map2.put("AA3", "APPSecuritySDK-ALIPAYSDK");
        map2.put("AA4", "3.4.0.201910161639");
        map2.put("AA6", strM22032c);
        return map2;
    }
}
