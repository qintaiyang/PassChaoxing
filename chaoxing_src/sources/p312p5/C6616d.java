package p312p5;

import a5.b;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.utils.C3209b;
import com.chaoxing.aicommon.utils.C5142m;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import p342s4.C7181c;
import p342s4.C7182d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6616d {

    /* renamed from: a */
    public static String f19999a = "aivoice/image";

    /* renamed from: g */
    public static String m21767g(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        File file = new File(externalFilesDir, f19999a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: a */
    public static String m21761a(Context context) {
        File file = new File(m21767g(context), "text_to_image");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: c */
    public static String m21763c(Context context, File file) {
        File file2 = new File(m21761a(context), "watermark");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return new File(file2, file.getName()).getAbsolutePath();
    }

    /* renamed from: f */
    public static String m21766f(String url) {
        int iLastIndexOf;
        try {
            String path = Uri.parse(url).getPath();
            if (path != null && (iLastIndexOf = path.lastIndexOf(C3209b.f5673h)) >= 0) {
                String strSubstring = path.substring(iLastIndexOf + 1);
                if (C7182d.m24088i(strSubstring)) {
                    return strSubstring;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: b */
    public static String m21762b(@NonNull String url, @NonNull String simpleName) {
        String strM21766f = m21766f(url);
        if (TextUtils.isEmpty(strM21766f)) {
            strM21766f = C7181c.f22545l;
        }
        return simpleName + C3209b.f5673h + strM21766f;
    }

    /* renamed from: d */
    public static File m21764d(String url) throws NoSuchAlgorithmException {
        Application applicationG = b.f().g();
        String strM15644c = C5142m.m15644c(url);
        String strM21766f = m21766f(url);
        if (TextUtils.isEmpty(strM21766f)) {
            strM21766f = C7181c.f22545l;
        }
        File file = new File(m21761a(applicationG), strM15644c + C3209b.f5673h + strM21766f);
        if (!file.exists()) {
            File file2 = new File(m21761a(applicationG), strM15644c + ".jpg");
            if (file2.exists()) {
                file2.renameTo(file);
            }
        }
        return file;
    }

    /* renamed from: e */
    public static Uri m21765e(String url) throws NoSuchAlgorithmException {
        Application applicationG = b.f().g();
        String strM15644c = C5142m.m15644c(url);
        String strM21766f = m21766f(url);
        if (TextUtils.isEmpty(strM21766f)) {
            strM21766f = C7181c.f22545l;
        }
        File file = new File(m21761a(applicationG), strM15644c + C3209b.f5673h + strM21766f);
        if (file.exists()) {
            return Uri.fromFile(file);
        }
        File file2 = new File(m21761a(applicationG), strM15644c + ".jpg");
        if (file2.exists()) {
            file2.renameTo(file);
        }
        return Uri.fromFile(file);
    }
}
