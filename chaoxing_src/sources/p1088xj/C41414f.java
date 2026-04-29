package p1088xj;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xj.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41414f {
    /* renamed from: b */
    public static String m167715b(int i11) {
        return (i11 & 255) + C3734b.f7400h + ((i11 >> 8) & 255) + C3734b.f7400h + ((i11 >> 16) & 255) + C3734b.f7400h + ((i11 >> 24) & 255);
    }

    /* renamed from: a */
    public static String m167714a() throws SocketException {
        try {
            Context applicationContext = C8104e.m30969l().m30979m().getApplicationContext();
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) applicationContext.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 0) {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                                return inetAddressNextElement.getHostAddress().toString();
                            }
                        }
                    }
                    return "0.0.0.0";
                }
                if (activeNetworkInfo.getType() == 1) {
                    if (Build.VERSION.SDK_INT < 29 || ContextCompat.checkSelfPermission(applicationContext, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        return m167715b(((WifiManager) applicationContext.getSystemService("wifi")).getConnectionInfo().getIpAddress());
                    }
                    return "0.0.0.0";
                }
                return "0.0.0.0";
            }
            return "0.0.0.0";
        } catch (Exception e11) {
            C6335d.m22919d().mo22955z("getLocalIpV4Address", e11);
            return "0.0.0.0";
        }
    }
}
