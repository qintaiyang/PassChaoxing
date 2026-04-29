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
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.status.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2678b {

    /* renamed from: m */
    private static String[] f2293m = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};

    /* renamed from: a */
    static volatile Context f2281a = null;

    /* renamed from: b */
    static volatile boolean f2282b = false;

    /* renamed from: c */
    static volatile NetworkStatusHelper.NetworkStatus f2283c = NetworkStatusHelper.NetworkStatus.NONE;

    /* renamed from: d */
    static volatile String f2284d = "unknown";

    /* renamed from: e */
    static volatile String f2285e = "";

    /* renamed from: f */
    static volatile String f2286f = "";

    /* renamed from: g */
    static volatile String f2287g = "";

    /* renamed from: h */
    static volatile String f2288h = "unknown";

    /* renamed from: i */
    static volatile String f2289i = "";

    /* renamed from: j */
    static volatile Pair<String, Integer> f2290j = null;

    /* renamed from: k */
    static volatile boolean f2291k = false;

    /* renamed from: l */
    static volatile List<InetAddress> f2292l = Collections.EMPTY_LIST;

    /* renamed from: n */
    private static volatile boolean f2294n = false;

    /* renamed from: o */
    private static volatile boolean f2295o = false;

    /* renamed from: p */
    private static ConnectivityManager f2296p = null;

    /* renamed from: q */
    private static TelephonyManager f2297q = null;

    /* renamed from: r */
    private static WifiManager f2298r = null;

    /* renamed from: s */
    private static SubscriptionManager f2299s = null;

    /* renamed from: t */
    private static BroadcastReceiver f2300t = new BroadcastReceiver() { // from class: anet.channel.status.NetworkStatusMonitor$2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.NetworkStatusMonitor", "receiver:" + intent.getAction(), null, new Object[0]);
            }
            ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2680d(this));
        }
    };

    /* renamed from: a */
    public static void m2552a() {
        if (f2294n || f2281a == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                f2281a.registerReceiver(f2300t, intentFilter, 2);
            } else {
                f2281a.registerReceiver(f2300t, intentFilter);
            }
        } catch (Exception unused) {
            ALog.m2654e("awcn.NetworkStatusMonitor", "registerReceiver failed", null, new Object[0]);
        }
        m2556d();
        f2294n = true;
    }

    /* renamed from: f */
    public static String m2558f() throws NoSuchMethodException, SecurityException {
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class);
            for (String str : f2293m) {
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
    public static void m2554b() {
        if (f2281a != null) {
            f2281a.unregisterReceiver(f2300t);
        }
    }

    /* renamed from: c */
    public static void m2555c() {
        if (Build.VERSION.SDK_INT < 24 || f2295o) {
            return;
        }
        NetworkInfo networkInfoM2557e = m2557e();
        f2282b = networkInfoM2557e != null && networkInfoM2557e.isConnected();
        f2296p.registerDefaultNetworkCallback(new C2679c());
        f2295o = true;
    }

    /* renamed from: d */
    public static void m2556d() {
        NetworkInfo networkInfoM2557e;
        boolean z11;
        ALog.m2652d("awcn.NetworkStatusMonitor", "[checkNetworkStatus]", null, new Object[0]);
        NetworkStatusHelper.NetworkStatus networkStatus = f2283c;
        String str = f2285e;
        String str2 = f2286f;
        try {
            try {
                networkInfoM2557e = m2557e();
                z11 = false;
            } catch (Exception e11) {
                ALog.m2653e("awcn.NetworkStatusMonitor", "getNetworkInfo exception", null, e11, new Object[0]);
                m2553a(NetworkStatusHelper.NetworkStatus.NONE, "unknown");
                networkInfoM2557e = null;
                z11 = true;
            }
            if (!z11) {
                if (networkInfoM2557e == null || !networkInfoM2557e.isConnected()) {
                    m2553a(NetworkStatusHelper.NetworkStatus.NO, "no network");
                    ALog.m2655i("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, "no network");
                } else {
                    ALog.m2655i("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, "info.isConnected", Boolean.valueOf(networkInfoM2557e.isConnected()), "info.isAvailable", Boolean.valueOf(networkInfoM2557e.isAvailable()), "info.getType", Integer.valueOf(networkInfoM2557e.getType()));
                    if (networkInfoM2557e.getType() == 0) {
                        String subtypeName = networkInfoM2557e.getSubtypeName();
                        String strReplace = TextUtils.isEmpty(subtypeName) ? "" : subtypeName.replace(" ", "");
                        m2553a(m2550a(networkInfoM2557e.getSubtype(), strReplace), strReplace);
                        f2285e = m2551a(networkInfoM2557e.getExtraInfo());
                    } else if (networkInfoM2557e.getType() == 1) {
                        m2553a(NetworkStatusHelper.NetworkStatus.WIFI, "wifi");
                        f2288h = "wifi";
                        f2289i = "wifi";
                        f2290j = m2560h();
                    } else {
                        m2553a(NetworkStatusHelper.NetworkStatus.NONE, "unknown");
                    }
                    f2291k = networkInfoM2557e.isRoaming();
                }
            }
            if (f2283c == networkStatus && f2285e.equalsIgnoreCase(str) && f2286f.equalsIgnoreCase(str2)) {
                return;
            }
            if (ALog.isPrintLog(2)) {
                NetworkStatusHelper.printNetworkDetail();
            }
            NetworkStatusHelper.notifyStatusChanged(f2283c);
        } catch (Exception e12) {
            ALog.m2653e("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, e12, new Object[0]);
        }
    }

    /* renamed from: e */
    public static NetworkInfo m2557e() {
        if (f2296p == null) {
            f2296p = (ConnectivityManager) f2281a.getSystemService("connectivity");
        }
        return f2296p.getActiveNetworkInfo();
    }

    /* renamed from: g */
    public static int m2559g() {
        if (f2296p == null || Build.VERSION.SDK_INT < 24) {
            return -1;
        }
        return f2296p.getRestrictBackgroundStatus();
    }

    /* renamed from: h */
    private static Pair<String, Integer> m2560h() {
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
    private static void m2553a(NetworkStatusHelper.NetworkStatus networkStatus, String str) {
        f2283c = networkStatus;
        f2284d = str;
        f2285e = "";
        f2286f = "";
        f2287g = "";
        f2290j = null;
        f2288h = "";
        f2289i = "";
    }

    /* renamed from: a */
    private static NetworkStatusHelper.NetworkStatus m2550a(int i11, String str) {
        switch (i11) {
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
    private static String m2551a(String str) {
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
        return "unknown";
    }
}
