package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.C32175ba;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gb */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32032gb {

    /* renamed from: a */
    private static boolean f122870a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.gb$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private Context f122871a;

        /* renamed from: a */
        private InterfaceC32035ge f122872a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Context context, InterfaceC32035ge interfaceC32035ge) {
            this.f122872a = interfaceC32035ge;
            this.f122871a = context;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C32032gb.m129837c(this.f122871a, this.f122872a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static void m129833a(Context context, InterfaceC32035ge interfaceC32035ge) {
        C31873ae.m128579a(context).m128584a(new a(context, interfaceC32035ge));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ad, code lost:
    
        com.xiaomi.channel.commonutils.logger.AbstractC31818b.m128241d("TinyData read from cache file failed cause lengthBuffer < 1 || too big. length:" + r7);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m129834a(Context context, InterfaceC32035ge interfaceC32035ge, File file, byte[] bArr) throws Throwable {
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[4];
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                loop0: while (true) {
                    int i11 = 0;
                    int length = 0;
                    while (true) {
                        try {
                            int i12 = bufferedInputStream2.read(bArr2);
                            if (i12 == -1) {
                                break loop0;
                            }
                            if (i12 != 4) {
                                AbstractC31818b.m128241d("TinyData read from cache file failed cause lengthBuffer error. size:" + i12);
                                break loop0;
                            }
                            int iM131261a = C32219y.m131261a(bArr2);
                            if (iM131261a < 1 || iM131261a > 30720) {
                                break loop0;
                            }
                            byte[] bArr3 = new byte[iM131261a];
                            int i13 = bufferedInputStream2.read(bArr3);
                            if (i13 != iM131261a) {
                                AbstractC31818b.m128241d("TinyData read from cache file failed cause buffer size not equal length. size:" + i13 + "__length:" + iM131261a);
                                break loop0;
                            }
                            byte[] bArrM130122a = C32057h.m130122a(bArr, bArr3);
                            if (bArrM130122a == null || bArrM130122a.length == 0) {
                                AbstractC31818b.m128241d("TinyData read from cache file failed cause decrypt fail");
                            } else {
                                C32040gj c32040gj = new C32040gj();
                                C32073hp.m130447a(c32040gj, bArrM130122a);
                                c32040gj.m129868a("item_size", String.valueOf(bArrM130122a.length));
                                arrayList.add(c32040gj);
                                i11++;
                                length += bArrM130122a.length;
                                if (i11 >= 8 || length >= 30720) {
                                    break;
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            bufferedInputStream = bufferedInputStream2;
                            AbstractC31818b.m128231a(e);
                            C32217w.m131249a((Closeable) bufferedInputStream);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedInputStream = bufferedInputStream2;
                            C32217w.m131249a((Closeable) bufferedInputStream);
                            throw th;
                        }
                    }
                    C32033gc.m129840a(context, interfaceC32035ge, arrayList);
                    arrayList.clear();
                }
                C32033gc.m129840a(context, interfaceC32035ge, arrayList);
                if (file != null && file.exists() && !file.delete()) {
                    AbstractC31818b.m128227a("TinyData delete reading temp file failed");
                }
                C32217w.m131249a((Closeable) bufferedInputStream2);
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    private static void m129835b(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 4).edit();
        editorEdit.putLong("last_tiny_data_upload_timestamp", System.currentTimeMillis() / 1000);
        editorEdit.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0076 A[EXC_TOP_SPLITTER, PHI: r6 r8
  0x0076: PHI (r6v6 java.nio.channels.FileLock) = (r6v3 java.nio.channels.FileLock), (r6v8 java.nio.channels.FileLock) binds: [B:30:0x0094, B:13:0x0074] A[DONT_GENERATE, DONT_INLINE]
  0x0076: PHI (r8v6 java.io.RandomAccessFile) = (r8v4 java.io.RandomAccessFile), (r8v8 java.io.RandomAccessFile) binds: [B:30:0x0094, B:13:0x0074] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m129837c(Context context, InterfaceC32035ge interfaceC32035ge) throws Throwable {
        RandomAccessFile randomAccessFile;
        File file;
        if (f122870a) {
            AbstractC31818b.m128227a("TinyData extractTinyData is running");
            return;
        }
        f122870a = true;
        File file2 = new File(context.getFilesDir(), "tiny_data.data");
        if (!file2.exists()) {
            AbstractC31818b.m128227a("TinyData no ready file to get data.");
            return;
        }
        m129832a(context);
        byte[] bArrM130936a = C32175ba.m130936a(context);
        FileLock fileLockLock = null;
        try {
            try {
                File file3 = new File(context.getFilesDir(), "tiny_data.lock");
                C32217w.m131253a(file3);
                randomAccessFile = new RandomAccessFile(file3, "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                    file2.renameTo(new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data"));
                } catch (Exception e11) {
                    e = e11;
                    AbstractC31818b.m128231a(e);
                    if (fileLockLock != null && fileLockLock.isValid()) {
                    }
                    C32217w.m131249a(randomAccessFile);
                    file = new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data");
                    if (file.exists()) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileLockLock != null && fileLockLock.isValid()) {
                    try {
                        fileLockLock.release();
                    } catch (IOException e12) {
                        AbstractC31818b.m128231a(e12);
                    }
                }
                C32217w.m131249a(randomAccessFile);
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
            if (fileLockLock != null) {
                fileLockLock.release();
            }
            C32217w.m131249a(randomAccessFile);
            throw th;
        }
        if (fileLockLock != null && fileLockLock.isValid()) {
            try {
                fileLockLock.release();
            } catch (IOException e14) {
                AbstractC31818b.m128231a(e14);
            }
        }
        C32217w.m131249a(randomAccessFile);
        file = new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data");
        if (file.exists()) {
            AbstractC31818b.m128227a("TinyData no ready file to get data.");
            return;
        }
        m129834a(context, interfaceC32035ge, file, bArrM130936a);
        C32031ga.m129828a(false);
        m129835b(context);
        f122870a = false;
    }

    /* renamed from: a */
    private static void m129832a(Context context) {
        File file = new File(context.getFilesDir() + "/tdReadTemp");
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }
}
