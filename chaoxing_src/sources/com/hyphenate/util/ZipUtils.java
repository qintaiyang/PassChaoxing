package com.hyphenate.util;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ZipUtils {
    private static final int BUFF_SIZE = 1048576;

    public static void zipFile(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        BufferedInputStream bufferedInputStream;
        byte[] bArr = new byte[1048576];
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 1048576);
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
            }
            try {
                if ("".equals(str)) {
                    file.getName();
                } else {
                    file.getName();
                }
                zipOutputStream.putNextEntry(new ZipEntry(str));
                while (true) {
                    int i11 = bufferedInputStream.read(bArr);
                    if (i11 == -1) {
                        zipOutputStream.flush();
                        zipOutputStream.closeEntry();
                        try {
                            bufferedInputStream.close();
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    zipOutputStream.write(bArr, 0, i11);
                }
            } catch (Exception e11) {
                bufferedInputStream2 = bufferedInputStream;
                throw e11;
            } catch (Throwable th3) {
                th = th3;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception e12) {
        }
    }

    public static void zip(File file, File file2) throws Throwable {
        if (!file.exists()) {
            return;
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file2), 1048576));
        zipFiles(file, zipOutputStream, "");
        zipOutputStream.flush();
        zipOutputStream.close();
    }

    public static void zipFiles(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        if (file.exists()) {
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        zipFiles(file2, zipOutputStream, str + "\\" + file2.getName());
                    }
                    return;
                }
                return;
            }
            zipFile(file, zipOutputStream, str);
        }
    }
}
