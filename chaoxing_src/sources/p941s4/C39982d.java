package p941s4;

import androidx.annotation.Nullable;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39982d {

    /* renamed from: a */
    public static final String[] f145832a = {"doc", "docx"};

    /* renamed from: b */
    public static final String[] f145833b = {"xls", "xlsx"};

    /* renamed from: c */
    public static final String[] f145834c = {"ppt", "pptx"};

    /* renamed from: d */
    public static final String[] f145835d = {"wps"};

    /* renamed from: e */
    public static final String[] f145836e = {"pdf", "doc", "docx", "xls", "xlsx", "ppt", "pptx", "wps", "txt"};

    /* renamed from: f */
    public static final String[] f145837f = {"jpg", "jpeg", "png", "gif", "bmp", "svg", "webp", "psd"};

    /* renamed from: g */
    public static final String[] f145838g = {"mp4", "m3u8", "m4v", "3gp", "mov", "avi", "mkv", "rm", "rmvb", "wmv", "asf"};

    /* renamed from: h */
    public static final String[] f145839h = {"mp3", "m4a", "ogg", "wav", "wma", "aac", "amr", "flac", "ape"};

    /* renamed from: i */
    public static final String[] f145840i = {"zip", "rar"};

    /* renamed from: j */
    public static final String[] f145841j = {"apk"};

    /* renamed from: k */
    public static final String[] f145842k = {"epub", "pdz", "pdzx", "pdg"};

    /* renamed from: l */
    public static final String[] f145843l = {"pdz", "pdzx", "pdg"};

    /* renamed from: a */
    public static boolean m162592a(@Nullable String fileExtension, @Nullable String[] targetFileExtensions) {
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
    public static String m162593b(@Nullable File file) {
        if (file != null) {
            return m162594c(file.getName());
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public static String m162594c(@Nullable String fileName) {
        int iLastIndexOf;
        int i11;
        if (fileName == null || (iLastIndexOf = fileName.lastIndexOf(46)) == -1 || (i11 = iLastIndexOf + 1) == fileName.length()) {
            return null;
        }
        return fileName.substring(i11);
    }

    /* renamed from: d */
    public static boolean m162595d(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145841j);
    }

    /* renamed from: e */
    public static boolean m162596e(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145839h);
    }

    /* renamed from: f */
    public static boolean m162597f(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145842k);
    }

    /* renamed from: g */
    public static boolean m162598g(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145843l);
    }

    /* renamed from: h */
    public static boolean m162599h(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145836e);
    }

    /* renamed from: i */
    public static boolean m162600i(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145837f);
    }

    /* renamed from: k */
    public static boolean m162602k(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145832a);
    }

    /* renamed from: l */
    public static boolean m162603l(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145834c);
    }

    /* renamed from: m */
    public static boolean m162604m(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145833b);
    }

    /* renamed from: n */
    public static boolean m162605n(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145835d);
    }

    /* renamed from: o */
    public static boolean m162606o(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145838g);
    }

    /* renamed from: p */
    public static boolean m162607p(@Nullable String fileExtension) {
        return m162592a(fileExtension, f145840i);
    }

    /* renamed from: j */
    public static boolean m162601j(@Nullable String fileExtension) {
        if (!m162602k(fileExtension) && !m162604m(fileExtension) && !m162603l(fileExtension)) {
            return false;
        }
        return true;
    }
}
