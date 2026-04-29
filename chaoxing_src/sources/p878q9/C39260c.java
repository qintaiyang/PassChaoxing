package p878q9;

import androidx.annotation.Nullable;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q9.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39260c {

    /* renamed from: a */
    public static final String[] f142688a = {"doc", "docx"};

    /* renamed from: b */
    public static final String[] f142689b = {"xls", "xlsx"};

    /* renamed from: c */
    public static final String[] f142690c = {"ppt", "pptx"};

    /* renamed from: d */
    public static final String[] f142691d = {"wps"};

    /* renamed from: e */
    public static final String[] f142692e = {"pdf", "doc", "docx", "xls", "xlsx", "ppt", "pptx", "wps", "txt"};

    /* renamed from: f */
    public static final String[] f142693f = {"jpg", "jpeg", "png", "gif", "bmp", "svg", "webp", "psd"};

    /* renamed from: g */
    public static final String[] f142694g = {"mp4", "m3u8", "m4v", "3gp", "mov", "avi", "mkv", "rm", "rmvb", "wmv", "asf"};

    /* renamed from: h */
    public static final String[] f142695h = {"mp3", "m4a", "ogg", "wav", "wma", "aac", "amr", "flac", "ape"};

    /* renamed from: i */
    public static final String[] f142696i = {"zip", "rar"};

    /* renamed from: j */
    public static final String[] f142697j = {"apk"};

    /* renamed from: k */
    public static final String[] f142698k = {"epub", "pdz", "pdzx", "pdg"};

    /* renamed from: l */
    public static final String[] f142699l = {"pdz", "pdzx", "pdg"};

    /* renamed from: a */
    public static boolean m159708a(@Nullable String fileExtension, @Nullable String[] targetFileExtensions) {
        if (fileExtension != null && targetFileExtensions != null) {
            for (String str : targetFileExtensions) {
                if (str.equalsIgnoreCase(fileExtension)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    /* renamed from: b */
    public static String m159709b(@Nullable File file) {
        if (file != null) {
            return m159710c(file.getName());
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public static String m159710c(@Nullable String fileName) {
        int iLastIndexOf;
        int i11;
        if (fileName == null || (iLastIndexOf = fileName.lastIndexOf(46)) == -1 || (i11 = iLastIndexOf + 1) == fileName.length()) {
            return null;
        }
        return fileName.substring(i11);
    }

    /* renamed from: d */
    public static boolean m159711d(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142697j);
    }

    /* renamed from: e */
    public static boolean m159712e(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142695h);
    }

    /* renamed from: f */
    public static boolean m159713f(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142698k);
    }

    /* renamed from: g */
    public static boolean m159714g(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142699l);
    }

    /* renamed from: h */
    public static boolean m159715h(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142692e);
    }

    /* renamed from: i */
    public static boolean m159716i(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142693f);
    }

    /* renamed from: k */
    public static boolean m159718k(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142688a);
    }

    /* renamed from: l */
    public static boolean m159719l(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142690c);
    }

    /* renamed from: m */
    public static boolean m159720m(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142689b);
    }

    /* renamed from: n */
    public static boolean m159721n(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142691d);
    }

    /* renamed from: o */
    public static boolean m159722o(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142694g);
    }

    /* renamed from: p */
    public static boolean m159723p(@Nullable String fileExtension) {
        return m159708a(fileExtension, f142696i);
    }

    /* renamed from: j */
    public static boolean m159717j(@Nullable String fileExtension) {
        if (!m159718k(fileExtension) && !m159720m(fileExtension) && !m159719l(fileExtension)) {
            return false;
        }
        return true;
    }
}
