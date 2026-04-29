package com.umeng.commonsdk.internal.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* renamed from: com.umeng.commonsdk.internal.utils.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30918k {

    /* renamed from: b */
    public static final String f119117b = "_dsk_s";

    /* renamed from: c */
    public static final String f119118c = "_thm_z";

    /* renamed from: d */
    public static final String f119119d = "_gdf_r";

    /* renamed from: a */
    public static final String f119116a = C30761bd.m125244b().m125247b(C30761bd.f117880s);

    /* renamed from: e */
    private static Object f119120e = new Object();

    /* renamed from: b */
    public static void m126068b(final Context context) {
        if (m126071c(context)) {
            return;
        }
        final String[] strArr = {"unknown", "unknown", "unknown"};
        new Thread() { // from class: com.umeng.commonsdk.internal.utils.k.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                try {
                    strArr[0] = C30918k.m126070c();
                    strArr[1] = C30918k.m126064a();
                    strArr[2] = C30918k.m126067b();
                    ULog.m126178i("diskType = " + strArr[0] + "; ThremalZone = " + strArr[1] + "; GoldFishRc = " + strArr[2]);
                    C30918k.m126069b(context, strArr);
                } catch (Throwable th2) {
                    UMCrashManager.reportCrash(context, th2);
                }
            }
        }.start();
    }

    /* renamed from: c */
    public static boolean m126071c(Context context) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f119116a, 0)) == null || TextUtils.isEmpty(sharedPreferences.getString(f119117b, ""))) ? false : true;
    }

    /* renamed from: a */
    public static String m126065a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f119116a, 0);
            if (sharedPreferences == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            synchronized (f119120e) {
                jSONObject.put(f119117b, sharedPreferences.getString(f119117b, ""));
                jSONObject.put(f119118c, sharedPreferences.getString(f119118c, ""));
                jSONObject.put(f119119d, sharedPreferences.getString(f119119d, ""));
            }
            return jSONObject.toString();
        } catch (Exception e11) {
            UMCrashManager.reportCrash(context, e11);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m126069b(Context context, String[] strArr) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f119116a, 0)) == null) {
            return;
        }
        synchronized (f119120e) {
            sharedPreferences.edit().putString(f119117b, strArr[0]).putString(f119118c, strArr[1]).putString(f119119d, strArr[2]).commit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m126070c() {
        BufferedReader bufferedReader;
        String str = "mtd";
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/diskstats"));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        if (line.contains("mmcblk")) {
                            str = "mmcblk";
                            break;
                        }
                        if (line.contains("sda")) {
                            str = "sda";
                            break;
                        }
                        if (line.contains("mtd")) {
                            break;
                        }
                    } else {
                        str = "unknown";
                        break;
                    }
                } catch (Throwable unused) {
                    bufferedReader2 = bufferedReader;
                    str = "noper";
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                    }
                    return str;
                }
            }
        } catch (Throwable unused2) {
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (Throwable unused3) {
            }
        }
        return str;
    }

    /* renamed from: b */
    public static String m126067b() {
        int iM126063a;
        try {
            iM126063a = m126063a("ls /", "goldfish");
        } catch (Throwable unused) {
            iM126063a = -1;
        }
        if (iM126063a > 0) {
            return "goldfish";
        }
        if (iM126063a < 0) {
            return "noper";
        }
        return "unknown";
    }

    /* renamed from: a */
    public static int m126063a(String str, String str2) throws IOException {
        int i11;
        if (Build.VERSION.SDK_INT > 28) {
            return -1;
        }
        Process processExec = Runtime.getRuntime().exec(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                i11 = -1;
                break;
            }
            if (line.contains(str2)) {
                i11 = 1;
                break;
            }
        }
        try {
            if (processExec.waitFor() != 0) {
                return -1;
            }
            return i11;
        } catch (InterruptedException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static String m126064a() {
        int iM126063a;
        try {
            iM126063a = m126063a("ls /sys/class/thermal", "thermal_zone");
        } catch (Throwable unused) {
            iM126063a = -1;
        }
        if (iM126063a > 0) {
            return "thermal_zone";
        }
        if (iM126063a < 0) {
            return "noper";
        }
        return "unknown";
    }
}
