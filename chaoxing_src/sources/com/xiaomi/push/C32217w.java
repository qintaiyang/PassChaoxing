package com.xiaomi.push;

import android.text.TextUtils;
import com.chaoxing.router.reader.bean.BookFormat;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.util.Date;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32217w {

    /* renamed from: a */
    public static final String[] f124256a = {"jpg", "png", "bmp", "gif", "webp"};

    /* renamed from: a */
    public static void m131250a(File file, File file2) throws Throwable {
        ZipOutputStream zipOutputStream;
        ZipOutputStream zipOutputStream2 = null;
        try {
            try {
                zipOutputStream = new ZipOutputStream(new FileOutputStream(file, false));
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                m131252a(zipOutputStream, file2, null, null);
                m131249a(zipOutputStream);
            } catch (FileNotFoundException unused) {
                zipOutputStream2 = zipOutputStream;
                m131249a(zipOutputStream2);
            } catch (IOException e11) {
                e = e11;
                zipOutputStream2 = zipOutputStream;
                AbstractC31818b.m128227a("zip file failure + " + e.getMessage());
                m131249a(zipOutputStream2);
            } catch (Throwable th3) {
                th = th3;
                zipOutputStream2 = zipOutputStream;
                m131249a(zipOutputStream2);
                throw th;
            }
        } catch (FileNotFoundException unused2) {
            m131249a(zipOutputStream2);
        } catch (IOException e12) {
            e = e12;
        }
    }

    /* renamed from: b */
    public static void m131256b(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        if (file.getAbsolutePath().equals(file2.getAbsolutePath())) {
            return;
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 >= 0) {
                    fileOutputStream.write(bArr, 0, i11);
                } else {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static void m131252a(ZipOutputStream zipOutputStream, File file, String str, FileFilter fileFilter) throws Throwable {
        File[] fileArrListFiles;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                if (file.isDirectory()) {
                    if (fileFilter != null) {
                        fileArrListFiles = file.listFiles(fileFilter);
                    } else {
                        fileArrListFiles = file.listFiles();
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    String str3 = File.separator;
                    sb2.append(str3);
                    zipOutputStream.putNextEntry(new ZipEntry(sb2.toString()));
                    if (!TextUtils.isEmpty(str)) {
                        str2 = str + str3;
                    }
                    for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                        m131252a(zipOutputStream, fileArrListFiles[i11], str2 + fileArrListFiles[i11].getName(), null);
                    }
                    File[] fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.xiaomi.push.w.1
                        @Override // java.io.FileFilter
                        public boolean accept(File file2) {
                            return file2.isDirectory();
                        }
                    });
                    if (fileArrListFiles2 != null) {
                        for (File file2 : fileArrListFiles2) {
                            m131252a(zipOutputStream, file2, str2 + File.separator + file2.getName(), fileFilter);
                        }
                    }
                } else {
                    if (!TextUtils.isEmpty(str)) {
                        zipOutputStream.putNextEntry(new ZipEntry(str));
                    } else {
                        zipOutputStream.putNextEntry(new ZipEntry(String.valueOf(new Date().getTime()) + BookFormat.FORMAT_TXT));
                    }
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i12 = fileInputStream2.read(bArr);
                            if (i12 == -1) {
                                break;
                            } else {
                                zipOutputStream.write(bArr, 0, i12);
                            }
                        }
                        fileInputStream = fileInputStream2;
                    } catch (IOException e11) {
                        e = e11;
                        fileInputStream = fileInputStream2;
                        AbstractC31818b.m128241d("zipFiction failed with exception:" + e.toString());
                        m131249a((Closeable) fileInputStream);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        m131249a((Closeable) fileInputStream);
                        throw th;
                    }
                }
                m131249a((Closeable) fileInputStream);
            } catch (IOException e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static void m131249a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static String m131248a(File file) throws Throwable {
        InputStreamReader inputStreamReader;
        StringWriter stringWriter = new StringWriter();
        InputStreamReader inputStreamReader2 = null;
        try {
            inputStreamReader = new InputStreamReader(new BufferedInputStream(new FileInputStream(file)));
            try {
                try {
                    char[] cArr = new char[2048];
                    while (true) {
                        int i11 = inputStreamReader.read(cArr);
                        if (i11 != -1) {
                            stringWriter.write(cArr, 0, i11);
                        } else {
                            String string = stringWriter.toString();
                            m131249a(inputStreamReader);
                            m131249a(stringWriter);
                            return string;
                        }
                    }
                } catch (IOException e11) {
                    e = e11;
                    AbstractC31818b.m128239c("read file :" + file.getAbsolutePath() + " failure :" + e.getMessage());
                    m131249a(inputStreamReader);
                    m131249a(stringWriter);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader2 = inputStreamReader;
                m131249a(inputStreamReader2);
                m131249a(stringWriter);
                throw th;
            }
        } catch (IOException e12) {
            e = e12;
            inputStreamReader = null;
        } catch (Throwable th3) {
            th = th3;
            m131249a(inputStreamReader2);
            m131249a(stringWriter);
            throw th;
        }
    }

    /* renamed from: a */
    public static void m131251a(File file, String str) throws Throwable {
        BufferedWriter bufferedWriter;
        if (!file.exists()) {
            AbstractC31818b.m128239c("mkdir " + file.getAbsolutePath());
            file.getParentFile().mkdirs();
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            e = e11;
        }
        try {
            bufferedWriter.write(str);
            m131249a(bufferedWriter);
        } catch (IOException e12) {
            e = e12;
            bufferedWriter2 = bufferedWriter;
            AbstractC31818b.m128239c("write file :" + file.getAbsolutePath() + " failure :" + e.getMessage());
            m131249a(bufferedWriter2);
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            m131249a(bufferedWriter2);
            throw th;
        }
    }

    /* renamed from: a */
    public static byte[] m131254a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                try {
                    int i11 = inputStream.read(bArr, 0, 8192);
                    if (i11 > 0) {
                        byteArrayOutputStream.write(bArr, 0, i11);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        m131249a((Closeable) inputStream);
                        m131249a(byteArrayOutputStream);
                        return byteArray;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    m131249a((Closeable) inputStream);
                    m131249a(byteArrayOutputStream);
                    return null;
                }
            } catch (Throwable th2) {
                m131249a((Closeable) inputStream);
                m131249a(byteArrayOutputStream);
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static boolean m131253a(File file) {
        try {
            if (file.isDirectory()) {
                return false;
            }
            if (file.exists()) {
                return true;
            }
            File parentFile = file.getParentFile();
            if (parentFile.exists() || parentFile.mkdirs()) {
                return file.createNewFile();
            }
            return false;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static byte[] m131255a(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.finish();
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Exception unused) {
            return bArr;
        }
    }
}
