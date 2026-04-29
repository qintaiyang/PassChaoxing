package com.xiaomi.clientreport.processor;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.clientreport.data.C31820a;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.push.C32217w;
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
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.clientreport.processor.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31826e {
    /* renamed from: a */
    public static void m128295a(String str, C31820a[] c31820aArr) throws IOException {
        FileLock fileLock;
        RandomAccessFile randomAccessFile;
        if (c31820aArr == null || c31820aArr.length <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        FileLock fileLockLock = null;
        try {
            try {
                File file = new File(str + ".lock");
                C32217w.m131253a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (IOException e11) {
                AbstractC31818b.m128231a(e11);
            }
        } catch (Throwable unused) {
            fileLock = null;
            randomAccessFile = null;
        }
        try {
            fileLockLock = randomAccessFile.getChannel().lock();
            HashMap<String, String> mapM128292a = m128292a(str);
            for (C31820a c31820a : c31820aArr) {
                if (c31820a != null) {
                    String strM128291a = m128291a((PerfClientReport) c31820a);
                    long j11 = ((PerfClientReport) c31820a).perfCounts;
                    long j12 = ((PerfClientReport) c31820a).perfLatencies;
                    if (!TextUtils.isEmpty(strM128291a) && j11 > 0 && j12 >= 0) {
                        m128296a(mapM128292a, strM128291a, j11, j12);
                    }
                }
            }
            m128294a(str, mapM128292a);
        } catch (Throwable unused2) {
            fileLock = fileLockLock;
            try {
                AbstractC31818b.m128239c("failed to write perf to file ");
                if (fileLock != null && fileLock.isValid()) {
                    fileLock.release();
                }
                C32217w.m131249a(randomAccessFile);
            } catch (Throwable th2) {
                if (fileLock != null && fileLock.isValid()) {
                    try {
                        fileLock.release();
                    } catch (IOException e12) {
                        AbstractC31818b.m128231a(e12);
                    }
                }
                C32217w.m131249a(randomAccessFile);
                throw th2;
            }
        }
        if (fileLockLock != null && fileLockLock.isValid()) {
            fileLockLock.release();
        }
        C32217w.m131249a(randomAccessFile);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m128296a(HashMap<String, String> map, String str, long j11, long j12) {
        String str2;
        String str3 = map.get(str);
        if (TextUtils.isEmpty(str3)) {
            map.put(str, j11 + "#" + j12);
            return;
        }
        long[] jArrM128297a = m128297a(str3);
        if (jArrM128297a != null) {
            long j13 = jArrM128297a[0];
            if (j13 > 0) {
                long j14 = jArrM128297a[1];
                if (j14 >= 0) {
                    str2 = (j11 + j13) + "#" + (j12 + j14);
                } else {
                    str2 = j11 + "#" + j12;
                }
            }
        }
        map.put(str, str2);
    }

    /* renamed from: a */
    public static long[] m128297a(String str) {
        long[] jArr = new long[2];
        try {
            String[] strArrSplit = str.split("#");
            if (strArrSplit.length >= 2) {
                jArr[0] = Long.parseLong(strArrSplit[0].trim());
                jArr[1] = Long.parseLong(strArrSplit[1].trim());
            }
            return jArr;
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
            return null;
        }
    }

    /* renamed from: a */
    private static void m128294a(String str, HashMap<String, String> map) throws Throwable {
        BufferedWriter bufferedWriter;
        Throwable th2;
        Exception e11;
        if (TextUtils.isEmpty(str) || map == null || map.size() == 0) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            bufferedWriter = new BufferedWriter(new FileWriter(file));
            try {
                try {
                    for (String str2 : map.keySet()) {
                        bufferedWriter.write(str2 + "%%%" + map.get(str2));
                        bufferedWriter.newLine();
                    }
                    C32217w.m131249a(bufferedWriter);
                } catch (Exception e12) {
                    e11 = e12;
                    AbstractC31818b.m128231a(e11);
                    C32217w.m131249a(bufferedWriter);
                }
            } catch (Throwable th3) {
                th2 = th3;
                C32217w.m131249a(bufferedWriter);
                throw th2;
            }
        } catch (Exception e13) {
            bufferedWriter = null;
            e11 = e13;
        } catch (Throwable th4) {
            bufferedWriter = null;
            th2 = th4;
            C32217w.m131249a(bufferedWriter);
            throw th2;
        }
    }

    /* renamed from: a */
    private static HashMap<String, String> m128292a(String str) throws Throwable {
        HashMap<String, String> map = new HashMap<>();
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return map;
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            String[] strArrSplit = line.split("%%%");
                            if (strArrSplit.length >= 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                                map.put(strArrSplit[0], strArrSplit[1]);
                            }
                        } else {
                            C32217w.m131249a(bufferedReader2);
                            return map;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        bufferedReader = bufferedReader2;
                        AbstractC31818b.m128231a(e);
                        C32217w.m131249a(bufferedReader);
                        return map;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        C32217w.m131249a(bufferedReader);
                        throw th;
                    }
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4 A[PHI: r1
  0x00a4: PHI (r1v6 java.io.File) = (r1v5 java.io.File), (r1v7 java.io.File) binds: [B:65:0x00de, B:36:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fa  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.BufferedReader, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<String> m128293a(Context context, String str) throws Throwable {
        File file;
        RandomAccessFile randomAccessFile;
        ?? bufferedReader;
        PerfClientReport perfClientReportM128289a;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            FileLock fileLock = null;
            try {
                file = new File(str + ".lock");
                try {
                    C32217w.m131253a(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        FileLock fileLockLock = randomAccessFile.getChannel().lock();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(str));
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    String[] strArrSplit = line.split("%%%");
                                    if (strArrSplit.length >= 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1]) && (perfClientReportM128289a = m128289a(m128290a(strArrSplit[0]), strArrSplit[1])) != null) {
                                        arrayList.add(perfClientReportM128289a.toJsonString());
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    fileLock = fileLockLock;
                                    bufferedReader = bufferedReader;
                                    try {
                                        AbstractC31818b.m128231a(e);
                                        if (fileLock != null && fileLock.isValid()) {
                                            try {
                                                fileLock.release();
                                            } catch (IOException e12) {
                                                AbstractC31818b.m128231a(e12);
                                            }
                                        }
                                        C32217w.m131249a(randomAccessFile);
                                        C32217w.m131249a((Closeable) bufferedReader);
                                        if (file != null) {
                                            file.delete();
                                        }
                                        return arrayList;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (fileLock != null && fileLock.isValid()) {
                                            try {
                                                fileLock.release();
                                            } catch (IOException e13) {
                                                AbstractC31818b.m128231a(e13);
                                            }
                                        }
                                        C32217w.m131249a(randomAccessFile);
                                        C32217w.m131249a((Closeable) bufferedReader);
                                        if (file != null) {
                                            file.delete();
                                            throw th;
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileLock = fileLockLock;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    C32217w.m131249a(randomAccessFile);
                                    C32217w.m131249a((Closeable) bufferedReader);
                                    if (file != null) {
                                    }
                                }
                            }
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e14) {
                                    AbstractC31818b.m128231a(e14);
                                }
                            }
                            C32217w.m131249a(randomAccessFile);
                            C32217w.m131249a((Closeable) bufferedReader);
                        } catch (Exception e15) {
                            e = e15;
                            bufferedReader = 0;
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader = 0;
                        }
                    } catch (Exception e16) {
                        e = e16;
                        bufferedReader = 0;
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedReader = 0;
                    }
                } catch (Exception e17) {
                    e = e17;
                    randomAccessFile = null;
                    bufferedReader = randomAccessFile;
                    AbstractC31818b.m128231a(e);
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    C32217w.m131249a(randomAccessFile);
                    C32217w.m131249a((Closeable) bufferedReader);
                    if (file != null) {
                    }
                    return arrayList;
                } catch (Throwable th6) {
                    th = th6;
                    randomAccessFile = null;
                    bufferedReader = randomAccessFile;
                    if (fileLock != null) {
                    }
                    C32217w.m131249a(randomAccessFile);
                    C32217w.m131249a((Closeable) bufferedReader);
                    if (file != null) {
                    }
                }
            } catch (Exception e18) {
                e = e18;
                file = null;
                randomAccessFile = null;
            } catch (Throwable th7) {
                th = th7;
                file = null;
                randomAccessFile = null;
            }
            file.delete();
        }
        return arrayList;
    }

    /* renamed from: a */
    private static String[] m128298a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split("#");
    }

    /* renamed from: a */
    private static PerfClientReport m128290a(String str) {
        PerfClientReport blankInstance = null;
        try {
            String[] strArrM128298a = m128298a(str);
            if (strArrM128298a == null || strArrM128298a.length < 4 || TextUtils.isEmpty(strArrM128298a[0]) || TextUtils.isEmpty(strArrM128298a[1]) || TextUtils.isEmpty(strArrM128298a[2]) || TextUtils.isEmpty(strArrM128298a[3])) {
                return null;
            }
            blankInstance = PerfClientReport.getBlankInstance();
            blankInstance.production = Integer.parseInt(strArrM128298a[0]);
            blankInstance.clientInterfaceId = strArrM128298a[1];
            blankInstance.reportType = Integer.parseInt(strArrM128298a[2]);
            blankInstance.code = Integer.parseInt(strArrM128298a[3]);
            return blankInstance;
        } catch (Exception unused) {
            AbstractC31818b.m128239c("parse per key error");
            return blankInstance;
        }
    }

    /* renamed from: a */
    private static PerfClientReport m128289a(PerfClientReport perfClientReport, String str) {
        long[] jArrM128297a;
        if (perfClientReport == null || (jArrM128297a = m128297a(str)) == null) {
            return null;
        }
        perfClientReport.perfCounts = jArrM128297a[0];
        perfClientReport.perfLatencies = jArrM128297a[1];
        return perfClientReport;
    }

    /* renamed from: a */
    public static String m128291a(PerfClientReport perfClientReport) {
        return perfClientReport.production + "#" + perfClientReport.clientInterfaceId + "#" + perfClientReport.reportType + "#" + perfClientReport.code;
    }
}
