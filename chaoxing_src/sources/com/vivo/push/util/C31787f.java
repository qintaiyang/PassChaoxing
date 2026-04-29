package com.vivo.push.util;

import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.vivo.push.C31715m;
import com.vivo.push.p481b.C31643x;
import com.vivo.push.restructure.C31723a;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31787f {
    /* renamed from: a */
    public static boolean m128090a(long j11, long j12) {
        C31802u.m128151d("ClientReportUtil", "report message: " + j11 + ", reportType: " + j12);
        C31643x c31643x = new C31643x(j12);
        HashMap<String, String> map = new HashMap<>();
        map.put(C27108b.f102096c, String.valueOf(j11));
        String strMo127953a = C31723a.m127910a().m127915e().mo127953a();
        if (!TextUtils.isEmpty(strMo127953a)) {
            map.put("remoteAppId", strMo127953a);
        }
        c31643x.m127727a(map);
        C31715m.m127857a().m127873a(c31643x);
        return true;
    }

    /* renamed from: a */
    public static boolean m128091a(long j11, HashMap<String, String> map) {
        C31643x c31643x = new C31643x(j11);
        c31643x.m127727a(map);
        c31643x.m127728d();
        C31715m.m127857a().m127873a(c31643x);
        return true;
    }
}
