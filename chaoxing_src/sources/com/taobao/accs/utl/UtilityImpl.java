package com.taobao.accs.utl;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.util.HMacUtil;
import com.taobao.accs.client.C30191a;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import l30.C37317b;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UtilityImpl {
    public static final String NET_TYPE_2G = "2g";
    public static final String NET_TYPE_3G = "3g";
    public static final String NET_TYPE_4G = "4g";
    public static final String NET_TYPE_UNKNOWN = "unknown";
    public static final String NET_TYPE_WIFI = "wifi";

    /* renamed from: a */
    private static final byte[] f115122a = new byte[0];

    /* renamed from: a */
    public static String m122481a(Context context) {
        String string = context.getSharedPreferences(Constants.SP_FILE_NAME, 4).getString(Constants.KEY_PROXY_HOST, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strM122505f = m122505f();
        if (TextUtils.isEmpty(strM122505f)) {
            return null;
        }
        return strM122505f;
    }

    /* renamed from: b */
    public static int m122492b() {
        return -1;
    }

    /* renamed from: c */
    public static byte[] m122499c() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static boolean m122502d(Context context) throws Throwable {
        boolean z11;
        if (context == null) {
            return false;
        }
        try {
            try {
                synchronized (f115122a) {
                    try {
                        return context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getBoolean(Constants.KEY_FOUCE_DISABLE, false);
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = 0;
                        try {
                            throw th;
                        } catch (Exception e11) {
                            e = e11;
                            ALog.m122466e("UtilityImpl", "getFocusDisableStatus", e, new Object[0]);
                            return z11;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                z11 = context;
            }
        } catch (Exception e12) {
            e = e12;
            z11 = 0;
        }
    }

    /* renamed from: e */
    public static boolean m122504e(Context context) {
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
            ALog.m122467e("UtilityImpl", C30255j.m122531a(e11), new Object[0]);
        }
        return context.getPackageManager().getServiceInfo(new ComponentName(context, C30255j.channelService), 128).enabled;
    }

    /* renamed from: f */
    public static boolean m122506f(Context context) {
        context.getPackageName();
        ComponentName componentName = new ComponentName(context, C30191a.m122262b());
        PackageManager packageManager = context.getPackageManager();
        if (!componentName.getPackageName().equals("!")) {
            return packageManager.getServiceInfo(componentName, 128).enabled;
        }
        ALog.m122467e("UtilityImpl", "getAgooServiceEnabled,exception,comptName.getPackageName()=" + componentName.getPackageName(), new Object[0]);
        return false;
    }

    public static void focusDisableService(Context context) {
        try {
            synchronized (f115122a) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putBoolean(Constants.KEY_FOUCE_DISABLE, true);
                editorEdit.apply();
                disableService(context);
            }
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "focusDisableService", th2, new Object[0]);
        }
    }

    public static void focusEnableService(Context context) {
        try {
            synchronized (f115122a) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putBoolean(Constants.KEY_FOUCE_DISABLE, false);
                editorEdit.apply();
                enableService(context);
            }
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "focusEnableService", th2, new Object[0]);
        }
    }

    /* renamed from: g */
    public static String m122508g(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null) {
            return "unknown";
        }
        if (activeNetworkInfo.getType() == 1) {
            return "wifi";
        }
        String subtypeName = activeNetworkInfo.getSubtypeName();
        return !TextUtils.isEmpty(subtypeName) ? subtypeName.replaceAll(" ", "") : "";
    }

    /* renamed from: h */
    public static String m122510h(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "getNetworkTypeExt", th2, new Object[0]);
            return null;
        }
        if (activeNetworkInfo == null) {
            return "unknown";
        }
        if (activeNetworkInfo.getType() == 1) {
            return "wifi";
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2g";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3g";
            case 13:
                return "4g";
            default:
                String subtypeName = activeNetworkInfo.getSubtypeName();
                if (TextUtils.isEmpty(subtypeName)) {
                    return "unknown";
                }
                if (!subtypeName.equalsIgnoreCase("td-scdma") && !subtypeName.equalsIgnoreCase("td_scdma")) {
                    if (!subtypeName.equalsIgnoreCase("tds_hsdpa")) {
                        return "unknown";
                    }
                }
                return "3g";
        }
        ALog.m122466e("UtilityImpl", "getNetworkTypeExt", th2, new Object[0]);
        return null;
    }

    /* renamed from: i */
    public static boolean m122512i(Context context) {
        if (context != null) {
            try {
                NetworkInfo activeNetworkInfo = GlobalClientInfo.getInstance(context).getConnectivityManager().getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    return activeNetworkInfo.isConnected();
                }
            } catch (Throwable th2) {
                ALog.m122466e("UtilityImpl", "isNetworkConnected", th2, new Object[0]);
            }
        }
        return false;
    }

    /* renamed from: j */
    public static String m122513j(Context context) {
        return C30255j.m122534b(context);
    }

    /* renamed from: k */
    public static long m122515k(Context context) {
        SharedPreferences sharedPreferences;
        long j11;
        long j12 = 0;
        try {
            sharedPreferences = context.getSharedPreferences(Constants.SP_CHANNEL_FILE_NAME, 0);
            long j13 = sharedPreferences.getLong(Constants.SP_KEY_SERVICE_START, 0L);
            j11 = j13 > 0 ? sharedPreferences.getLong(Constants.SP_KEY_SERVICE_END, 0L) - j13 : 0L;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong(Constants.SP_KEY_SERVICE_START, 0L);
            editorEdit.putLong(Constants.SP_KEY_SERVICE_END, 0L);
            editorEdit.apply();
            return j11;
        } catch (Throwable th3) {
            th = th3;
            j12 = j11;
            ALog.m122466e("UtilityImpl", "getServiceAliveTime:", th, new Object[0]);
            return j12;
        }
    }

    /* renamed from: m */
    public static String m122518m(Context context) {
        try {
            return context.getSharedPreferences(Constants.SP_COOKIE_FILE_NAME, 4).getString(Constants.SP_KEY_COOKIE_SEC, null);
        } catch (Exception e11) {
            ALog.m122466e("UtilityImpl", "reStoreCookie fail", e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: n */
    public static void m122519n(Context context) {
        try {
            GlobalClientInfo.f114809c = null;
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_COOKIE_FILE_NAME, 0).edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "clearCookie fail", th2, new Object[0]);
        }
    }

    /* renamed from: p */
    private static void m122521p(Context context) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
            editorEdit.putInt(Constants.KEY_APP_VERSION_CODE, GlobalClientInfo.getInstance(context).getPackageInfo().versionCode);
            editorEdit.putString(Constants.KEY_APP_VERSION_NAME, GlobalClientInfo.getInstance(context).getPackageInfo().versionName);
            editorEdit.apply();
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "saveAppVersion", th2, new Object[0]);
        }
    }

    /* renamed from: b */
    public static int m122493b(Context context) {
        int i11 = context.getSharedPreferences(Constants.SP_FILE_NAME, 4).getInt(Constants.KEY_PROXY_PORT, -1);
        if (i11 > 0) {
            return i11;
        }
        if (m122481a(context) == null) {
            return -1;
        }
        try {
            return m122507g();
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: c */
    public static boolean m122498c(Context context) {
        String str;
        int i11;
        synchronized (f115122a) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences(Constants.SP_FILE_NAME, 0);
                PackageInfo packageInfo = GlobalClientInfo.getInstance(context).getPackageInfo();
                int i12 = sharedPreferences.getInt(Constants.KEY_APP_VERSION_CODE, -1);
                String string = sharedPreferences.getString(Constants.KEY_APP_VERSION_NAME, "");
                if (packageInfo != null) {
                    i11 = packageInfo.versionCode;
                    str = packageInfo.versionName;
                } else {
                    str = null;
                    i11 = 0;
                }
                if (i12 == i11 && string.equals(str)) {
                    return false;
                }
                m122521p(context);
                ALog.m122468i("UtilityImpl", "appVersionChanged", "oldV", Integer.valueOf(i12), "nowV", Integer.valueOf(i11), "oldN", string, "nowN", str);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void disableService(Context context) {
        ComponentName componentName = new ComponentName(context, C30255j.channelService);
        PackageManager packageManager = context.getPackageManager();
        try {
            ALog.m122465d("UtilityImpl", "disableService, cn=" + componentName.toString(), new Object[0]);
            if (packageManager.getServiceInfo(componentName, 128).enabled) {
                packageManager.setComponentEnabledSetting(componentName, 2, 1);
                killService(context);
            }
        } catch (Throwable unused) {
        }
    }

    public static void enableService(Context context) {
        ComponentName componentName = new ComponentName(context, C30255j.channelService);
        ALog.m122465d("UtilityImpl", "enableService", "comptName", componentName);
        try {
            context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
        } catch (Exception e11) {
            ALog.m122470w("UtilityImpl", "enableService", e11, new Object[0]);
        }
    }

    /* renamed from: j */
    public static boolean m122514j() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "harmony".equalsIgnoreCase((String) cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void killService(Context context) {
        try {
            int iMyUid = Process.myUid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                return;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.uid == iMyUid) {
                    if (!TextUtils.isEmpty(C30191a.f114824d) && C30191a.f114824d.equals(runningAppProcessInfo.processName)) {
                        ALog.m122467e("UtilityImpl", "killService", "processName", runningAppProcessInfo.processName);
                        Process.killProcess(runningAppProcessInfo.pid);
                        return;
                    } else if (runningAppProcessInfo.processName.endsWith(":channel")) {
                        ALog.m122467e("UtilityImpl", "killService", "processName", runningAppProcessInfo.processName);
                        Process.killProcess(runningAppProcessInfo.pid);
                        return;
                    }
                }
            }
            ALog.m122467e("UtilityImpl", "kill nothing", new Object[0]);
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "killService", th2, new Object[0]);
        }
    }

    public static boolean isMainProcess(Context context) {
        return C30255j.m122532a(context);
    }

    /* renamed from: l */
    public static String m122517l(Context context) {
        try {
            return GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: o */
    public static String m122520o(Context context) {
        return C30255j.m122535c(context);
    }

    /* renamed from: d */
    public static String m122501d(String str, Context context) {
        String string;
        try {
            synchronized (f115122a) {
                string = context.getSharedPreferences(str, 0).getString("utdid", C30255j.m122534b(context));
            }
            return string;
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "getUtdid", th2, new Object[0]);
            return "";
        }
    }

    /* renamed from: i */
    public static String m122511i() throws ClassNotFoundException {
        Class<?>[] clsArr = {String.class};
        Object[] objArr = {"ro.build.version.emui"};
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod(C40592d.f148095f, clsArr).invoke(cls, objArr);
            ALog.m122465d("UtilityImpl", "getEmuiVersion", "result", str);
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (Exception e11) {
            ALog.m122466e("UtilityImpl", "getEmuiVersion", e11, new Object[0]);
            return "";
        }
    }

    /* renamed from: a */
    public static String m122480a(long j11) {
        try {
            return new SimpleDateFormat(C37317b.f137893b, Locale.US).format(Long.valueOf(j11));
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "formatDay", th2, new Object[0]);
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static boolean m122496b(String str, Context context) {
        boolean z11;
        try {
            try {
                synchronized (f115122a) {
                    try {
                        return !context.getSharedPreferences(str, 0).getString("notification_state", "").equals(C30255j.m122535c(context));
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = 0;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            th = th3;
                            ALog.m122466e("UtilityImpl", "notificationStateChanged", th, new Object[0]);
                            return z11;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                z11 = str;
            }
        } catch (Throwable th5) {
            th = th5;
            z11 = 0;
        }
    }

    /* renamed from: f */
    public static String m122505f() {
        return System.getProperty("http.proxyHost");
    }

    /* renamed from: e */
    public static long m122503e() {
        return C30255j.m122529a();
    }

    /* renamed from: g */
    public static int m122507g() {
        try {
            return Integer.parseInt(System.getProperty("http.proxyPort"));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static boolean m122488a() {
        try {
            return !GlobalAppRuntimeInfo.isAppBackground();
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "isForeground error ", th2, new Object[0]);
            return false;
        }
    }

    /* renamed from: k */
    public static String m122516k() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod(C40592d.f148095f, String.class).invoke(cls, "hw_sc.build.platform.version");
            ALog.m122465d("UtilityImpl", "getOhosVersion", "result", str);
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (Exception e11) {
            ALog.m122466e("UtilityImpl", "getOhosVersion", e11, new Object[0]);
            return "";
        }
    }

    /* renamed from: a */
    public static String m122482a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            ALog.m122467e("UtilityImpl", "getAppsign appkey null", new Object[0]);
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                return HMacUtil.hmacSha1Hex(str2.getBytes(), (str + str3).getBytes());
            }
            ALog.m122467e("UtilityImpl", "getAppsign secret null", new Object[0]);
            return null;
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "getAppsign", th2, new Object[0]);
            return null;
        }
    }

    /* renamed from: b */
    public static void m122495b(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            GlobalClientInfo.f114809c = str;
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_COOKIE_FILE_NAME, 0).edit();
            editorEdit.putString(Constants.SP_KEY_COOKIE_SEC, str);
            editorEdit.apply();
        } catch (Exception e11) {
            ALog.m122466e("UtilityImpl", "storeCookie fail", e11, new Object[0]);
        }
    }

    /* renamed from: d */
    public static String m122500d() {
        return "null";
    }

    /* renamed from: c */
    public static void m122497c(String str, Context context) {
        try {
            synchronized (f115122a) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
                editorEdit.putString("utdid", C30255j.m122534b(context));
                editorEdit.apply();
            }
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "saveUtdid", th2, new Object[0]);
        }
    }

    /* renamed from: h */
    public static String m122509h() {
        String str = m122505f() + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + m122507g();
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m122465d("UtilityImpl", "getProxy:" + str, new Object[0]);
        }
        return str;
    }

    /* renamed from: a */
    public static boolean m122490a(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (Throwable unused) {
            ALog.m122467e("UtilityImpl", "package not exist", "pkg", str);
            return false;
        }
    }

    /* renamed from: b */
    public static String m122494b(String str) {
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static boolean m122491a(String str, Context context) {
        boolean z11;
        try {
            try {
                synchronized (f115122a) {
                    try {
                        return !context.getSharedPreferences(str, 0).getString("utdid", "").equals(C30255j.m122534b(context));
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = 0;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            th = th3;
                            ALog.m122466e("UtilityImpl", "utdidChanged", th, new Object[0]);
                            return z11;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                z11 = str;
            }
        } catch (Throwable th5) {
            th = th5;
            z11 = 0;
        }
    }

    /* renamed from: a */
    public static void m122486a(Context context, String str, long j11) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_CHANNEL_FILE_NAME, 0).edit();
            editorEdit.putLong(str, j11);
            editorEdit.apply();
            ALog.m122465d("UtilityImpl", "setServiceTime:" + j11, new Object[0]);
        } catch (Throwable th2) {
            ALog.m122466e("UtilityImpl", "setServiceTime:", th2, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m122487a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 4).edit();
            editorEdit.putString("notification_state", str2);
            editorEdit.apply();
        } catch (Exception e11) {
            ALog.m122466e("UtilityImpl", "saveNotificationState fail", e11, new Object[0]);
        }
    }

    /* renamed from: a */
    public static int m122478a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return str.getBytes("utf-8").length;
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static String m122483a(Throwable th2) {
        return C30255j.m122531a(th2);
    }

    /* renamed from: a */
    public static String m122479a(int i11) {
        try {
            return String.valueOf(i11);
        } catch (Exception e11) {
            ALog.m122466e("UtilityImpl", "int2String", e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    public static final Map<String, String> m122485a(Map<String, List<String>> map) {
        HashMap map2 = new HashMap();
        try {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String strM122484a = m122484a(entry.getValue());
                    if (!TextUtils.isEmpty(strM122484a)) {
                        if (!key.startsWith(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR)) {
                            key = key.toLowerCase(Locale.US);
                        }
                        map2.put(key, strM122484a);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return map2;
    }

    /* renamed from: a */
    public static final String m122484a(List<String> list) {
        StringBuffer stringBuffer = new StringBuffer();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            stringBuffer.append(list.get(i11));
            if (i11 < size - 1) {
                stringBuffer.append(",");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static boolean m122489a(long j11, long j12) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j11));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(j12));
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }
}
