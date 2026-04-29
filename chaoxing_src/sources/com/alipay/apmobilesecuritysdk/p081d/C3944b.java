package com.alipay.apmobilesecuritysdk.p081d;

import android.content.Context;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.alipay.apmobilesecuritysdk.p082e.C3955h;
import java.util.HashMap;
import java.util.Map;
import p180d2.C5693b;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3944b {
    /* renamed from: a */
    public static synchronized Map<String, String> m8606a(Context context, Map<String, String> map) {
        HashMap map2;
        map2 = new HashMap();
        String strM22032c = C6671a.m22032c(map, "tid", "");
        String strM22032c2 = C6671a.m22032c(map, C5693b.f17695g, "");
        String strM22032c3 = C6671a.m22032c(map, "userId", "");
        String strM22032c4 = C6671a.m22032c(map, DispatchConstants.APP_NAME, "");
        String strM22032c5 = C6671a.m22032c(map, "appKeyClient", "");
        String strM22032c6 = C6671a.m22032c(map, "tmxSessionId", "");
        String strM8657f = C3955h.m8657f(context);
        String strM22032c7 = C6671a.m22032c(map, "sessionId", "");
        map2.put("AC1", strM22032c);
        map2.put("AC2", strM22032c2);
        map2.put("AC3", "");
        map2.put("AC4", strM8657f);
        map2.put("AC5", strM22032c3);
        map2.put("AC6", strM22032c6);
        map2.put("AC7", "");
        map2.put("AC8", strM22032c4);
        map2.put("AC9", strM22032c5);
        if (C6671a.m22036g(strM22032c7)) {
            map2.put("AC10", strM22032c7);
        }
        return map2;
    }
}
