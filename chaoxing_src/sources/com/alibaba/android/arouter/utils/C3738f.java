package com.alibaba.android.arouter.utils;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.utils.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3738f {
    /* renamed from: a */
    public static String m9735a(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb2 = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb2.append("    at ");
            sb2.append(stackTraceElement.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m9736b(String str) {
        return (!str.contains("|") || str.endsWith("|")) ? str : str.substring(0, str.indexOf("|"));
    }

    /* renamed from: c */
    public static String m9737c(String str) {
        return (!str.contains("|") || str.startsWith("|")) ? str : str.substring(str.indexOf("|") + 1);
    }

    /* renamed from: d */
    public static boolean m9738d(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* renamed from: e */
    public static Map<String, String> m9739e(Uri uri) {
        String strSubstring;
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            return Collections.EMPTY_MAP;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i11 = 0;
        do {
            int iIndexOf = encodedQuery.indexOf(38, i11);
            if (iIndexOf == -1) {
                iIndexOf = encodedQuery.length();
            }
            int iIndexOf2 = encodedQuery.indexOf(61, i11);
            if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                iIndexOf2 = iIndexOf;
            }
            String strSubstring2 = encodedQuery.substring(i11, iIndexOf2);
            if (!TextUtils.isEmpty(strSubstring2)) {
                if (iIndexOf2 == iIndexOf) {
                    strSubstring = "";
                } else {
                    strSubstring = encodedQuery.substring(iIndexOf2 + 1, iIndexOf);
                }
                linkedHashMap.put(Uri.decode(strSubstring2), Uri.decode(strSubstring));
            }
            i11 = iIndexOf + 1;
        } while (i11 < encodedQuery.length());
        return Collections.unmodifiableMap(linkedHashMap);
    }
}
