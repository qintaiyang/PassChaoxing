package com.efs.sdk.memleaksdk.monitor.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Debug;
import android.os.StatFs;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileReader;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.df */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25658df {
    /* renamed from: a */
    public static String m104944a() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("JavaMax:    ");
            sb2.append(Runtime.getRuntime().maxMemory() / 1024);
            sb2.append(" kB\n");
            sb2.append("JavaTotal:  ");
            sb2.append(Runtime.getRuntime().totalMemory() / 1024);
            sb2.append(" kB\n");
            sb2.append("JavaFree:   ");
            sb2.append(Runtime.getRuntime().freeMemory() / 1024);
            sb2.append(" kB\n");
            sb2.append("NativeHeap: ");
            sb2.append(Debug.getNativeHeapSize() / 1024);
            sb2.append(" kB\n");
            sb2.append("NativeAllocated: ");
            sb2.append(Debug.getNativeHeapAllocatedSize() / 1024);
            sb2.append(" kB\n");
            sb2.append("NativeFree: ");
            sb2.append(Debug.getNativeHeapFreeSize() / 1024);
            sb2.append(" kB\n");
            try {
                ActivityManager activityManager = (ActivityManager) UMGlobalContext.getAppContext().getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    sb2.append("availMem:   ");
                    sb2.append(memoryInfo.availMem / 1024);
                    sb2.append(" kB\n");
                    sb2.append("threshold:  ");
                    sb2.append(memoryInfo.threshold / 1024);
                    sb2.append(" kB\n");
                    sb2.append("lowMemory:  ");
                    sb2.append(memoryInfo.lowMemory);
                }
            } catch (Throwable unused) {
            }
            sb2.append("\n");
            return sb2.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m104948b() {
        BufferedReader bufferedReader;
        StringBuilder sb2 = new StringBuilder();
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 1024);
            int i11 = 0;
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line.trim());
                    sb2.append("\n");
                    i11++;
                } catch (Throwable unused) {
                }
            } while (i11 < 500);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        m104946a(bufferedReader);
        sb2.append("\n");
        return sb2.toString();
    }

    /* renamed from: c */
    private static long m104950c(StatFs statFs) {
        return statFs.getAvailableBlocksLong();
    }

    /* renamed from: d */
    private static long m104951d(StatFs statFs) {
        return statFs.getFreeBlocksLong();
    }

    /* renamed from: b */
    public static String m104949b(Context context) {
        try {
            StatFs statFs = new StatFs(context.getFilesDir().getParent());
            long jM104947b = m104947b(statFs);
            return "total:      " + ((m104943a(statFs) * jM104947b) / 1024) + " kB\navailable:  " + ((m104950c(statFs) * jM104947b) / 1024) + " kB\nfree:       " + ((m104951d(statFs) * jM104947b) / 1024) + " kB\nblock size: " + jM104947b + " B\n";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static long m104947b(StatFs statFs) {
        return statFs.getBlockSizeLong();
    }

    /* renamed from: a */
    private static void m104946a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static String m104945a(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return "";
            }
            int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", -1);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", -1);
            int intExtra4 = intentRegisterReceiver.getIntExtra("status", -1);
            int i11 = 0;
            int i12 = intExtra4 == 1 ? -1 : intExtra4 == 2 ? 1 : intExtra4 == 5 ? 2 : 0;
            int intExtra5 = intentRegisterReceiver.getIntExtra("plugged", -1);
            if (intExtra5 == 1) {
                i11 = 1;
            } else if (intExtra5 == 2) {
                i11 = 2;
            }
            return "level: " + intExtra + "\nscale: " + intentRegisterReceiver.getIntExtra("scale", -1) + "\nhealth: " + intentRegisterReceiver.getIntExtra("health", -1) + "\npluged: " + i11 + "\nstatus: " + i12 + "\nvoltage: " + intExtra2 + "\ntemperature: " + intExtra3 + "\ntechnology: " + intentRegisterReceiver.getStringExtra("technology") + "\n";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static long m104943a(StatFs statFs) {
        return statFs.getBlockCountLong();
    }
}
