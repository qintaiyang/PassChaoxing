package com.networkbench.agent.impl.logtrack;

import java.io.File;
import java.io.FileFilter;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.logtrack.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29531j {

    /* renamed from: a */
    public static final String f111457a = ".copy";

    /* renamed from: b */
    private static final SimpleDateFormat f111458b = new SimpleDateFormat(C37317b.f137893b);

    /* renamed from: a */
    public static long m118757a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SimpleDateFormat simpleDateFormat = f111458b;
            return simpleDateFormat.parse(simpleDateFormat.format(new Date(jCurrentTimeMillis))).getTime();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.logtrack.j$a */
    public class a implements Comparator<File> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return m118761a(file.getName()) > m118761a(file2.getName()) ? 1 : -1;
        }

        /* renamed from: a */
        private long m118761a(String str) {
            try {
                if (str.contains(C29531j.f111457a)) {
                    str = str.substring(0, str.lastIndexOf(46));
                }
                return Long.parseLong(str);
            } catch (Throwable th2) {
                th2.printStackTrace();
                return 0L;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.logtrack.j$b */
    public class b implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            if (file.isFile() && file.getName().contains(C29531j.f111457a)) {
                return false;
            }
            return true;
        }
    }

    /* renamed from: a */
    public static String m118758a(long j11) {
        return f111458b.format(new Date(j11));
    }

    /* renamed from: a */
    public static void m118759a(File[] fileArr) {
        Arrays.sort(fileArr, new a());
    }

    /* renamed from: a */
    public static File[] m118760a(File file) {
        return file.listFiles(new b());
    }
}
