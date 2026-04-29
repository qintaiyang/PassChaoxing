package com.alipay.apmobilesecuritysdk.p114d;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p871q2.C39171a;
import p939s2.C39967a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4469a {
    /* renamed from: a */
    public static synchronized Map<String, String> m11887a(Context context, Map<String, String> map) {
        HashMap map2;
        String strM159570c = C39171a.m159570c(map, "appchannel", "");
        map2 = new HashMap();
        map2.put("AA1", context.getPackageName());
        C39967a.m162505b();
        map2.put("AA2", C39967a.m162504a(context));
        map2.put("AA3", "APPSecuritySDK-ALIPAYSDK");
        map2.put("AA4", "3.4.0.201910161639");
        map2.put("AA6", strM159570c);
        return map2;
    }
}
