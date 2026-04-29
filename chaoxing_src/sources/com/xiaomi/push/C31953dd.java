package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.util.Log;
import android.util.Pair;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dd */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31953dd implements LoggerInterface {

    /* renamed from: a */
    private static volatile C31953dd f122295a;

    /* renamed from: a */
    private Context f122299a;

    /* renamed from: a */
    private Handler f122300a;

    /* renamed from: b */
    private String f122301b;

    /* renamed from: a */
    private static final SimpleDateFormat f122297a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aaa");

    /* renamed from: a */
    public static String f122296a = "/MiPushLog";

    /* renamed from: a */
    private static List<Pair<String, Throwable>> f122298a = Collections.synchronizedList(new ArrayList());

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void log(String str) {
        log(str, null);
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void log(final String str, final Throwable th2) {
        this.f122300a.post(new Runnable() { // from class: com.xiaomi.push.dd.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                C31953dd.f122298a.add(new Pair(String.format("%1$s %2$s %3$s ", C31953dd.f122297a.format(new Date()), C31953dd.this.f122301b, str), th2));
                if (C31953dd.f122298a.size() > 20000) {
                    int size = C31953dd.f122298a.size() - 19950;
                    for (int i11 = 0; i11 < size; i11++) {
                        try {
                            if (C31953dd.f122298a.size() > 0) {
                                C31953dd.f122298a.remove(0);
                            }
                        } catch (IndexOutOfBoundsException unused) {
                        }
                    }
                    C31953dd.f122298a.add(new Pair(String.format("%1$s %2$s %3$s ", C31953dd.f122297a.format(new Date()), C31953dd.this.f122301b, "flush " + size + " lines logs."), null));
                }
                try {
                    C31953dd.this.m129159a();
                } catch (Exception e11) {
                    Log.e(C31953dd.this.f122301b, "", e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void setTag(String str) {
        this.f122301b = str;
    }

    private C31953dd(Context context) {
        this.f122299a = context;
        if (context.getApplicationContext() != null) {
            this.f122299a = context.getApplicationContext();
        }
        this.f122301b = this.f122299a.getPackageName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Process.myPid();
        HandlerThread handlerThread = new HandlerThread("Log2FileHandlerThread");
        handlerThread.start();
        this.f122300a = new Handler(handlerThread.getLooper());
    }

    /* renamed from: a */
    public static C31953dd m129155a(Context context) {
        if (f122295a == null) {
            synchronized (C31953dd.class) {
                try {
                    if (f122295a == null) {
                        f122295a = new C31953dd(context);
                    }
                } finally {
                }
            }
        }
        return f122295a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m129159a() throws Throwable {
        FileLock fileLockLock;
        RandomAccessFile randomAccessFile;
        File file;
        BufferedWriter bufferedWriter = null;
        try {
            file = new File(this.f122299a.getFilesDir(), f122296a);
        } catch (Exception e11) {
            e = e11;
            fileLockLock = null;
            randomAccessFile = null;
        } catch (Throwable th2) {
            th = th2;
            fileLockLock = null;
            randomAccessFile = null;
        }
        if (!C32216v.m131247a(file)) {
            Log.w(this.f122301b, "Cannot wirte internal file: " + file);
            return;
        }
        if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
            Log.w(this.f122301b, "Create mipushlog directory fail.");
            return;
        }
        File file2 = new File(file, "log.lock");
        if (!file2.exists() || file2.isDirectory()) {
            file2.createNewFile();
        }
        randomAccessFile = new RandomAccessFile(file2, "rw");
        try {
            fileLockLock = randomAccessFile.getChannel().lock();
            try {
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(file, "log1.txt"), true)));
                    while (!f122298a.isEmpty()) {
                        try {
                            Pair<String, Throwable> pairRemove = f122298a.remove(0);
                            String str = (String) pairRemove.first;
                            if (pairRemove.second != null) {
                                str = (str + "\n") + Log.getStackTraceString((Throwable) pairRemove.second);
                            }
                            bufferedWriter2.write(str + "\n");
                        } catch (Exception e12) {
                            e = e12;
                            bufferedWriter = bufferedWriter2;
                            Log.e(this.f122301b, "", e);
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e13) {
                                    Log.e(this.f122301b, "", e13);
                                }
                            }
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e14) {
                                    Log.e(this.f122301b, "", e14);
                                }
                            }
                            if (randomAccessFile == null) {
                                return;
                            }
                            randomAccessFile.close();
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedWriter = bufferedWriter2;
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e15) {
                                    Log.e(this.f122301b, "", e15);
                                }
                            }
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e16) {
                                    Log.e(this.f122301b, "", e16);
                                }
                            }
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                    throw th;
                                } catch (IOException e17) {
                                    Log.e(this.f122301b, "", e17);
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedWriter2.flush();
                    bufferedWriter2.close();
                    File file3 = new File(file, "log1.txt");
                    if (file3.length() >= 1048576) {
                        File file4 = new File(file, "log0.txt");
                        if (file4.exists() && file4.isFile()) {
                            file4.delete();
                        }
                        file3.renameTo(file4);
                    }
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e18) {
                            Log.e(this.f122301b, "", e18);
                        }
                    }
                } catch (Exception e19) {
                    e = e19;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e21) {
            e = e21;
            fileLockLock = null;
        } catch (Throwable th5) {
            th = th5;
            fileLockLock = null;
        }
        try {
            randomAccessFile.close();
        } catch (IOException e22) {
            Log.e(this.f122301b, "", e22);
        }
    }
}
