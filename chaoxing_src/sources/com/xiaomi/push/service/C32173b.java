package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32217w;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32173b {

    /* renamed from: a */
    private static volatile C32173b f124095a;

    /* renamed from: a */
    private Context f124096a;

    /* renamed from: e */
    private volatile String f124103e;

    /* renamed from: f */
    private volatile String f124104f;

    /* renamed from: a */
    private final Object f124097a = new Object();

    /* renamed from: b */
    private final Object f124099b = new Object();

    /* renamed from: a */
    private final String f124098a = "mipush_region";

    /* renamed from: b */
    private final String f124100b = "mipush_country_code";

    /* renamed from: c */
    private final String f124101c = "mipush_region.lock";

    /* renamed from: d */
    private final String f124102d = "mipush_country_code.lock";

    /* renamed from: a */
    public static C32173b m130927a(Context context) {
        if (f124095a == null) {
            synchronized (C32173b.class) {
                try {
                    if (f124095a == null) {
                        f124095a = new C32173b(context);
                    }
                } finally {
                }
            }
        }
        return f124095a;
    }

    /* renamed from: b */
    public String m130932b() {
        if (TextUtils.isEmpty(this.f124104f)) {
            this.f124104f = m130928a(this.f124096a, "mipush_country_code", "mipush_country_code.lock", this.f124099b);
        }
        return this.f124104f;
    }

    public C32173b(Context context) {
        this.f124096a = context;
    }

    /* renamed from: b */
    public void m130933b(String str, boolean z11) {
        if (!TextUtils.equals(str, this.f124104f)) {
            this.f124104f = str;
        }
        if (z11) {
            m130929a(this.f124096a, str, "mipush_country_code", "mipush_region.lock", this.f124097a);
        }
    }

    /* renamed from: a */
    public String m130930a() {
        if (TextUtils.isEmpty(this.f124103e)) {
            this.f124103e = m130928a(this.f124096a, "mipush_region", "mipush_region.lock", this.f124097a);
        }
        return this.f124103e;
    }

    /* renamed from: a */
    public void m130931a(String str, boolean z11) {
        if (!TextUtils.equals(str, this.f124103e)) {
            this.f124103e = str;
        }
        if (z11) {
            m130929a(this.f124096a, str, "mipush_region", "mipush_region.lock", this.f124097a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.io.Closeable] */
    /* renamed from: a */
    private void m130929a(Context context, String str, String str2, String str3, Object obj) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        synchronized (obj) {
            FileLock fileLockLock = null;
            try {
                try {
                    File file = new File(context.getFilesDir(), (String) str3);
                    C32217w.m131253a(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        fileLockLock = randomAccessFile.getChannel().lock();
                        C32217w.m131251a(new File(context.getFilesDir(), str2), str);
                        str3 = randomAccessFile;
                    } catch (Exception e11) {
                        e = e11;
                        AbstractC31818b.m128231a(e);
                        str3 = randomAccessFile;
                        if (fileLockLock != null) {
                            str3 = randomAccessFile;
                            if (fileLockLock.isValid()) {
                                randomAccessFile2 = randomAccessFile;
                                try {
                                    fileLockLock.release();
                                    str3 = randomAccessFile2;
                                } catch (IOException e12) {
                                    AbstractC31818b.m128231a(e12);
                                    str3 = randomAccessFile2;
                                }
                            }
                        }
                        C32217w.m131249a((Closeable) str3);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e13) {
                            AbstractC31818b.m128231a(e13);
                        }
                    }
                    C32217w.m131249a((Closeable) str3);
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
                randomAccessFile = null;
            } catch (Throwable th3) {
                th = th3;
                str3 = 0;
                if (fileLockLock != null) {
                    fileLockLock.release();
                }
                C32217w.m131249a((Closeable) str3);
                throw th;
            }
            if (fileLockLock != null) {
                randomAccessFile2 = randomAccessFile;
                str3 = randomAccessFile;
                if (fileLockLock.isValid()) {
                    fileLockLock.release();
                    str3 = randomAccessFile2;
                }
            }
            C32217w.m131249a((Closeable) str3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.nio.channels.FileLock] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.Closeable, java.io.RandomAccessFile] */
    /* renamed from: a */
    private String m130928a(Context context, String str, String str2, Object obj) {
        FileLock fileLockLock;
        File file = new File(context.getFilesDir(), str);
        ?? r22 = 0;
        r22 = 0;
        if (!file.exists()) {
            AbstractC31818b.m128227a("No ready file to get data from " + str);
            return null;
        }
        synchronized (obj) {
            try {
                try {
                    File file2 = new File(context.getFilesDir(), str2);
                    C32217w.m131253a(file2);
                    context = new RandomAccessFile(file2, "rw");
                    try {
                        fileLockLock = context.getChannel().lock();
                        try {
                            String strM131248a = C32217w.m131248a(file);
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e11) {
                                    AbstractC31818b.m128231a(e11);
                                }
                            }
                            C32217w.m131249a((Closeable) context);
                            return strM131248a;
                        } catch (Exception e12) {
                            e = e12;
                            AbstractC31818b.m128231a(e);
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e13) {
                                    AbstractC31818b.m128231a(e13);
                                }
                            }
                            C32217w.m131249a((Closeable) context);
                            return null;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        fileLockLock = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (r22 != 0 && r22.isValid()) {
                            try {
                                r22.release();
                            } catch (IOException e15) {
                                AbstractC31818b.m128231a(e15);
                            }
                        }
                        C32217w.m131249a((Closeable) context);
                        throw th;
                    }
                } catch (Exception e16) {
                    e = e16;
                    context = 0;
                    fileLockLock = null;
                } catch (Throwable th3) {
                    th = th3;
                    context = 0;
                }
            } catch (Throwable th4) {
                th = th4;
                r22 = str;
            }
        }
    }
}
