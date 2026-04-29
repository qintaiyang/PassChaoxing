package com.efs.sdk.base.core.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ProcessUtil {

    /* renamed from: a */
    private static String f97262a = null;

    /* renamed from: b */
    private static List<Integer> f97263b = null;

    /* renamed from: c */
    private static long f97264c = -1;

    public static String getProcessName(int i11) {
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + i11 + "/cmdline")));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i12 = bufferedReader2.read();
                    if (i12 <= 0) {
                        sb2.trimToSize();
                        String string = sb2.toString();
                        try {
                            bufferedReader2.close();
                            return string;
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            return string;
                        }
                    }
                    sb2.append((char) i12);
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = bufferedReader2;
                try {
                    Log.m104356e("efs.base", "get process name error", th);
                    return "";
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static String getCurrentProcessName() {
        String str = f97262a;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String processName = getProcessName(Process.myPid());
        f97262a = processName;
        return processName;
    }

    public static boolean isProcessExist(Context context, String str) {
        try {
            int i11 = Integer.parseInt(str);
            List<Integer> list = f97263b;
            if (list == null || list.isEmpty() || f97264c <= 0 || System.currentTimeMillis() - f97264c > 600000) {
                List<Integer> list2 = f97263b;
                if (list2 != null) {
                    list2.clear();
                } else {
                    f97263b = new ArrayList();
                }
                if (!TextUtils.isEmpty(getProcessName(Process.myPid()))) {
                    f97263b.add(Integer.valueOf(Process.myPid()));
                }
                if (!TextUtils.isEmpty(getProcessName(i11))) {
                    f97263b.add(Integer.valueOf(i11));
                }
                f97264c = System.currentTimeMillis();
            }
            return f97263b.contains(Integer.valueOf(i11));
        } catch (Throwable th2) {
            Log.m104356e("efs.base", "Process exist judge error", th2);
            return true;
        }
    }

    public static int myPid() {
        return Process.myPid();
    }
}
