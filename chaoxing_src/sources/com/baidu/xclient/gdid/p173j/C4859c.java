package com.baidu.xclient.gdid.p173j;

import android.text.TextUtils;

/* renamed from: com.baidu.xclient.gdid.j.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4859c {
    /* renamed from: a */
    public static String m13845a(String str, String str2, StringBuilder sb) {
        if (!m13847a(str2) && !TextUtils.isEmpty(str2)) {
            return str2;
        }
        m13846a(sb, str, str2);
        return "";
    }

    /* renamed from: a */
    public static void m13846a(StringBuilder sb, String str, String str2) {
        if (sb.length() != 0) {
            sb.append("_");
        }
        sb.append(str);
        sb.append("*");
        sb.append(str2);
    }

    /* renamed from: a */
    public static boolean m13847a(String str) {
        return "-1000".equals(str) || "-1001".equals(str);
    }
}
