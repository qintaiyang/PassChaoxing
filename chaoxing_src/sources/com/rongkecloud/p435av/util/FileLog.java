package com.rongkecloud.p435av.util;

import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.channels.FileLock;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FileLog {
    private static final String LOGFILE_PREFIX = "";
    private static final int LOG_EXPIRED_TIME = 10;
    private static final String TAG = "FileLog";
    private static int flushCount;
    private static String lastFileName;
    private static String lastFilePath;
    private static ThreadLocal<DateFormat> mFileNameFormatter = new ThreadLocal<DateFormat>() { // from class: com.rongkecloud.av.util.FileLog.1
        @Override // java.lang.ThreadLocal
        public DateFormat initialValue() {
            return new SimpleDateFormat(C37317b.f137893b, Locale.US);
        }
    };
    private static boolean mIntialized;
    private static FileOutputStream mSystemLog;

    private static void close() throws IOException {
        mIntialized = false;
        FileOutputStream fileOutputStream = mSystemLog;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
        }
        mSystemLog = null;
    }

    public static synchronized void log(String str, String str2, String str3, String str4, boolean z11) {
        try {
            log(z11 ? String.format(Locale.US, "LOGANALYSE %s %d %s %s %s %s\n", str, Long.valueOf(System.currentTimeMillis()), str2, str3, str4, "succ") : String.format(Locale.US, "LOGANALYSE %s %d %s %s %s %s\n", str, Long.valueOf(System.currentTimeMillis()), str2, str3, str4, "fail"));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void intialize() throws IOException {
        Locale locale = Locale.US;
        File file = new File(String.format(locale, "%s/rkvelog/", getSDCardPath()));
        if (file.exists() || file.mkdirs()) {
            String str = mFileNameFormatter.get().format(Long.valueOf(System.currentTimeMillis()));
            File file2 = new File(String.format(locale, "%s/%s%s.log", file.getAbsolutePath(), "", str));
            String str2 = TAG;
            Log.i(str2, "log file path = " + file2.getAbsolutePath());
            if (file2.exists() || file2.createNewFile()) {
                lastFilePath = file2.getAbsolutePath();
                lastFileName = str;
                mSystemLog = new FileOutputStream(file2, true);
                mIntialized = true;
                Log.i(str2, "init sucess");
            }
        }
    }

    private static String getSDCardPath() {
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    public static void log(String str, String str2, String str3, String str4) throws IOException {
        log(String.format(Locale.US, "LOGANALYSE %s %d %s %s %s\n", str, Long.valueOf(System.currentTimeMillis()), str2, str3, str4));
    }

    private static void log(String str) throws IOException {
        try {
            log(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    private static void log(byte[] bArr) throws IOException {
        if (!mIntialized) {
            try {
                intialize();
            } catch (Exception unused) {
            }
        }
        FileOutputStream fileOutputStream = mSystemLog;
        if (fileOutputStream == null) {
            mIntialized = false;
            return;
        }
        if (lastFileName.equals(mFileNameFormatter.get().format(Long.valueOf(System.currentTimeMillis()))) && new File(lastFilePath).exists()) {
            FileLock fileLockLock = null;
            try {
                try {
                    flushCount++;
                    fileLockLock = fileOutputStream.getChannel().lock();
                    fileOutputStream.write(bArr);
                    if (flushCount % 5 == 0) {
                        flushCount = 0;
                        fileOutputStream.flush();
                    }
                    if (fileLockLock == null) {
                        return;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    close();
                    if (fileLockLock == null) {
                        return;
                    }
                }
                try {
                    fileLockLock.release();
                    return;
                } catch (IOException unused2) {
                    return;
                }
            } catch (Throwable th2) {
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (IOException unused3) {
                    }
                }
                throw th2;
            }
        }
        close();
        log(bArr);
    }
}
