package xcrash;

import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7789j {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.j$a */
    public class a implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ String[] f24129a;

        public a(String[] strArr) {
            this.f24129a = strArr;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (!str.startsWith("tombstone_")) {
                return false;
            }
            for (String str2 : this.f24129a) {
                if (str.endsWith(str2)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.j$c */
    public class c implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ String[] f24130a;

        public c(String[] strArr) {
            this.f24130a = strArr;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (!str.startsWith("tombstone_")) {
                return false;
            }
            for (String str2 : this.f24130a) {
                if (str.endsWith(str2)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.j$b */
    public class b implements Comparator<File> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return file.getName().compareTo(file2.getName());
        }
    }

    /* renamed from: b */
    public static boolean m25642b() {
        return m25646f(new String[]{C7790k.f24142l, C7790k.f24143m, C7790k.f24144n});
    }

    /* renamed from: c */
    public static boolean m25643c() {
        return m25646f(new String[]{C7790k.f24144n});
    }

    /* renamed from: d */
    public static boolean m25644d() {
        return m25646f(new String[]{C7790k.f24142l});
    }

    /* renamed from: e */
    public static boolean m25645e() {
        return m25646f(new String[]{C7790k.f24143m});
    }

    /* renamed from: i */
    public static File[] m25649i() {
        return m25653m(new String[]{C7790k.f24142l, C7790k.f24143m, C7790k.f24144n});
    }

    /* renamed from: j */
    public static File[] m25650j() {
        return m25653m(new String[]{C7790k.f24144n});
    }

    /* renamed from: k */
    public static File[] m25651k() {
        return m25653m(new String[]{C7790k.f24142l});
    }

    /* renamed from: l */
    public static File[] m25652l() {
        return m25653m(new String[]{C7790k.f24143m});
    }

    /* renamed from: a */
    public static boolean m25641a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str3 != null) {
            return C7784e.m25619l().m25620e(str, "\n\n" + str2 + ":\n" + str3 + "\n\n");
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m25646f(String[] strArr) {
        File[] fileArrListFiles;
        String strM25689c = C7792m.m25689c();
        if (strM25689c == null) {
            return false;
        }
        File file = new File(strM25689c);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles(new c(strArr))) == null) {
            return false;
        }
        boolean z9 = true;
        for (File file2 : fileArrListFiles) {
            if (!C7784e.m25619l().m25631q(file2)) {
                z9 = false;
            }
        }
        return z9;
    }

    /* renamed from: g */
    public static boolean m25647g(File file) {
        return C7784e.m25619l().m25631q(file);
    }

    /* renamed from: h */
    public static boolean m25648h(String str) {
        return C7784e.m25619l().m25631q(new File(str));
    }

    /* renamed from: m */
    public static File[] m25653m(String[] strArr) {
        String strM25689c = C7792m.m25689c();
        if (strM25689c == null) {
            return new File[0];
        }
        File file = new File(strM25689c);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new a(strArr));
            if (fileArrListFiles == null) {
                return new File[0];
            }
            Arrays.sort(fileArrListFiles, new b());
            return fileArrListFiles;
        }
        return new File[0];
    }

    /* renamed from: n */
    public static boolean m25654n(File file) {
        return file.getName().endsWith(C7790k.f24144n);
    }

    /* renamed from: o */
    public static boolean m25655o(File file) {
        return file.getName().endsWith(C7790k.f24142l);
    }

    /* renamed from: p */
    public static boolean m25656p(File file) {
        return file.getName().endsWith(C7790k.f24143m);
    }
}
