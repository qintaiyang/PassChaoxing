package p851p5;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.mobile.C19747o;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import p006a5.C0092b;
import p941s4.C39982d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38915d {

    /* renamed from: a */
    public static String f141906a = "aivoice/image";

    /* renamed from: g */
    public static String m158874g(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        File file = new File(externalFilesDir, f141906a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: a */
    public static String m158868a(Context context) {
        File file = new File(m158874g(context), "text_to_image");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: c */
    public static String m158870c(Context context, File file) {
        File file2 = new File(m158868a(context), "watermark");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return new File(file2, file.getName()).getAbsolutePath();
    }

    /* renamed from: f */
    public static String m158873f(String url) {
        int iLastIndexOf;
        try {
            String path = Uri.parse(url).getPath();
            if (path != null && (iLastIndexOf = path.lastIndexOf(C3734b.f7400h)) >= 0) {
                String strSubstring = path.substring(iLastIndexOf + 1);
                if (C39982d.m162600i(strSubstring)) {
                    return strSubstring;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: b */
    public static String m158869b(@NonNull String url, @NonNull String simpleName) {
        String strM158873f = m158873f(url);
        if (TextUtils.isEmpty(strM158873f)) {
            strM158873f = "png";
        }
        return simpleName + C3734b.f7400h + strM158873f;
    }

    /* renamed from: d */
    public static File m158871d(String url) throws NoSuchAlgorithmException {
        Application applicationM385g = C0092b.m378f().m385g();
        String strM18904c = C5668m.m18904c(url);
        String strM158873f = m158873f(url);
        if (TextUtils.isEmpty(strM158873f)) {
            strM158873f = "png";
        }
        File file = new File(m158868a(applicationM385g), strM18904c + C3734b.f7400h + strM158873f);
        if (!file.exists()) {
            File file2 = new File(m158868a(applicationM385g), strM18904c + C19747o.f72588d);
            if (file2.exists()) {
                file2.renameTo(file);
            }
        }
        return file;
    }

    /* renamed from: e */
    public static Uri m158872e(String url) throws NoSuchAlgorithmException {
        Application applicationM385g = C0092b.m378f().m385g();
        String strM18904c = C5668m.m18904c(url);
        String strM158873f = m158873f(url);
        if (TextUtils.isEmpty(strM158873f)) {
            strM158873f = "png";
        }
        File file = new File(m158868a(applicationM385g), strM18904c + C3734b.f7400h + strM158873f);
        if (file.exists()) {
            return Uri.fromFile(file);
        }
        File file2 = new File(m158868a(applicationM385g), strM18904c + C19747o.f72588d);
        if (file2.exists()) {
            file2.renameTo(file);
        }
        return Uri.fromFile(file);
    }
}
