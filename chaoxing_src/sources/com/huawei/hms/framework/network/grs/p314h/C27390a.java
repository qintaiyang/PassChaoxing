package com.huawei.hms.framework.network.grs.p314h;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.h.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27390a {
    /* renamed from: a */
    public static String m110061a() {
        return "7.0.2.301";
    }

    /* renamed from: a */
    public static String m110062a(Context context) {
        if (context == null) {
            return "";
        }
        if (ContextHolder.getAppContext() != null) {
            context = ContextHolder.getAppContext();
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionName;
        } catch (PackageManager.NameNotFoundException e11) {
            Logger.m109883w("AgentUtil", "", e11);
            return "";
        }
    }

    /* renamed from: a */
    public static String m110063a(Context context, String str, String str2) {
        if (context == null) {
            return String.format(Locale.ROOT, str + "/%s", m110061a());
        }
        String packageName = (ContextHolder.getAppContext() == null ? context : ContextHolder.getAppContext()).getPackageName();
        String strM110062a = m110062a(context);
        Locale locale = Locale.ROOT;
        String str3 = "%s/%s (Linux; Android %s; %s) " + str + "/%s %s";
        String strM110061a = m110061a();
        if (TextUtils.isEmpty(str2)) {
            str2 = "no_service_name";
        }
        return String.format(locale, str3, packageName, strM110062a, Build.VERSION.RELEASE, Build.MODEL, strM110061a, str2);
    }

    /* renamed from: b */
    public static String m110064b(Context context, String str, String str2) {
        return m110063a(context, str, str2);
    }
}
