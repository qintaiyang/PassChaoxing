package p010a9;

import android.content.Context;
import android.os.StatFs;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a9.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0114d {
    /* renamed from: a */
    public static long m576a(Context context) {
        try {
            StatFs statFs = new StatFs(C39258a.m159706h(context).getDirectory().getAbsolutePath());
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }
}
