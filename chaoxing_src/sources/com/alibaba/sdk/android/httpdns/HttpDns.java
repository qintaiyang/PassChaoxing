package com.alibaba.sdk.android.httpdns;

import android.content.Context;
import com.alibaba.sdk.android.httpdns.p097f.C4328d;
import com.alibaba.sdk.android.httpdns.p097f.C4330f;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HttpDns {
    private static final C4328d holder = new C4328d(new C4330f());

    public static synchronized HttpDnsService getService(Context context) {
        return holder.m11444a(context, CommonUtil.getAccountId(context), CommonUtil.getSecretKey(context));
    }

    public static synchronized HttpDnsService getService(Context context, String str) {
        return holder.m11444a(context, str, null);
    }

    @Deprecated
    public static synchronized void switchDnsService(boolean z11) {
    }

    public static synchronized HttpDnsService getService(Context context, String str, String str2) {
        return holder.m11444a(context, str, str2);
    }

    public static void init(String str, InitConfig initConfig) {
        InitConfig.addConfig(str, initConfig);
    }
}
