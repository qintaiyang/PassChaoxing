package com.chaoxing.android.log;

import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6355x {

    /* renamed from: a */
    public static Set<String> f19563a = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.log.x$a */
    public class a implements Comparator<File> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return Long.compare(file.lastModified(), file2.lastModified());
        }
    }

    /* renamed from: b */
    public static void m23020b(final File file, final long j11, final int i11) {
        new Thread(new Runnable() { // from class: com.chaoxing.android.log.w
            @Override // java.lang.Runnable
            public final void run() {
                C6355x.m23019a(file, i11, j11);
            }
        }).start();
    }

    /* renamed from: d */
    public static long m23022d(File file) {
        File[] fileArrListFiles;
        long length = 0;
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            length += file2.length();
        }
        return length;
    }

    /* renamed from: e */
    public static String m23023e(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    /* renamed from: a */
    public static /* synthetic */ void m23019a(File file, int i11, long j11) {
        File[] fileArrListFiles;
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            long jM23022d = m23022d(parentFile);
            if (jM23022d != 0 && (fileArrListFiles = parentFile.listFiles()) != null) {
                Arrays.sort(fileArrListFiles, new a());
                Calendar calendar = Calendar.getInstance();
                calendar.add(5, -i11);
                for (File file2 : fileArrListFiles) {
                    try {
                        if (!Objects.equals(file2.getAbsolutePath(), file.getAbsolutePath())) {
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.setTimeInMillis(file2.lastModified());
                            if (calendar2.before(calendar) || jM23022d > j11) {
                                jM23022d -= file2.length();
                                file2.delete();
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public static void m23021c(File file, long j11, int i11) {
        File parentFile = file.getParentFile();
        if (parentFile == null || f19563a.contains(parentFile.getAbsolutePath())) {
            return;
        }
        synchronized (C6339h.class) {
            try {
                if (f19563a.contains(parentFile.getAbsolutePath())) {
                    f19563a.add(parentFile.getAbsolutePath());
                    m23020b(file, j11, i11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
