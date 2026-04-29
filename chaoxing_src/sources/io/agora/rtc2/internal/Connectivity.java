package io.agora.rtc2.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import java.lang.reflect.Method;
import java.util.ArrayList;
import uz.C40592d;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class Connectivity {
    public static final int Network_2G = 3;
    public static final int Network_3G = 4;
    public static final int Network_4G = 5;
    public static final int Network_5G = 6;
    public static final int Network_DISCONNECTED = 0;
    public static final int Network_LAN = 1;
    public static final int Network_SubType_WIFI_2P4G = 100;
    public static final int Network_SubType_WIFI_5G = 101;
    public static final int Network_UNKNOWN = -1;
    public static final int Network_WIFI = 2;
    private static final String TAG = "Connectivity";

    public static NetworkInfo getNetworkInfo(Context context) {
        if (context != null && CommonUtility.checkAccessNetworkState(context)) {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        }
        return null;
    }

    public static int getNetworkType(Context context) {
        return getNetworkType(getNetworkInfo(context));
    }

    public static int VPNBehindAddress(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            Logging.m137354d(TAG, "VPNBehindAddress NetworkCapabilities is null");
            return 0;
        }
        boolean zHasTransport = networkCapabilities.hasTransport(4);
        Logging.m137354d(TAG, "VPNBehindAddress vpnInUse is " + zHasTransport);
        return zHasTransport ? 1 : 0;
    }

    public static ArrayList<String> getDnsList() throws NoSuchMethodException, SecurityException {
        Logging.m137354d(TAG, "getDnsList()");
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class);
            ArrayList<String> arrayList = new ArrayList<>();
            String[] strArr = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};
            for (int i11 = 0; i11 < 4; i11++) {
                String str = (String) method.invoke(null, strArr[i11]);
                if (str != null && !"".equals(str) && !arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    public static int getNetworkType(NetworkInfo info) {
        if (info == null || !info.isConnected()) {
            return 0;
        }
        int type = info.getType();
        if (type == 1) {
            return 2;
        }
        if (type != 0) {
            return -1;
        }
        int subtype = info.getSubtype();
        if (subtype == 20) {
            return 6;
        }
        switch (subtype) {
        }
        return 0;
    }

    public static boolean isConnected(Context context) {
        NetworkInfo networkInfo = getNetworkInfo(context);
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        return false;
    }
}
