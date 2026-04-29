package com.android.common.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class UnicodeUtil {
    public static String decodeUnicode(String str) {
        Matcher matcher = Pattern.compile("((\\\\u)|(/u))([0-9a-fA-F]{4})").matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        int iEnd = 0;
        while (matcher.find(iEnd)) {
            int iStart = matcher.start();
            if (iStart > iEnd) {
                stringBuffer.append(str.substring(iEnd, iStart));
            }
            stringBuffer.append(String.valueOf((char) Integer.valueOf(matcher.group().substring(2), 16).intValue()));
            iEnd = matcher.end();
        }
        int length = str.length();
        if (length > iEnd) {
            stringBuffer.append(str.substring(iEnd, length));
        }
        return stringBuffer.toString();
    }

    public static void main(String[] args) {
    }
}
