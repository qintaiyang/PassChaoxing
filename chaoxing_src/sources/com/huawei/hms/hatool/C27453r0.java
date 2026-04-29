package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27453r0 {

    /* renamed from: a */
    private static final int[] f103324a = {1, 6, 7, 9};

    /* renamed from: b */
    private static final int[] f103325b = {0, 2, 3, 4, 5};

    /* renamed from: c */
    private static final Map<Integer, String> f103326c = new a();

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    private static NetworkInfo m110409a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                return connectivityManager.getActiveNetworkInfo();
            }
            return null;
        } catch (Throwable th2) {
            C27460v.m110471b("hmsSdk", "cannot get network state, ensure permission android.permission.ACCESS_NETWORK_STATE in the manifest: " + th2.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public static String m110412b(Context context) {
        NetworkInfo networkInfoM110409a;
        if (context == null) {
            return "unknown";
        }
        try {
            networkInfoM110409a = m110409a(context);
        } catch (Throwable unused) {
        }
        if (!m110413b(networkInfoM110409a)) {
            return "none";
        }
        if (m110414c(networkInfoM110409a)) {
            return "WIFI";
        }
        if (m110411a(networkInfoM110409a)) {
            return m110410a(networkInfoM110409a.getSubtype());
        }
        return "unknown";
    }

    /* renamed from: c */
    private static boolean m110414c(NetworkInfo networkInfo) {
        return (networkInfo == null || Arrays.binarySearch(f103324a, networkInfo.getType()) == -1) ? false : true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hatool.r0$a */
    public static class a extends HashMap<Integer, String> {
        public a() {
            put(1, "2G");
            put(2, "2G");
            put(4, "2G");
            put(7, "2G");
            put(11, "2G");
            put(3, "3G");
            put(8, "3G");
            put(9, "3G");
            put(10, "3G");
            put(15, "3G");
            put(5, "3G");
            put(6, "3G");
            put(12, "3G");
            put(14, "3G");
            put(13, "4G");
            if (Build.VERSION.SDK_INT >= 29) {
                put(20, "5G");
            }
        }
    }

    /* renamed from: a */
    private static String m110410a(int i11) {
        Map<Integer, String> map = f103326c;
        String str = map.containsKey(Integer.valueOf(i11)) ? map.get(Integer.valueOf(i11)) : "unknown";
        return (!"unknown".equals(str) || Build.VERSION.SDK_INT < 25) ? str : i11 != 16 ? i11 != 17 ? "unknown" : "3G" : "2G";
    }

    /* renamed from: b */
    private static boolean m110413b(NetworkInfo networkInfo) {
        return networkInfo != null && networkInfo.isConnected();
    }

    /* renamed from: a */
    private static boolean m110411a(NetworkInfo networkInfo) {
        return (networkInfo == null || Arrays.binarySearch(f103325b, networkInfo.getType()) == -1) ? false : true;
    }
}
