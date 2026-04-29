package bh;

import java.io.File;
import java.text.NumberFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2974a {

    /* renamed from: a */
    public static final String f3142a = "FileUtil";

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0022, code lost:
    
        com.chaoxing.android.log.C6335d.m22919d().mo22910v("FileUtil.forceDeleteFile", "tryCount = " + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m4386a(File file) {
        boolean zDelete = false;
        int i11 = 0;
        while (true) {
            if (!zDelete) {
                int i12 = i11 + 1;
                if (i11 >= 10) {
                    i11 = i12;
                    break;
                }
                zDelete = file.delete();
                if (!zDelete) {
                    try {
                        synchronized (file) {
                            file.wait(200L);
                        }
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                i11 = i12;
            } else {
                break;
            }
        }
    }

    /* renamed from: b */
    public static String m4387b(long fileSize) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(1);
        double d11 = (fileSize / 1024.0d) / 1024.0d;
        if (d11 >= 1024.0d) {
            return numberFormat.format(d11 / 1024.0d) + "G ";
        }
        return numberFormat.format(d11) + "M ";
    }
}
