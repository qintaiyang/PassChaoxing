package com.vivo.push.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31807z extends C31784c {

    /* renamed from: b */
    private Context f121692b;

    /* renamed from: a */
    private synchronized void m128159a(Context context) {
        m128081a(context, "com.vivo.push_preferences.appconfig_v1");
    }

    /* renamed from: b */
    public final String m128160b() throws PackageManager.NameNotFoundException {
        String string;
        Context context = this.f121692b;
        String packageName = context.getPackageName();
        Object objM128051a = C31782ag.m128051a(context, packageName, "com.vivo.push.app_id");
        if (objM128051a != null) {
            string = objM128051a.toString();
        } else {
            Object objM128051a2 = C31782ag.m128051a(context, packageName, "app_id");
            string = objM128051a2 != null ? objM128051a2.toString() : "";
        }
        return TextUtils.isEmpty(string) ? m128088b("APP_APPID", "") : string;
    }

    /* renamed from: c */
    public final String m128161c() throws PackageManager.NameNotFoundException {
        String string;
        Context context = this.f121692b;
        String packageName = context.getPackageName();
        Object objM128051a = C31782ag.m128051a(context, packageName, "com.vivo.push.api_key");
        if (objM128051a != null) {
            string = objM128051a.toString();
        } else {
            Object objM128051a2 = C31782ag.m128051a(context, packageName, "api_key");
            string = objM128051a2 != null ? objM128051a2.toString() : "";
        }
        return TextUtils.isEmpty(string) ? m128088b("APP_APIKEY", "") : string;
    }

    public C31807z(Context context) {
        if (context != null) {
            this.f121692b = context;
            m128159a(context);
        }
    }
}
