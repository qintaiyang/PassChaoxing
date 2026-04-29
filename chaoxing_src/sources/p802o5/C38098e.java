package p802o5;

import android.content.Context;
import com.chaoxing.aicommon.utils.C5668m;
import java.io.File;
import p006a5.C0092b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o5.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38098e {

    /* renamed from: a */
    public static final String f140690a = "aivoice/file";

    /* renamed from: c */
    public static String m156851c(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        File file = new File(externalFilesDir, f140690a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: a */
    public static String m156849a(String moduleDir, String url) {
        File file = new File(moduleDir, C5668m.m18904c(url));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: b */
    public static String m156850b() {
        File file = new File(m156851c(C0092b.m378f().m385g()), "ppt");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }
}
