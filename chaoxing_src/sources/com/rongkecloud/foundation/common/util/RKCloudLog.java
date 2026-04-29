package com.rongkecloud.foundation.common.util;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.rongkecloud.sdkbase.interfaces.RKCloudLogCallBack;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.net.UnknownHostException;
import java.nio.channels.FileLock;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudLog {
    private static Context CONTEXT = null;
    private static boolean IS_DEBUG = true;
    private static final String LOGFILE_PREFIX = "";
    private static final int LOG_EXPIRED_TIME = 10;
    private static final String TAG = "RKCloudLog";
    private static int flushCount;
    private static String lastFileName;
    private static String lastFilePath;
    private static volatile boolean mIntialized;
    private static RKCloudLogCallBack mLogCallBack;
    private static FileOutputStream mSystemLog;
    private static ThreadLocal<DateFormat> mFormatter = new ThreadLocal<DateFormat>() { // from class: com.rongkecloud.foundation.common.util.RKCloudLog.1
        @Override // java.lang.ThreadLocal
        public DateFormat initialValue() {
            return new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);
        }
    };
    private static ThreadLocal<DateFormat> mFileNameFormatter = new ThreadLocal<DateFormat>() { // from class: com.rongkecloud.foundation.common.util.RKCloudLog.2
        @Override // java.lang.ThreadLocal
        public DateFormat initialValue() {
            return new SimpleDateFormat(C37317b.f137893b, Locale.US);
        }
    };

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

    /* renamed from: e */
    public static void m121525e(String str, String str2) {
        if (IS_DEBUG) {
            String str3 = __ML__() + " : " + str2;
            log(str, str3);
            Log.e(str, str3);
            RKCloudLogCallBack rKCloudLogCallBack = mLogCallBack;
            if (rKCloudLogCallBack != null) {
                rKCloudLogCallBack.onLog(6, str, str3);
            }
        }
    }

    public static void log(int i11, String str, String str2) {
        log(i11, str, str2, null);
    }

    /* renamed from: w */
    public static void m121529w(String str, String str2) {
        if (IS_DEBUG) {
            String str3 = __ML__() + " : " + str2;
            log(str, str3);
            Log.w(str, str3);
            RKCloudLogCallBack rKCloudLogCallBack = mLogCallBack;
            if (rKCloudLogCallBack != null) {
                rKCloudLogCallBack.onLog(5, str, str3);
            }
        }
    }

    private static String __ML__() {
        return Thread.currentThread().getStackTrace()[4].getMethodName() + "[" + Thread.currentThread().getStackTrace()[4].getLineNumber() + "]";
    }

    /* renamed from: d */
    public static void m121524d(String str, String str2) {
        if (IS_DEBUG) {
            String str3 = __ML__() + " : " + str2;
            log(str, str3);
            Log.d(str, str3);
            RKCloudLogCallBack rKCloudLogCallBack = mLogCallBack;
            if (rKCloudLogCallBack != null) {
                rKCloudLogCallBack.onLog(3, str, str3);
            }
        }
    }

    public static String getStackTraceString(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    /* renamed from: i */
    public static void m121527i(String str, String str2) {
        if (IS_DEBUG) {
            String str3 = __ML__() + " : " + str2;
            log(str, str3);
            Log.i(str, str3);
            RKCloudLogCallBack rKCloudLogCallBack = mLogCallBack;
            if (rKCloudLogCallBack != null) {
                rKCloudLogCallBack.onLog(4, str, str3);
            }
        }
    }

    private static void intialize() throws IOException {
        File externalFilesDir = CONTEXT.getExternalFilesDir("log");
        if (IS_DEBUG) {
            Log.i(TAG, "log dir path = " + externalFilesDir.getAbsolutePath());
        }
        if (externalFilesDir.exists()) {
            deleteOlderLogFile(externalFilesDir);
        } else if (!externalFilesDir.mkdirs()) {
            return;
        }
        String str = mFileNameFormatter.get().format(Long.valueOf(System.currentTimeMillis()));
        File file = new File(String.format(Locale.US, "%s/%s%s.log", externalFilesDir.getAbsolutePath(), "", str));
        if (IS_DEBUG) {
            Log.i(TAG, "log file path = " + file.getAbsolutePath());
        }
        if (file.exists() || file.createNewFile()) {
            lastFilePath = file.getAbsolutePath();
            lastFileName = str;
            mSystemLog = new FileOutputStream(file, true);
            mIntialized = true;
            if (IS_DEBUG) {
                Log.i(TAG, "init sucess");
            }
        }
    }

    public static void log(int i11, String str, String str2, Throwable th2) {
        if (th2 != null) {
            str2 = str2 + getStackTraceString(th2);
        }
        log(String.format("[%s] (%s): %s\n", mFormatter.get().format(new Date()), str, str2));
        if (i11 != 2) {
            if (i11 != 3) {
                if (i11 != 4) {
                    if (i11 != 5) {
                        if (i11 != 6) {
                            if (IS_DEBUG) {
                                if (th2 == null) {
                                    Log.d(str, str2);
                                } else {
                                    Log.d(str, str2, th2);
                                }
                            }
                        } else if (IS_DEBUG) {
                            if (th2 == null) {
                                Log.e(str, str2);
                            } else {
                                Log.e(str, str2, th2);
                            }
                        }
                    } else if (IS_DEBUG) {
                        if (th2 == null) {
                            Log.w(str, str2);
                        } else {
                            Log.w(str, str2, th2);
                        }
                    }
                } else if (IS_DEBUG) {
                    if (th2 == null) {
                        Log.i(str, str2);
                    } else {
                        Log.i(str, str2, th2);
                    }
                }
            } else if (IS_DEBUG) {
                if (th2 == null) {
                    Log.d(str, str2);
                } else {
                    Log.d(str, str2, th2);
                }
            }
        } else if (IS_DEBUG) {
            if (th2 == null) {
                Log.v(str, str2);
            } else {
                Log.v(str, str2, th2);
            }
        }
        RKCloudLogCallBack rKCloudLogCallBack = mLogCallBack;
        if (rKCloudLogCallBack != null) {
            rKCloudLogCallBack.onLog(i11, str, str2);
        }
    }

    public static void setContext(Context context) {
        CONTEXT = context;
    }

    public static void setDebug(boolean z11) {
        IS_DEBUG = z11;
    }

    public static void setRKCloudLogCallBack(RKCloudLogCallBack rKCloudLogCallBack) {
        mLogCallBack = rKCloudLogCallBack;
    }

    /* renamed from: v */
    public static void m121528v(String str, String str2) {
        if (IS_DEBUG) {
            String str3 = __ML__() + " : " + str2;
            log(str, str3);
            Log.v(str, str3);
            RKCloudLogCallBack rKCloudLogCallBack = mLogCallBack;
            if (rKCloudLogCallBack != null) {
                rKCloudLogCallBack.onLog(2, str, str3);
            }
        }
    }

    private static void deleteOlderLogFile(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, -10);
            String str = String.format("%s%s.log", "", new SimpleDateFormat(C37317b.f137893b, Locale.US).format(calendar.getTime()));
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.getName().compareToIgnoreCase(str) <= 0) {
                    file2.delete();
                }
            }
        }
    }

    private static String getSDCardPath() {
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    /* renamed from: e */
    public static void m121526e(String str, String str2, Throwable th2) {
        if (IS_DEBUG) {
            String str3 = __ML__() + " : " + str2;
            log(str, __ML__() + " : " + str3 + '\n' + getStackTraceString(th2));
            Log.e(str, str3, th2);
            RKCloudLogCallBack rKCloudLogCallBack = mLogCallBack;
            if (rKCloudLogCallBack != null) {
                rKCloudLogCallBack.onLog(5, str, str3);
            }
        }
    }

    /* renamed from: w */
    public static void m121530w(String str, String str2, Throwable th2) {
        if (IS_DEBUG) {
            String str3 = __ML__() + " : " + str2;
            log(str, __ML__() + " : " + str3 + '\n' + getStackTraceString(th2));
            Log.w(str, str3, th2);
            RKCloudLogCallBack rKCloudLogCallBack = mLogCallBack;
            if (rKCloudLogCallBack != null) {
                rKCloudLogCallBack.onLog(5, str, str3);
            }
        }
    }

    public static void log(String str, String str2) {
        log(String.format("[%s] (%s): %s\n", mFormatter.get().format(new Date()), str, str2));
    }

    private static void log(String str) {
        try {
            log(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    private static synchronized void log(byte[] bArr) {
        if (IS_DEBUG && CONTEXT != null) {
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
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        close();
                        if (fileLockLock != null) {
                        }
                    }
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused2) {
                        }
                    }
                    return;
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
}
