package com.huawei.hms.opendevice;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.log.HMSLog;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.opendevice.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27515e {

    /* renamed from: a */
    private static String f103454a;

    /* renamed from: a */
    private static String m110637a() throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline");
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            inputStreamReader.close();
                            fileInputStream.close();
                            return "";
                        }
                        String strTrim = line.trim();
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                        return strTrim;
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            HMSLog.m112534e("CommFun", "get current app processes IOException!");
            return "";
        } catch (Exception e11) {
            HMSLog.m112534e("CommFun", "get current app processes exception!" + e11.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    public static boolean m110640b() {
        int i11 = HwBuildEx.VERSION.EMUI_SDK_INT;
        HMSLog.m112531d("CommFun", "Emui Api Level:" + i11);
        return i11 > 0;
    }

    /* renamed from: c */
    public static String m110641c(Context context) {
        String parent;
        if (Build.VERSION.SDK_INT >= 24) {
            parent = context.createDeviceProtectedStorageContext().getDataDir() + "";
        } else {
            parent = context.getFilesDir().getParent();
        }
        if (TextUtils.isEmpty(parent)) {
            HMSLog.m112534e("CommFun", "get storage root path of the current user failed.");
        }
        return parent;
    }

    /* renamed from: b */
    private static String m110639b(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return "";
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses != null && runningAppProcesses.size() != 0) {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid && runningAppProcessInfo.processName != null) {
                    HMSLog.m112536i("CommFun", "info.pid -> " + runningAppProcessInfo.pid + ", info.processName -> " + runningAppProcessInfo.processName);
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        }
        HMSLog.m112537w("CommFun", "get running app processes null!");
        return "";
    }

    /* renamed from: d */
    public static long m110642d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.huawei.android.pushagent", 16384).versionCode;
        } catch (Exception unused) {
            HMSLog.m112534e("CommFun", "get nc versionCode error");
            return -1L;
        }
    }

    /* renamed from: e */
    public static boolean m110643e(Context context) {
        if (m110640b() && HwBuildEx.VERSION.EMUI_SDK_INT < 21 && m110642d(context) < 110001400) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static String m110638a(Context context) throws IOException {
        if (!TextUtils.isEmpty(f103454a)) {
            return f103454a;
        }
        String strM110639b = m110639b(context);
        f103454a = strM110639b;
        if (!TextUtils.isEmpty(strM110639b)) {
            return f103454a;
        }
        String strM110637a = m110637a();
        f103454a = strM110637a;
        return strM110637a;
    }
}
