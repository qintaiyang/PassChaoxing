package com.baidu.mshield.p155b.p156a;

import android.os.Build;
import android.os.Process;
import com.baidu.mshield.p155b.p158c.C5036a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5032e {
    /* renamed from: a */
    public static String m15272a() {
        try {
            String[] strArr = Build.SUPPORTED_ABIS;
            StringBuilder sb2 = new StringBuilder();
            for (String str : strArr) {
                sb2.append(str);
                sb2.append(',');
            }
            return sb2.toString().substring(0, r0.length() - 1);
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        com.baidu.mshield.p155b.p158c.C5036a.m15290a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        return true;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m15274c() {
        File file;
        Throwable th2;
        BufferedReader bufferedReader;
        String line;
        if (Build.VERSION.SDK_INT > 22) {
            return Process.is64Bit();
        }
        try {
            file = new File("/proc/" + Process.myPid() + "/maps");
        } catch (Throwable th3) {
            C5036a.m15290a(th3);
        }
        if (file.exists()) {
            try {
            } catch (IOException e11) {
                C5036a.m15290a(e11);
            }
            if (!file.isDirectory()) {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                } catch (Throwable th4) {
                    th2 = th4;
                    bufferedReader = null;
                }
                do {
                    try {
                        line = bufferedReader.readLine();
                    } catch (Throwable th5) {
                        th2 = th5;
                        try {
                            C5036a.m15290a(th2);
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return false;
                        } finally {
                        }
                    }
                    if (line == null) {
                        bufferedReader.close();
                        return false;
                    }
                } while (!line.contains("/system/lib64/libc.so"));
                bufferedReader.close();
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static int m15273b() {
        try {
            return Runtime.getRuntime().availableProcessors();
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return 0;
        }
    }
}
