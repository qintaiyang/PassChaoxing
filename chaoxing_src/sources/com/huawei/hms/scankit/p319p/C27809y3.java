package com.huawei.hms.scankit.p319p;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.y3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27809y3 {

    /* renamed from: a */
    private static final String f104942a = "y3";

    /* renamed from: b */
    private static volatile Bundle f104943b = null;

    /* renamed from: c */
    public static String f104944c = "";

    /* renamed from: d */
    public static HashSet<String> f104945d = new HashSet<>();

    /* renamed from: a */
    public static Bundle m112416a(Context context) {
        if (context == null) {
            return new Bundle();
        }
        if (f104943b == null) {
            Bundle bundle = new Bundle();
            try {
                String string = AGConnectServicesConfig.fromContext(context).getString(AgConnectInfo.AgConnectKey.APPLICATION_ID);
                if (string == null) {
                    string = context.getPackageName();
                }
                bundle.putString("appid", string);
            } catch (RuntimeException unused) {
                Log.e(f104942a, "getAppInfo: RuntimeException");
            } catch (Exception unused2) {
                Log.e(f104942a, "getAppInfo: Exception");
            }
            f104943b = bundle;
        }
        return f104943b;
    }

    /* renamed from: b */
    public static String m112419b(Context context) {
        if (f104944c.length() == 0) {
            f104944c = context.getPackageName();
        }
        return f104944c;
    }

    /* renamed from: a */
    public static HashSet<String> m112417a() {
        if (f104945d.size() == 0) {
            f104945d.add("com.huawei.scanner");
            f104945d.add("com.huawei.hitouch");
        }
        return f104945d;
    }

    /* renamed from: a */
    public static boolean m112418a(String str, HashSet<String> hashSet) {
        if (str.length() == 0) {
            return true;
        }
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return false;
            }
        }
        return true;
    }
}
