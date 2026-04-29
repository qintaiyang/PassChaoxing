package com.chaoxing.mobile.util;

import com.chaoxing.android.log.C6335d;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p637hx.C33715o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22801w0 {
    /* renamed from: b */
    public static int m91535b(File zipFile, String folderPath) throws IOException {
        try {
            ZipFile zipFile2 = new ZipFile(zipFile);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
            byte[] bArr = new byte[102400];
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (zipEntryNextElement.isDirectory()) {
                    String name = zipEntryNextElement.getName();
                    if (name != null && !name.contains("../")) {
                        C6335d.m22919d().mo22905d("upZipFile", "ze.getName() = " + name);
                        String str = new String((folderPath + name).getBytes("8859_1"), C33715o.f129071g);
                        C6335d.m22919d().mo22905d("upZipFile", "str = " + str);
                        new File(str).mkdir();
                    }
                } else {
                    C6335d.m22919d().mo22905d("upZipFile", "ze.getName() = " + zipEntryNextElement.getName());
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(m91534a(folderPath, zipEntryNextElement.getName())));
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile2.getInputStream(zipEntryNextElement));
                    while (true) {
                        int i11 = bufferedInputStream.read(bArr, 0, 102400);
                        if (i11 == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i11);
                    }
                    bufferedInputStream.close();
                    bufferedOutputStream.close();
                }
            }
            zipFile2.close();
            C6335d.m22919d().mo22905d("upZipFile", "finishssssssssssssssssssss");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return 0;
    }

    /* renamed from: a */
    public static File m91534a(String baseDir, String absFileName) {
        String str;
        UnsupportedEncodingException e11;
        String[] strArrSplit = absFileName.split("/");
        File file = new File(baseDir);
        int i11 = 0;
        if (strArrSplit.length == 1) {
            return new File(file, strArrSplit[0]);
        }
        if (strArrSplit.length <= 1) {
            return file;
        }
        while (i11 < strArrSplit.length - 1) {
            String str2 = strArrSplit[i11];
            try {
                str2 = new String(str2.getBytes("8859_1"), C33715o.f129071g);
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
            }
            i11++;
            file = new File(file, str2);
        }
        C6335d.m22919d().mo22905d("upZipFile", "1ret = " + file);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str3 = strArrSplit[strArrSplit.length - 1];
        try {
            str = new String(str3.getBytes("8859_1"), C33715o.f129071g);
            try {
                C6335d.m22919d().mo22905d("upZipFile", "substr = " + str);
            } catch (UnsupportedEncodingException e13) {
                e11 = e13;
                e11.printStackTrace();
                File file2 = new File(file, str);
                C6335d.m22919d().mo22905d("upZipFile", "2ret = " + file2);
                return file2;
            }
        } catch (UnsupportedEncodingException e14) {
            str = str3;
            e11 = e14;
        }
        File file22 = new File(file, str);
        C6335d.m22919d().mo22905d("upZipFile", "2ret = " + file22);
        return file22;
    }
}
