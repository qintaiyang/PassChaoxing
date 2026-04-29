package com.efs.sdk.memoryinfo;

import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.memoryinfo.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25686f {
    /* renamed from: a */
    public static long m105064a(Debug.MemoryInfo memoryInfo) {
        if (Build.VERSION.SDK_INT < 23) {
            return 0L;
        }
        String memoryStat = memoryInfo.getMemoryStat("summary.graphics");
        try {
            if (TextUtils.isEmpty(memoryStat)) {
                return 0L;
            }
            return Long.parseLong(memoryStat);
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
    
        r5 = java.lang.Long.parseLong(r8.group());
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m105063a() {
        BufferedReader bufferedReader;
        long j11;
        long j12 = -1;
        try {
            bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/status")));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line);
                    sb2.append('\n');
                }
                String[] strArrSplit = sb2.toString().trim().split("\n");
                int length = strArrSplit.length;
                int length2 = strArrSplit.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        j11 = -1;
                        break;
                    }
                    String str = strArrSplit[i11];
                    if (str.startsWith("VmSize")) {
                        Matcher matcher = Pattern.compile("\\d+").matcher(str);
                        if (matcher.find()) {
                            break;
                        }
                    }
                    i11++;
                }
                if (j11 == -1 && length > 12) {
                    try {
                        Matcher matcher2 = Pattern.compile("\\d+").matcher(strArrSplit[12]);
                        if (matcher2.find()) {
                            j11 = Long.parseLong(matcher2.group());
                        }
                    } catch (Throwable unused) {
                        j12 = j11;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        return j12;
                    }
                }
                try {
                    bufferedReader.close();
                    return j11;
                } catch (Throwable unused3) {
                    return j11;
                }
            } catch (Throwable unused4) {
            }
        } catch (Throwable unused5) {
            bufferedReader = null;
        }
    }

    /* renamed from: a */
    public static void m105065a(String str, Throwable th2) {
        if (C25681a.DEBUG) {
            Log.e("MemoryCollect", str, th2);
        }
    }
}
