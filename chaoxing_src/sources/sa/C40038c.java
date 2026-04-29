package sa;

import android.content.Context;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.text.NumberFormat;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sa.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40038c {

    /* renamed from: a */
    public static final String f145957a = "EXTERNAL_STORAGE";

    /* renamed from: b */
    public static final String f145958b = "EMULATED_STORAGE_TARGET";

    /* renamed from: c */
    public static final String f145959c = "SECONDARY_STORAGE";

    /* renamed from: d */
    public static final int f145960d = -1;

    /* renamed from: c */
    public static File m162751c() {
        return m162754f(f145958b);
    }

    /* renamed from: e */
    public static File m162753e() {
        return m162754f(f145957a);
    }

    /* renamed from: g */
    public static File m162755g() {
        return m162754f(f145959c);
    }

    /* renamed from: a */
    public static String m162749a(long fileSize) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(1);
        double d11 = (fileSize / 1024.0d) / 1024.0d;
        if (d11 >= 1024.0d) {
            return numberFormat.format(d11 / 1024.0d) + "G ";
        }
        return numberFormat.format(d11) + "M ";
    }

    /* renamed from: b */
    public static long m162750b(Context context) {
        StatFs statFs = new StatFs(C39258a.m159706h(context).getDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    /* renamed from: d */
    public static String m162752d(String name) {
        return System.getenv(name);
    }

    /* renamed from: f */
    public static File m162754f(String name) {
        String strM162752d = m162752d(name);
        if (!TextUtils.isEmpty(strM162752d)) {
            return new File(strM162752d);
        }
        return null;
    }

    /* renamed from: h */
    public static long m162756h(Context context) {
        StatFs statFs = new StatFs(C39258a.m159706h(context).getDirectory().getPath());
        return statFs.getBlockCount() * statFs.getBlockSize();
    }
}
