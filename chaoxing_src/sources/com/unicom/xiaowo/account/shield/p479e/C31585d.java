package com.unicom.xiaowo.account.shield.p479e;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.e.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31585d {
    /* renamed from: a */
    public boolean m127556a(Context context, String str) throws InterruptedException, NoSuchMethodException, SecurityException {
        Class cls = Integer.TYPE;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo.State state = connectivityManager.getNetworkInfo(5).getState();
            C31588g.m127560a("TYPE_MOBILE_HIPRI network state: " + state);
            if (state.compareTo(NetworkInfo.State.CONNECTED) != 0 && state.compareTo(NetworkInfo.State.CONNECTING) != 0) {
                Method method = ConnectivityManager.class.getMethod("startUsingNetworkFeature", cls, String.class);
                method.setAccessible(true);
                int iIntValue = ((Integer) method.invoke(connectivityManager, 0, "enableHIPRI")).intValue();
                C31588g.m127560a("startUsingNetworkFeature for enableHIPRI result: " + iIntValue);
                if (-1 == iIntValue) {
                    C31588g.m127560a("Wrong result of startUsingNetworkFeature, maybe problems");
                    return false;
                }
                if (iIntValue == 0) {
                    C31588g.m127560a("No need to perform additional network settings");
                    return true;
                }
                int iM127601c = C31591j.m127601c(C31591j.m127600b(str));
                if (-1 == iM127601c) {
                    C31588g.m127560a("Wrong host address transformation, result was -1");
                    return false;
                }
                for (int i11 = 0; i11 < 3; i11++) {
                    try {
                        if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                            break;
                        }
                        Thread.sleep(1000L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                        return false;
                    }
                }
                Method method2 = ConnectivityManager.class.getMethod("requestRouteToHost", cls, cls);
                method2.setAccessible(true);
                boolean zBooleanValue = ((Boolean) method2.invoke(connectivityManager, 5, Integer.valueOf(iM127601c))).booleanValue();
                C31588g.m127560a("requestRouteToHost result: " + zBooleanValue);
                return zBooleanValue;
            }
            return true;
        } catch (Exception e12) {
            e12.printStackTrace();
            return false;
        }
    }
}
