package xcrash;

import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41376j {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.j$a */
    public class a implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ String[] f150482a;

        public a(String[] strArr) {
            this.f150482a = strArr;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (!str.startsWith("tombstone_")) {
                return false;
            }
            for (String str2 : this.f150482a) {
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
        public final /* synthetic */ String[] f150483a;

        public c(String[] strArr) {
            this.f150483a = strArr;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (!str.startsWith("tombstone_")) {
                return false;
            }
            for (String str2 : this.f150483a) {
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
    public static boolean m167529b() {
        return m167533f(new String[]{C41377k.f150495l, C41377k.f150496m, C41377k.f150497n});
    }

    /* renamed from: c */
    public static boolean m167530c() {
        return m167533f(new String[]{C41377k.f150497n});
    }

    /* renamed from: d */
    public static boolean m167531d() {
        return m167533f(new String[]{C41377k.f150495l});
    }

    /* renamed from: e */
    public static boolean m167532e() {
        return m167533f(new String[]{C41377k.f150496m});
    }

    /* renamed from: i */
    public static File[] m167536i() {
        return m167540m(new String[]{C41377k.f150495l, C41377k.f150496m, C41377k.f150497n});
    }

    /* renamed from: j */
    public static File[] m167537j() {
        return m167540m(new String[]{C41377k.f150497n});
    }

    /* renamed from: k */
    public static File[] m167538k() {
        return m167540m(new String[]{C41377k.f150495l});
    }

    /* renamed from: l */
    public static File[] m167539l() {
        return m167540m(new String[]{C41377k.f150496m});
    }

    /* renamed from: a */
    public static boolean m167528a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str3 != null) {
            return C41371e.m167506l().m167507e(str, "\n\n" + str2 + ":\n" + str3 + "\n\n");
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m167533f(String[] strArr) {
        File[] fileArrListFiles;
        String strM167576c = C41379m.m167576c();
        if (strM167576c == null) {
            return false;
        }
        File file = new File(strM167576c);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles(new c(strArr))) == null) {
            return false;
        }
        boolean z11 = true;
        for (File file2 : fileArrListFiles) {
            if (!C41371e.m167506l().m167518q(file2)) {
                z11 = false;
            }
        }
        return z11;
    }

    /* renamed from: g */
    public static boolean m167534g(File file) {
        return C41371e.m167506l().m167518q(file);
    }

    /* renamed from: h */
    public static boolean m167535h(String str) {
        return C41371e.m167506l().m167518q(new File(str));
    }

    /* renamed from: m */
    public static File[] m167540m(String[] strArr) {
        String strM167576c = C41379m.m167576c();
        if (strM167576c == null) {
            return new File[0];
        }
        File file = new File(strM167576c);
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
    public static boolean m167541n(File file) {
        return file.getName().endsWith(C41377k.f150497n);
    }

    /* renamed from: o */
    public static boolean m167542o(File file) {
        return file.getName().endsWith(C41377k.f150495l);
    }

    /* renamed from: p */
    public static boolean m167543p(File file) {
        return file.getName().endsWith(C41377k.f150496m);
    }
}
