package com.xiaomi.push;

import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fx */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32027fx {

    /* renamed from: a */
    private static final char[] f122838a = "&quot;".toCharArray();

    /* renamed from: b */
    private static final char[] f122839b = "&apos;".toCharArray();

    /* renamed from: c */
    private static final char[] f122840c = "&amp;".toCharArray();

    /* renamed from: d */
    private static final char[] f122841d = "&lt;".toCharArray();

    /* renamed from: e */
    private static final char[] f122842e = "&gt;".toCharArray();

    /* renamed from: a */
    private static Random f122837a = new Random();

    /* renamed from: f */
    private static char[] f122843f = "0123456789abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* renamed from: a */
    public static String m129782a(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        StringBuilder sb2 = new StringBuilder((int) (length * 1.3d));
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            char c11 = charArray[i11];
            if (c11 <= '>') {
                if (c11 == '<') {
                    if (i11 > i12) {
                        sb2.append(charArray, i12, i11 - i12);
                    }
                    i12 = i11 + 1;
                    sb2.append(f122841d);
                } else if (c11 == '>') {
                    if (i11 > i12) {
                        sb2.append(charArray, i12, i11 - i12);
                    }
                    i12 = i11 + 1;
                    sb2.append(f122842e);
                } else if (c11 == '&') {
                    if (i11 > i12) {
                        sb2.append(charArray, i12, i11 - i12);
                    }
                    int i13 = i11 + 5;
                    if (length <= i13 || charArray[i11 + 1] != '#' || !Character.isDigit(charArray[i11 + 2]) || !Character.isDigit(charArray[i11 + 3]) || !Character.isDigit(charArray[i11 + 4]) || charArray[i13] != ';') {
                        i12 = i11 + 1;
                        sb2.append(f122840c);
                    }
                } else if (c11 == '\"') {
                    if (i11 > i12) {
                        sb2.append(charArray, i12, i11 - i12);
                    }
                    i12 = i11 + 1;
                    sb2.append(f122838a);
                } else if (c11 == '\'') {
                    if (i11 > i12) {
                        sb2.append(charArray, i12, i11 - i12);
                    }
                    i12 = i11 + 1;
                    sb2.append(f122839b);
                }
            }
            i11++;
        }
        if (i12 == 0) {
            return str;
        }
        if (i11 > i12) {
            sb2.append(charArray, i12, i11 - i12);
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static final String m129785b(String str) {
        return m129783a(m129783a(m129783a(m129783a(m129783a(str, "&lt;", "<"), "&gt;", ">"), "&quot;", "\""), "&apos;", "'"), "&amp;", "&");
    }

    /* renamed from: a */
    public static final String m129783a(String str, String str2, String str3) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(str2, 0);
        if (iIndexOf < 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        char[] charArray2 = str3.toCharArray();
        int length = str2.length();
        StringBuilder sb2 = new StringBuilder(charArray.length);
        sb2.append(charArray, 0, iIndexOf);
        sb2.append(charArray2);
        int i11 = iIndexOf + length;
        while (true) {
            int iIndexOf2 = str.indexOf(str2, i11);
            if (iIndexOf2 > 0) {
                sb2.append(charArray, i11, iIndexOf2 - i11);
                sb2.append(charArray2);
                i11 = iIndexOf2 + length;
            } else {
                sb2.append(charArray, i11, charArray.length - i11);
                return sb2.toString();
            }
        }
    }

    /* renamed from: a */
    public static String m129784a(byte[] bArr) {
        return String.valueOf(C31893ay.m128724a(bArr));
    }

    /* renamed from: a */
    public static String m129781a(int i11) {
        if (i11 < 1) {
            return null;
        }
        char[] cArr = new char[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            cArr[i12] = f122843f[f122837a.nextInt(71)];
        }
        return new String(cArr);
    }
}
