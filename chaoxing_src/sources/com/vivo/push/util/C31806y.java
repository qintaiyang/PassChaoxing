package com.vivo.push.util;

import com.vivo.push.p481b.C31622c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31806y {
    /* renamed from: a */
    public static int m128158a(C31622c c31622c) {
        C31779ad c31779adM128040b = C31779ad.m128040b();
        int iM128167b = c31622c.m128167b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iM128086b = c31779adM128040b.m128086b("com.vivo.push_preferences.operate." + iM128167b + "OPERATE_COUNT", 0);
        long jM128087b = jCurrentTimeMillis - c31779adM128040b.m128087b("com.vivo.push_preferences.operate." + iM128167b + "START_TIME", 0L);
        if (jM128087b <= 86400000 && jM128087b >= 0) {
            if (iM128086b >= c31622c.m127681d()) {
                return 1001;
            }
            c31779adM128040b.m128083a("com.vivo.push_preferences.operate." + iM128167b + "OPERATE_COUNT", iM128086b + 1);
        } else {
            c31779adM128040b.m128084a("com.vivo.push_preferences.operate." + iM128167b + "START_TIME", System.currentTimeMillis());
            c31779adM128040b.m128083a("com.vivo.push_preferences.operate." + iM128167b + "OPERATE_COUNT", 1);
        }
        return 0;
    }
}
