package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31893ay;
import com.xiaomi.push.C31897bb;
import com.xiaomi.push.C32040gj;
import com.xiaomi.push.C32057h;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32102o;
import com.xiaomi.push.C32217w;
import com.xiaomi.push.C32219y;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ba */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32175ba {

    /* renamed from: a */
    public static final Object f124105a = new Object();

    /* renamed from: a */
    public static void m130935a(final Context context, final C32040gj c32040gj) {
        if (C32172az.m130926a(c32040gj.m129885e())) {
            C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.push.service.ba.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v8, types: [java.io.IOException, java.lang.Throwable] */
                @Override // java.lang.Runnable
                public void run() {
                    RandomAccessFile randomAccessFile;
                    FileLock fileLock;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (C32175ba.f124105a) {
                        FileLock fileLock2 = null;
                        fileLockLock = null;
                        FileLock fileLockLock = null;
                        fileLock2 = null;
                        try {
                            try {
                                try {
                                    File file = new File(context.getFilesDir(), "tiny_data.lock");
                                    C32217w.m131253a(file);
                                    randomAccessFile = new RandomAccessFile(file, "rw");
                                    try {
                                        fileLockLock = randomAccessFile.getChannel().lock();
                                        C32175ba.m130939c(context, c32040gj);
                                        fileLock2 = fileLockLock;
                                    } catch (Exception e11) {
                                        e = e11;
                                        AbstractC31818b.m128231a(e);
                                        fileLock2 = fileLockLock;
                                        if (fileLockLock != null) {
                                            boolean zIsValid = fileLockLock.isValid();
                                            fileLock2 = fileLockLock;
                                            if (zIsValid) {
                                                fileLock = fileLockLock;
                                                try {
                                                    fileLock.release();
                                                    fileLock2 = fileLock;
                                                } catch (IOException e12) {
                                                    AbstractC31818b.m128231a((Throwable) e12);
                                                    fileLock2 = e12;
                                                }
                                            }
                                        }
                                        C32217w.m131249a(randomAccessFile);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (fileLock2 != null && fileLock2.isValid()) {
                                        try {
                                            fileLock2.release();
                                        } catch (IOException e13) {
                                            AbstractC31818b.m128231a(e13);
                                        }
                                    }
                                    C32217w.m131249a(randomAccessFile);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw th;
                                }
                            } catch (Exception e14) {
                                e = e14;
                                randomAccessFile = null;
                            } catch (Throwable th3) {
                                th = th3;
                                randomAccessFile = null;
                                if (fileLock2 != null) {
                                    fileLock2.release();
                                }
                                C32217w.m131249a(randomAccessFile);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th;
                            }
                            if (fileLockLock != null) {
                                boolean zIsValid2 = fileLockLock.isValid();
                                fileLock = fileLockLock;
                                fileLock2 = fileLockLock;
                                if (zIsValid2) {
                                    fileLock.release();
                                    fileLock2 = fileLock;
                                }
                            }
                            C32217w.m131249a(randomAccessFile);
                        } catch (Throwable th4) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th4;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* renamed from: a */
    public static byte[] m130936a(Context context) {
        String strM130590a = C32102o.m130587a(context).m130590a("mipush", "td_key", "");
        if (TextUtils.isEmpty(strM130590a)) {
            strM130590a = C31897bb.m128759a(20);
            C32102o.m130587a(context).m130591a("mipush", "td_key", strM130590a);
        }
        return m130937a(strM130590a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Closeable] */
    /* renamed from: c */
    public static void m130939c(Context context, C32040gj c32040gj) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        ?? M130936a = m130936a(context);
        try {
            try {
                byte[] bArrM130123b = C32057h.m130123b(M130936a, C32073hp.m130448a(c32040gj));
                if (bArrM130123b != null && bArrM130123b.length >= 1) {
                    if (bArrM130123b.length > 30720) {
                        AbstractC31818b.m128227a("TinyData write to cache file failed case too much data content item:" + c32040gj.m129882d() + "  ts:" + System.currentTimeMillis());
                        C32217w.m131249a((Closeable) null);
                        C32217w.m131249a((Closeable) null);
                        return;
                    }
                    BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(new File(context.getFilesDir(), "tiny_data.data"), true));
                    try {
                        bufferedOutputStream3.write(C32219y.m131262a(bArrM130123b.length));
                        bufferedOutputStream3.write(bArrM130123b);
                        bufferedOutputStream3.flush();
                        C32217w.m131249a((Closeable) null);
                        C32217w.m131249a(bufferedOutputStream3);
                        return;
                    } catch (IOException e11) {
                        bufferedOutputStream2 = bufferedOutputStream3;
                        e = e11;
                        AbstractC31818b.m128229a("TinyData write to cache file failed cause io exception item:" + c32040gj.m129882d(), e);
                        M130936a = bufferedOutputStream2;
                        C32217w.m131249a((Closeable) null);
                        C32217w.m131249a((Closeable) M130936a);
                        return;
                    } catch (Exception e12) {
                        bufferedOutputStream = bufferedOutputStream3;
                        e = e12;
                        AbstractC31818b.m128229a("TinyData write to cache file  failed item:" + c32040gj.m129882d(), e);
                        M130936a = bufferedOutputStream;
                        C32217w.m131249a((Closeable) null);
                        C32217w.m131249a((Closeable) M130936a);
                        return;
                    } catch (Throwable th2) {
                        M130936a = bufferedOutputStream3;
                        th = th2;
                        C32217w.m131249a((Closeable) null);
                        C32217w.m131249a((Closeable) M130936a);
                        throw th;
                    }
                }
                AbstractC31818b.m128227a("TinyData write to cache file failed case encryption fail item:" + c32040gj.m129882d() + "  ts:" + System.currentTimeMillis());
                C32217w.m131249a((Closeable) null);
                C32217w.m131249a((Closeable) null);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            e = e13;
            bufferedOutputStream2 = null;
        } catch (Exception e14) {
            e = e14;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            M130936a = 0;
        }
    }

    /* renamed from: a */
    private static byte[] m130937a(String str) {
        byte[] bArrCopyOf = Arrays.copyOf(C31893ay.m128721a(str), 16);
        bArrCopyOf[0] = 68;
        bArrCopyOf[15] = 84;
        return bArrCopyOf;
    }
}
