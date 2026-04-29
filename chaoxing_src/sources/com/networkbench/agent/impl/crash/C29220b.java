package com.networkbench.agent.impl.crash;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29220b {

    /* renamed from: a */
    private static final InterfaceC29242e f110202a = C29243f.m117462a();

    /* renamed from: b */
    private static long f110203b = -1;

    /* renamed from: c */
    private static final int f110204c = 1024;

    /* renamed from: a */
    public static int m117293a(Context context) {
        return context.getResources().getConfiguration().orientation == 2 ? 1 : 0;
    }

    /* renamed from: b */
    public static boolean m117299b(Context context) {
        return m117293a(context) != 1;
    }

    /* renamed from: c */
    public static int m117300c(Context context) {
        return 0;
    }

    /* renamed from: d */
    public static final int m117302d(Context context) {
        return -1;
    }

    /* renamed from: e */
    public static final int m117304e(Context context) {
        return -1;
    }

    /* renamed from: h */
    public static float m117307h(Context context) {
        try {
            int totalPss = ((ActivityManager) context.getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()})[0].getTotalPss();
            if (totalPss >= 0) {
                return totalPss / 1024.0f;
            }
        } catch (Throwable unused) {
        }
        return 0.0f;
    }

    /* renamed from: a */
    public static String m117294a() {
        String[] strArr = Build.SUPPORTED_ABIS;
        String str = (strArr == null || strArr.length <= 0) ? "" : strArr[0];
        if (!TextUtils.isEmpty(str)) {
            return str.toLowerCase(Locale.US);
        }
        f110202a.mo117454a("Architecture#getValue()::Build.CPU_ABI returned null or empty");
        return "";
    }

    /* renamed from: b */
    public static String m117298b() {
        try {
            String absolutePath = Environment.getDataDirectory().getAbsolutePath();
            f110202a.mo117459c("rootpath is " + absolutePath);
            StatFs statFs = new StatFs(absolutePath);
            long blockSize = (long) statFs.getBlockSize();
            long availableBlocks = (blockSize * statFs.getAvailableBlocks()) >> 20;
            return m117296a(m117295a(availableBlocks), availableBlocks, (((long) statFs.getBlockCount()) * blockSize) >> 20);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static long m117301c() {
        try {
            String absolutePath = Environment.getDataDirectory().getAbsolutePath();
            f110202a.mo117459c("rootpath is " + absolutePath);
            StatFs statFs = new StatFs(absolutePath);
            return (statFs.getBlockSize() * statFs.getAvailableBlocks()) >> 20;
        } catch (Throwable th2) {
            f110202a.mo117461e("getAvailableRomMemroyInMBOld:" + th2);
            return 0L;
        }
    }

    /* renamed from: d */
    public static String m117303d() throws IOException {
        BufferedReader bufferedReader;
        Throwable th2;
        FileReader fileReader;
        IOException e11;
        FileNotFoundException e12;
        InterfaceC29242e interfaceC29242e;
        StringBuilder sb2;
        String line;
        try {
            try {
                fileReader = new FileReader("/proc/cpuinfo");
                try {
                    bufferedReader = new BufferedReader(fileReader);
                } catch (FileNotFoundException e13) {
                    bufferedReader = null;
                    e12 = e13;
                } catch (IOException e14) {
                    bufferedReader = null;
                    e11 = e14;
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th2 = th3;
                }
            } catch (Throwable th4) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e15) {
                        f110202a.mo117461e("IOException:" + e15.getMessage());
                        throw th4;
                    }
                }
                if (fileReader != null) {
                    fileReader.close();
                }
                throw th4;
            }
        } catch (FileNotFoundException e16) {
            bufferedReader = null;
            e12 = e16;
            fileReader = null;
        } catch (IOException e17) {
            bufferedReader = null;
            e11 = e17;
            fileReader = null;
        } catch (Throwable th5) {
            bufferedReader = null;
            th2 = th5;
            fileReader = null;
        }
        do {
            try {
                line = bufferedReader.readLine();
            } catch (FileNotFoundException e18) {
                e12 = e18;
                f110202a.mo117461e("FileNotFoundException:" + e12.getMessage());
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e19) {
                        e = e19;
                        interfaceC29242e = f110202a;
                        sb2 = new StringBuilder();
                        sb2.append("IOException:");
                        sb2.append(e.getMessage());
                        interfaceC29242e.mo117461e(sb2.toString());
                        f110202a.mo117459c("can't get cpu model");
                        return "UNKNOWN";
                    }
                }
                if (fileReader != null) {
                    fileReader.close();
                }
                f110202a.mo117459c("can't get cpu model");
                return "UNKNOWN";
            } catch (IOException e21) {
                e11 = e21;
                f110202a.mo117461e("IOException:" + e11.getMessage());
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e22) {
                        e = e22;
                        interfaceC29242e = f110202a;
                        sb2 = new StringBuilder();
                        sb2.append("IOException:");
                        sb2.append(e.getMessage());
                        interfaceC29242e.mo117461e(sb2.toString());
                        f110202a.mo117459c("can't get cpu model");
                        return "UNKNOWN";
                    }
                }
                if (fileReader != null) {
                    fileReader.close();
                }
                f110202a.mo117459c("can't get cpu model");
                return "UNKNOWN";
            } catch (Throwable th6) {
                th2 = th6;
                f110202a.mo117461e("Exception:" + th2.getMessage());
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e23) {
                        e = e23;
                        interfaceC29242e = f110202a;
                        sb2 = new StringBuilder();
                        sb2.append("IOException:");
                        sb2.append(e.getMessage());
                        interfaceC29242e.mo117461e(sb2.toString());
                        f110202a.mo117459c("can't get cpu model");
                        return "UNKNOWN";
                    }
                }
                if (fileReader != null) {
                    fileReader.close();
                }
                f110202a.mo117459c("can't get cpu model");
                return "UNKNOWN";
            }
            if (line == null) {
                bufferedReader.close();
                try {
                    bufferedReader.close();
                    fileReader.close();
                } catch (IOException e24) {
                    e = e24;
                    interfaceC29242e = f110202a;
                    sb2 = new StringBuilder();
                    sb2.append("IOException:");
                    sb2.append(e.getMessage());
                    interfaceC29242e.mo117461e(sb2.toString());
                    f110202a.mo117459c("can't get cpu model");
                    return "UNKNOWN";
                }
                f110202a.mo117459c("can't get cpu model");
                return "UNKNOWN";
            }
        } while (!line.toUpperCase().contains("Hardware".toUpperCase()));
        InterfaceC29242e interfaceC29242e2 = f110202a;
        interfaceC29242e2.mo117459c("cpu model text is.." + line + ",");
        String[] strArrSplit = line.replace(Constants.COLON_SEPARATOR, "").split("\\s+", 2);
        interfaceC29242e2.mo117459c("get cpu model,model is..." + strArrSplit[1]);
        String str = strArrSplit[1];
        try {
            bufferedReader.close();
            fileReader.close();
            return str;
        } catch (IOException e25) {
            f110202a.mo117461e("IOException:" + e25.getMessage());
            return str;
        }
    }

    /* renamed from: i */
    public static long m117308i(Context context) {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            long j11 = memoryInfo.availMem;
            if (j11 == 0) {
                return 0L;
            }
            long j12 = j11 >> 20;
            if (j12 < 0) {
                return 0L;
            }
            return j12;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @RequiresApi(api = 16)
    /* renamed from: j */
    public static long m117309j(Context context) {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            long j11 = memoryInfo.totalMem;
            if (j11 == 0) {
                return 0L;
            }
            long j12 = j11 >> 20;
            if (j12 < 0) {
                return 0L;
            }
            return j12;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: f */
    public static boolean m117305f(Context context) {
        if ((context.getApplicationInfo().flags & 2) != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m117306g(Context context) {
        return m117305f(context);
    }

    @RequiresApi(api = 16)
    /* renamed from: a */
    public static void m117297a(Context context, JsonObject jsonObject) {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            long j11 = memoryInfo.totalMem;
            long j12 = memoryInfo.availMem;
            if (j11 == 0) {
                jsonObject.addProperty("mem_total", "0");
                jsonObject.addProperty("mem_used", "0");
                jsonObject.addProperty("mem_free", "0");
                return;
            }
            long j13 = j11 >> 20;
            jsonObject.addProperty("mem_total", m117295a(j13));
            if (j12 == 0) {
                jsonObject.addProperty("mem_free", "0");
            } else {
                long j14 = j12 >> 20;
                jsonObject.addProperty("mem_free", m117296a(m117295a(j14), j14, j13));
            }
            long jM117307h = (long) m117307h(context);
            jsonObject.addProperty("mem_used", m117296a(m117295a(jM117307h), jM117307h, j13));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static String m117295a(long j11) {
        Float f11 = new Float(j11);
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        if (f11.floatValue() >= 1000.0f) {
            return decimalFormat.format(Float.valueOf(f11.floatValue() / 1024.0f)) + "GB";
        }
        return j11 + NBSSpanMetricUnit.Megabytes;
    }

    /* renamed from: a */
    public static String m117296a(String str, long j11, long j12) {
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        percentInstance.setMaximumFractionDigits(2);
        return str + "(" + percentInstance.format(new Float(j11).floatValue() / new Float(j12).floatValue()) + ")";
    }
}
