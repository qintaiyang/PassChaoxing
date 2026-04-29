package com.tencent.open.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.open.log.SLog;
import java.lang.ref.WeakReference;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30423k {

    /* renamed from: a */
    private static C30423k f115817a;

    /* renamed from: b */
    private volatile WeakReference<SharedPreferences> f115818b = null;

    /* renamed from: a */
    public static synchronized C30423k m123235a() {
        try {
            if (f115817a == null) {
                f115817a = new C30423k();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f115817a;
    }

    /* renamed from: a */
    public String m123236a(Context context, String str) {
        if (this.f115818b == null || this.f115818b.get() == null) {
            this.f115818b = new WeakReference<>(context.getSharedPreferences("ServerPrefs", 0));
        }
        try {
            String host = new URL(str).getHost();
            if (host == null) {
                SLog.m123116e("openSDK_LOG.ServerSetting", "Get host error. url=" + str);
                return str;
            }
            String string = this.f115818b.get().getString(host, null);
            if (string != null && !host.equals(string)) {
                String strReplace = str.replace(host, string);
                SLog.m123122v("openSDK_LOG.ServerSetting", "return environment url : " + strReplace);
                return strReplace;
            }
            SLog.m123122v("openSDK_LOG.ServerSetting", "host=" + host + ", envHost=" + string);
            return str;
        } catch (Exception e11) {
            SLog.m123116e("openSDK_LOG.ServerSetting", "getEnvUrl url=" + str + "error.: " + e11.getMessage());
            return str;
        }
    }
}
