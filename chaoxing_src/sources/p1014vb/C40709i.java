package p1014vb;

import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.fanya.subtitle.FatalParsingException;
import com.fanzhou.util.C26117w;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vb.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40709i {

    /* renamed from: a */
    public static String f148322a = "srt";

    /* renamed from: b */
    public static String f148323b = "ass";

    /* renamed from: c */
    public static String f148324c = "scc";

    /* renamed from: d */
    public static String f148325d = "stl";

    /* renamed from: e */
    public static String f148326e = "ttml";

    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9 A[EXC_TOP_SPLITTER, PHI: r0 r1
  0x00d9: PHI (r0v6 vb.l) = (r0v4 vb.l), (r0v5 vb.l), (r0v8 vb.l) binds: [B:55:0x00e3, B:57:0x00e7, B:50:0x00d7] A[DONT_GENERATE, DONT_INLINE]
  0x00d9: PHI (r1v7 java.io.FileInputStream) = (r1v5 java.io.FileInputStream), (r1v6 java.io.FileInputStream), (r1v9 java.io.FileInputStream) binds: [B:55:0x00e3, B:57:0x00e7, B:50:0x00d7] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C40712l m165567a(String filePath) throws Throwable {
        C40712l c40712l;
        FileInputStream fileInputStream;
        File file = new File(filePath);
        String name = file.getName();
        String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FatalParsingException e11) {
            e = e11;
            c40712l = null;
        } catch (FileNotFoundException e12) {
            e = e12;
            c40712l = null;
        } catch (IOException e13) {
            e = e13;
            c40712l = null;
        }
        try {
            if (file.exists()) {
                if (C26117w.m106852d(f148322a, strSubstring)) {
                    C40712l c40712lMo165542a = new C40704d().mo165542a(file.getName(), fileInputStream);
                    fileInputStream.close();
                    try {
                        fileInputStream.close();
                    } catch (Exception unused) {
                    }
                    return c40712lMo165542a;
                }
                if (C26117w.m106852d(f148323b, strSubstring)) {
                    C40712l c40712lMo165542a2 = new C40702b().mo165542a(file.getName(), fileInputStream);
                    fileInputStream.close();
                    try {
                        fileInputStream.close();
                    } catch (Exception unused2) {
                    }
                    return c40712lMo165542a2;
                }
                if (C26117w.m106852d(f148324c, strSubstring)) {
                    C40712l c40712lMo165542a3 = new C40703c().mo165542a(file.getName(), fileInputStream);
                    fileInputStream.close();
                    try {
                        fileInputStream.close();
                    } catch (Exception unused3) {
                    }
                    return c40712lMo165542a3;
                }
                if (C26117w.m106852d(f148325d, strSubstring)) {
                    C40712l c40712lMo165542a4 = new C40705e().mo165542a(file.getName(), fileInputStream);
                    fileInputStream.close();
                    try {
                        fileInputStream.close();
                    } catch (Exception unused4) {
                    }
                    return c40712lMo165542a4;
                }
                if (C26117w.m106852d(f148326e, strSubstring)) {
                    C40712l c40712lMo165542a5 = new C40706f().mo165542a(file.getName(), fileInputStream);
                    fileInputStream.close();
                    try {
                        fileInputStream.close();
                    } catch (Exception unused5) {
                    }
                    return c40712lMo165542a5;
                }
            }
            try {
                fileInputStream.close();
                return null;
            } catch (Exception unused6) {
                return null;
            }
        } catch (FatalParsingException e14) {
            e = e14;
            c40712l = null;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Exception unused7) {
                }
            }
            return c40712l;
        } catch (FileNotFoundException e15) {
            e = e15;
            c40712l = null;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            if (fileInputStream2 != null) {
            }
            return c40712l;
        } catch (IOException e16) {
            e = e16;
            c40712l = null;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            return c40712l;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Exception unused8) {
                }
            }
            throw th;
        }
    }
}
