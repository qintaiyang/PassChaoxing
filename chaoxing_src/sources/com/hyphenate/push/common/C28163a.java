package com.hyphenate.push.common;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.android.SystemUtils;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushType;
import com.hyphenate.util.EMLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hyphenate.push.common.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28163a {

    /* renamed from: a */
    private static final String f105837a = "PushUtil";

    /* renamed from: a */
    public static boolean m113197a(Context context) {
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return context.getApplicationInfo().packageName.equals(runningAppProcessInfo.processName);
            }
        }
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.push.common.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f105838a;

        static {
            int[] iArr = new int[EMPushType.values().length];
            f105838a = iArr;
            try {
                iArr[EMPushType.MIPUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f105838a[EMPushType.OPPOPUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f105838a[EMPushType.VIVOPUSH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f105838a[EMPushType.MEIZUPUSH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f105838a[EMPushType.HMSPUSH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f105838a[EMPushType.HONORPUSH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m113196a() throws Throwable {
        BufferedReader bufferedReader;
        String line = "";
        BufferedReader bufferedReader2 = null;
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.miui.ui.version.name").getInputStream()), 1024);
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                }
            } catch (IOException unused) {
            }
        } catch (IOException unused2) {
        }
        try {
            line = bufferedReader.readLine();
            bufferedReader.close();
            bufferedReader.close();
        } catch (IOException unused3) {
            bufferedReader2 = bufferedReader;
            Log.e("DeviceUtils", "Unable to read sysprop ro.miui.ui.version.name");
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            if (TextUtils.isEmpty(line)) {
            }
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
        if (TextUtils.isEmpty(line)) {
            return "XIAOMI";
        }
        return Build.MANUFACTURER.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "_").toUpperCase();
    }

    /* renamed from: a */
    public static boolean m113198a(EMPushType eMPushType, EMPushConfig eMPushConfig) throws Throwable {
        String strM113196a = m113196a();
        EMLog.m113211e(f105837a, "Current device manufacturer: " + strM113196a);
        switch (a.f105838a[eMPushType.ordinal()]) {
            case 1:
                return strM113196a.contains("XIAOMI");
            case 2:
                return strM113196a.contains("OPPO") || strM113196a.contains("ONEPLUS") || strM113196a.contains("REALME");
            case 3:
                return strM113196a.contains("VIVO");
            case 4:
                return strM113196a.contains("MEIZU");
            case 5:
                return strM113196a.contains("HUAWEI") || strM113196a.contains("PTAC");
            case 6:
                return strM113196a.contains(SystemUtils.PRODUCT_HONOR);
            default:
                return false;
        }
    }
}
