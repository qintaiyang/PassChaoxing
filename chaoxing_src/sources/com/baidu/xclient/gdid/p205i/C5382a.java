package com.baidu.xclient.gdid.p205i;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.xclient.gdid.C5374d;
import com.baidu.xclient.gdid.p206j.C5386d;
import com.heytap.mcssdk.constant.MessageConstant;
import com.huawei.hms.utils.FileUtil;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.panoramagl.enumerations.PLCameraParameterType;
import io.noties.markwon.html.jsoup.parser.C34293a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* renamed from: com.baidu.xclient.gdid.i.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5382a {

    /* renamed from: a */
    public static long f15486a;

    /* renamed from: b */
    public static long f15487b;

    /* renamed from: c */
    public static long f15488c;

    /* renamed from: d */
    public static long f15489d;

    /* renamed from: a */
    public static int m17103a(long j11) {
        try {
            if (m17119g()) {
                String upperCase = Build.BOARD.trim().toUpperCase();
                if (upperCase.startsWith("SQW100-")) {
                    return C34293a.f129747l;
                }
                if (!upperCase.startsWith("SQC100-") && !upperCase.startsWith("SQK100-") && !upperCase.startsWith("SQN100-") && !upperCase.startsWith("SQR100-") && !upperCase.startsWith("STA100-") && !upperCase.startsWith("STK100-") && !upperCase.startsWith("STL100-") && !upperCase.startsWith("STR100-")) {
                    if (upperCase.startsWith("STJ100-")) {
                        return PLCameraParameterType.PLCameraParameterTypeFovRange;
                    }
                }
                return 2048;
            }
            float f11 = j11 / 1024.0f;
            if (f11 > 10.0f) {
                return MessageConstant.CommandId.COMMAND_BASE;
            }
            if (f11 > 8.0f) {
                return BmLocated.HALF_RIGHT_BOTTOM;
            }
            if (f11 > 7.0f) {
                return 8192;
            }
            if (f11 > 5.0f) {
                return BmLocated.HALF_LEFT_BOTTOM;
            }
            if (f11 > 4.0f) {
                return BmLocated.HALF_LEFT_TOP;
            }
            if (f11 > 3.0f) {
                return 4096;
            }
            if (f11 > 2.0f) {
                return C34293a.f129747l;
            }
            if (f11 > 1.0f) {
                return 2048;
            }
            if (f11 > 0.75f) {
                return 1024;
            }
            if (f11 > 0.5f) {
                return 768;
            }
            return f11 > 0.25f ? 512 : 0;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return 0;
        }
    }

    /* renamed from: b */
    public static long m17108b() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return -1L;
            }
            if (f15489d == 0) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f15489d = statFs.getAvailableBlocks() * statFs.getBlockSize();
            }
            return f15489d;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return -1L;
        }
    }

    /* renamed from: c */
    public static long m17110c() {
        try {
            if (f15486a == 0) {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                f15486a = statFs.getBlockSize() * statFs.getBlockCount();
            }
            return f15486a;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return -1L;
        }
    }

    /* renamed from: d */
    public static int m17112d(Context context) {
        try {
            return context.getResources().getConfiguration().orientation == 2 ? 0 : 1;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return 1;
        }
    }

    /* renamed from: e */
    public static int m17114e(Context context) {
        try {
            BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
            if (batteryManager == null) {
                return 0;
            }
            return batteryManager.getIntProperty(4);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return 0;
        }
    }

    /* renamed from: f */
    public static String m17116f() {
        try {
            return Build.MANUFACTURER.trim();
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return "";
        }
    }

    /* renamed from: g */
    public static long m17118g(Context context) {
        try {
            long jM17120h = m17120h(context);
            return jM17120h <= 0 ? m17115e() : jM17120h;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return 0L;
        }
    }

    /* renamed from: a */
    public static long m17104a() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return -1L;
            }
            if (f15488c == 0) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f15488c = statFs.getBlockSize() * statFs.getBlockCount();
            }
            return f15488c;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return -1L;
        }
    }

    /* renamed from: b */
    public static String m17109b(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            int i11 = (int) (memoryInfo.availMem / 1048576);
            return i11 % 1024 == 0 ? String.format("%d %s", Integer.valueOf(i11 / 1024), "GB") : (i11 < 1024 || i11 % 512 != 0) ? m17107a(Long.valueOf(i11)) : String.format("%.1f %s", Float.valueOf(i11 / 1024.0f), "GB");
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return "";
        }
    }

    /* renamed from: c */
    public static String m17111c(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        int i11 = point.x;
        return point.y + "X" + i11;
    }

    /* renamed from: d */
    public static long m17113d() {
        try {
            if (f15487b == 0) {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                f15487b = statFs.getBlockSize() * statFs.getAvailableBlocks();
            }
            return f15487b;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return -1L;
        }
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: e */
    public static long m17115e() {
        BufferedReader bufferedReader;
        String line;
        File fileM15310a = C5041a.m15310a(C5374d.f15457b, "/proc/meminfo");
        long j11 = 0;
        if (fileM15310a != null && fileM15310a.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(fileM15310a));
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            C5386d.m17130a(th);
                            return j11;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th3) {
                                    C5386d.m17130a(th3);
                                }
                            }
                        }
                    }
                } while (!line.startsWith("MemTotal:"));
                String upperCase = line.substring(9).trim().toUpperCase();
                int iIndexOf = upperCase.indexOf(" KB");
                if (iIndexOf > 0) {
                    long jM17105a = m17105a(upperCase.substring(0, iIndexOf));
                    if (jM17105a > 0) {
                        j11 = jM17105a / 1024;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        }
        return j11;
    }

    /* renamed from: f */
    public static boolean m17117f(Context context) {
        try {
            int intExtra = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("status", -1);
            return intExtra == 2 || intExtra == 5;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return false;
        }
    }

    /* renamed from: g */
    public static boolean m17119g() {
        try {
            if (m17116f().toUpperCase().equals("BLACKBERRY")) {
                return true;
            }
            return m17116f().equals("RIM");
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: h */
    public static long m17120h(Context context) {
        if (context != null) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager == null) {
                    return 0L;
                }
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo.totalMem / 1048576;
            } catch (Throwable th2) {
                C5386d.m17130a(th2);
            }
        }
        return 0L;
    }

    /* renamed from: a */
    public static long m17105a(String str) {
        try {
            return Long.valueOf(str).longValue();
        } catch (NumberFormatException e11) {
            C5386d.m17130a(e11);
            return Long.MIN_VALUE;
        }
    }

    /* renamed from: a */
    public static String m17106a(Context context) {
        try {
            int iM17103a = m17103a(m17118g(context));
            if (iM17103a <= 0) {
                return null;
            }
            return iM17103a % 1024 == 0 ? String.format("%d %s", Integer.valueOf(iM17103a / 1024), "GB") : (iM17103a < 1024 || iM17103a % 512 != 0) ? m17107a(Long.valueOf(iM17103a)) : String.format("%.1f %s", Float.valueOf(iM17103a / 1024.0f), "GB");
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static String m17107a(Long l11) {
        try {
            return l11.longValue() >= FileUtil.LOCAL_REPORT_FILE_MAX_SIZE ? String.format("%.2f %s", Float.valueOf(l11.longValue() / 1024.0f), "GB") : String.format("%d %s", l11, NBSSpanMetricUnit.Megabytes);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return "";
        }
    }
}
