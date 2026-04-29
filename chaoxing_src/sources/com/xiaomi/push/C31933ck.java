package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.C32203q;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ck */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31933ck {

    /* renamed from: a */
    private static final List<String> f122167a = Arrays.asList("001", "002", "003", "004", "005");

    /* renamed from: a */
    private static Boolean f122166a = null;

    /* renamed from: a */
    public static void m128995a(String str, String str2) {
    }

    /* renamed from: a */
    public static boolean m128996a(Context context) {
        if (f122166a == null) {
            try {
                if (!C32097j.m130562a(context)) {
                    f122166a = Boolean.FALSE;
                }
                String strM131099a = C32203q.m131099a(context);
                if (TextUtils.isEmpty(strM131099a) || strM131099a.length() < 3) {
                    f122166a = Boolean.FALSE;
                } else {
                    f122166a = Boolean.valueOf(f122167a.contains(strM131099a.substring(strM131099a.length() - 3)));
                }
                m128994a("Sampling statistical connection quality: " + f122166a);
            } catch (Throwable th2) {
                f122166a = Boolean.FALSE;
                AbstractC31818b.m128240c("Push-ConnectionQualityStatsHelper", "Determine sampling switch error: " + th2);
            }
        }
        return f122166a.booleanValue();
    }

    /* renamed from: a */
    public static void m128994a(String str) {
        m128995a("Push-ConnectionQualityStatsHelper", str);
    }
}
