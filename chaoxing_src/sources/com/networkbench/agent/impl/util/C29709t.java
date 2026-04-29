package com.networkbench.agent.impl.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Looper;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.PrivacyDataType;
import com.networkbench.agent.impl.data.C29291l;
import com.networkbench.agent.impl.data.p392a.C29254d;
import com.networkbench.agent.impl.data.p392a.C29261k;
import com.networkbench.agent.impl.data.p392a.C29264n;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.p400f.C29330b;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29709t {

    /* renamed from: a */
    public static final int f112356a = 20;

    /* renamed from: b */
    public static final int f112357b = 29;

    /* renamed from: c */
    private static final int f112358c = -1;

    /* renamed from: a */
    public static boolean m120038a(Context context) {
        ConnectivityManager connectivityManager;
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Throwable unused) {
        }
        if (connectivityManager == null) {
            C29705p.f112214B.mo117461e("couldn't get connectivity manager");
            return false;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.isAvailable();
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m120043b(int i11) {
        return i11 >= 8;
    }

    /* renamed from: c */
    public static boolean m120048c(int i11) {
        return i11 >= 400 || i11 == -1 || i11 == 0;
    }

    /* renamed from: d */
    public static boolean m120050d(int i11) {
        return i11 >= 400 || i11 <= 0;
    }

    /* renamed from: e */
    public static boolean m120052e(Context context) {
        if (Build.VERSION.SDK_INT < 30) {
            return true;
        }
        if (context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", context.getPackageName()) != 0) {
            return false;
        }
        C29705p.f112214B.mo117454a("isGetNetworkTypePermission get READ_PHONE_STATE permission");
        return true;
    }

    /* renamed from: f */
    public static String m120055f(Context context) {
        return m120033a(m120058h(context));
    }

    /* renamed from: g */
    private static boolean m120057g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("nrState=NOT_RESTRICTED") || str.contains("nrState=CONNECTED");
    }

    /* renamed from: b */
    public static boolean m120044b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: c */
    public static int m120045c(Context context) {
        TelephonyManager telephonyManager;
        if (m120052e(context) && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            return telephonyManager.getNetworkType();
        }
        return 0;
    }

    /* renamed from: d */
    public static int m120049d(Context context) {
        return C29330b.m118059c(PrivacyDataType.PrivacyDataNetType);
    }

    /* renamed from: d */
    public static boolean m120051d(String str) {
        return !C29682ag.m119682r(str) && str.contains("networkbench.com");
    }

    /* renamed from: f */
    public static Bitmap m120054f(String str) throws Throwable {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("run network action in ui thread");
        }
        if (str != null) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            return BitmapFactory.decodeStream(httpURLConnection.getInputStream());
        }
        throw new IllegalArgumentException("loadBitmap url is null");
    }

    /* renamed from: h */
    private static int m120058h(Context context) {
        if (m120044b(context) || !m120052e(context)) {
            return -1;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return 0;
        }
        return telephonyManager.getNetworkType();
    }

    /* renamed from: g */
    public static JsonArray m120056g(Context context) {
        JsonArray jsonArray = new JsonArray();
        int iM119898ax = C29705p.m119822v().m119898ax();
        if (iM119898ax == 1) {
            jsonArray.add(new JsonPrimitive(""));
        } else {
            jsonArray.add(new JsonPrimitive(C29705p.m119822v().m119897aw()));
        }
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(iM119898ax)));
        jsonArray.add(new JsonPrimitive(C29705p.m119822v().m119896av()));
        String strM119974u = C29705p.m119822v().m119974u();
        jsonArray.add(new JsonPrimitive(strM119974u != null ? strM119974u : ""));
        jsonArray.add(new JsonPrimitive((Number) Double.valueOf(C29705p.m119822v().m119967r().m119985a())));
        jsonArray.add(new JsonPrimitive((Number) Double.valueOf(C29705p.m119822v().m119967r().m119987b())));
        return jsonArray;
    }

    /* renamed from: a */
    public static int m120030a(Context context, int i11) {
        if (i11 == 20) {
            return 5;
        }
        switch (i11) {
            case 13:
                if (m120040b(context, i11) == 20) {
                }
                break;
        }
        return 5;
    }

    /* renamed from: b */
    public static int m120040b(Context context, int i11) {
        return i11 == 13 ? m120046c(context, i11) : i11;
    }

    /* renamed from: c */
    private static int m120046c(Context context, int i11) {
        ServiceState serviceState;
        ServiceState serviceState2;
        if (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion >= 29 || context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
            return i11;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            int iM120039b = m120039b();
            if (iM120039b == -1) {
                serviceState2 = telephonyManager.getServiceState();
            } else {
                try {
                    Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getServiceStateForSubscriber", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    serviceState = (ServiceState) declaredMethod.invoke(telephonyManager, Integer.valueOf(iM120039b));
                } catch (Throwable unused) {
                    serviceState = null;
                }
                serviceState2 = serviceState == null ? telephonyManager.getServiceState() : serviceState;
            }
            if (serviceState2 == null) {
                return i11;
            }
            if (m120057g(serviceState2.toString())) {
                return 20;
            }
            return i11;
        } catch (Throwable unused2) {
            return i11;
        }
    }

    /* renamed from: a */
    public static String m120033a(int i11) {
        if (i11 == -1) {
            return "WIFI";
        }
        if (i11 != 20) {
            switch (i11) {
                case 1:
                    return "GPRS";
                case 2:
                    return "EDGE";
                case 3:
                    return "UMTS";
                case 4:
                    return "CDMA";
                case 5:
                    return "EVDO_0";
                case 6:
                    return "EVDO_A";
                case 7:
                    return "1xRTT";
                case 8:
                    return "HSDPA";
                case 9:
                    return "HSUPA";
                case 10:
                    return "HSPA";
                case 11:
                    return "iDen";
                case 12:
                    return "EVDO_B";
                case 13:
                    return "LTE";
                case 14:
                    return "EHRPD";
                case 15:
                    return "HSPAP";
                default:
                    return "UNKNOWN";
            }
        }
        return "NR";
    }

    /* renamed from: b */
    private static int m120039b() {
        if (Build.VERSION.SDK_INT >= 24) {
            return SubscriptionManager.getDefaultDataSubscriptionId();
        }
        return -1;
    }

    /* renamed from: e */
    public static boolean m120053e(String str) {
        HarvestConfiguration harvestConfigurationM119275m;
        if (str == null) {
            return true;
        }
        NBSAndroidAgentImpl impl = NBSAgent.getImpl();
        if (impl == null || (harvestConfigurationM119275m = impl.m119275m()) == null) {
            return false;
        }
        return !C29681af.m119576b(str, harvestConfigurationM119275m.getUrlFilterMode(), harvestConfigurationM119275m.getUrlRules());
    }

    /* renamed from: b */
    public static String m120041b(String str) {
        for (List<String> list : C29680ae.f112131b.keySet()) {
            if (list != null && list.contains(str)) {
                ConcurrentHashMap<List<String>, String> concurrentHashMap = C29680ae.f112131b;
                String str2 = concurrentHashMap.get(list);
                concurrentHashMap.remove(list);
                return str2;
            }
        }
        return str;
    }

    /* renamed from: b */
    public static void m120042b(C29316a c29316a) {
        if (m120051d(c29316a.m117993f())) {
            return;
        }
        C29264n.m117664a(c29316a);
        C29254d.m117560a(c29316a);
        C29261k.m117637a(c29316a);
    }

    /* renamed from: c */
    public static JsonArray m120047c(String str) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(C29330b.m118055a(PrivacyDataType.PrivacyDataAppVersion)));
        jsonArray.add(new JsonPrimitive(NBSAgent.getVersion()));
        jsonArray.add(new JsonPrimitive(NBSAgent.getBuildId()));
        jsonArray.add(new JsonPrimitive(NBSAgent.getApplicationInformation().getChannelId()));
        if (C29705p.m119822v().m119844V()) {
            jsonArray.add(new JsonPrimitive(str));
        }
        InterfaceC29242e interfaceC29242e = C29705p.f112214B;
        interfaceC29242e.mo117454a("buildId is " + NBSAgent.getBuildId());
        interfaceC29242e.mo117454a("appinfo is" + jsonArray.toString());
        interfaceC29242e.mo117454a("crashType" + str);
        return jsonArray;
    }

    /* renamed from: a */
    public static int m120031a(String str) {
        if (!Harvest.isHttp_network_enabled() || TextUtils.isEmpty(str) || C29682ag.m119654f()) {
            return -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InetAddress.getAllByName(str);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
        if (m120043b(iCurrentTimeMillis)) {
            return iCurrentTimeMillis;
        }
        return -1;
    }

    /* renamed from: a */
    public static void m120035a(String str, String str2, int i11, int i12, boolean z11) {
        C29291l c29291l = new C29291l();
        c29291l.m117858a(str2);
        c29291l.m117862b(str);
        c29291l.m117861b(i12);
        c29291l.m117865c(i11);
        c29291l.m117857a(0);
        c29291l.m117859a(z11);
        if (C29706q.m119983a(i12)) {
            c29291l.mo117863b(true);
        }
        C29680ae.m119550a(c29291l);
    }

    /* renamed from: a */
    public static void m120036a(String str, boolean z11, String str2, IOException iOException) throws IOException {
        TextUtils.isEmpty(str);
        throw iOException;
    }

    /* renamed from: a */
    public static JsonArray m120032a() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(C29330b.m118055a(PrivacyDataType.PrivacyDataAppVersion)));
        jsonArray.add(new JsonPrimitive(NBSAgent.getVersion()));
        jsonArray.add(new JsonPrimitive(NBSAgent.getBuildId()));
        jsonArray.add(new JsonPrimitive(NBSAgent.getApplicationInformation().getChannelId()));
        InterfaceC29242e interfaceC29242e = C29705p.f112214B;
        interfaceC29242e.mo117454a("buildId is" + NBSAgent.getBuildId());
        interfaceC29242e.mo117454a("appinfo is" + jsonArray.toString());
        return jsonArray;
    }

    /* renamed from: a */
    public static void m120034a(C29316a c29316a) {
        m120042b(c29316a);
        C29680ae.m119551a(c29316a);
    }

    /* renamed from: a */
    public static boolean m120037a(int i11, String str) {
        HarvestConfiguration harvestConfigurationM119275m;
        try {
            NBSAndroidAgentImpl impl = NBSAgent.getImpl();
            if (impl != null && (harvestConfigurationM119275m = impl.m119275m()) != null && m120048c(i11)) {
                if (C29681af.m119575a(str, i11, harvestConfigurationM119275m.getIgnoreErrRules())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
