package com.chaoxing.core.util;

import io.noties.markwon.image.C34306j;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import junit.framework.C35212b;
import p637hx.C33715o;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.util.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6782k {

    /* renamed from: a */
    public static final Pattern f21027a = Pattern.compile("\\{([^\\s]+?)\\}");

    /* renamed from: b */
    public static final List<Character> f21028b;

    /* renamed from: A */
    public static boolean m24709A(Object o11) {
        return m24710B(o11, false);
    }

    /* renamed from: E */
    public static float m24713E(Object o11) {
        return m24714F(o11, 0.0f);
    }

    /* renamed from: G */
    public static int m24715G(Object o11) {
        return m24716H(o11, 0);
    }

    /* renamed from: K */
    public static short m24719K(Object o11) {
        return m24720L(o11, (short) 0);
    }

    /* renamed from: j */
    public static int m24735j(Number number) {
        return m24736k(number, 0);
    }

    /* renamed from: m */
    public static boolean m24738m(String... s11) {
        for (String str : s11) {
            if (m24737l(str)) {
                return true;
            }
        }
        return false;
    }

    static {
        ArrayList arrayList = new ArrayList();
        f21028b = arrayList;
        arrayList.add(new Character('0'));
        arrayList.add(new Character('1'));
        arrayList.add(new Character('2'));
        arrayList.add(new Character('3'));
        arrayList.add(new Character('4'));
        arrayList.add(new Character('5'));
        arrayList.add(new Character('6'));
        arrayList.add(new Character('7'));
        arrayList.add(new Character('8'));
        arrayList.add(new Character('9'));
        arrayList.add(new Character('a'));
        arrayList.add(new Character('b'));
        arrayList.add(new Character('c'));
        arrayList.add(new Character('d'));
        arrayList.add(new Character('e'));
        arrayList.add(new Character('f'));
    }

    /* renamed from: B */
    public static boolean m24710B(Object o11, boolean defaultV) {
        if (o11 != null) {
            try {
                return Boolean.parseBoolean(o11.toString());
            } catch (NumberFormatException unused) {
            }
        }
        return defaultV;
    }

    /* renamed from: C */
    public static double m24711C(Object o11) {
        return m24712D(o11, 0.0d);
    }

    /* renamed from: D */
    public static double m24712D(Object o11, double defaultV) {
        if (o11 != null) {
            try {
                return Double.parseDouble(o11.toString());
            } catch (NumberFormatException unused) {
            }
        }
        return defaultV;
    }

    /* renamed from: F */
    public static float m24714F(Object o11, float defaultV) {
        if (o11 != null) {
            try {
                return Float.parseFloat(o11.toString());
            } catch (NumberFormatException unused) {
            }
        }
        return defaultV;
    }

    /* renamed from: H */
    public static int m24716H(Object o11, int defaultV) {
        if (o11 != null) {
            try {
                return Integer.parseInt(o11.toString());
            } catch (NumberFormatException unused) {
            }
        }
        return defaultV;
    }

    /* renamed from: I */
    public static long m24717I(Object o11) {
        return m24718J(o11, 0L);
    }

    /* renamed from: J */
    public static long m24718J(Object o11, long defaultV) {
        if (o11 != null) {
            try {
                return Long.parseLong(o11.toString());
            } catch (NumberFormatException unused) {
            }
        }
        return defaultV;
    }

    /* renamed from: L */
    public static short m24720L(Object o11, short defaultV) {
        if (o11 != null) {
            try {
                return Short.parseShort(o11.toString());
            } catch (NumberFormatException unused) {
            }
        }
        return defaultV;
    }

    /* renamed from: N */
    public static String m24722N(String src) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.ensureCapacity(src.length());
        int length = 0;
        while (length < src.length()) {
            int iIndexOf = src.indexOf(C34306j.f129810a, length);
            if (iIndexOf == length) {
                int i11 = iIndexOf + 1;
                if (src.charAt(i11) == 'u') {
                    int i12 = iIndexOf + 2;
                    iIndexOf += 6;
                    stringBuffer.append((char) Integer.parseInt(src.substring(i12, iIndexOf), 16));
                } else {
                    iIndexOf += 3;
                    stringBuffer.append((char) Integer.parseInt(src.substring(i11, iIndexOf), 16));
                }
            } else if (iIndexOf == -1) {
                stringBuffer.append(src.substring(length));
                length = src.length();
            } else {
                stringBuffer.append(src.substring(length, iIndexOf));
            }
            length = iIndexOf;
        }
        return stringBuffer.toString();
    }

    /* renamed from: O */
    public static String m24723O(String s11) {
        if (s11 == null) {
            return null;
        }
        try {
            return new String(s11.getBytes("UTF-8"), "ISO-8859-1").trim();
        } catch (Exception unused) {
            return s11;
        }
    }

    /* renamed from: Q */
    public static String m24725Q(Object s11, String decorator) {
        return decorator + s11 + decorator;
    }

    /* renamed from: a */
    public static String m24726a(byte[] bytes) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bytes) {
            int i11 = b11 & 255;
            if (i11 <= 15) {
                sb2.append("0");
            }
            sb2.append(Integer.toHexString(i11));
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m24727b(String src) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.ensureCapacity(src.length() * 6);
        for (int i11 = 0; i11 < src.length(); i11++) {
            char cCharAt = src.charAt(i11);
            if (Character.isDigit(cCharAt) || Character.isLowerCase(cCharAt) || Character.isUpperCase(cCharAt)) {
                stringBuffer.append(cCharAt);
            } else if (cCharAt < 256) {
                stringBuffer.append(C34306j.f129810a);
                if (cCharAt < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toString(cCharAt, 16));
            } else {
                stringBuffer.append("%u");
                stringBuffer.append(Integer.toString(cCharAt, 16));
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: f */
    public static String m24731f(String s11) {
        if (s11 == null) {
            return null;
        }
        try {
            return new String(s11.getBytes("GBK"), "ISO-8859-1").trim();
        } catch (Exception unused) {
            return s11;
        }
    }

    /* renamed from: g */
    public static String m24732g(String str) {
        try {
            return URLEncoder.encode(str, C33715o.f129071g);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: h */
    public static byte m24733h(String s11) {
        List<Character> list = f21028b;
        return (byte) ((list.indexOf(new Character(s11.charAt(0))) << 4) + list.indexOf(new Character(s11.charAt(1))));
    }

    /* renamed from: k */
    public static int m24736k(Number number, int defaultV) {
        return number == null ? defaultV : number.intValue();
    }

    /* renamed from: l */
    public static boolean m24737l(String s11) {
        return s11 == null || s11.trim().equals("");
    }

    /* renamed from: n */
    public static String m24739n(String s11) {
        if (s11 == null) {
            return null;
        }
        try {
            return new String(s11.getBytes("ISO-8859-1"), "GBK").trim();
        } catch (Exception unused) {
            return s11;
        }
    }

    /* renamed from: o */
    public static String m24740o(String s11) {
        if (s11 == null) {
            return null;
        }
        try {
            return new String(s11.getBytes("ISO-8859-1"), "UTF-8").trim();
        } catch (Exception unused) {
            return s11;
        }
    }

    /* renamed from: q */
    public static String m24742q(Collection s11, String delimiter) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = s11.iterator();
        if (it.hasNext()) {
            sb2.append(it.next());
            while (it.hasNext()) {
                sb2.append(delimiter);
                sb2.append(it.next());
            }
        }
        return sb2.toString();
    }

    /* renamed from: r */
    public static String m24743r(int[] arr, String delimiter) {
        StringBuilder sb2 = new StringBuilder();
        int length = arr.length;
        if (length > 0) {
            sb2.append(arr[0]);
        }
        for (int i11 = 1; i11 < length; i11++) {
            sb2.append(delimiter);
            sb2.append(arr[i11]);
        }
        return sb2.toString();
    }

    /* renamed from: s */
    public static String m24744s(String[] arr, String delimiter) {
        StringBuilder sb2 = new StringBuilder();
        int length = arr.length;
        if (length > 0) {
            sb2.append(arr[0]);
        }
        for (int i11 = 1; i11 < length; i11++) {
            sb2.append(delimiter);
            sb2.append(arr[i11]);
        }
        return sb2.toString();
    }

    /* renamed from: t */
    public static long m24745t(Number number) {
        return m24746u(number, 0L);
    }

    /* renamed from: u */
    public static long m24746u(Number number, long defaultV) {
        return number == null ? defaultV : number.longValue();
    }

    /* renamed from: x */
    public static String m24749x(String s11) {
        return s11 == null ? "" : s11.trim();
    }

    /* renamed from: y */
    public static String m24750y(int _length, CharSequence _str) {
        if (_str == null) {
            return "";
        }
        if (_str.length() <= _length) {
            return _str.toString();
        }
        return ((Object) _str.subSequence(0, (_length * 3) / 4)) + C35212b.f133044f + ((Object) _str.subSequence(_str.length() - (_length / 4), _str.length()));
    }

    /* renamed from: z */
    public static String m24751z(int _length, String _str) {
        if (_str == null) {
            return "";
        }
        if (_str.length() <= _length) {
            return _str;
        }
        return _str.substring(0, (_length * 3) / 4) + C35212b.f133044f + _str.substring(_str.length() - (_length / 4));
    }

    /* renamed from: M */
    public static String[] m24721M(String sourse, String spliter) {
        String strM24749x = m24749x(sourse);
        int length = spliter.length();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (true) {
            int iIndexOf = strM24749x.indexOf(spliter, i11);
            if (iIndexOf == -1) {
                break;
            }
            arrayList.add(strM24749x.substring(i11, iIndexOf));
            i11 = iIndexOf + length;
        }
        if (arrayList.size() > 0) {
            arrayList.add(strM24749x.substring(strM24749x.lastIndexOf(spliter) + spliter.length(), strM24749x.length()));
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }

    /* renamed from: P */
    public static String m24724P(String str) {
        if (m24737l(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static String m24728c(String s11, String defaultv) {
        if (m24737l(s11)) {
            return defaultv;
        }
        return s11;
    }

    /* renamed from: d */
    public static String m24729d(String str, Map<String, ?> args) {
        if (m24737l(str)) {
            return "";
        }
        String strReplaceAll = str.replaceAll("\\{ldelim\\}", "{").replaceAll("\\{rdelim\\}", C37850f.f139769d);
        Matcher matcher = f21027a.matcher(strReplaceAll);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            Object obj = args.get(strGroup);
            if (obj != null) {
                strReplaceAll = strReplaceAll.replaceAll("\\{" + strGroup + "\\}", obj.toString());
            } else {
                strReplaceAll = strReplaceAll.replaceAll("\\{" + strGroup + "\\}", "");
            }
        }
        return strReplaceAll;
    }

    /* renamed from: e */
    public static String m24730e(String str, Object... args) {
        if (m24737l(str)) {
            return "";
        }
        for (int i11 = 0; i11 < args.length; i11++) {
            if (args[i11] != null) {
                str = str.replace("{" + (i11 + 1) + C37850f.f139769d, args[i11].toString());
            }
        }
        return str.replaceAll("\\{\\d\\}", "").replaceAll("\\{ldelim\\}", "{").replaceAll("\\{rdelim\\}", C37850f.f139769d);
    }

    /* renamed from: i */
    public static byte[] m24734i(String input) {
        int length = input.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            bArr[i11] = m24733h(input.substring(i12, i12 + 2));
        }
        return bArr;
    }

    /* renamed from: p */
    public static String m24741p(Object array, String delimiter) {
        if (array.getClass().isArray()) {
            StringBuilder sb2 = new StringBuilder();
            int length = Array.getLength(array);
            if (length > 0) {
                sb2.append(Array.get(array, 0));
            }
            for (int i11 = 1; i11 < length; i11++) {
                sb2.append(delimiter);
                sb2.append(Array.get(array, i11));
            }
            return sb2.toString();
        }
        throw new IllegalArgumentException(array + " is not a array.");
    }

    /* renamed from: v */
    public static String[] m24747v(CharSequence s11, String regex) {
        return m24748w(s11, Pattern.compile(regex));
    }

    /* renamed from: w */
    public static String[] m24748w(CharSequence s11, Pattern regex) {
        Matcher matcher = regex.matcher(s11);
        if (matcher.find()) {
            int iGroupCount = matcher.groupCount() + 1;
            String[] strArr = new String[iGroupCount];
            for (int i11 = 0; i11 < iGroupCount; i11++) {
                strArr[i11] = matcher.group(i11);
            }
            return strArr;
        }
        return null;
    }
}
