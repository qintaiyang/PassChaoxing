package com.alipay.mobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p111a.C4464a;
import java.util.HashMap;
import java.util.Map;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SecurityClientMobile {
    public static synchronized String GetApdid(Context context, Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("utdid", C39171a.m159570c(map, "utdid", ""));
        map2.put("tid", C39171a.m159570c(map, "tid", ""));
        map2.put("userId", C39171a.m159570c(map, "userId", ""));
        APSecuritySdk.getInstance(context).initToken(0, map2, null);
        return C4464a.m11870a(context);
    }
}
