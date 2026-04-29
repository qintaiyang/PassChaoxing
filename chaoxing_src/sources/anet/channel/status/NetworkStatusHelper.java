package anet.channel.status;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.C2718d;
import anet.channel.util.StringUtils;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class NetworkStatusHelper {
    private static final String TAG = "awcn.NetworkStatusHelper";
    static CopyOnWriteArraySet<INetworkStatusChangeListener> listeners = new CopyOnWriteArraySet<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface INetworkStatusChangeListener {
        void onNetworkStatusChanged(NetworkStatus networkStatus);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum NetworkStatus {
        NONE,
        NO,
        G2,
        G3,
        G4,
        WIFI,
        G5;

        public String getType() {
            return this == G2 ? "2G" : this == G3 ? "3G" : this == G4 ? "4G" : this == G5 ? "5G" : toString();
        }

        public boolean isMobile() {
            return this == G2 || this == G3 || this == G4 || this == G5;
        }

        public boolean isWifi() {
            return this == WIFI;
        }
    }

    public static void addStatusChangeListener(INetworkStatusChangeListener iNetworkStatusChangeListener) {
        listeners.add(iNetworkStatusChangeListener);
    }

    public static String getApn() {
        return C2678b.f2285e;
    }

    public static String getCarrier() {
        return C2678b.f2288h;
    }

    public static String getDnsServerAddress() {
        return !C2678b.f2292l.isEmpty() ? C2678b.f2292l.get(0).getHostAddress() : C2678b.m2558f();
    }

    public static String getNetworkSubType() {
        return C2678b.f2284d;
    }

    public static String getProxyType() {
        NetworkStatus networkStatus = C2678b.f2283c;
        return (networkStatus != NetworkStatus.WIFI || getWifiProxy() == null) ? (networkStatus.isMobile() && C2678b.f2285e.contains("wap")) ? "wap" : (!networkStatus.isMobile() || C2718d.m2662a() == null) ? "" : "auth" : "proxy";
    }

    public static String getSimOp() {
        return C2678b.f2289i;
    }

    public static NetworkStatus getStatus() {
        return C2678b.f2283c;
    }

    public static String getWifiBSSID() {
        return C2678b.f2287g;
    }

    public static Pair<String, Integer> getWifiProxy() {
        if (C2678b.f2283c != NetworkStatus.WIFI) {
            return null;
        }
        return C2678b.f2290j;
    }

    public static String getWifiSSID() {
        return C2678b.f2286f;
    }

    public static boolean isConnected() {
        if (Build.VERSION.SDK_INT >= 24) {
            if (C2678b.f2282b) {
                return true;
            }
        } else if (C2678b.f2283c != NetworkStatus.NO) {
            return true;
        }
        try {
            NetworkInfo networkInfoM2557e = C2678b.m2557e();
            if (networkInfoM2557e != null) {
                return networkInfoM2557e.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean isProxy() {
        NetworkStatus networkStatus = C2678b.f2283c;
        String str = C2678b.f2285e;
        if (networkStatus == NetworkStatus.WIFI && getWifiProxy() != null) {
            return true;
        }
        if (networkStatus.isMobile()) {
            return str.contains("wap") || C2718d.m2662a() != null;
        }
        return false;
    }

    public static boolean isRoaming() {
        return C2678b.f2291k;
    }

    public static void notifyStatusChanged(NetworkStatus networkStatus) {
        ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2677a(networkStatus));
    }

    public static void removeStatusChangeListener(INetworkStatusChangeListener iNetworkStatusChangeListener) {
        listeners.remove(iNetworkStatusChangeListener);
    }

    public static synchronized void startListener(Context context) {
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        C2678b.f2281a = context;
        C2678b.m2552a();
        C2678b.m2555c();
    }

    public static int getRestrictBackgroundStatus() {
        return C2678b.m2559g();
    }

    public static String getUniqueId(NetworkStatus networkStatus) {
        String str = "";
        if (networkStatus.isWifi()) {
            String strMd5ToHex = StringUtils.md5ToHex(getWifiBSSID());
            if (!TextUtils.isEmpty(strMd5ToHex)) {
                str = strMd5ToHex;
            }
            return "WIFI$" + str;
        }
        if (!networkStatus.isMobile()) {
            return "";
        }
        return networkStatus.getType() + "$" + getApn();
    }

    public static void printNetworkDetail() {
        try {
            NetworkStatus status = getStatus();
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("\nNetwork detail*******************************\n");
            sb2.append("Status: ");
            sb2.append(status.getType());
            sb2.append('\n');
            sb2.append("Subtype: ");
            sb2.append(getNetworkSubType());
            sb2.append('\n');
            if (status != NetworkStatus.NO && status.isMobile()) {
                sb2.append("Apn: ");
                sb2.append(getApn());
                sb2.append('\n');
            }
            if (isProxy()) {
                sb2.append("Proxy: ");
                sb2.append(getProxyType());
                sb2.append('\n');
                Pair<String, Integer> wifiProxy = getWifiProxy();
                if (wifiProxy != null) {
                    sb2.append("ProxyHost: ");
                    sb2.append((String) wifiProxy.first);
                    sb2.append('\n');
                    sb2.append("ProxyPort: ");
                    sb2.append(wifiProxy.second);
                    sb2.append('\n');
                }
            }
            sb2.append("*********************************************");
            ALog.m2655i(TAG, sb2.toString(), null, new Object[0]);
        } catch (Exception unused) {
        }
    }

    public void stopListener(Context context) {
        C2678b.m2554b();
    }
}
