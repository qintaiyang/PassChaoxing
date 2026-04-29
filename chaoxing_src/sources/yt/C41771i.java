package yt;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yt.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41771i {

    /* renamed from: a */
    public static String f151518a = "video/subtitle";

    /* renamed from: b */
    public static String f151519b = "video/cache";

    /* renamed from: a */
    public static File m168978a(Context context) {
        return ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalCacheDir() : context.getCacheDir();
    }

    /* renamed from: b */
    public static String m168979b(Context context) {
        File fileM168978a = m168978a(context);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fileM168978a.getPath());
        String str = File.separator;
        sb2.append(str);
        sb2.append(f151518a);
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: c */
    public static String m168980c(Context context) {
        return m168978a(context).getPath() + File.separator + f151519b;
    }
}
