package li;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import com.chaoxing.mobile.office.utils.C20077a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: li.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37466c {
    /* renamed from: a */
    public static String m153948a(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 > 26 && i11 < 28) {
            return (i11 == 27 && (connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getType() == 1 && activeNetworkInfo.isConnectedOrConnecting()) ? m153949b(activeNetworkInfo.getExtraInfo()) : "";
        }
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        return wifiManager != null ? m153949b(wifiManager.getConnectionInfo().getSSID()) : "";
    }

    /* renamed from: b */
    public static String m153949b(String wifiName) {
        return (wifiName == null || C20077a2.f73714a.equals(wifiName)) ? "" : wifiName.contains("\"") ? wifiName.replaceAll("\"", "") : wifiName;
    }

    public C37466c() {
        throw new UnsupportedOperationException();
    }
}
