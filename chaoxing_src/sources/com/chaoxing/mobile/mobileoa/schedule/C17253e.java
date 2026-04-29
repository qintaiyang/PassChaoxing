package com.chaoxing.mobile.mobileoa.schedule;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17253e {
    /* renamed from: a */
    public static String m66784a(String... rules) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : rules) {
            stringBuffer.append("(");
            stringBuffer.append(str);
            stringBuffer.append(")");
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m66786c(String rule) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        stringBuffer.append(rule);
        stringBuffer.append("]+");
        return stringBuffer.toString();
    }

    /* renamed from: d */
    public static String m66787d(String rule) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        stringBuffer.append(rule);
        stringBuffer.append("]*");
        return stringBuffer.toString();
    }

    /* renamed from: e */
    public static String m66788e(String... rules) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : rules) {
            if (stringBuffer.length() != 0) {
                stringBuffer.append("|");
            }
            stringBuffer.append("(");
            stringBuffer.append(str);
            stringBuffer.append(")");
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static String m66785b(String data, String rule) {
        Matcher matcher = Pattern.compile(rule).matcher(data);
        StringBuffer stringBuffer = new StringBuffer();
        if (matcher.find()) {
            stringBuffer.append(String.valueOf(matcher.group()));
            return stringBuffer.toString();
        }
        return "";
    }
}
