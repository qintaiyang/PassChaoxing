package com.umeng.crash;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import l30.C37316a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.crash.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30981k {

    /* renamed from: a */
    private static final byte[] f119560a = "\n--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m126546a(String str) {
        long j11;
        long length;
        BufferedReader bufferedReader;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                return;
            }
            long length2 = file.length();
            long length3 = 0;
            FileOutputStream fileOutputStream = null;
            if (length2 > 4194304) {
                File file2 = new File(file.getParent(), "tmp_" + file.getName());
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file2, false));
                    try {
                        bufferedReader = new BufferedReader(new FileReader(file));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                length3 += line.length() + 1;
                                if (length3 >= 4194304) {
                                    break;
                                }
                                bufferedWriter.write(line);
                                bufferedWriter.write(10);
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = bufferedWriter;
                                m126543a((Closeable) fileOutputStream);
                                m126543a(bufferedReader);
                                throw th;
                            }
                        }
                        bufferedWriter.flush();
                        m126543a(bufferedWriter);
                        m126543a(bufferedReader);
                        length = file2.length();
                        j11 = length2 - length;
                        file.delete();
                        file2.renameTo(file);
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = null;
                }
            } else {
                j11 = 0;
                length = length2;
            }
            String str2 = String.format(Locale.US, "Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\nlog end: %s", Long.valueOf(length2), Long.valueOf(length), 4194304L, Long.valueOf(j11), new SimpleDateFormat(C37316a.f137891a, Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())));
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, true);
                try {
                    fileOutputStream2.write(f119560a);
                    m126545a(fileOutputStream2, str2);
                    m126543a((Closeable) fileOutputStream2);
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = fileOutputStream2;
                    m126543a((Closeable) fileOutputStream);
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            UCrash.m126512a().mo126527a("UCrash.Tombstone", "writeEnd failed", th7);
        }
    }

    /* renamed from: b */
    public static File[] m126550b() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add("_exception.log.gz");
        return m126548a(arrayList);
    }

    /* renamed from: c */
    public static void m126551c() {
        File[] fileArrListFiles;
        String str = C30973c.m126519a().f119510c;
        if (str == null || (fileArrListFiles = new File(str).listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.lastModified() < System.currentTimeMillis() - TimeUnit.DAYS.toMillis(7L)) {
                file.delete();
                UCrash.m126512a().mo126528b("UCrash.Tombstone", "delete old file over one week:" + file.getName());
            }
        }
    }

    /* renamed from: d */
    public static boolean m126553d(String str) {
        return str != null && str.endsWith("_anr.log.gz");
    }

    /* renamed from: e */
    public static boolean m126554e(String str) {
        return str != null && str.endsWith("_exception.log.gz");
    }

    /* renamed from: b */
    public static boolean m126549b(String str) {
        return str != null && str.endsWith("_java.log.gz");
    }

    /* renamed from: c */
    public static boolean m126552c(String str) {
        return str != null && str.endsWith("_jni.log.gz");
    }

    /* renamed from: a */
    public static File[] m126547a() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add("_jni.log.gz");
        arrayList.add("_anr.log");
        arrayList.add("_anr.log.gz");
        arrayList.add("_java.log.gz");
        return m126548a(arrayList);
    }

    /* renamed from: a */
    private static File[] m126548a(final List<String> list) {
        String str = C30973c.m126519a().f119510c;
        if (str == null) {
            return new File[0];
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.umeng.crash.k.1
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str2) {
                    if (!str2.startsWith(C30973c.m126519a().f119509b)) {
                        return false;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (str2.endsWith((String) it.next())) {
                            return true;
                        }
                    }
                    return false;
                }
            });
            if (fileArrListFiles == null) {
                return new File[0];
            }
            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.umeng.crash.k.2
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(File file2, File file3) {
                    return Long.signum(file2.lastModified() - file3.lastModified());
                }
            });
            return fileArrListFiles;
        }
        return new File[0];
    }

    /* renamed from: a */
    public static void m126544a(OutputStream outputStream) throws IOException {
        outputStream.write(f119560a);
    }

    /* renamed from: a */
    public static void m126545a(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes("UTF-8"));
    }

    /* renamed from: a */
    public static void m126543a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static File m126541a(Context context) {
        File file = new File(context.getFilesDir().getParent(), "crashsdk/ucrash");
        if (file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: a */
    public static String m126542a(long j11, String str) {
        C30973c c30973cM126519a = C30973c.m126519a();
        return String.format(Locale.US, "%s_%s_%s_%s_%d_%d_%d%s", c30973cM126519a.f119509b, c30973cM126519a.f119513f.replace(Constants.COLON_SEPARATOR, "_"), c30973cM126519a.f119514g, Build.MODEL.replaceAll(" ", ""), Integer.valueOf(Build.VERSION.SDK_INT), Long.valueOf(c30973cM126519a.f119518k), Long.valueOf(j11), str);
    }
}
