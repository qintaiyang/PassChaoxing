package com.huawei.secure.android.common.ssl.util;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ContextUtil {

    /* renamed from: a */
    private static Context f105414a;

    public static Context getInstance() {
        return f105414a;
    }

    public static void setContext(Context context) {
        if (context == null || f105414a != null) {
            return;
        }
        f105414a = context.getApplicationContext();
    }
}
