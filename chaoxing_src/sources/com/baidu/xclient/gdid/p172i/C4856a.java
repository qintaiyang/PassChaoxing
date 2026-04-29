package com.baidu.xclient.gdid.p172i;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.xclient.gdid.C4848d;
import com.baidu.xclient.gdid.p173j.C4860d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* renamed from: com.baidu.xclient.gdid.i.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4856a {

    /* renamed from: a */
    public static long f13759a;

    /* renamed from: b */
    public static long f13760b;

    /* renamed from: c */
    public static long f13761c;

    /* renamed from: d */
    public static long f13762d;

    /* renamed from: a */
    public static int m13822a(long j9) {
        try {
            if (m13838g()) {
                String upperCase = Build.BOARD.trim().toUpperCase();
                if (upperCase.startsWith("SQW100-")) {
                    return 3072;
                }
                if (!upperCase.startsWith("SQC100-") && !upperCase.startsWith("SQK100-") && !upperCase.startsWith("SQN100-") && !upperCase.startsWith("SQR100-") && !upperCase.startsWith("STA100-") && !upperCase.startsWith("STK100-") && !upperCase.startsWith("STL100-") && !upperCase.startsWith("STR100-")) {
                    if (upperCase.startsWith("STJ100-")) {
                        return 1536;
                    }
                }
                return 2048;
            }
            float f10 = j9 / 1024.0f;
            if (f10 > 10.0f) {
                return 12288;
            }
            if (f10 > 8.0f) {
                return BmLocated.HALF_RIGHT_BOTTOM;
            }
            if (f10 > 7.0f) {
                return 8192;
            }
            if (f10 > 5.0f) {
                return BmLocated.HALF_LEFT_BOTTOM;
            }
            if (f10 > 4.0f) {
                return BmLocated.HALF_LEFT_TOP;
            }
            if (f10 > 3.0f) {
                return 4096;
            }
            if (f10 > 2.0f) {
                return 3072;
            }
            if (f10 > 1.0f) {
                return 2048;
            }
            if (f10 > 0.75f) {
                return 1024;
            }
            if (f10 > 0.5f) {
                return 768;
            }
            return f10 > 0.25f ? 512 : 0;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return 0;
        }
    }

    /* renamed from: b */
    public static long m13827b() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return -1L;
            }
            if (f13762d == 0) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f13762d = statFs.getAvailableBlocks() * statFs.getBlockSize();
            }
            return f13762d;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return -1L;
        }
    }

    /* renamed from: c */
    public static long m13829c() {
        try {
            if (f13759a == 0) {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                f13759a = statFs.getBlockSize() * statFs.getBlockCount();
            }
            return f13759a;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return -1L;
        }
    }

    /* renamed from: d */
    public static int m13831d(Context context) {
        try {
            return context.getResources().getConfiguration().orientation == 2 ? 0 : 1;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return 1;
        }
    }

    /* renamed from: e */
    public static int m13833e(Context context) {
        try {
            BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
            if (batteryManager == null) {
                return 0;
            }
            return batteryManager.getIntProperty(4);
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return 0;
        }
    }

    /* renamed from: f */
    public static String m13835f() {
        try {
            return Build.MANUFACTURER.trim();
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return "";
        }
    }

    /* renamed from: g */
    public static long m13837g(Context context) {
        try {
            long jM13839h = m13839h(context);
            return jM13839h <= 0 ? m13834e() : jM13839h;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return 0L;
        }
    }

    /* renamed from: a */
    public static long m13823a() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return -1L;
            }
            if (f13761c == 0) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f13761c = statFs.getBlockSize() * statFs.getBlockCount();
            }
            return f13761c;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return -1L;
        }
    }

    /* renamed from: b */
    public static String m13828b(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            int i9 = (int) (memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            return i9 % 1024 == 0 ? String.format("%d %s", Integer.valueOf(i9 / 1024), "GB") : (i9 < 1024 || i9 % 512 != 0) ? m13826a(Long.valueOf(i9)) : String.format("%.1f %s", Float.valueOf(i9 / 1024.0f), "GB");
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return "";
        }
    }

    /* renamed from: c */
    public static String m13830c(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        int i9 = point.x;
        return point.y + "X" + i9;
    }

    /* renamed from: d */
    public static long m13832d() {
        try {
            if (f13760b == 0) {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                f13760b = statFs.getBlockSize() * statFs.getAvailableBlocks();
            }
            return f13760b;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return -1L;
        }
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: e */
    public static long m13834e() {
        BufferedReader bufferedReader;
        String line;
        File fileM12029a = C4515a.m12029a(C4848d.f13730b, "/proc/meminfo");
        long j9 = 0;
        if (fileM12029a != null && fileM12029a.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(fileM12029a));
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            C4860d.m13849a(th);
                            return j9;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th2) {
                                    C4860d.m13849a(th2);
                                }
                            }
                        }
                    }
                } while (!line.startsWith("MemTotal:"));
                String upperCase = line.substring(9).trim().toUpperCase();
                int iIndexOf = upperCase.indexOf(" KB");
                if (iIndexOf > 0) {
                    long jM13824a = m13824a(upperCase.substring(0, iIndexOf));
                    if (jM13824a > 0) {
                        j9 = jM13824a / 1024;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        }
        return j9;
    }

    /* renamed from: f */
    public static boolean m13836f(Context context) {
        try {
            int intExtra = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("status", -1);
            return intExtra == 2 || intExtra == 5;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return false;
        }
    }

    /* renamed from: g */
    public static boolean m13838g() {
        try {
            if (m13835f().toUpperCase().equals("BLACKBERRY")) {
                return true;
            }
            return m13835f().equals("RIM");
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: h */
    public static long m13839h(Context context) {
        if (context != null) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager == null) {
                    return 0L;
                }
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo.totalMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            } catch (Throwable th) {
                C4860d.m13849a(th);
            }
        }
        return 0L;
    }

    /* renamed from: a */
    public static long m13824a(String str) {
        try {
            return Long.valueOf(str).longValue();
        } catch (NumberFormatException e10) {
            C4860d.m13849a(e10);
            return Long.MIN_VALUE;
        }
    }

    /* renamed from: a */
    public static String m13825a(Context context) {
        try {
            int iM13822a = m13822a(m13837g(context));
            if (iM13822a <= 0) {
                return null;
            }
            return iM13822a % 1024 == 0 ? String.format("%d %s", Integer.valueOf(iM13822a / 1024), "GB") : (iM13822a < 1024 || iM13822a % 512 != 0) ? m13826a(Long.valueOf(iM13822a)) : String.format("%.1f %s", Float.valueOf(iM13822a / 1024.0f), "GB");
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static String m13826a(Long l9) {
        try {
            return l9.longValue() >= 10240 ? String.format("%.2f %s", Float.valueOf(l9.longValue() / 1024.0f), "GB") : String.format("%d %s", l9, "MB");
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return "";
        }
    }
}
