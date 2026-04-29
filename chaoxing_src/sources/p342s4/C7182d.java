package p342s4;

import androidx.annotation.Nullable;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7182d {

    /* renamed from: a */
    public static final String[] f22560a = {C7181c.f22536c, C7181c.f22537d};

    /* renamed from: b */
    public static final String[] f22561b = {C7181c.f22538e, C7181c.f22539f};

    /* renamed from: c */
    public static final String[] f22562c = {C7181c.f22540g, C7181c.f22541h};

    /* renamed from: d */
    public static final String[] f22563d = {C7181c.f22542i};

    /* renamed from: e */
    public static final String[] f22564e = {C7181c.f22534a, C7181c.f22536c, C7181c.f22537d, C7181c.f22538e, C7181c.f22539f, C7181c.f22540g, C7181c.f22541h, C7181c.f22542i, C7181c.f22535b};

    /* renamed from: f */
    public static final String[] f22565f = {C7181c.f22543j, C7181c.f22544k, C7181c.f22545l, C7181c.f22546m, C7181c.f22547n, C7181c.f22548o, C7181c.f22549p, C7181c.f22550q};

    /* renamed from: g */
    public static final String[] f22566g = {C7181c.f22551r, C7181c.f22552s, C7181c.f22553t, C7181c.f22554u, C7181c.f22555v, C7181c.f22556w, C7181c.f22557x, C7181c.f22558y, C7181c.f22559z, C7181c.f22514A, C7181c.f22515B};

    /* renamed from: h */
    public static final String[] f22567h = {C7181c.f22516C, C7181c.f22517D, C7181c.f22518E, C7181c.f22519F, C7181c.f22520G, C7181c.f22521H, C7181c.f22522I, C7181c.f22523J, C7181c.f22524K};

    /* renamed from: i */
    public static final String[] f22568i = {C7181c.f22525L, C7181c.f22526M};

    /* renamed from: j */
    public static final String[] f22569j = {C7181c.f22527N};

    /* renamed from: k */
    public static final String[] f22570k = {C7181c.f22528O, C7181c.f22529P, C7181c.f22530Q, C7181c.f22531R};

    /* renamed from: l */
    public static final String[] f22571l = {C7181c.f22529P, C7181c.f22530Q, C7181c.f22531R};

    /* renamed from: a */
    public static boolean m24080a(@Nullable String fileExtension, @Nullable String[] targetFileExtensions) {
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
    public static String m24081b(@Nullable File file) {
        if (file != null) {
            return m24082c(file.getName());
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public static String m24082c(@Nullable String fileName) {
        int iLastIndexOf;
        int i9;
        if (fileName == null || (iLastIndexOf = fileName.lastIndexOf(46)) == -1 || (i9 = iLastIndexOf + 1) == fileName.length()) {
            return null;
        }
        return fileName.substring(i9);
    }

    /* renamed from: d */
    public static boolean m24083d(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22569j);
    }

    /* renamed from: e */
    public static boolean m24084e(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22567h);
    }

    /* renamed from: f */
    public static boolean m24085f(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22570k);
    }

    /* renamed from: g */
    public static boolean m24086g(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22571l);
    }

    /* renamed from: h */
    public static boolean m24087h(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22564e);
    }

    /* renamed from: i */
    public static boolean m24088i(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22565f);
    }

    /* renamed from: k */
    public static boolean m24090k(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22560a);
    }

    /* renamed from: l */
    public static boolean m24091l(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22562c);
    }

    /* renamed from: m */
    public static boolean m24092m(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22561b);
    }

    /* renamed from: n */
    public static boolean m24093n(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22563d);
    }

    /* renamed from: o */
    public static boolean m24094o(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22566g);
    }

    /* renamed from: p */
    public static boolean m24095p(@Nullable String fileExtension) {
        return m24080a(fileExtension, f22568i);
    }

    /* renamed from: j */
    public static boolean m24089j(@Nullable String fileExtension) {
        if (!m24090k(fileExtension) && !m24092m(fileExtension) && !m24091l(fileExtension)) {
            return false;
        }
        return true;
    }
}
