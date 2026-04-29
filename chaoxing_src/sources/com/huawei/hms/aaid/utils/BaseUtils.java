package com.huawei.hms.aaid.utils;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.opendevice.AbstractC27515e;
import com.huawei.hms.opendevice.AbstractC27520j;
import com.huawei.hms.opendevice.C27519i;
import com.huawei.hms.support.log.HMSLog;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BaseUtils {
    public static String getCacheData(Context context, String str, boolean z11) {
        return z11 ? C27519i.m110653a(context).m110654a(str) : C27519i.m110653a(context).getString(str);
    }

    public static boolean saveCacheData(Context context, String str, String str2, boolean z11) {
        return z11 ? C27519i.m110653a(context).m110656a(str, str2) : C27519i.m110653a(context).saveString(str, str2);
    }

    private BaseUtils() {
    }

    public static void clearSubjectIds(Context context) {
        C27519i.m110653a(context).removeKey("subjectId");
    }

    public static void delLocalToken(Context context, String str) {
        C27519i.m110653a(context).m110659c(str);
    }

    public static void deleteAllTokenCache(Context context) {
        C27519i.m110653a(context).m110655a();
    }

    public static void deleteCacheData(Context context, String str) {
        C27519i.m110653a(context).removeKey(str);
    }

    public static String getLocalToken(Context context, String str) {
        return C27519i.m110653a(context).m110657b(str);
    }

    public static boolean getProxyInit(Context context) {
        return C27519i.m110653a(context).getBoolean("_proxy_init");
    }

    public static String[] getSubjectIds(Context context) {
        String string = C27519i.m110653a(context).getString("subjectId");
        if (TextUtils.isEmpty(string)) {
            return new String[0];
        }
        return string.split(",");
    }

    public static void initSecret(Context context) {
        AbstractC27520j.m110660a(context);
    }

    public static boolean isMainProc(Context context) throws IOException {
        String strM110638a = AbstractC27515e.m110638a(context);
        String str = context.getApplicationInfo().processName;
        HMSLog.m112536i("BaseUtils", "main process name: " + str + ", current process name: " + strM110638a);
        return str.equals(strM110638a);
    }

    public static void saveProxyInit(Context context, boolean z11) {
        C27519i.m110653a(context).saveBoolean("_proxy_init", z11);
    }

    public static void saveToken(Context context, String str, String str2) {
        C27519i.m110653a(context).m110658b(str, str2);
    }
}
