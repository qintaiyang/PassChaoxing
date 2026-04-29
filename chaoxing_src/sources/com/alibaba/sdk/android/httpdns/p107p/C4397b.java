package com.alibaba.sdk.android.httpdns.p107p;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.p.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4397b {
    /* renamed from: a */
    public static int m11715a(Context context) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return 5;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 23) {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(12)) {
                return 5;
            }
            if (networkCapabilities.hasTransport(1)) {
                return 1;
            }
        } else {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return 5;
            }
            if (activeNetworkInfo.getType() == 1) {
                return 1;
            }
        }
        return m11716a(context, (TelephonyManager) context.getSystemService("phone"), connectivityManager);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m11716a(Context context, TelephonyManager telephonyManager, ConnectivityManager connectivityManager) {
        int subtype;
        NetworkInfo activeNetworkInfo;
        if (telephonyManager == null) {
            subtype = 0;
        } else {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 24 && ((i11 >= 33 && m11717a(context, "android.permission.READ_BASIC_PHONE_STATE")) || m11717a(context, "android.permission.READ_PHONE_STATE") || telephonyManager.hasCarrierPrivileges())) {
                subtype = telephonyManager.getDataNetworkType();
            } else if (m11717a(context, "android.permission.READ_PHONE_STATE")) {
                try {
                    subtype = telephonyManager.getNetworkType();
                } catch (Exception unused) {
                }
            }
        }
        if (subtype == 0) {
            if (Build.VERSION.SDK_INT >= 30) {
                return 5;
            }
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                subtype = activeNetworkInfo.getSubtype();
            }
        }
        switch (subtype) {
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 4;
            case 4:
            case 7:
            case 11:
            case 16:
            case 17:
            default:
                return 6;
            case 13:
            case 18:
            case 19:
                return 3;
            case 20:
                return 2;
        }
    }

    /* renamed from: a */
    private static boolean m11717a(Context context, String str) {
        return Build.VERSION.SDK_INT >= 23 && context.checkSelfPermission(str) == 0;
    }
}
