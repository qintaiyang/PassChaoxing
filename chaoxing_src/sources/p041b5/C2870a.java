package p041b5;

import android.content.Context;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.mobile.C19747o;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2870a {

    /* renamed from: a */
    public static String f2860a = "aivoice/analysis";

    /* renamed from: a */
    public static String m3204a(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        File file = new File(externalFilesDir, f2860a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: b */
    public static String m3205b(String uri) {
        return "image_o_" + C5668m.m18904c(uri) + C19747o.f72588d;
    }

    /* renamed from: c */
    public static String m3206c(Context context) {
        File file = new File(m3204a(context), "image");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: d */
    public static String m3207d(Context context) {
        File file = new File(m3204a(context), "photoqa");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }
}
