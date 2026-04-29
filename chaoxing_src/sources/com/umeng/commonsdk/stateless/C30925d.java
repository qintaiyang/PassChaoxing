package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.android.arouter.utils.C3734b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.zip.Deflater;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.stateless.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30925d {

    /* renamed from: a */
    public static int f119152a;

    /* renamed from: b */
    private static Object f119153b = new Object();

    /* renamed from: a */
    public static boolean m126102a(long j11, long j12) {
        return j11 > j12;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e9 A[EXC_TOP_SPLITTER, PHI: r2 r9
  0x00e9: PHI (r2v4 java.io.FileOutputStream) = (r2v2 java.io.FileOutputStream), (r2v5 java.io.FileOutputStream) binds: [B:39:0x00e7, B:45:0x0112] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r9v6 boolean) = (r9v3 boolean), (r9v7 boolean) binds: [B:39:0x00e7, B:45:0x0112] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115 A[PHI: r2 r9
  0x0115: PHI (r2v3 java.io.FileOutputStream) = (r2v2 java.io.FileOutputStream), (r2v4 java.io.FileOutputStream), (r2v5 java.io.FileOutputStream) binds: [B:39:0x00e7, B:40:0x00e9, B:45:0x0112] A[DONT_GENERATE, DONT_INLINE]
  0x0115: PHI (r9v4 boolean) = (r9v3 boolean), (r9v6 boolean), (r9v7 boolean) binds: [B:39:0x00e7, B:40:0x00e9, B:45:0x0112] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m126109b(Context context, String str, String str2, byte[] bArr) throws IOException {
        boolean z11;
        FileOutputStream fileOutputStream;
        if (context == null) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                synchronized (f119153b) {
                    try {
                        ULog.m126181i("walle", "[stateless] begin write envelope, thread is " + Thread.currentThread());
                        File file = new File(context.getFilesDir() + "/" + C30922a.f119130e);
                        if (!file.isDirectory()) {
                            file.mkdir();
                        }
                        File file2 = new File(file.getPath() + "/" + str);
                        if (!file2.isDirectory()) {
                            file2.mkdir();
                        }
                        File file3 = new File(file2.getPath() + "/" + str2);
                        if (!file3.exists()) {
                            file3.createNewFile();
                        }
                        fileOutputStream = new FileOutputStream(file3);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        fileOutputStream.write(bArr);
                        fileOutputStream.close();
                        try {
                            return true;
                        } catch (Throwable th3) {
                            th = th3;
                            z11 = true;
                            while (true) {
                                try {
                                    try {
                                        throw th;
                                    } catch (IOException e11) {
                                        e = e11;
                                        ULog.m126181i("walle", "[stateless] write envelope, e is " + e.getMessage());
                                        UMCrashManager.reportCrash(context, e);
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (IOException unused) {
                                                return z11;
                                            }
                                        }
                                        return z11;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        ULog.m126181i("walle", "[stateless] write envelope, e is " + th.getMessage());
                                        UMCrashManager.reportCrash(context, th);
                                        if (fileOutputStream2 != null) {
                                        }
                                        return z11;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        fileOutputStream2 = fileOutputStream;
                        z11 = false;
                        while (true) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th7) {
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th7;
            }
        } catch (IOException e12) {
            e = e12;
            z11 = false;
        } catch (Throwable th8) {
            th = th8;
            z11 = false;
        }
    }

    /* renamed from: c */
    public static File[] m126111c(Context context) {
        if (context == null) {
            return null;
        }
        try {
            synchronized (f119153b) {
                try {
                    String str = context.getApplicationContext().getFilesDir() + File.separator + C30922a.f119131f;
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    File file = new File(str);
                    synchronized (f119153b) {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.d.3
                                @Override // java.util.Comparator
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public int compare(File file2, File file3) {
                                    long jLastModified = file2.lastModified() - file3.lastModified();
                                    if (jLastModified > 0) {
                                        return 1;
                                    }
                                    if (jLastModified == 0) {
                                        return 0;
                                    }
                                    return -1;
                                }
                            });
                            return fileArrListFiles;
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(context, th3);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m126103a(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            for (String str : file.list()) {
                if (!m126103a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: d */
    public static String m126112d(String str) {
        int iLastIndexOf;
        int iLastIndexOf2;
        if (!TextUtils.isEmpty(str) && str.indexOf("envelope") < 0 && (iLastIndexOf = str.lastIndexOf("_")) >= 0 && (iLastIndexOf2 = str.lastIndexOf(C3734b.f7400h)) >= 0) {
            return str.substring(iLastIndexOf + 1, iLastIndexOf2);
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0067 A[EXC_TOP_SPLITTER, PHI: r1
  0x0067: PHI (r1v2 java.io.FileOutputStream) = (r1v1 java.io.FileOutputStream), (r1v3 java.io.FileOutputStream) binds: [B:26:0x0065, B:32:0x0070] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m126097a(Context context, String str, String str2, byte[] bArr) {
        if (context == null) {
            return 101;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    synchronized (f119153b) {
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(context.getFilesDir());
                            String str3 = File.separator;
                            sb2.append(str3);
                            sb2.append(str);
                            File file = new File(sb2.toString());
                            if (!file.isDirectory()) {
                                file.mkdir();
                            }
                            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file.getPath() + str3 + str2));
                            try {
                                fileOutputStream2.write(bArr);
                                fileOutputStream2.close();
                                return 0;
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (IOException e11) {
                    UMCrashManager.reportCrash(context, e11);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused) {
                        }
                    }
                    return 101;
                }
            } catch (Throwable th4) {
                UMCrashManager.reportCrash(context, th4);
                if (fileOutputStream != null) {
                }
                return 101;
            }
        } catch (Throwable th5) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
            }
            throw th5;
        }
    }

    /* renamed from: c */
    public static String m126110c(String str) {
        try {
            return new String(Base64.decode(str, 0));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static byte[] m126104a(String str) throws IOException {
        Throwable th2;
        IOException iOException;
        FileChannel channel;
        byte[] bArr;
        synchronized (f119153b) {
            FileChannel fileChannel = null;
            try {
                try {
                    channel = new RandomAccessFile(str, "r").getChannel();
                } catch (IOException e11) {
                    iOException = e11;
                }
            } catch (Throwable th3) {
                th2 = th3;
            }
            try {
                MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size()).load();
                bArr = new byte[(int) channel.size()];
                if (mappedByteBufferLoad.remaining() > 0) {
                    mappedByteBufferLoad.get(bArr, 0, mappedByteBufferLoad.remaining());
                }
                try {
                    channel.close();
                } catch (Throwable unused) {
                }
            } catch (IOException e12) {
                iOException = e12;
                fileChannel = channel;
                ULog.m126181i("walle", "[stateless] write envelope, e is " + iOException.getMessage());
                throw iOException;
            } catch (Throwable th4) {
                th2 = th4;
                fileChannel = channel;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                        throw th2;
                    } catch (Throwable unused2) {
                        throw th2;
                    }
                }
                throw th2;
            }
        }
        return bArr;
    }

    /* renamed from: b */
    public static File m126106b(Context context) {
        if (context == null) {
            return null;
        }
        try {
            synchronized (f119153b) {
                try {
                    String str = context.getApplicationContext().getFilesDir() + File.separator + C30922a.f119131f;
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    File file = new File(str);
                    synchronized (f119153b) {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.d.2
                                @Override // java.util.Comparator
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public int compare(File file2, File file3) {
                                    long jLastModified = file2.lastModified() - file3.lastModified();
                                    if (jLastModified > 0) {
                                        return 1;
                                    }
                                    if (jLastModified == 0) {
                                        return 0;
                                    }
                                    return -1;
                                }
                            });
                            return fileArrListFiles[0];
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(context, th3);
            return null;
        }
    }

    /* renamed from: a */
    public static File m126098a(Context context) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        File file = null;
        try {
            synchronized (f119153b) {
                try {
                    ULog.m126181i("walle", "get last envelope begin, thread is " + Thread.currentThread());
                    if (context != null && context.getApplicationContext() != null) {
                        String str = context.getApplicationContext().getFilesDir() + File.separator + C30922a.f119130e;
                        if (!TextUtils.isEmpty(str)) {
                            File file2 = new File(str);
                            if (file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null && fileArrListFiles.length > 0) {
                                for (File file3 : fileArrListFiles) {
                                    if (file3 != null && file3.isDirectory() && (fileArrListFiles2 = file3.listFiles()) != null && fileArrListFiles2.length > 0) {
                                        Arrays.sort(fileArrListFiles2, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.d.1
                                            @Override // java.util.Comparator
                                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                            public int compare(File file4, File file5) {
                                                long jLastModified = file4.lastModified() - file5.lastModified();
                                                if (jLastModified > 0) {
                                                    return 1;
                                                }
                                                if (jLastModified == 0) {
                                                    return 0;
                                                }
                                                return -1;
                                            }
                                        });
                                        File file4 = fileArrListFiles2[0];
                                        if (file4 != null && (file == null || file.lastModified() > file4.lastModified())) {
                                            file = file4;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ULog.m126181i("walle", "get last envelope end, thread is " + Thread.currentThread());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return file;
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(context, th3);
            return file;
        }
    }

    /* renamed from: b */
    public static String m126108b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b11 : bArr) {
            stringBuffer.append(String.format("%02X", Byte.valueOf(b11)));
        }
        return stringBuffer.toString().toLowerCase(Locale.US);
    }

    /* renamed from: b */
    public static String m126107b(String str) {
        try {
            return Base64.encodeToString(str.getBytes(), 0);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m126099a(Context context, boolean z11) {
        if (context == null) {
            return null;
        }
        try {
            if (z11) {
                return context.getApplicationContext().getFilesDir() + File.separator + C30922a.f119130e;
            }
            return context.getApplicationContext().getFilesDir() + File.separator + C30922a.f119131f;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m126100a(Context context, String str, int i11) {
        try {
            if (str == null) {
                ULog.m126181i("AmapLBS", "[lbs-build] fileDir not exist, thread is " + Thread.currentThread());
                return;
            }
            File file = new File(str);
            if (!file.isDirectory()) {
                ULog.m126181i("AmapLBS", "[lbs-build] fileDir not exist, thread is " + Thread.currentThread());
                return;
            }
            synchronized (f119153b) {
                try {
                    File[] fileArrListFiles = file.listFiles();
                    ULog.m126181i("AmapLBS", "[lbs-build] delete file begin " + fileArrListFiles.length + ", thread is " + Thread.currentThread());
                    if (fileArrListFiles.length >= i11) {
                        ULog.m126181i("AmapLBS", "[lbs-build] file size >= max");
                        ArrayList arrayList = new ArrayList();
                        for (File file2 : fileArrListFiles) {
                            if (file2 != null) {
                                arrayList.add(file2);
                            }
                        }
                        if (arrayList.size() >= i11) {
                            Collections.sort(arrayList, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.d.4
                                @Override // java.util.Comparator
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public int compare(File file3, File file4) {
                                    if (file3 == null || file4 == null || file3.lastModified() >= file4.lastModified()) {
                                        return (file3 == null || file4 == null || file3.lastModified() != file4.lastModified()) ? 1 : 0;
                                    }
                                    return -1;
                                }
                            });
                            if (ULog.DEBUG) {
                                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                                    ULog.m126181i("AmapLBS", "[lbs-build] overrun native file is " + ((File) arrayList.get(i12)).getPath());
                                }
                            }
                            for (int i13 = 0; i13 <= arrayList.size() - i11; i13++) {
                                if (arrayList.get(i13) != null) {
                                    ULog.m126181i("AmapLBS", "[lbs-build] overrun remove file is " + ((File) arrayList.get(i13)).getPath());
                                    try {
                                        ((File) arrayList.get(i13)).delete();
                                        arrayList.remove(i13);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                        }
                    } else {
                        ULog.m126181i("AmapLBS", "[lbs-build] file size < max");
                    }
                    ULog.m126181i("AmapLBS", "[lbs-build] delete file end " + fileArrListFiles.length + ", thread is " + Thread.currentThread());
                } finally {
                }
            }
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(context, th2);
        }
    }

    /* renamed from: a */
    public static void m126101a(Context context, String str, final String str2, int i11) {
        if (str == null) {
            return;
        }
        try {
            File file = new File(str);
            if (file.isDirectory()) {
                synchronized (f119153b) {
                    try {
                        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.umeng.commonsdk.stateless.d.5
                            @Override // java.io.FilenameFilter
                            public boolean accept(File file2, String str3) {
                                return str3.startsWith(str2);
                            }
                        });
                        if (fileArrListFiles != null && fileArrListFiles.length >= i11) {
                            ULog.m126181i("AmapLBS", "[lbs-build] file size >= max");
                            ArrayList arrayList = new ArrayList();
                            for (File file2 : fileArrListFiles) {
                                if (file2 != null) {
                                    arrayList.add(file2);
                                }
                            }
                            if (arrayList.size() >= i11) {
                                Collections.sort(arrayList, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.d.6
                                    @Override // java.util.Comparator
                                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                    public int compare(File file3, File file4) {
                                        if (file3 == null || file4 == null || file3.lastModified() >= file4.lastModified()) {
                                            return (file3 == null || file4 == null || file3.lastModified() != file4.lastModified()) ? 1 : 0;
                                        }
                                        return -1;
                                    }
                                });
                                if (ULog.DEBUG) {
                                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                                        ULog.m126181i("AmapLBS", "[lbs-build] overrun native file is " + ((File) arrayList.get(i12)).getPath());
                                    }
                                }
                                for (int i13 = 0; i13 <= arrayList.size() - i11; i13++) {
                                    if (arrayList.get(i13) != null) {
                                        ULog.m126181i("AmapLBS", "[lbs-build] overrun remove file is " + ((File) arrayList.get(i13)).getPath());
                                        try {
                                            ((File) arrayList.get(i13)).delete();
                                            arrayList.remove(i13);
                                        } catch (Exception unused) {
                                        }
                                    }
                                }
                            }
                        } else {
                            ULog.m126181i("AmapLBS", "[lbs-build] file size < max");
                        }
                        ULog.m126181i("AmapLBS", "[lbs-build] delete file end " + fileArrListFiles.length + ", thread is " + Thread.currentThread());
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(context, th3);
        }
    }

    /* renamed from: a */
    public static byte[] m126105a(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = null;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        f119152a = 0;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            while (!deflater.finished()) {
                try {
                    int iDeflate = deflater.deflate(bArr2);
                    f119152a += iDeflate;
                    byteArrayOutputStream2.write(bArr2, 0, iDeflate);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    throw th;
                }
            }
            deflater.end();
            byteArrayOutputStream2.close();
            return byteArrayOutputStream2.toByteArray();
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
