package com.meizu.p338d0;

import android.text.TextUtils;
import bh.C2974a;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28915a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.d0.a$a */
    public class a implements FileFilter {

        /* renamed from: a */
        final /* synthetic */ String f108800a;

        public a(String str) {
            this.f108800a = str;
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            try {
                if (Long.valueOf(this.f108800a).longValue() > Long.valueOf(file.getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]).longValue()) {
                    return true;
                }
                return false;
            } catch (Exception e11) {
                DebugLogger.m115483e(C2974a.f3142a, "filters file error " + e11.getMessage());
                return true;
            }
        }
    }

    /* renamed from: a */
    public static void m115570a(String str, String str2) throws IOException {
        try {
            new File(str2).mkdirs();
            for (String str3 : new File(str).list()) {
                String str4 = File.separator;
                File file = str.endsWith(str4) ? new File(str + str3) : new File(str + str4 + str3);
                if (file.isFile()) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    FileOutputStream fileOutputStream = new FileOutputStream(str2 + "/" + file.getName());
                    byte[] bArr = new byte[BmLocated.HALF_LEFT_TOP];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i11);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    fileInputStream.close();
                } else if (file.isDirectory()) {
                    m115570a(str + "/" + str3, str2 + "/" + str3);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static boolean m115572b(String str) {
        if (!TextUtils.isEmpty(str) && !str.contains("../")) {
            File file = new File(str);
            if (file.isFile() && file.exists()) {
                return file.delete();
            }
        }
        return false;
    }

    /* renamed from: c */
    public static String m115574c(String str) throws IOException {
        BufferedReader bufferedReader;
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            bufferedReader = null;
        }
        if (bufferedReader == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
                try {
                    break;
                } catch (IOException e13) {
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (IOException e132) {
                    e132.printStackTrace();
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static boolean m115571a(String str) {
        if (!TextUtils.isEmpty(str) && !str.contains("../")) {
            String str2 = File.separator;
            if (!str.endsWith(str2)) {
                str = str + str2;
            }
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                boolean zM115571a = true;
                for (File file2 : file.listFiles()) {
                    boolean zIsFile = file2.isFile();
                    String absolutePath = file2.getAbsolutePath();
                    if (zIsFile) {
                        zM115571a = m115572b(absolutePath);
                        if (!zM115571a) {
                            break;
                        }
                    } else {
                        zM115571a = m115571a(absolutePath);
                        if (!zM115571a) {
                            break;
                        }
                    }
                }
                if (zM115571a) {
                    return file.delete();
                }
                return false;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static File[] m115573b(String str, String str2) {
        File file = new File(str);
        return file.isDirectory() ? file.listFiles(new a(str2)) : new File[0];
    }

    /* renamed from: c */
    public static void m115575c(String str, String str2) throws Throwable {
        Throwable th2;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                try {
                    File file = new File(str);
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    bufferedWriter = new BufferedWriter(new FileWriter(file));
                } catch (Throwable th3) {
                    th2 = th3;
                    bufferedWriter = null;
                }
            } catch (IOException e11) {
                e = e11;
            }
            try {
                bufferedWriter.write(str2.toCharArray());
                bufferedWriter.flush();
                bufferedWriter.close();
            } catch (IOException e12) {
                bufferedWriter2 = bufferedWriter;
                e = e12;
                e.printStackTrace();
                if (bufferedWriter2 != null) {
                    bufferedWriter2.close();
                }
            } catch (Throwable th4) {
                th2 = th4;
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (IOException e14) {
            e14.printStackTrace();
        }
    }
}
