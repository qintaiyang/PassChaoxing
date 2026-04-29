package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ac */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31871ac {
    /* renamed from: a */
    public static boolean m128574a(Context context, String str, long j11) throws Throwable {
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock = null;
        try {
            File file = new File(context.getFilesDir(), "/.vdevdir/");
            if (!C32216v.m131247a(file)) {
                C32217w.m131249a((Closeable) null);
                return true;
            }
            File file2 = new File(file, "lcfp.lock");
            C32217w.m131253a(file2);
            randomAccessFile = new RandomAccessFile(file2, "rw");
            try {
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                    boolean zM128575b = m128575b(context, str, j11);
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    C32217w.m131249a(randomAccessFile);
                    return zM128575b;
                } catch (IOException e11) {
                    e = e11;
                    e.printStackTrace();
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused2) {
                        }
                    }
                    C32217w.m131249a(randomAccessFile);
                    return true;
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileLockLock != null && fileLockLock.isValid()) {
                    try {
                        fileLockLock.release();
                    } catch (IOException unused3) {
                    }
                }
                C32217w.m131249a(randomAccessFile);
                throw th;
            }
        } catch (IOException e12) {
            e = e12;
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb A[Catch: all -> 0x00fb, IOException -> 0x00fe, LOOP:0: B:47:0x00e5->B:49:0x00eb, LOOP_END, TRY_LEAVE, TryCatch #8 {IOException -> 0x00fe, all -> 0x00fb, blocks: (B:46:0x00e1, B:47:0x00e5, B:49:0x00eb), top: B:75:0x00e1 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m128575b(Context context, String str, long j11) throws Throwable {
        boolean z11;
        BufferedReader bufferedReader;
        BufferedWriter bufferedWriter;
        Iterator it;
        File file = new File(context.getFilesDir(), "/.vdevdir/");
        if (!C32216v.m131247a(file)) {
            return true;
        }
        File file2 = new File(file, "lcfp");
        ArrayList arrayList = new ArrayList();
        String str2 = str + Constants.COLON_SEPARATOR + context.getPackageName() + "," + System.currentTimeMillis();
        BufferedReader bufferedReader2 = null;
        if (file2.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file2));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                z11 = true;
                                break;
                            }
                            String[] strArrSplit = line.split(Constants.COLON_SEPARATOR);
                            if (strArrSplit.length == 2) {
                                z11 = true;
                                try {
                                    if (TextUtils.equals(strArrSplit[0], String.valueOf(str))) {
                                        String[] strArrSplit2 = strArrSplit[1].split(",");
                                        if (strArrSplit2.length == 2) {
                                            long j12 = Long.parseLong(strArrSplit2[1]);
                                            if (!TextUtils.equals(strArrSplit2[0], context.getPackageName()) && Math.abs(r3 - j12) < 1000 * j11 * 0.9f) {
                                                C32217w.m131249a(bufferedReader);
                                                return false;
                                            }
                                        }
                                    } else {
                                        arrayList.add(line);
                                    }
                                } catch (Exception unused) {
                                    arrayList.clear();
                                    C32217w.m131249a(bufferedReader);
                                    arrayList.add(str2);
                                    try {
                                        bufferedWriter = new BufferedWriter(new FileWriter(file2));
                                        it = arrayList.iterator();
                                        while (it.hasNext()) {
                                        }
                                        C32217w.m131249a(bufferedWriter);
                                    } catch (IOException e11) {
                                        e = e11;
                                    }
                                    return z11;
                                }
                            }
                        } catch (Exception unused2) {
                            z11 = true;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        C32217w.m131249a(bufferedReader2);
                        throw th;
                    }
                }
            } catch (Exception unused3) {
                z11 = true;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                C32217w.m131249a(bufferedReader2);
                throw th;
            }
        } else {
            z11 = true;
            if (!C32217w.m131253a(file2)) {
                return true;
            }
        }
        arrayList.add(str2);
        try {
            bufferedWriter = new BufferedWriter(new FileWriter(file2));
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            it = arrayList.iterator();
            while (it.hasNext()) {
                bufferedWriter.write((String) it.next());
                bufferedWriter.newLine();
                bufferedWriter.flush();
            }
            C32217w.m131249a(bufferedWriter);
        } catch (IOException e12) {
            e = e12;
            bufferedReader2 = bufferedWriter;
            AbstractC31818b.m128241d(e.toString());
            C32217w.m131249a(bufferedReader2);
            return z11;
        } catch (Throwable th5) {
            th = th5;
            bufferedReader2 = bufferedWriter;
            C32217w.m131249a(bufferedReader2);
            throw th;
        }
        return z11;
    }
}
