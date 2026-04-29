package com.chaoxing.mobile.util;

import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DecimalFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22780m {

    /* renamed from: a */
    public static final int f84153a = 1;

    /* renamed from: b */
    public static final int f84154b = 2;

    /* renamed from: c */
    public static final int f84155c = 3;

    /* renamed from: d */
    public static final int f84156d = 4;

    /* renamed from: a */
    public static double m91381a(long fileS, int sizeType) {
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (sizeType == 1) {
            return Double.valueOf(decimalFormat.format(fileS)).doubleValue();
        }
        if (sizeType == 2) {
            return Double.valueOf(decimalFormat.format(fileS / 1024.0d)).doubleValue();
        }
        if (sizeType == 3) {
            return Double.valueOf(decimalFormat.format(fileS / 1048576.0d)).doubleValue();
        }
        if (sizeType != 4) {
            return 0.0d;
        }
        return Double.valueOf(decimalFormat.format(fileS / 1.073741824E9d)).doubleValue();
    }

    /* renamed from: b */
    public static String m91382b(long fileS) {
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (fileS == 0) {
            return "0B";
        }
        if (fileS < 1024) {
            return decimalFormat.format(fileS) + NBSSpanMetricUnit.Byte;
        }
        if (fileS < 1048576) {
            return decimalFormat.format(fileS / 1024.0d) + NBSSpanMetricUnit.Kilobytes;
        }
        if (fileS < 1073741824) {
            return decimalFormat.format(fileS / 1048576.0d) + NBSSpanMetricUnit.Megabytes;
        }
        return decimalFormat.format(fileS / 1.073741824E9d) + "GB";
    }

    /* renamed from: c */
    public static String m91383c(String filePath) {
        long jM91387g;
        File file = new File(filePath);
        try {
            jM91387g = file.isDirectory() ? m91387g(file) : m91385e(file);
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22907e("获取文件大小", "获取失败!");
            jM91387g = 0;
        }
        return m91382b(jM91387g);
    }

    /* renamed from: d */
    public static double m91384d(String filePath, int sizeType) {
        long jM91387g;
        File file = new File(filePath);
        try {
            jM91387g = file.isDirectory() ? m91387g(file) : m91385e(file);
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22907e("获取文件大小", "获取失败!");
            jM91387g = 0;
        }
        return m91381a(jM91387g, sizeType);
    }

    /* renamed from: f */
    public static long m91386f(String filePath) {
        File file = new File(filePath);
        try {
            return file.isDirectory() ? m91387g(file) : m91385e(file);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: e */
    public static long m91385e(File file) throws Exception {
        FileInputStream fileInputStream;
        long jAvailable = 0;
        if (file.exists()) {
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
                try {
                    jAvailable = fileInputStream.available();
                    fileInputStream.close();
                } catch (Exception unused) {
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                    }
                    return jAvailable;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception unused2) {
            } catch (Throwable th3) {
                th = th3;
            }
            return jAvailable;
        }
        file.createNewFile();
        C6335d.m22919d().mo22907e("获取文件大小", "文件不存在!");
        return 0L;
    }

    /* renamed from: g */
    public static long m91387g(File f11) throws Exception {
        long jM91385e;
        File[] fileArrListFiles = f11.listFiles();
        long j11 = 0;
        for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
            if (fileArrListFiles[i11].isDirectory()) {
                jM91385e = m91387g(fileArrListFiles[i11]);
            } else {
                jM91385e = m91385e(fileArrListFiles[i11]);
            }
            j11 += jM91385e;
        }
        return j11;
    }
}
