package com.huawei.secure.android.common.util;

import com.alibaba.android.arouter.utils.C3734b;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FileUtil {
    public static boolean checkFileExtValid(String str, String[] strArr) {
        if (str != null && !str.isEmpty() && strArr != null) {
            String strM112829a = m112829a(str);
            for (String str2 : strArr) {
                if (strM112829a.equalsIgnoreCase(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean filePathIsValid(String str, String str2) throws IOException, IllegalArgumentException {
        if (str != null && !str.equals("") && str2 != null && !str2.equals("")) {
            try {
                String strDecode = URLDecoder.decode(str2, "utf-8");
                String strDecode2 = URLDecoder.decode(str, "utf-8");
                if (!strDecode2.contains("..") && !strDecode2.contains("./") && !strDecode2.contains(".\\.\\") && !strDecode2.contains("%00") && !strDecode.contains("..") && !strDecode.contains("./") && !strDecode.contains(".\\.\\") && !strDecode.contains("%00")) {
                    return new File(strDecode2, strDecode).getCanonicalPath().startsWith(new File(strDecode2).getCanonicalPath());
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    private static String m112829a(String str) {
        int iLastIndexOf;
        int i11;
        if (!str.isEmpty() && (iLastIndexOf = str.lastIndexOf(C3734b.f7400h)) != -1 && (i11 = iLastIndexOf + 1) != str.length()) {
            return str.substring(i11).toLowerCase(Locale.ENGLISH);
        }
        return "";
    }

    public static boolean filePathIsValid(String str) throws UnsupportedEncodingException {
        if (str == null || str.equals("")) {
            return true;
        }
        if (str.contains(C34306j.f129810a)) {
            str = str.replaceAll("%(?![0-9a-fA-F]{2})", "%25");
        }
        String strDecode = URLDecoder.decode(str, "utf-8");
        return (strDecode.contains("..") || strDecode.contains("./") || strDecode.contains(".\\.\\") || strDecode.contains("%00")) ? false : true;
    }
}
