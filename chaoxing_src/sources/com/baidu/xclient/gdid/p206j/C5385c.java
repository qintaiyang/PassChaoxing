package com.baidu.xclient.gdid.p206j;

import android.text.TextUtils;

/* renamed from: com.baidu.xclient.gdid.j.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5385c {
    /* renamed from: a */
    public static String m17126a(String str, String str2, StringBuilder sb2) {
        if (!m17128a(str2) && !TextUtils.isEmpty(str2)) {
            return str2;
        }
        m17127a(sb2, str, str2);
        return "";
    }

    /* renamed from: a */
    public static void m17127a(StringBuilder sb2, String str, String str2) {
        if (sb2.length() != 0) {
            sb2.append("_");
        }
        sb2.append(str);
        sb2.append("*");
        sb2.append(str2);
    }

    /* renamed from: a */
    public static boolean m17128a(String str) {
        return "-1000".equals(str) || "-1001".equals(str);
    }
}
