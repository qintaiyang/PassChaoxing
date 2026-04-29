package com.tencent.cloud.stream.tts.core.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AAILogger {
    private static File logFile;

    @SuppressLint({"SimpleDateFormat"})
    private static DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss.SSS");
    private static final ExecutorService mExecutorService = Executors.newSingleThreadExecutor();
    private static boolean enableDebug = true;
    private static boolean enableInfo = true;
    private static boolean enableWarn = true;
    private static boolean enableError = true;
    private static LoggerListener listener = null;
    private static boolean needLogFile = false;

    public static void disableDebug() {
        enableDebug = false;
    }

    public static void disableError() {
        enableError = false;
    }

    public static void disableInfo() {
        enableInfo = false;
    }

    public static void disableWarn() {
        enableWarn = false;
    }

    public static void enableDebug() {
        enableDebug = true;
        enableInfo = true;
        enableWarn = true;
        enableError = true;
    }

    public static void enableError() {
        enableError = true;
    }

    public static void enableInfo() {
        enableInfo = true;
        enableWarn = true;
        enableError = true;
    }

    public static void enableWarn() {
        enableWarn = true;
        enableError = true;
    }

    /* renamed from: d */
    public static void m122759d(String TAG, String message) {
        save2File(TAG, message, "[DEBUG]");
        if (enableDebug && enableInfo && enableWarn && enableError) {
            Log.d(TAG, message);
            logOutput(TAG, message);
        }
    }

    /* renamed from: e */
    public static void m122760e(String TAG, String message) {
        save2File(TAG, message, "[ERROR]");
        if (enableError) {
            Log.e(TAG, message);
            logOutput(TAG, message);
        }
    }

    private static File getLogFile(String localLogPath) {
        File file = new File(localLogPath);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        File file2 = new File(file.getPath() + File.separator + (dateFormat.format(new Date()) + ".log"));
        if (!file2.exists()) {
            try {
                if (!file2.createNewFile()) {
                    m122760e(AAILogger.class.getSimpleName(), "create log file failed");
                    return file2;
                }
            } catch (Exception unused) {
                m122760e(AAILogger.class.getSimpleName(), "create log file failed");
            }
        }
        return file2;
    }

    /* renamed from: i */
    public static void m122761i(String TAG, String message) {
        save2File(TAG, message, "[INFO]");
        if (enableInfo && enableWarn && enableError) {
            Log.i(TAG, message);
            logOutput(TAG, message);
        }
    }

    private static void logOutput(String TAG, String message) {
        LoggerListener loggerListener = listener;
        if (loggerListener != null) {
            loggerListener.onLogInfo(TAG + message);
        }
    }

    private static void save2File(String TAG, String message, String level) {
        if (logFile == null || !needLogFile) {
            return;
        }
        writeFile(logFile, dateFormat.format(new Date()) + level + "        " + TAG + "    " + message);
    }

    public static void setLoggerListener(LoggerListener l11) {
        listener = l11;
    }

    public static void setNeedLogFile(boolean needLogFile2, Context applicationContext) {
        needLogFile = needLogFile2;
        if (needLogFile2) {
            logFile = getLogFile(applicationContext.getExternalFilesDir(null).getAbsolutePath() + File.separator + "TencentVoiceLog");
        }
    }

    /* renamed from: w */
    public static void m122762w(String TAG, String message) {
        save2File(TAG, message, "[WARN]");
        if (enableWarn && enableError) {
            Log.w(TAG, message);
            logOutput(TAG, message);
        }
    }

    private static void writeFile(final File file, final String content) {
        mExecutorService.submit(new Runnable() { // from class: com.tencent.cloud.stream.tts.core.utils.AAILogger.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                PrintWriter printWriter;
                Throwable th2;
                NBSRunnableInstrumentation.preRunMethod(this);
                PrintWriter printWriter2 = null;
                try {
                    try {
                        printWriter = new PrintWriter(new BufferedWriter(new FileWriter(file, true)));
                    } catch (Exception unused) {
                    }
                } catch (Throwable th3) {
                    printWriter = printWriter2;
                    th2 = th3;
                }
                try {
                    printWriter.println(content);
                    printWriter.flush();
                    printWriter.close();
                } catch (Exception unused2) {
                    printWriter2 = printWriter;
                    AAILogger.m122760e(AAILogger.class.getSimpleName(), "write log file failed");
                    if (printWriter2 != null) {
                        printWriter2.close();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th4) {
                    th2 = th4;
                    if (printWriter != null) {
                        printWriter.close();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private AAILogger() {
    }
}
