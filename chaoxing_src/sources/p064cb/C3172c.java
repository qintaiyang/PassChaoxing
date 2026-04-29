package p064cb;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cb.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C3172c {
    /* renamed from: a */
    public static String m5390a(String url) {
        int iLastIndexOf = url.lastIndexOf(63);
        String strSubstring = iLastIndexOf > 1 ? url.substring(url.lastIndexOf(47) + 1, iLastIndexOf) : url.substring(url.lastIndexOf(47) + 1);
        if (strSubstring != null && !"".equals(strSubstring.trim())) {
            return strSubstring;
        }
        return UUID.randomUUID() + ".apk";
    }

    /* renamed from: b */
    public static boolean m5391b(Context context) {
        NetworkInfo[] allNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && (allNetworkInfo = connectivityManager.getAllNetworkInfo()) != null) {
            for (int i11 = 0; i11 < allNetworkInfo.length; i11++) {
                if (allNetworkInfo[i11].getState() == NetworkInfo.State.CONNECTED || allNetworkInfo[i11].getState() == NetworkInfo.State.CONNECTING) {
                    return true;
                }
            }
        }
        return false;
    }
}
