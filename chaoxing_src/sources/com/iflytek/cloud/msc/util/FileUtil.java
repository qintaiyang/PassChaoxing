package com.iflytek.cloud.msc.util;

import android.content.Context;
import android.os.Environment;
import android.os.MemoryFile;
import android.text.TextUtils;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import x743x.C41326c;
import z102z.C41837j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FileUtil {

    /* renamed from: a */
    private static String f106048a = "";

    public static void copyAssetsFile(Context context, String str, String str2) throws Throwable {
        Throwable th2;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                makeDir(str2);
                FileOutputStream fileOutputStream2 = new FileOutputStream(str2, false);
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i11 = inputStreamOpen.read(bArr);
                        if (i11 <= 0) {
                            inputStreamOpen.close();
                            fileOutputStream2.close();
                            return;
                        }
                        fileOutputStream2.write(bArr, 0, i11);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    fileOutputStream = fileOutputStream2;
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    if (fileOutputStream == null) {
                        throw th2;
                    }
                    fileOutputStream.close();
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th2 = th5;
            inputStreamOpen = null;
        }
    }

    public static byte[] readFile(String str) throws Throwable {
        Throwable th2;
        FileInputStream fileInputStream;
        byte[] bArr;
        IOException e11;
        FileInputStream fileInputStream2 = null;
        byte[] bArr2 = null;
        fileInputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    return null;
                }
                fileInputStream = new FileInputStream(file);
                try {
                    bArr2 = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr2);
                    try {
                        fileInputStream.close();
                        return bArr2;
                    } catch (IOException e12) {
                        e11 = e12;
                        DebugLog.LogE(e11);
                        return bArr2;
                    }
                } catch (Exception e13) {
                    e = e13;
                    byte[] bArr3 = bArr2;
                    fileInputStream2 = fileInputStream;
                    bArr = bArr3;
                    DebugLog.LogE(e);
                    if (fileInputStream2 == null) {
                        return bArr;
                    }
                    try {
                        fileInputStream2.close();
                        return bArr;
                    } catch (IOException e14) {
                        bArr2 = bArr;
                        e11 = e14;
                        DebugLog.LogE(e11);
                        return bArr2;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e15) {
                            DebugLog.LogE(e15);
                        }
                    }
                    throw th2;
                }
            } catch (Exception e16) {
                e = e16;
                bArr = null;
            }
        } catch (Throwable th4) {
            FileInputStream fileInputStream3 = fileInputStream2;
            th2 = th4;
            fileInputStream = fileInputStream3;
        }
    }

    public static byte[] readFileFromAssets(Context context, String str) throws Throwable {
        byte[] bArr;
        IOException e11;
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        byte[] bArr2 = null;
        inputStream = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open(str);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e12) {
            e = e12;
            bArr = null;
        }
        try {
            bArr2 = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr2);
            try {
                inputStreamOpen.close();
                return bArr2;
            } catch (IOException e13) {
                e11 = e13;
                DebugLog.LogE(e11);
                return bArr2;
            }
        } catch (Exception e14) {
            e = e14;
            byte[] bArr3 = bArr2;
            inputStream = inputStreamOpen;
            bArr = bArr3;
            DebugLog.LogE(e);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e15) {
                    bArr2 = bArr;
                    e11 = e15;
                    DebugLog.LogE(e11);
                    return bArr2;
                }
            }
            return bArr;
        } catch (Throwable th3) {
            th = th3;
            inputStream = inputStreamOpen;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e16) {
                    DebugLog.LogE(e16);
                }
            }
            throw th;
        }
    }

    public static boolean saveFile(MemoryFile memoryFile, long j11, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (memoryFile == null || TextUtils.isEmpty(str)) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    deleteFile(str);
                    makeDir(str);
                    fileOutputStream = new FileOutputStream(str);
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
        } catch (Exception unused) {
        }
        try {
            byte[] bArr = new byte[65536];
            int i11 = 0;
            while (true) {
                long j12 = i11;
                if (j12 >= j11) {
                    fileOutputStream.close();
                    return true;
                }
                long j13 = j11 - j12;
                if (j13 > 65536) {
                    j13 = 65536;
                }
                int i12 = (int) j13;
                memoryFile.readBytes(bArr, i11, 0, i12);
                fileOutputStream.write(bArr, 0, i12);
                i11 += i12;
            }
        } catch (Exception e12) {
            e = e12;
            fileOutputStream2 = fileOutputStream;
            DebugLog.LogE(e);
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    public static boolean checkFileMD5(String str, String str2) {
        if (str.equals(C41837j.m169205a(new File(str2)))) {
            return true;
        }
        deleteFile(str2);
        return false;
    }

    public static void deleteFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static String getUserPath(Context context) {
        if (!TextUtils.isEmpty(f106048a)) {
            return f106048a;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath + "/";
        }
        String str = absolutePath + "msclib/";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        f106048a = str;
        return str;
    }

    public static boolean pcm2Wav(String str, int i11) {
        try {
            C41326c c41326c = new C41326c(new File(str), i11);
            c41326c.m167252g();
            c41326c.m167246a();
            return true;
        } catch (IOException e11) {
            DebugLog.LogE(e11);
            return false;
        }
    }

    public static boolean formatPcm(String str, String str2, int i11) {
        if (TextUtils.isEmpty(str) || "pcm".equals(str)) {
            return true;
        }
        if ("wav".equals(str)) {
            return pcm2Wav(str2, i11);
        }
        DebugLog.LogE("format not supported");
        return false;
    }

    public static String getResFilePath(Context context, String str) {
        String absolutePath;
        if (TextUtils.isEmpty(str)) {
            str = System.currentTimeMillis() + "";
        }
        if ("mounted".equals(Environment.getExternalStorageState())) {
            absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        } else {
            absolutePath = context.getFilesDir().getAbsolutePath();
        }
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath + "/";
        }
        String str2 = (absolutePath + "msc/") + "res/";
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str3 = str2 + str;
        if (!str3.endsWith(".jet")) {
            return str3 + ".jet";
        }
        return str3;
    }

    public static void makeDir(String str) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!str.endsWith("/")) {
                file = file.getParentFile();
            }
            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003f A[Catch: Exception -> 0x0042, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0042, blocks: (B:22:0x0034, B:28:0x003f), top: B:41:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean saveFile(byte[] bArr, String str, boolean z11, int i11) throws Throwable {
        Throwable th2;
        RandomAccessFile randomAccessFile;
        Exception e11;
        RandomAccessFile randomAccessFile2 = null;
        try {
            if (!z11) {
                try {
                    try {
                        deleteFile(str);
                    } catch (Exception e12) {
                        e11 = e12;
                        DebugLog.LogE(e11);
                        bArr = 0;
                        bArr = 0;
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                        }
                        return bArr;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th2;
                }
            }
            makeDir(str);
            randomAccessFile = new RandomAccessFile(str, "rw");
        } catch (Exception unused2) {
        }
        try {
            if (!z11) {
                randomAccessFile.setLength(0L);
            } else if (i11 < 0) {
                randomAccessFile.seek(randomAccessFile.length());
            } else {
                randomAccessFile.seek(i11);
            }
            randomAccessFile.write(bArr);
            randomAccessFile.close();
            return true;
        } catch (Exception e13) {
            e11 = e13;
            randomAccessFile2 = randomAccessFile;
            DebugLog.LogE(e11);
            bArr = 0;
            bArr = 0;
            if (randomAccessFile2 != null) {
            }
            return bArr;
        } catch (Throwable th4) {
            th2 = th4;
            if (randomAccessFile != null) {
            }
            throw th2;
        }
    }

    public static boolean saveFile(ConcurrentLinkedQueue<byte[]> concurrentLinkedQueue, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                makeDir(str);
                fileOutputStream = new FileOutputStream(str);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = fileOutputStream2;
        }
        try {
            Iterator<byte[]> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                fileOutputStream.write(it.next());
            }
            fileOutputStream.close();
            return true;
        } catch (Exception e12) {
            e = e12;
            fileOutputStream2 = fileOutputStream;
            DebugLog.LogE(e);
            if (fileOutputStream2 == null) {
                return false;
            }
            try {
                fileOutputStream2.close();
                return false;
            } catch (Exception e13) {
                DebugLog.LogE(e13);
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Exception e14) {
                    DebugLog.LogE(e14);
                }
            }
            throw th;
        }
    }
}
