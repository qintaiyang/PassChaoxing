package com.tencent.aai.log;

import android.annotation.SuppressLint;
import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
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
    public static final int DEBUG_LEVEL = 4;
    public static final int ERROR_LEVEL = 0;
    public static final int INFO_LEVEL = 2;
    public static final int VERB_LEVEL = 5;
    public static final int WARN_LEVEL = 1;
    private static File logFile;

    @SuppressLint({"SimpleDateFormat"})
    private static DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss.SSS");
    private static final ExecutorService mExecutorService = Executors.newSingleThreadExecutor();
    private static int currentLogLevel = 0;
    private static LoggerListener listener = null;
    private static boolean needLogFile = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.aai.log.AAILogger$a */
    public class RunnableC30289a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ File f115245a;

        /* renamed from: b */
        public final /* synthetic */ String f115246b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30289a(File file, String str) {
            this.f115245a = file;
            this.f115246b = str;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            PrintWriter printWriter;
            Throwable th2;
            NBSRunnableInstrumentation.preRunMethod(this);
            PrintWriter printWriter2 = null;
            try {
                try {
                    printWriter = new PrintWriter(new BufferedWriter(new FileWriter(this.f115245a, true)));
                } catch (Exception unused) {
                }
            } catch (Throwable th3) {
                printWriter = printWriter2;
                th2 = th3;
            }
            try {
                printWriter.println(this.f115246b);
                printWriter.flush();
                printWriter.close();
            } catch (Exception unused2) {
                printWriter2 = printWriter;
                AAILogger.m122612e(AAILogger.class.getSimpleName(), "write log file failed");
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
    }

    public static void setLogLevel(int i11) {
        currentLogLevel = Math.min(i11, Math.max(i11, 0));
    }

    /* renamed from: d */
    public static void m122611d(String str, String str2) {
        save2File(str, str2, "[DEBUG]");
        if (currentLogLevel >= 4) {
            logOutput(str, str2);
        }
    }

    /* renamed from: e */
    public static void m122612e(String str, String str2) {
        save2File(str, str2, "[ERROR]");
        if (currentLogLevel >= 0) {
            logOutput(str, str2);
        }
    }

    private static File getLogFile(String str) {
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        File file2 = new File(file.getPath() + File.separator + (dateFormat.format(new Date()) + ".log"));
        if (!file2.exists()) {
            try {
                if (!file2.createNewFile()) {
                    m122612e(AAILogger.class.getSimpleName(), "create log file failed");
                    return file2;
                }
            } catch (Exception unused) {
                m122612e(AAILogger.class.getSimpleName(), "create log file failed");
            }
        }
        return file2;
    }

    /* renamed from: i */
    public static void m122613i(String str, String str2) {
        save2File(str, str2, "[INFO]");
        if (currentLogLevel >= 2) {
            logOutput(str, str2);
        }
    }

    private static void logOutput(String str, String str2) {
        LoggerListener loggerListener = listener;
        if (loggerListener != null) {
            loggerListener.onLogInfo(str + str2);
        }
    }

    private static void save2File(String str, String str2, String str3) {
        if (logFile == null || !needLogFile) {
            return;
        }
        writeFile(logFile, dateFormat.format(new Date()) + str3 + "        " + str + "    " + str2);
    }

    public static void setLoggerListener(LoggerListener loggerListener) {
        listener = loggerListener;
    }

    public static void setNeedLogFile(boolean z11, Context context) {
        needLogFile = z11;
        if (z11) {
            logFile = getLogFile(context.getExternalFilesDir(null).getAbsolutePath() + File.separator + "TencentVoiceLog");
        }
    }

    /* renamed from: w */
    public static void m122614w(String str, String str2) {
        save2File(str, str2, "[WARN]");
        if (currentLogLevel >= 1) {
            logOutput(str, str2);
        }
    }

    private static void writeFile(File file, String str) {
        mExecutorService.submit(new RunnableC30289a(file, str));
    }

    private AAILogger() {
    }
}
