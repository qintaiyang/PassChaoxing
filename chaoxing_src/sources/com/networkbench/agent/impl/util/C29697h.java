package com.networkbench.agent.impl.util;

import com.chaoxing.mobile.downloadcenter.download.C12045c;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29697h {

    /* renamed from: a */
    private static final String f112201a = "NBSAgent.FileOperations";

    /* renamed from: a */
    public static void m119794a(File file) {
        if (!file.getAbsolutePath().contains(C12045c.f41444g)) {
            C29685b.m119723a(false);
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                m119794a(file2);
            }
        }
        file.delete();
    }

    /* renamed from: c */
    public static byte[] m119797c(File file) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        byte[] byteArray = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
            }
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                }
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (Throwable th3) {
                th = th3;
                try {
                    Logger.error(f112201a, "readFileByte failed:", th);
                    return byteArray;
                } finally {
                    m119793a(fileInputStream);
                    m119793a(byteArrayOutputStream);
                }
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            fileInputStream = null;
        }
        return byteArray;
    }

    /* renamed from: b */
    public static String m119796b(File file) throws Throwable {
        InputStreamReader inputStreamReader;
        if (file == null || !file.exists()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("file is not exist, path is ");
            sb2.append(file == null ? "" : file.getAbsolutePath());
            Logger.debug(f112201a, sb2.toString());
            return "";
        }
        StringBuilder sb3 = new StringBuilder();
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                inputStreamReader = new InputStreamReader(fileInputStream2);
                while (true) {
                    try {
                        int i11 = inputStreamReader.read();
                        if (i11 == -1) {
                            break;
                        }
                        sb3.append((char) i11);
                    } catch (Exception unused) {
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        return sb3.toString();
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        throw th;
                    }
                }
                fileInputStream2.close();
            } catch (Exception unused2) {
                inputStreamReader = null;
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
            }
        } catch (Exception unused3) {
            inputStreamReader = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
        }
        inputStreamReader.close();
        return sb3.toString();
    }

    /* renamed from: a */
    public static void m119795a(byte[] bArr, String str) {
        FileOutputStream fileOutputStream = null;
        try {
            Logger.debug(f112201a, "writeByteToFile:" + bArr.length + ", filePath:" + str);
            File file = new File(str);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                m119793a(fileOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    Logger.error(f112201a, "writeByteToFile failed:", th);
                } finally {
                    m119793a(fileOutputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    private static void m119793a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th2) {
                Logger.error(f112201a, "closeStream failed:", th2);
            }
        }
    }
}
