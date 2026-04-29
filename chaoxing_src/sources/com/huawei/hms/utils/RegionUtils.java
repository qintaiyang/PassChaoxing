package com.huawei.hms.utils;

import android.content.Context;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.huawei.hms.framework.network.grs.GrsApp;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RegionUtils {
    /* renamed from: a */
    private static String m112627a(Context context) {
        return (context == null || context.getApplicationContext() == null) ? "" : GrsApp.getInstance().getIssueCountryCode(context);
    }

    public static boolean isChinaROM(Context context) {
        return C27341e.f103034e.equalsIgnoreCase(m112627a(context));
    }
}
