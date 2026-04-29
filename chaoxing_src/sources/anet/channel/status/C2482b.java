package anet.channel.status;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.os.EnvironmentCompat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.status.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2482b {

    /* renamed from: m */
    private static String[] f1563m = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};

    /* renamed from: a */
    static volatile Context f1551a = null;

    /* renamed from: b */
    static volatile boolean f1552b = false;

    /* renamed from: c */
    static volatile NetworkStatusHelper.NetworkStatus f1553c = NetworkStatusHelper.NetworkStatus.NONE;

    /* renamed from: d */
    static volatile String f1554d = EnvironmentCompat.MEDIA_UNKNOWN;

    /* renamed from: e */
    static volatile String f1555e = "";

    /* renamed from: f */
    static volatile String f1556f = "";

    /* renamed from: g */
    static volatile String f1557g = "";

    /* renamed from: h */
    static volatile String f1558h = EnvironmentCompat.MEDIA_UNKNOWN;

    /* renamed from: i */
    static volatile String f1559i = "";

    /* renamed from: j */
    static volatile Pair<String, Integer> f1560j = null;

    /* renamed from: k */
    static volatile boolean f1561k = false;

    /* renamed from: l */
    static volatile List<InetAddress> f1562l = Collections.EMPTY_LIST;

    /* renamed from: n */
    private static volatile boolean f1564n = false;

    /* renamed from: o */
    private static volatile boolean f1565o = false;

    /* renamed from: p */
    private static ConnectivityManager f1566p = null;

    /* renamed from: q */
    private static TelephonyManager f1567q = null;

    /* renamed from: r */
    private static WifiManager f1568r = null;

    /* renamed from: s */
    private static SubscriptionManager f1569s = null;

    /* renamed from: t */
    private static BroadcastReceiver f1570t = new BroadcastReceiver() { // from class: anet.channel.status.NetworkStatusMonitor$2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (ALog.isPrintLog(1)) {
                ALog.m1716d("awcn.NetworkStatusMonitor", "receiver:" + intent.getAction(), null, new Object[0]);
            }
            ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2484d(this));
        }
    };

    /* renamed from: a */
    public static void m1616a() {
        if (f1564n || f1551a == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                f1551a.registerReceiver(f1570t, intentFilter, 2);
            } else {
                f1551a.registerReceiver(f1570t, intentFilter);
            }
        } catch (Exception unused) {
            ALog.m1718e("awcn.NetworkStatusMonitor", "registerReceiver failed", null, new Object[0]);
        }
        m1620d();
        f1564n = true;
    }

    /* renamed from: f */
    public static String m1622f() throws NoSuchMethodException, SecurityException {
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            for (String str : f1563m) {
                String str2 = (String) method.invoke(null, str);
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static void m1618b() {
        if (f1551a != null) {
            f1551a.unregisterReceiver(f1570t);
        }
    }

    /* renamed from: c */
    public static void m1619c() {
        if (Build.VERSION.SDK_INT < 24 || f1565o) {
            return;
        }
        NetworkInfo networkInfoM1621e = m1621e();
        f1552b = networkInfoM1621e != null && networkInfoM1621e.isConnected();
        f1566p.registerDefaultNetworkCallback(new C2483c());
        f1565o = true;
    }

    /* renamed from: d */
    public static void m1620d() {
        NetworkInfo networkInfoM1621e;
        boolean z;
        ALog.m1716d("awcn.NetworkStatusMonitor", "[checkNetworkStatus]", null, new Object[0]);
        NetworkStatusHelper.NetworkStatus networkStatus = f1553c;
        String str = f1555e;
        String str2 = f1556f;
        try {
            try {
                networkInfoM1621e = m1621e();
                z = false;
            } catch (Exception e2) {
                ALog.m1717e("awcn.NetworkStatusMonitor", "getNetworkInfo exception", null, e2, new Object[0]);
                m1617a(NetworkStatusHelper.NetworkStatus.NONE, EnvironmentCompat.MEDIA_UNKNOWN);
                networkInfoM1621e = null;
                z = true;
            }
            if (!z) {
                if (networkInfoM1621e == null || !networkInfoM1621e.isConnected()) {
                    m1617a(NetworkStatusHelper.NetworkStatus.NO, "no network");
                    ALog.m1719i("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, "no network");
                } else {
                    ALog.m1719i("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, "info.isConnected", Boolean.valueOf(networkInfoM1621e.isConnected()), "info.isAvailable", Boolean.valueOf(networkInfoM1621e.isAvailable()), "info.getType", Integer.valueOf(networkInfoM1621e.getType()));
                    if (networkInfoM1621e.getType() == 0) {
                        String subtypeName = networkInfoM1621e.getSubtypeName();
                        String strReplace = TextUtils.isEmpty(subtypeName) ? "" : subtypeName.replace(" ", "");
                        m1617a(m1614a(networkInfoM1621e.getSubtype(), strReplace), strReplace);
                        f1555e = m1615a(networkInfoM1621e.getExtraInfo());
                    } else if (networkInfoM1621e.getType() == 1) {
                        m1617a(NetworkStatusHelper.NetworkStatus.WIFI, "wifi");
                        f1558h = "wifi";
                        f1559i = "wifi";
                        f1560j = m1624h();
                    } else {
                        m1617a(NetworkStatusHelper.NetworkStatus.NONE, EnvironmentCompat.MEDIA_UNKNOWN);
                    }
                    f1561k = networkInfoM1621e.isRoaming();
                }
            }
            if (f1553c == networkStatus && f1555e.equalsIgnoreCase(str) && f1556f.equalsIgnoreCase(str2)) {
                return;
            }
            if (ALog.isPrintLog(2)) {
                NetworkStatusHelper.printNetworkDetail();
            }
            NetworkStatusHelper.notifyStatusChanged(f1553c);
        } catch (Exception e3) {
            ALog.m1717e("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, e3, new Object[0]);
        }
    }

    /* renamed from: e */
    public static NetworkInfo m1621e() {
        if (f1566p == null) {
            f1566p = (ConnectivityManager) f1551a.getSystemService("connectivity");
        }
        return f1566p.getActiveNetworkInfo();
    }

    /* renamed from: g */
    public static int m1623g() {
        if (f1566p == null || Build.VERSION.SDK_INT < 24) {
            return -1;
        }
        return f1566p.getRestrictBackgroundStatus();
    }

    /* renamed from: h */
    private static Pair<String, Integer> m1624h() {
        try {
            String property = System.getProperty("http.proxyHost");
            if (TextUtils.isEmpty(property)) {
                return null;
            }
            return Pair.create(property, Integer.valueOf(Integer.parseInt(System.getProperty("http.proxyPort"))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static void m1617a(NetworkStatusHelper.NetworkStatus networkStatus, String str) {
        f1553c = networkStatus;
        f1554d = str;
        f1555e = "";
        f1556f = "";
        f1557g = "";
        f1560j = null;
        f1558h = "";
        f1559i = "";
    }

    /* renamed from: a */
    private static NetworkStatusHelper.NetworkStatus m1614a(int i2, String str) {
        switch (i2) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return NetworkStatusHelper.NetworkStatus.G2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return NetworkStatusHelper.NetworkStatus.G3;
            case 13:
            case 18:
            case 19:
                return NetworkStatusHelper.NetworkStatus.G4;
            case 20:
                return NetworkStatusHelper.NetworkStatus.G5;
            default:
                if (!str.equalsIgnoreCase("TD-SCDMA") && !str.equalsIgnoreCase("WCDMA") && !str.equalsIgnoreCase("CDMA2000")) {
                    return NetworkStatusHelper.NetworkStatus.NONE;
                }
                return NetworkStatusHelper.NetworkStatus.G3;
        }
    }

    /* renamed from: a */
    private static String m1615a(String str) {
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.contains("cmwap")) {
                return "cmwap";
            }
            if (lowerCase.contains("uniwap")) {
                return "uniwap";
            }
            if (lowerCase.contains("3gwap")) {
                return "3gwap";
            }
            if (lowerCase.contains("ctwap")) {
                return "ctwap";
            }
            if (lowerCase.contains("cmnet")) {
                return "cmnet";
            }
            if (lowerCase.contains("uninet")) {
                return "uninet";
            }
            if (lowerCase.contains("3gnet")) {
                return "3gnet";
            }
            if (lowerCase.contains("ctnet")) {
                return "ctnet";
            }
        }
        return EnvironmentCompat.MEDIA_UNKNOWN;
    }
}
