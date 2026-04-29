package com.baidu.mshield.p122b.p123a;

import android.os.Build;
import android.os.Process;
import com.baidu.mshield.p122b.p125c.C4510a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4506e {
    /* renamed from: a */
    public static String m11991a() {
        try {
            String[] strArr = Build.SUPPORTED_ABIS;
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
                sb.append(',');
            }
            return sb.toString().substring(0, r0.length() - 1);
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        com.baidu.mshield.p122b.p125c.C4510a.m12009a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        return true;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m11993c() {
        File file;
        Throwable th;
        BufferedReader bufferedReader;
        String line;
        if (Build.VERSION.SDK_INT > 22) {
            return Process.is64Bit();
        }
        try {
            file = new File("/proc/" + Process.myPid() + "/maps");
        } catch (Throwable th2) {
            C4510a.m12009a(th2);
        }
        if (file.exists()) {
            try {
            } catch (IOException e10) {
                C4510a.m12009a(e10);
            }
            if (!file.isDirectory()) {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
                do {
                    try {
                        line = bufferedReader.readLine();
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            C4510a.m12009a(th);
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
    public static int m11992b() {
        try {
            return Runtime.getRuntime().availableProcessors();
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return 0;
        }
    }
}
