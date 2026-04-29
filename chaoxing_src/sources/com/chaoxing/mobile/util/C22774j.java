package com.chaoxing.mobile.util;

import android.text.TextUtils;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22774j {
    /* renamed from: b */
    public static String m91361b(String json, String name) {
        String str = "\"" + name + "\":";
        int iIndexOf = json.indexOf(str);
        if (iIndexOf < 0) {
            return null;
        }
        int length = iIndexOf + str.length();
        int iIndexOf2 = json.indexOf(",", length);
        int iIndexOf3 = json.indexOf(C37850f.f139769d, length);
        if (iIndexOf2 < 0 || iIndexOf2 > iIndexOf3) {
            if (iIndexOf3 < 0) {
                return null;
            }
            iIndexOf2 = iIndexOf3;
        }
        String strSubstring = json.substring(length, iIndexOf2);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        return strSubstring.contains("\"") ? strSubstring.replaceAll("\"", "") : strSubstring;
    }

    /* renamed from: a */
    public static int m91360a(String json, String name) {
        try {
            return Integer.parseInt(m91361b(json, name));
        } catch (NumberFormatException unused) {
            return 0;
        }
    }
}
