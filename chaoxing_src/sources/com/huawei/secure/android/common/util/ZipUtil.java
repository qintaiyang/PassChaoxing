package com.huawei.secure.android.common.util;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.liulishuo.okdownload.core.download.C28841g;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ZipUtil {

    /* renamed from: a */
    private static final String f105466a = "ZipUtil";

    /* renamed from: b */
    private static final int f105467b = 104857600;

    /* renamed from: c */
    private static final int f105468c = 100;

    /* renamed from: d */
    private static final int f105469d = 4096;

    /* renamed from: e */
    private static final String f105470e = "..";

    /* renamed from: f */
    private static final String[] f105471f = {"..\\", "../", "./", ".\\.\\", "%00", "..%2F", "..%5C", ".%2F"};

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0192, code lost:
    
        if (r8 != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0194, code lost:
    
        m112869a(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        android.util.Log.e(r9, "zipPath is a invalid path: " + m112874d(r6));
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0107, code lost:
    
        r8 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0109, code lost:
    
        android.util.Log.e(r8, "unzipFileNew: over than top size");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010c, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018f, code lost:
    
        com.huawei.secure.android.common.util.IOUtil.closeSecure((java.io.Closeable) r10);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c5  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.Closeable, java.util.zip.ZipFile] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<File> m112863a(File file, File file2, long j11, boolean z11, boolean z12) throws Throwable {
        String str;
        boolean z13;
        ZipFile zipFileM112894a;
        ZipEntry zipEntryNextElement;
        String name;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        File file3 = file;
        File file4 = file2;
        FileOutputStream fileOutputStream = null;
        if (file3 == null || file4 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String str2 = f105466a;
        boolean z14 = true;
        try {
            if (z12) {
                LogsUtil.m112846i(f105466a, "not a utf8 zip file, use gbk open zip file : " + file3);
                C27891f.m112895a();
                zipFileM112894a = C27890e.m112894a(file3, Charset.forName("GBK"));
            } else {
                zipFileM112894a = new ZipFile(file3);
            }
            ?? r102 = zipFileM112894a;
            try {
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = r102.entries();
                    int i11 = 0;
                    boolean z15 = true;
                    while (true) {
                        try {
                            if (!enumerationEntries.hasMoreElements()) {
                                boolean z16 = z15;
                                break;
                            }
                            try {
                                zipEntryNextElement = enumerationEntries.nextElement();
                                name = zipEntryNextElement.getName();
                            } catch (IllegalArgumentException e11) {
                                str = str2;
                                LogsUtil.m112846i(str, "not a utf8 zip file, IllegalArgumentException : " + e11.getMessage());
                                if (Build.VERSION.SDK_INT >= 24) {
                                    List<File> listM112863a = m112863a(file3, file4, j11, z11, true);
                                    IOUtil.closeSecure((Closeable) r102);
                                    if (!z15) {
                                        m112869a(arrayList);
                                    }
                                    return listM112863a;
                                }
                                LogsUtil.m112840e(str, "File is not a utf8 zip file and Build.VERSION_CODES < 24");
                            }
                            if (!TextUtils.isEmpty(name)) {
                                String strNormalize = Normalizer.normalize(name, Normalizer.Form.NFKC);
                                if (m112877e(strNormalize)) {
                                    break;
                                }
                                File file5 = new File(file4, strNormalize.replaceAll("\\\\", "/"));
                                if (z11 && file5.exists() && file5.isFile()) {
                                    m112876e(file5);
                                }
                                arrayList.add(file5);
                                if (zipEntryNextElement.isDirectory()) {
                                    if (!m112866a(file5)) {
                                        IOUtil.closeSecure((Closeable) r102);
                                        m112869a(arrayList);
                                        return null;
                                    }
                                } else {
                                    if (!m112871b(file5)) {
                                        IOUtil.closeSecure((Closeable) r102);
                                        m112869a(arrayList);
                                        return null;
                                    }
                                    try {
                                        bufferedInputStream = new BufferedInputStream(r102.getInputStream(zipEntryNextElement));
                                        try {
                                            FileOutputStream fileOutputStream2 = new FileOutputStream(file5);
                                            try {
                                                bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                                try {
                                                    byte[] bArr = new byte[1024];
                                                    while (true) {
                                                        int i12 = bufferedInputStream.read(bArr);
                                                        if (i12 == -1) {
                                                            str = str2;
                                                            break;
                                                        }
                                                        i11 += i12;
                                                        String str3 = str2;
                                                        if (i11 > j11) {
                                                            break;
                                                        }
                                                        try {
                                                            bufferedOutputStream.write(bArr, 0, i12);
                                                            str2 = str3;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            fileOutputStream = fileOutputStream2;
                                                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                                                            IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                                                            IOUtil.closeSecure((OutputStream) fileOutputStream);
                                                            throw th;
                                                        }
                                                    }
                                                    try {
                                                        IOUtil.closeSecure((InputStream) bufferedInputStream);
                                                        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                                                        IOUtil.closeSecure((OutputStream) fileOutputStream2);
                                                        str2 = str;
                                                    } catch (IOException e12) {
                                                        e = e12;
                                                        fileOutputStream = r102;
                                                        try {
                                                            Log.e(str, "unzip new IOException : " + e.getMessage());
                                                            IOUtil.closeSecure((Closeable) fileOutputStream);
                                                            m112869a(arrayList);
                                                            return arrayList;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            z13 = false;
                                                            z14 = z13;
                                                            IOUtil.closeSecure((Closeable) fileOutputStream);
                                                            if (!z14) {
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                bufferedOutputStream = null;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            bufferedOutputStream = null;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        bufferedInputStream = null;
                                        bufferedOutputStream = null;
                                    }
                                }
                            }
                            str = str2;
                            file3 = file;
                            file4 = file2;
                            str2 = str;
                        } catch (Throwable th8) {
                            th = th8;
                            fileOutputStream = r102;
                            z13 = z15;
                            z14 = z13;
                            IOUtil.closeSecure((Closeable) fileOutputStream);
                            if (!z14) {
                                m112869a(arrayList);
                            }
                            throw th;
                        }
                    }
                } catch (IOException e13) {
                    e = e13;
                    str = str2;
                }
            } catch (Throwable th9) {
                th = th9;
                fileOutputStream = r102;
                z13 = true;
            }
        } catch (IOException e14) {
            e = e14;
            str = f105466a;
        } catch (Throwable th10) {
            th = th10;
            IOUtil.closeSecure((Closeable) fileOutputStream);
            if (!z14) {
            }
            throw th;
        }
    }

    /* renamed from: b */
    private static boolean m112871b(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m112866a(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            Log.e(f105466a, "createOrExistsFile IOException ");
            return false;
        }
    }

    /* renamed from: c */
    private static File m112872c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m112870b(str);
    }

    /* renamed from: d */
    private static String m112874d(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(File.separator)) == -1) ? str : str.substring(iLastIndexOf + 1);
    }

    /* renamed from: e */
    private static void m112876e(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            m112873c(file);
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                m112873c(file);
                return;
            }
            for (File file2 : fileArrListFiles) {
                m112876e(file2);
            }
            m112873c(file);
        }
    }

    @Deprecated
    public static boolean unZip(String str, String str2, boolean z11) throws SecurityCommonException {
        return unZip(str, str2, C28841g.f108548g, 100, z11);
    }

    public static List<File> unZipNew(String str, String str2, boolean z11) throws SecurityCommonException {
        return unZipNew(str, str2, C28841g.f108548g, 100, z11);
    }

    /* renamed from: c */
    private static void m112873c(File file) {
        if (file == null || file.delete()) {
            return;
        }
        LogsUtil.m112840e(f105466a, "delete file error");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0070, code lost:
    
        android.util.Log.e(com.huawei.secure.android.common.util.ZipUtil.f105466a, "zipPath is a invalid path: " + m112874d(r13));
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d6, code lost:
    
        android.util.Log.e(com.huawei.secure.android.common.util.ZipUtil.f105466a, "unzip  over than top size");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dc, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0165  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean unZip(String str, String str2, long j11, int i11, boolean z11) throws Throwable {
        ZipInputStream zipInputStream;
        BufferedOutputStream bufferedOutputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream;
        boolean z12;
        FileOutputStream fileOutputStream3;
        String strSubstring = str2;
        int i12 = 0;
        if (!m112868a(str, str2, j11, i11)) {
            return false;
        }
        String str3 = File.separator;
        if (strSubstring.endsWith(str3) && strSubstring.length() > str3.length()) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - str3.length());
        }
        int i13 = 4096;
        byte[] bArr = new byte[4096];
        ArrayList arrayList = new ArrayList();
        FileInputStream fileInputStream2 = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                zipInputStream = new ZipInputStream(new BufferedInputStream(fileInputStream));
                fileOutputStream2 = null;
                boolean z13 = true;
                int i14 = 0;
                while (true) {
                    try {
                        try {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            if (nextEntry == null) {
                                break;
                            }
                            String strReplaceAll = nextEntry.getName().replaceAll("\\\\", "/");
                            File file = new File(strSubstring, strReplaceAll);
                            String strNormalize = Normalizer.normalize(strReplaceAll, Normalizer.Form.NFKC);
                            if (m112877e(strNormalize)) {
                                break;
                            }
                            if (z11 && file.exists() && file.isFile()) {
                                m112876e(file);
                            }
                            if (nextEntry.isDirectory()) {
                                m112875d(file);
                                arrayList.add(file);
                            } else {
                                File parentFile = file.getParentFile();
                                if (parentFile != null && !parentFile.exists()) {
                                    m112875d(parentFile);
                                }
                                fileOutputStream = new FileOutputStream(file);
                                try {
                                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                                    while (true) {
                                        try {
                                            try {
                                                int i15 = zipInputStream.read(bArr, i12, i13);
                                                if (i15 == -1) {
                                                    break;
                                                }
                                                i14 += i15;
                                                if (i14 > j11) {
                                                    try {
                                                        break;
                                                    } catch (IOException e11) {
                                                        e = e11;
                                                        fileOutputStream3 = fileOutputStream;
                                                        fileOutputStream = fileOutputStream3;
                                                        fileInputStream2 = fileInputStream;
                                                        try {
                                                            LogsUtil.m112840e(f105466a, "Unzip IOException : " + e.getMessage());
                                                            fileInputStream = fileInputStream2;
                                                            bufferedOutputStream2 = bufferedOutputStream;
                                                            fileOutputStream2 = fileOutputStream;
                                                            z12 = false;
                                                            m112864a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                                                            if (!z12) {
                                                            }
                                                            return z12;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            m112864a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                try {
                                                    bufferedOutputStream.write(bArr, 0, i15);
                                                    i13 = 4096;
                                                    i12 = 0;
                                                } catch (IOException e12) {
                                                    e = e12;
                                                    fileOutputStream3 = fileOutputStream;
                                                    fileOutputStream = fileOutputStream3;
                                                    fileInputStream2 = fileInputStream;
                                                    LogsUtil.m112840e(f105466a, "Unzip IOException : " + e.getMessage());
                                                    fileInputStream = fileInputStream2;
                                                    bufferedOutputStream2 = bufferedOutputStream;
                                                    fileOutputStream2 = fileOutputStream;
                                                    z12 = false;
                                                    m112864a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                                                    if (!z12) {
                                                    }
                                                    return z12;
                                                }
                                            } catch (IOException e13) {
                                                e = e13;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            fileInputStream2 = fileInputStream;
                                            m112864a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                                            throw th;
                                        }
                                    }
                                    arrayList.add(file);
                                    bufferedOutputStream.flush();
                                    IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                                    IOUtil.closeSecure((OutputStream) fileOutputStream);
                                    bufferedOutputStream2 = bufferedOutputStream;
                                    fileOutputStream2 = fileOutputStream;
                                } catch (IOException e14) {
                                    e = e14;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    fileInputStream2 = fileInputStream;
                                    LogsUtil.m112840e(f105466a, "Unzip IOException : " + e.getMessage());
                                    fileInputStream = fileInputStream2;
                                    bufferedOutputStream2 = bufferedOutputStream;
                                    fileOutputStream2 = fileOutputStream;
                                    z12 = false;
                                    m112864a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                                    if (!z12) {
                                    }
                                    return z12;
                                } catch (Throwable th4) {
                                    th = th4;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    fileInputStream2 = fileInputStream;
                                    m112864a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                                    throw th;
                                }
                            }
                            try {
                                zipInputStream.closeEntry();
                                i13 = 4096;
                                i12 = 0;
                            } catch (IOException e15) {
                                e = e15;
                                FileOutputStream fileOutputStream4 = fileOutputStream2;
                                bufferedOutputStream = bufferedOutputStream2;
                                fileOutputStream3 = fileOutputStream4;
                                fileOutputStream = fileOutputStream3;
                                fileInputStream2 = fileInputStream;
                                LogsUtil.m112840e(f105466a, "Unzip IOException : " + e.getMessage());
                                fileInputStream = fileInputStream2;
                                bufferedOutputStream2 = bufferedOutputStream;
                                fileOutputStream2 = fileOutputStream;
                                z12 = false;
                                m112864a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                                if (!z12) {
                                }
                                return z12;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            fileOutputStream = fileOutputStream2;
                        }
                    } catch (IOException e16) {
                        e = e16;
                    }
                }
                try {
                    IOUtil.closeSecure((InputStream) zipInputStream);
                    IOUtil.closeSecure((InputStream) fileInputStream);
                    z12 = z13;
                } catch (IOException e17) {
                    e = e17;
                    fileOutputStream = fileOutputStream2;
                    bufferedOutputStream = bufferedOutputStream2;
                    fileInputStream2 = fileInputStream;
                    LogsUtil.m112840e(f105466a, "Unzip IOException : " + e.getMessage());
                    fileInputStream = fileInputStream2;
                    bufferedOutputStream2 = bufferedOutputStream;
                    fileOutputStream2 = fileOutputStream;
                    z12 = false;
                    m112864a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                    if (!z12) {
                    }
                    return z12;
                }
            } catch (IOException e18) {
                e = e18;
                zipInputStream = null;
                bufferedOutputStream = null;
                fileOutputStream = null;
            } catch (Throwable th6) {
                th = th6;
                zipInputStream = null;
                bufferedOutputStream = null;
                fileOutputStream = null;
            }
        } catch (IOException e19) {
            e = e19;
            zipInputStream = null;
            bufferedOutputStream = null;
            fileOutputStream = null;
        } catch (Throwable th7) {
            th = th7;
            zipInputStream = null;
            bufferedOutputStream = null;
            fileOutputStream = null;
        }
        m112864a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
        if (!z12) {
            m112869a(arrayList);
        }
        return z12;
    }

    public static List<File> unZipNew(String str, String str2, long j11, int i11, boolean z11) throws SecurityCommonException {
        if (!m112868a(str, str2, j11, i11)) {
            return null;
        }
        String str3 = File.separator;
        if (str2.endsWith(str3) && str2.length() > str3.length()) {
            str2 = str2.substring(0, str2.length() - str3.length());
        }
        return m112863a(m112872c(str), m112872c(str2), j11, z11, false);
    }

    /* renamed from: d */
    private static void m112875d(File file) {
        if (file == null || file.exists() || file.mkdirs()) {
            return;
        }
        LogsUtil.m112840e(f105466a, "mkdirs error , files exists or IOException.");
    }

    /* renamed from: b */
    private static File m112870b(String str) {
        m112865a(str);
        return new File(str);
    }

    /* renamed from: e */
    private static boolean m112877e(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(f105466a, "isContainInvalidStr: name is null");
            return false;
        }
        if (str.equals(f105470e)) {
            return true;
        }
        for (String str2 : f105471f) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static void m112865a(String str) {
        if (TextUtils.isEmpty(str) || !m112877e(str)) {
            return;
        }
        Log.e(f105466a, "IllegalArgumentException--path is not a standard path");
        throw new IllegalArgumentException("path is not a standard path");
    }

    /* renamed from: a */
    private static boolean m112866a(File file) {
        if (file != null) {
            return file.exists() ? file.isDirectory() : file.mkdirs();
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:37:0x00cf
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @androidx.annotation.RequiresApi(api = 24)
    /* renamed from: a */
    private static boolean m112867a(java.lang.String r19, long r20, int r22, boolean r23) {
        /*
            r1 = r19
            r2 = r20
            r4 = r22
            java.lang.String r5 = "close zipFile IOException "
            java.lang.String r6 = "ZipUtil"
            r7 = 0
            r8 = 0
            if (r23 != 0) goto L1a
            java.util.zip.ZipFile r0 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
        L15:
            r7 = r0
            goto L3e
        L17:
            r0 = move-exception
            goto Ld3
        L1a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            r0.<init>()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            java.lang.String r9 = "not a utf8 zip file, use gbk open zip file : "
            r0.append(r9)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            r0.append(r1)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            com.huawei.secure.android.common.util.LogsUtil.m112846i(r6, r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            com.huawei.secure.android.common.util.C27891f.m112895a()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            java.lang.String r0 = "GBK"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            java.util.zip.ZipFile r0 = com.huawei.secure.android.common.util.C27892g.m112896a(r1, r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            goto L15
        L3e:
            java.util.Enumeration r9 = r7.entries()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            r10 = 1
            r11 = 0
            r0 = 1
            r13 = 0
        L47:
            boolean r14 = r9.hasMoreElements()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            if (r14 == 0) goto Lab
            java.lang.Object r14 = r9.nextElement()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75 java.lang.IllegalArgumentException -> L7e
            java.util.zip.ZipEntry r14 = (java.util.zip.ZipEntry) r14     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75 java.lang.IllegalArgumentException -> L7e
            long r15 = r14.getSize()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            long r11 = r11 + r15
            int r13 = r13 + 1
            java.lang.String r15 = r14.getName()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            boolean r15 = m112877e(r15)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            if (r15 != 0) goto L77
            if (r13 >= r4) goto L77
            int r15 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r15 > 0) goto L77
            long r14 = r14.getSize()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            r16 = -1
            int r18 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r18 != 0) goto L47
            goto L77
        L75:
            r0 = move-exception
            goto Lb0
        L77:
            java.lang.String r0 = "File name is invalid or too many files or too big"
            com.huawei.secure.android.common.util.LogsUtil.m112840e(r6, r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            goto Lac
        L7e:
            r0 = move-exception
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            r14.<init>()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            java.lang.String r15 = "not a utf8 zip file, IllegalArgumentException : "
            r14.append(r15)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            r14.append(r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            java.lang.String r0 = r14.toString()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            com.huawei.secure.android.common.util.LogsUtil.m112846i(r6, r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            r14 = 24
            if (r0 < r14) goto La3
            boolean r8 = m112867a(r1, r2, r4, r10)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            goto Lac
        La3:
            java.lang.String r0 = "File is not a utf8 zip file and Build.VERSION_CODES < 24"
            com.huawei.secure.android.common.util.LogsUtil.m112840e(r6, r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L75
            r0 = 0
            goto L47
        Lab:
            r8 = r0
        Lac:
            r7.close()     // Catch: java.io.IOException -> Lcf
            goto Ld2
        Lb0:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17
            r1.<init>()     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = "not a valid zip file, IOException : "
            r1.append(r2)     // Catch: java.lang.Throwable -> L17
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L17
            r1.append(r0)     // Catch: java.lang.Throwable -> L17
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L17
            com.huawei.secure.android.common.util.LogsUtil.m112840e(r6, r0)     // Catch: java.lang.Throwable -> L17
            if (r7 == 0) goto Ld2
            r7.close()     // Catch: java.io.IOException -> Lcf
            goto Ld2
        Lcf:
            com.huawei.secure.android.common.util.LogsUtil.m112840e(r6, r5)
        Ld2:
            return r8
        Ld3:
            if (r7 == 0) goto Ldc
            r7.close()     // Catch: java.io.IOException -> Ld9
            goto Ldc
        Ld9:
            com.huawei.secure.android.common.util.LogsUtil.m112840e(r6, r5)
        Ldc:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.util.ZipUtil.m112867a(java.lang.String, long, int, boolean):boolean");
    }

    /* renamed from: a */
    private static boolean m112868a(String str, String str2, long j11, int i11) throws SecurityCommonException {
        if (!TextUtils.isEmpty(str) && !m112877e(str)) {
            if (!TextUtils.isEmpty(str2) && !m112877e(str2)) {
                if (m112867a(str, j11, i11, false)) {
                    return true;
                }
                LogsUtil.m112840e(f105466a, "zip file contains valid chars or too many files");
                throw new SecurityCommonException("unsecure zipfile!");
            }
            LogsUtil.m112840e(f105466a, "target directory is not valid");
            return false;
        }
        LogsUtil.m112840e(f105466a, "zip file is not valid");
        return false;
    }

    /* renamed from: a */
    private static boolean m112869a(List<File> list) {
        try {
            Iterator<File> it = list.iterator();
            while (it.hasNext()) {
                m112876e(it.next());
            }
            return true;
        } catch (Exception e11) {
            LogsUtil.m112840e(f105466a, "unzip fail delete file failed" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    private static void m112864a(FileInputStream fileInputStream, BufferedOutputStream bufferedOutputStream, ZipInputStream zipInputStream, FileOutputStream fileOutputStream) throws IOException {
        IOUtil.closeSecure((InputStream) fileInputStream);
        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
        IOUtil.closeSecure((InputStream) zipInputStream);
        IOUtil.closeSecure((OutputStream) fileOutputStream);
    }
}
