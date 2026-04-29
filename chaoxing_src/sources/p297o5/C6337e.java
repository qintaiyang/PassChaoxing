package p297o5;

import a5.b;
import android.content.Context;
import com.chaoxing.aicommon.utils.C5142m;
import java.io.File;
import p342s4.C7181c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o5.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6337e {

    /* renamed from: a */
    public static final String f19556a = "aivoice/file";

    /* renamed from: c */
    public static String m21149c(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        File file = new File(externalFilesDir, f19556a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: a */
    public static String m21147a(String moduleDir, String url) {
        File file = new File(moduleDir, C5142m.m15644c(url));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: b */
    public static String m21148b() {
        File file = new File(m21149c(b.f().g()), C7181c.f22540g);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }
}
