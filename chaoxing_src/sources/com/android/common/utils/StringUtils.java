package com.android.common.utils;

import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StringUtils {
    public static boolean isEmpty(String str) {
        return str == null || "".equals(str.trim());
    }

    public static String cutString(String str, int length) {
        if (isEmpty(str)) {
            return "";
        }
        if (str.length() > length) {
            return str.substring(0, length - 3) + C35212b.f133044f;
        }
        return str;
    }

    public static String trimNewLine(String str) {
        char c11;
        if (isEmpty(str)) {
            return "";
        }
        int length = str.length() - 1;
        char[] charArray = str.toCharArray();
        int i11 = 0;
        while (i11 <= length && ((c11 = charArray[i11]) == '\r' || c11 == '\n')) {
            i11++;
        }
        int i12 = length;
        while (i12 >= i11) {
            char c12 = charArray[i12];
            if (c12 > ' ' && c12 != '\r' && c12 != '\n') {
                break;
            }
            i12--;
        }
        if (i11 == 0 && i12 == length) {
            return str;
        }
        return new String(charArray, i11, (i12 - i11) + 1);
    }
}
