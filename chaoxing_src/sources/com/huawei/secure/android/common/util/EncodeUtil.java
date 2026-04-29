package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EncodeUtil {

    /* renamed from: a */
    private static final String f105435a = "EncodeUtil";

    /* renamed from: b */
    private static final char[] f105436b = {',', '.', '-', '_'};

    /* renamed from: c */
    private static final String[] f105437c = new String[256];

    static {
        for (char c11 = 0; c11 < 255; c11 = (char) (c11 + 1)) {
            if ((c11 < '0' || c11 > '9') && ((c11 < 'A' || c11 > 'Z') && (c11 < 'a' || c11 > 'z'))) {
                f105437c[c11] = m112828b(c11).intern();
            } else {
                f105437c[c11] = null;
            }
        }
    }

    /* renamed from: a */
    private static String m112826a(char[] cArr, String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            sb2.append(m112825a(cArr, Character.valueOf(str.charAt(i11))));
        }
        return sb2.toString();
    }

    public static String encodeForJavaScript(String str) {
        return encodeForJavaScript(str, f105436b);
    }

    public static String encodeForJavaScript(String str, char[] cArr) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return m112826a(cArr, str);
        } catch (Exception e11) {
            Log.e(f105435a, "encode js: " + e11.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    private static String m112828b(char c11) {
        return Integer.toHexString(c11);
    }

    public static String decodeForJavaScript(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            C27886a c27886a = new C27886a(str);
            while (c27886a.m112881a()) {
                Character chM112823a = m112823a(c27886a);
                if (chM112823a != null) {
                    sb2.append(chM112823a);
                } else {
                    sb2.append(c27886a.m112885d());
                }
            }
            return sb2.toString();
        } catch (Exception e11) {
            Log.e(f105435a, "decode js: " + e11.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    private static String m112825a(char[] cArr, Character ch2) {
        if (m112827a(ch2.charValue(), cArr)) {
            return "" + ch2;
        }
        if (m112824a(ch2.charValue()) == null) {
            return "" + ch2;
        }
        String hexString = Integer.toHexString(ch2.charValue());
        if (ch2.charValue() < 256) {
            return "\\x" + "00".substring(hexString.length()) + hexString.toUpperCase(Locale.ENGLISH);
        }
        return "\\u" + "0000".substring(hexString.length()) + hexString.toUpperCase(Locale.ENGLISH);
    }

    /* renamed from: a */
    private static boolean m112827a(char c11, char[] cArr) {
        for (char c12 : cArr) {
            if (c11 == c12) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static String m112824a(char c11) {
        if (c11 < 255) {
            return f105437c[c11];
        }
        return m112828b(c11);
    }

    /* renamed from: a */
    private static Character m112823a(C27886a c27886a) throws NumberFormatException {
        c27886a.m112884c();
        Character chM112885d = c27886a.m112885d();
        if (chM112885d == null) {
            c27886a.m112890i();
            return null;
        }
        if (chM112885d.charValue() != '\\') {
            c27886a.m112890i();
            return null;
        }
        Character chM112885d2 = c27886a.m112885d();
        if (chM112885d2 == null) {
            c27886a.m112890i();
            return null;
        }
        if (chM112885d2.charValue() == 'b') {
            return '\b';
        }
        if (chM112885d2.charValue() == 't') {
            return '\t';
        }
        if (chM112885d2.charValue() == 'n') {
            return '\n';
        }
        if (chM112885d2.charValue() == 'v') {
            return (char) 11;
        }
        if (chM112885d2.charValue() == 'f') {
            return '\f';
        }
        if (chM112885d2.charValue() == 'r') {
            return '\r';
        }
        if (chM112885d2.charValue() == '\"') {
            return Character.valueOf(C36700v0.f136558b);
        }
        if (chM112885d2.charValue() == '\'') {
            return '\'';
        }
        if (chM112885d2.charValue() == '\\') {
            return '\\';
        }
        int i11 = 0;
        if (Character.toLowerCase(chM112885d2.charValue()) == 'x') {
            StringBuilder sb2 = new StringBuilder();
            while (i11 < 2) {
                Character chM112886e = c27886a.m112886e();
                if (chM112886e != null) {
                    sb2.append(chM112886e);
                    i11++;
                } else {
                    c27886a.m112890i();
                    return null;
                }
            }
            try {
                int i12 = Integer.parseInt(sb2.toString(), 16);
                if (Character.isValidCodePoint(i12)) {
                    return Character.valueOf((char) i12);
                }
            } catch (NumberFormatException unused) {
                c27886a.m112890i();
                return null;
            }
        } else if (Character.toLowerCase(chM112885d2.charValue()) == 'u') {
            StringBuilder sb3 = new StringBuilder();
            while (i11 < 4) {
                Character chM112886e2 = c27886a.m112886e();
                if (chM112886e2 != null) {
                    sb3.append(chM112886e2);
                    i11++;
                } else {
                    c27886a.m112890i();
                    return null;
                }
            }
            try {
                int i13 = Integer.parseInt(sb3.toString(), 16);
                if (Character.isValidCodePoint(i13)) {
                    return Character.valueOf((char) i13);
                }
            } catch (NumberFormatException unused2) {
                c27886a.m112890i();
                return null;
            }
        } else if (C27886a.m112879c(chM112885d2)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(chM112885d2);
            Character chM112885d3 = c27886a.m112885d();
            if (!C27886a.m112879c(chM112885d3)) {
                c27886a.m112880a(chM112885d3);
            } else {
                sb4.append(chM112885d3);
                Character chM112885d4 = c27886a.m112885d();
                if (!C27886a.m112879c(chM112885d4)) {
                    c27886a.m112880a(chM112885d4);
                } else {
                    sb4.append(chM112885d4);
                }
            }
            try {
                int i14 = Integer.parseInt(sb4.toString(), 8);
                if (Character.isValidCodePoint(i14)) {
                    return Character.valueOf((char) i14);
                }
            } catch (NumberFormatException unused3) {
                c27886a.m112890i();
                return null;
            }
        }
        return chM112885d2;
    }
}
