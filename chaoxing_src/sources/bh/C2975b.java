package bh;

import android.os.Environment;
import android.os.StatFs;
import com.networkbench.agent.impl.NBSSpanMetricUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bh.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2975b {

    /* renamed from: a */
    public static final int f3143a = -1;

    /* renamed from: b */
    public static final long f3144b = 2097152;

    /* renamed from: a */
    public static String m4388a(long size) {
        String str;
        if (size >= 1024) {
            size /= 1024;
            if (size >= 1024) {
                size /= 1024;
                str = "MiB";
            } else {
                str = "KiB";
            }
        } else {
            str = NBSSpanMetricUnit.Byte;
        }
        StringBuilder sb2 = new StringBuilder(Long.toString(size));
        for (int length = sb2.length() - 3; length > 0; length -= 3) {
            sb2.insert(length, ',');
        }
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: b */
    public static long m4389b(String path) {
        StatFs statFs = new StatFs(path);
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    /* renamed from: c */
    public static long m4390c() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockCount() * statFs.getBlockSize();
    }

    /* renamed from: d */
    public static boolean m4391d(long size, String path) {
        if (size <= m4389b(path)) {
            return true;
        }
        return false;
    }
}
