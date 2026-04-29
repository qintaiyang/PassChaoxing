package com.huawei.hms.utils;

import android.content.Context;
import bh.C2974a;
import com.huawei.hms.support.log.HMSLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class FileUtil {
    public static final String LOCAL_REPORT_FILE = "hms/HwMobileServiceReport.txt";
    public static final String LOCAL_REPORT_FILE_CONFIG = "hms/config.txt";
    public static final long LOCAL_REPORT_FILE_MAX_SIZE = 10240;

    /* renamed from: a */
    private static boolean f105106a;

    /* renamed from: b */
    private static ScheduledExecutorService f105107b = Executors.newSingleThreadScheduledExecutor();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.utils.FileUtil$a */
    public class RunnableC27856a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ File f105108a;

        /* renamed from: b */
        final /* synthetic */ long f105109b;

        /* renamed from: c */
        final /* synthetic */ String f105110c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27856a(File file, long j11, String str) {
            this.f105108a = file;
            this.f105109b = j11;
            this.f105110c = str;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            RandomAccessFile randomAccessFile;
            Throwable th2;
            NBSRunnableInstrumentation.preRunMethod(this);
            File file = this.f105108a;
            if (file == null) {
                HMSLog.m112534e(C2974a.f3142a, "In writeFile Failed to get local file.");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            File parentFile = file.getParentFile();
            if (parentFile != null && (parentFile.mkdirs() || parentFile.isDirectory())) {
                RandomAccessFile randomAccessFile2 = null;
                try {
                    try {
                        long length = this.f105108a.length();
                        if (length > this.f105109b) {
                            String canonicalPath = this.f105108a.getCanonicalPath();
                            if (!this.f105108a.delete()) {
                                HMSLog.m112534e(C2974a.f3142a, "last file delete failed.");
                            }
                            randomAccessFile2 = new RandomAccessFile(new File(canonicalPath), "rw");
                        } else {
                            randomAccessFile = new RandomAccessFile(this.f105108a, "rw");
                            try {
                                randomAccessFile.seek(length);
                                randomAccessFile2 = randomAccessFile;
                            } catch (IOException e11) {
                                e = e11;
                                randomAccessFile2 = randomAccessFile;
                                HMSLog.m112535e(C2974a.f3142a, "writeFile exception:", e);
                                IOUtils.closeQuietly(randomAccessFile2);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            } catch (Throwable th3) {
                                th2 = th3;
                                IOUtils.closeQuietly(randomAccessFile);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th2;
                            }
                        }
                        randomAccessFile2.writeBytes(this.f105110c + System.getProperty("line.separator"));
                    } catch (IOException e12) {
                        e = e12;
                    }
                    IOUtils.closeQuietly(randomAccessFile2);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th4) {
                    randomAccessFile = randomAccessFile2;
                    th2 = th4;
                }
            } else {
                HMSLog.m112534e(C2974a.f3142a, "In writeFile, Failed to create directory.");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    public static void writeFile(File file, String str, long j11) {
        f105107b.execute(new RunnableC27856a(file, j11, str));
    }

    public static void writeFileReport(Context context, File file, File file2, String str, long j11, int i11) {
        if (file != null && file.isFile() && file.exists()) {
            if (!f105106a) {
                if (file2 != null && file2.exists() && !file2.delete()) {
                    HMSLog.m112534e(C2974a.f3142a, "file delete failed.");
                }
                f105106a = true;
            }
            writeFile(file2, str + "|" + j11 + "|" + i11, LOCAL_REPORT_FILE_MAX_SIZE);
        }
    }

    public static boolean verifyHash(String str, File file) throws Throwable {
        byte[] bArrDigest = SHA256.digest(file);
        if (bArrDigest != null && HEX.encodeHexString(bArrDigest, true).equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }
}
