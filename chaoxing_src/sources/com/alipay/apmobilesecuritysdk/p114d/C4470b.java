package com.alipay.apmobilesecuritysdk.p114d;

import android.content.Context;
import bf.C2967t;
import com.alipay.apmobilesecuritysdk.p115e.C4481h;
import java.util.HashMap;
import java.util.Map;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4470b {
    /* renamed from: a */
    public static synchronized Map<String, String> m11888a(Context context, Map<String, String> map) {
        HashMap map2;
        map2 = new HashMap();
        String strM159570c = C39171a.m159570c(map, "tid", "");
        String strM159570c2 = C39171a.m159570c(map, "utdid", "");
        String strM159570c3 = C39171a.m159570c(map, "userId", "");
        String strM159570c4 = C39171a.m159570c(map, "appName", "");
        String strM159570c5 = C39171a.m159570c(map, "appKeyClient", "");
        String strM159570c6 = C39171a.m159570c(map, "tmxSessionId", "");
        String strM11939f = C4481h.m11939f(context);
        String strM159570c7 = C39171a.m159570c(map, C2967t.f3098i, "");
        map2.put("AC1", strM159570c);
        map2.put("AC2", strM159570c2);
        map2.put("AC3", "");
        map2.put("AC4", strM11939f);
        map2.put("AC5", strM159570c3);
        map2.put("AC6", strM159570c6);
        map2.put("AC7", "");
        map2.put("AC8", strM159570c4);
        map2.put("AC9", strM159570c5);
        if (C39171a.m159574g(strM159570c7)) {
            map2.put("AC10", strM159570c7);
        }
        return map2;
    }
}
