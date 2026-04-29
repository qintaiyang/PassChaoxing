package com.unicom.online.account.kernel;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.lang.reflect.Method;

/* renamed from: com.unicom.online.account.kernel.ag */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31531ag {
    /* renamed from: a */
    public static boolean m127345a(Context context, String str) throws InterruptedException, NoSuchMethodException, SecurityException {
        Class cls = Integer.TYPE;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo.State state = connectivityManager.getNetworkInfo(5).getState();
            C31534aj.m127357a("TYPE_MOBILE_HIPRI network state: ".concat(String.valueOf(state)));
            if (state.compareTo(NetworkInfo.State.CONNECTED) != 0 && state.compareTo(NetworkInfo.State.CONNECTING) != 0) {
                Method method = ConnectivityManager.class.getMethod("startUsingNetworkFeature", cls, String.class);
                method.setAccessible(true);
                int iIntValue = ((Integer) method.invoke(connectivityManager, 0, "enableHIPRI")).intValue();
                C31534aj.m127357a("startUsingNetworkFeature for enableHIPRI result: ".concat(String.valueOf(iIntValue)));
                if (-1 == iIntValue) {
                    C31534aj.m127357a("Wrong result of startUsingNetworkFeature, maybe problems");
                    return false;
                }
                if (iIntValue == 0) {
                    C31534aj.m127357a("No need to perform additional network settings");
                    return true;
                }
                int iM127409d = C31536al.m127409d(str);
                if (-1 == iM127409d) {
                    C31534aj.m127357a("Wrong host address transformation, result was -1");
                    return false;
                }
                for (int i11 = 0; i11 < 5; i11++) {
                    try {
                        if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                            break;
                        }
                        Thread.sleep(500L);
                    } catch (InterruptedException e11) {
                        C31534aj.m127356a(e11);
                        return false;
                    }
                }
                Method method2 = ConnectivityManager.class.getMethod("requestRouteToHost", cls, cls);
                method2.setAccessible(true);
                boolean zBooleanValue = ((Boolean) method2.invoke(connectivityManager, 5, Integer.valueOf(iM127409d))).booleanValue();
                C31534aj.m127357a("requestRouteToHost result: ".concat(String.valueOf(zBooleanValue)));
                return zBooleanValue;
            }
            return true;
        } catch (Exception e12) {
            C31534aj.m127356a(e12);
            return false;
        }
    }
}
