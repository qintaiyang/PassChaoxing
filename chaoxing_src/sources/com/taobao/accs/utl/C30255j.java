package com.taobao.accs.utl;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import com.taobao.accs.IProcessName;
import com.taobao.accs.client.C30191a;
import com.umeng.p465ut.device.UTDevice;
import java.io.File;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.utl.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30255j {

    /* renamed from: a */
    private static String f115164a = "";

    /* renamed from: b */
    private static String f115165b = "";

    /* renamed from: c */
    private static boolean f115166c = true;
    public static final String channelService = "com.taobao.accs.ChannelService";

    /* renamed from: d */
    private static boolean f115167d = false;
    public static final String msgService = "com.taobao.accs.data.MsgDistributeService";

    /* renamed from: a */
    public static boolean m122532a(Context context) {
        String str;
        if (f115167d) {
            return f115166c;
        }
        try {
            if (TextUtils.isEmpty(C30191a.f114823c)) {
                if (TextUtils.isEmpty(f115164a)) {
                    f115164a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
                }
                str = f115164a;
            } else {
                str = C30191a.f114823c;
            }
            if (TextUtils.isEmpty(f115165b)) {
                f115165b = m122530a(context, Process.myPid());
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(f115165b)) {
                f115166c = str.equalsIgnoreCase(f115165b);
                f115167d = true;
            }
        } catch (Throwable th2) {
            ALog.m122466e("AdapterUtilityImpl", "isMainProcess", th2, new Object[0]);
        }
        return f115166c;
    }

    /* renamed from: c */
    public static String m122535c(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                return String.valueOf(((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled());
            } catch (Throwable th2) {
                ALog.m122466e("AdapterUtilityImpl", "Android above 7.0 isNotificationEnabled", th2, new Object[0]);
                return "unknown";
            }
        }
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i11 = applicationInfo.uid;
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            boolean z11 = true;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(appOpsManager);
            num.intValue();
            if (((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i11), packageName)).intValue() != 0) {
                z11 = false;
            }
            return String.valueOf(z11);
        } catch (Throwable th3) {
            ALog.m122466e("AdapterUtilityImpl", "isNotificationEnabled", th3, new Object[0]);
            return "unknown";
        }
    }

    /* renamed from: b */
    public static String m122534b(Context context) {
        return UTDevice.getUtdid(context);
    }

    /* renamed from: a */
    public static String m122530a(Context context, int i11) {
        IProcessName iProcessName = C30191a.f114825e;
        if (iProcessName != null) {
            return iProcessName.getCurrProcessName();
        }
        String str = "";
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : C30191a.m122261a(context).m122264a().getRunningAppProcesses()) {
            try {
                if (runningAppProcessInfo.pid == i11) {
                    str = runningAppProcessInfo.processName;
                }
            } catch (Exception unused) {
            }
        }
        return str;
    }

    /* renamed from: a */
    public static long m122529a() {
        try {
            File dataDirectory = Environment.getDataDirectory();
            if (dataDirectory == null) {
                return -1L;
            }
            return dataDirectory.getUsableSpace();
        } catch (Throwable th2) {
            ALog.m122466e("AdapterUtilityImpl", "getUsableSpace", th2, new Object[0]);
            return -1L;
        }
    }

    /* renamed from: a */
    public static String m122531a(Throwable th2) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            StackTraceElement[] stackTrace = th2.getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString());
                    stringBuffer.append("\n");
                }
            }
        } catch (Exception unused) {
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static boolean m122533a(String str, int i11) {
        StatFs statFs;
        long availableBlocks;
        long j11;
        if (str == null) {
            return false;
        }
        try {
            statFs = new StatFs(str);
            int blockSize = statFs.getBlockSize();
            availableBlocks = statFs.getAvailableBlocks();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("st.getAvailableBlocks()=");
            sb2.append(statFs.getAvailableBlocks());
            sb2.append(",st.getAvailableBlocks() * blockSize=");
            j11 = blockSize;
            sb2.append(statFs.getAvailableBlocks() * j11);
            ALog.m122465d("FileCheckUtils", sb2.toString(), new Object[0]);
        } catch (Throwable unused) {
        }
        return statFs.getAvailableBlocks() > 10 && availableBlocks * j11 > ((long) i11);
    }
}
