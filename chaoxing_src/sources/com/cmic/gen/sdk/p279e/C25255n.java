package com.cmic.gen.sdk.p279e;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.cmic.gen.sdk.C25198a;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25255n {

    /* renamed from: a */
    private static final String f95947a = Build.BRAND;

    /* renamed from: b */
    private static final String f95948b = Build.MODEL;

    /* renamed from: c */
    private static final String f95949c = "android" + Build.VERSION.RELEASE;

    /* renamed from: d */
    private static final boolean f95950d;

    /* renamed from: e */
    private static final String f95951e;

    /* renamed from: a */
    public static int m103248a(Context context, boolean z11, C25198a c25198a) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        try {
            connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
            int type = activeNetworkInfo.getType();
            if (type != 1) {
                if (type == 0) {
                    C25244c.m103188b("TelephonyUtils", "流量");
                    return 1;
                }
                return 0;
            }
            C25244c.m103188b("TelephonyUtils", "WIFI");
            boolean zM103203a = C25249h.m103203a(context, "android.permission.CHANGE_NETWORK_STATE");
            C25244c.m103186a("TelephonyUtils", "CHANGE_NETWORK_STATE=" + zM103203a);
            if (!zM103203a || !z11 || !m103251a(connectivityManager, context, c25198a)) {
                return 2;
            }
            C25244c.m103188b("TelephonyUtils", "流量数据 WIFI 同开");
            return 3;
        }
        return 0;
    }

    static {
        f95950d = Build.VERSION.SDK_INT <= 28;
        f95951e = Build.MANUFACTURER;
    }

    /* renamed from: b */
    public static String m103252b() {
        return f95948b;
    }

    /* renamed from: c */
    public static String m103253c() {
        return f95949c;
    }

    /* renamed from: d */
    public static boolean m103254d() {
        return f95950d;
    }

    /* renamed from: e */
    public static boolean m103255e() {
        String str = f95951e;
        C25244c.m103186a("brand", str);
        return "HUAWEI".equalsIgnoreCase(str);
    }

    /* renamed from: a */
    private static boolean m103251a(ConnectivityManager connectivityManager, Context context, C25198a c25198a) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", null);
            declaredMethod.setAccessible(true);
            boolean zBooleanValue = ((Boolean) declaredMethod.invoke(connectivityManager, null)).booleanValue();
            C25244c.m103188b("TelephonyUtils", "data is on ---------" + zBooleanValue);
            if (Build.VERSION.SDK_INT >= 26) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    if (telephonyManager.createForSubscriptionId(SubscriptionManager.getDefaultSubscriptionId()).isDataEnabled()) {
                        c25198a.m102900a("networkTypeByAPI", "1");
                        return zBooleanValue;
                    }
                    c25198a.m102900a("networkTypeByAPI", "0");
                }
                return zBooleanValue;
            }
            c25198a.m102900a("networkTypeByAPI", "-1");
            return zBooleanValue;
        } catch (Exception unused) {
            C25244c.m103186a("TelephonyUtils", "isMobileEnabled ----反射出错-----");
            return false;
        }
    }

    /* renamed from: a */
    public static String m103249a() {
        return f95947a;
    }

    /* renamed from: a */
    public static boolean m103250a(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        return telephonyManager == null || 1 != telephonyManager.getSimState();
    }
}
