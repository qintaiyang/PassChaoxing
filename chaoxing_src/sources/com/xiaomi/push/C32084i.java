package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32084i {

    /* renamed from: a */
    private static String f123762a = null;

    /* renamed from: a */
    private static final Set<String> f123763a;

    /* renamed from: a */
    private static boolean f123764a = false;

    /* renamed from: b */
    private static String f123766b = null;

    /* renamed from: c */
    private static String f123767c = "";

    /* renamed from: d */
    private static String f123768d;

    /* renamed from: e */
    private static String f123769e;

    /* renamed from: f */
    private static final String f123770f = String.valueOf((char) 2);

    /* renamed from: a */
    private static final String[] f123765a = {C33144d.f127409i, "a-", "u-", "v-", "o-", "g-", "d-"};

    static {
        HashSet hashSet = new HashSet();
        f123763a = hashSet;
        hashSet.add("com.xiaomi.xmsf");
        hashSet.add("com.xiaomi.finddevice");
        hashSet.add("com.miui.securitycenter");
        f123764a = true;
    }

    /* renamed from: a */
    private static double m130509a(double d11) {
        int i11 = 1;
        while (true) {
            double d12 = i11;
            if (d12 >= d11) {
                return d12;
            }
            i11 <<= 1;
        }
    }

    /* renamed from: b */
    private static boolean m130526b(String str) {
        if (str == null) {
            return true;
        }
        String strTrim = str.trim();
        return strTrim.length() == 0 || strTrim.equalsIgnoreCase("null") || strTrim.equalsIgnoreCase("unknown");
    }

    @Deprecated
    /* renamed from: c */
    public static String m130528c(Context context) {
        return null;
    }

    @Deprecated
    /* renamed from: d */
    public static String m130531d(Context context) {
        return null;
    }

    @Deprecated
    /* renamed from: e */
    public static String m130532e(Context context) {
        return null;
    }

    @Deprecated
    /* renamed from: a */
    public static String m130515a(Context context) {
        return null;
    }

    /* renamed from: c */
    public static String m130527c() {
        return m130522b() + NBSSpanMetricUnit.Kilobytes;
    }

    /* renamed from: d */
    public static String m130530d() {
        return (m130512a(Environment.getDataDirectory()) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    @Deprecated
    /* renamed from: f */
    public static String m130533f(Context context) {
        return "";
    }

    /* renamed from: g */
    public static synchronized String m130534g(Context context) {
        String str = f123769e;
        if (str != null) {
            return str;
        }
        String strM128769b = C31897bb.m128769b(m130524b(context) + m130515a(context));
        f123769e = strM128769b;
        return strM128769b;
    }

    /* renamed from: h */
    public static synchronized String m130535h(Context context) {
        return C31897bb.m128769b(m130524b(context) + ((String) null));
    }

    /* renamed from: i */
    public static String m130536i(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    @Deprecated
    /* renamed from: j */
    private static String m130537j(Context context) {
        return "";
    }

    /* renamed from: k */
    private static String m130538k(Context context) {
        String string = context.getSharedPreferences(StatsConstant.FUNCTION_DEVICEINFO, 0).getString("default_id", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strM130539l = m130539l(context);
        m130517a(context, strM130539l);
        return strM130539l;
    }

    /* renamed from: l */
    private static String m130539l(Context context) {
        return C31893ay.m128720a(Build.BRAND + "_" + C32098k.m130575a() + "_" + Build.VERSION.SDK_INT + "_" + Build.VERSION.RELEASE + "_" + Build.VERSION.INCREMENTAL + "_" + m130511a() + "_" + context.getPackageName() + "_" + System.currentTimeMillis() + "_" + C31897bb.m128759a(16));
    }

    /* renamed from: a */
    private static String m130514a(int i11) {
        if (i11 > 0) {
            String[] strArr = f123765a;
            if (i11 < strArr.length) {
                return strArr[i11];
            }
        }
        return f123765a[0];
    }

    /* renamed from: c */
    private static boolean m130529c(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        ApplicationInfo applicationInfo;
        Bundle bundle2;
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            return true;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 128);
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null && (bundle2 = applicationInfo.metaData) != null && bundle2.containsKey("supportGetAndroidID")) {
                boolean z11 = packageInfo.applicationInfo.metaData.getBoolean("supportGetAndroidID", true);
                AbstractC31818b.m128237b("DeviceInfo", "Get supportGetAndroidID from app metaData: " + z11);
                return z11;
            }
        } catch (Exception e11) {
            AbstractC31818b.m128240c("DeviceInfo", "Check supportGetAndroidID from app metaData error: " + e11.getMessage());
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = new ComponentName(context.getPackageName(), "com.xiaomi.push.service.XMPushService");
            intent.setComponent(componentName);
            ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(componentName, 128);
            if (serviceInfo != null && (bundle = serviceInfo.metaData) != null && bundle.containsKey("supportGetAndroidID")) {
                AbstractC31818b.m128237b("DeviceInfo", "The metaData of XMPushService contains key supportGetAndroidID,so return false.");
                return false;
            }
        } catch (Exception e12) {
            AbstractC31818b.m128240c("DeviceInfo", "Check supportGetAndroidID from XMPushService metaData error: " + e12.getMessage());
        }
        AbstractC31818b.m128237b("DeviceInfo", "Not configure the metaData key of supportGetAndroidID，return true by default.");
        return true;
    }

    /* renamed from: b */
    public static String m130524b(Context context) throws PackageManager.NameNotFoundException {
        String str = f123766b;
        if (str != null || !f123764a) {
            return str;
        }
        boolean zM130529c = m130529c(context);
        f123764a = zM130529c;
        if (!zM130529c) {
            return null;
        }
        try {
            f123766b = Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
        } catch (Throwable th2) {
            AbstractC31818b.m128227a("failure to get androidId: " + th2);
        }
        return f123766b;
    }

    /* renamed from: a */
    public static boolean m130521a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int i11 = 0;
        while (true) {
            String[] strArr = f123765a;
            if (i11 >= strArr.length) {
                return false;
            }
            if (str.startsWith(strArr[i11])) {
                return true;
            }
            i11++;
        }
    }

    /* renamed from: a */
    public static synchronized String m130516a(Context context, boolean z11) {
        int i11;
        try {
            if (f123768d == null) {
                String strM130524b = m130524b(context);
                String strM130528c = "";
                if (!C32097j.m130572d()) {
                    strM130528c = z11 ? m130528c(context) : m130537j(context);
                }
                String strM130515a = m130515a(context);
                if (Build.VERSION.SDK_INT >= 26 && m130526b(strM130528c) && m130526b(strM130515a)) {
                    String strM128640b = C31882an.m128636a(context).m128640b();
                    if (!TextUtils.isEmpty(strM128640b)) {
                        strM130524b = strM128640b + strM130524b;
                        i11 = 2;
                    } else {
                        String strMo128617a = C31882an.m128636a(context).mo128617a();
                        if (!TextUtils.isEmpty(strMo128617a) && !strMo128617a.startsWith("00000000-0000-0000-0000-000000000000")) {
                            i11 = 4;
                            strM130524b = strMo128617a;
                        } else if (TextUtils.isEmpty(strM130524b)) {
                            strM130524b = m130538k(context);
                            i11 = 6;
                        } else {
                            i11 = 5;
                        }
                    }
                } else {
                    strM130524b = strM130528c + strM130524b + strM130515a;
                    i11 = 1;
                }
                AbstractC31818b.m128236b("devid rule select:" + i11);
                if (i11 == 3) {
                    f123768d = strM130524b;
                } else {
                    f123768d = m130514a(i11) + C31897bb.m128769b(strM130524b);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f123768d;
    }

    /* renamed from: b */
    public static int m130522b() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        String[] strArrSplit;
        int i11 = 0;
        if (new File("/proc/meminfo").exists()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                } catch (IOException unused) {
                }
                try {
                    String line = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(line) && (strArrSplit = line.split("\\s+")) != null && strArrSplit.length >= 2 && TextUtils.isDigitsOnly(strArrSplit[1])) {
                        i11 = Integer.parseInt(strArrSplit[1]);
                    }
                    bufferedReader.close();
                } catch (Exception unused2) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                    return i11;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th2;
                }
            } catch (Exception unused4) {
            } catch (Throwable th4) {
                bufferedReader = null;
                th2 = th4;
            }
        }
        return i11;
    }

    /* renamed from: b */
    public static String m130523b() {
        return m130509a(((m130512a(Environment.getDataDirectory()) / 1024.0d) / 1024.0d) / 1024.0d) + "GB";
    }

    /* renamed from: b */
    public static boolean m130525b(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager == null || powerManager.isScreenOn();
    }

    @TargetApi(17)
    /* renamed from: a */
    public static int m130511a() {
        Object objM128705a = C31891aw.m128705a("android.os.UserHandle", "myUserId", new Object[0]);
        if (objM128705a == null) {
            return -1;
        }
        return ((Integer) Integer.class.cast(objM128705a)).intValue();
    }

    /* renamed from: a */
    public static String m130513a() {
        return m130510a(m130522b()) + "GB";
    }

    /* renamed from: a */
    private static float m130510a(int i11) {
        float f11 = (((((i11 + 102400) / 524288) + 1) * 524288) / 1024.0f) / 1024.0f;
        double d11 = f11;
        return d11 > 0.5d ? (float) Math.ceil(d11) : f11;
    }

    /* renamed from: a */
    private static long m130512a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    /* renamed from: a */
    public static boolean m130519a(Context context) {
        Intent intentM130582a = C32100m.m130582a(context, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), (String) null, (Handler) null);
        if (intentM130582a == null) {
            return false;
        }
        int intExtra = intentM130582a.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: a */
    public static boolean m130518a() {
        return m130511a() <= 0;
    }

    /* renamed from: a */
    public static boolean m130520a(Context context, String str) {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfo = (PackageInfo) C31891aw.m128703a((Object) context.getPackageManager(), "getPackageInfoAsUser", str, 0, 999);
        return packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 8388608) != 8388608;
    }

    /* renamed from: a */
    private static void m130517a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(StatsConstant.FUNCTION_DEVICEINFO, 0);
        if (TextUtils.isEmpty(sharedPreferences.getString("default_id", null))) {
            sharedPreferences.edit().putString("default_id", str).apply();
        } else {
            AbstractC31818b.m128227a("default_id exist,do not change it.");
        }
    }
}
