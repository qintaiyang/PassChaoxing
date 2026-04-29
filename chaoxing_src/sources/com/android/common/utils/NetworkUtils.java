package com.android.common.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NetworkUtils {
    public static boolean isNetworkAvailable(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                C6335d.m22919d().mo22954v("couldn't get connectivity manager");
            } else {
                NetworkInfo[] allNetworkInfo = connectivityManager.getAllNetworkInfo();
                if (allNetworkInfo != null) {
                    for (NetworkInfo networkInfo : allNetworkInfo) {
                        if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                            return true;
                        }
                    }
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22955z(null, e11);
        }
        C6335d.m22919d().mo22952m("network is not available");
        return false;
    }

    public static int getNetworkType(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                C6335d.m22919d().mo22954v("couldn't get connectivity manager");
                return -1;
            }
            NetworkInfo[] allNetworkInfo = connectivityManager.getAllNetworkInfo();
            if (allNetworkInfo == null) {
                return -1;
            }
            for (int i11 = 0; i11 < allNetworkInfo.length; i11++) {
                if (allNetworkInfo[i11].getState() == NetworkInfo.State.CONNECTED) {
                    return allNetworkInfo[i11].getType();
                }
            }
            return -1;
        } catch (Exception e11) {
            C6335d.m22919d().mo22955z(null, e11);
            return -1;
        }
    }

    public static boolean isMobileNetwork(Context context) {
        if (isNetworkAvailable(context) && getNetworkType(context) == 0) {
            return true;
        }
        return false;
    }
}
