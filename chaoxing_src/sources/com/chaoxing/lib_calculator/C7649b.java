package com.chaoxing.lib_calculator;

import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.lib_calculator.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C7649b {

    /* renamed from: A */
    public static final int f24725A = 49;

    /* renamed from: B */
    public static final int f24726B = 50;

    /* renamed from: C */
    public static final int f24727C = 51;

    /* renamed from: D */
    public static final int f24728D = 1000;

    /* renamed from: E */
    public static final int f24729E = 15;

    /* renamed from: H */
    public static final String f24732H = "=";

    /* renamed from: a */
    public static final String f24734a = "b";

    /* renamed from: c */
    public static final int f24736c = 1;

    /* renamed from: d */
    public static final int f24737d = 2;

    /* renamed from: e */
    public static final int f24738e = 4;

    /* renamed from: f */
    public static final int f24739f = 8;

    /* renamed from: g */
    public static final int f24740g = -1;

    /* renamed from: h */
    public static final int f24741h = -2;

    /* renamed from: i */
    public static final int f24742i = -3;

    /* renamed from: j */
    public static final int f24743j = -4;

    /* renamed from: k */
    public static final int f24744k = -5;

    /* renamed from: l */
    public static final int f24745l = -6;

    /* renamed from: m */
    public static final int f24746m = 48;

    /* renamed from: n */
    public static final int f24747n = 43;

    /* renamed from: o */
    public static final int f24748o = 45;

    /* renamed from: p */
    public static final int f24749p = 42;

    /* renamed from: q */
    public static final int f24750q = 47;

    /* renamed from: r */
    public static final int f24751r = 46;

    /* renamed from: s */
    public static final int f24752s = 999;

    /* renamed from: t */
    public static final int f24753t = 61;

    /* renamed from: u */
    public static final int f24754u = 55;

    /* renamed from: v */
    public static final int f24755v = 56;

    /* renamed from: w */
    public static final int f24756w = 57;

    /* renamed from: x */
    public static final int f24757x = 52;

    /* renamed from: y */
    public static final int f24758y = 53;

    /* renamed from: z */
    public static final int f24759z = 54;

    /* renamed from: b */
    public static final Integer f24735b = 2;

    /* renamed from: F */
    public static final int[] f24730F = {55, 56, 57, -5, 52, 53, 54, 43, 49, 50, 51, 45, 46, 48, 999, 1000};

    /* renamed from: I */
    public static final String f24733I = "确定";

    /* renamed from: G */
    public static final String[] f24731G = {"7", "8", "9", "del", "4", "5", "6", "+", "1", "2", "3", Constants.ACCEPT_TIME_SEPARATOR_SERVER, C3734b.f7400h, "0", "C", f24733I};

    /* renamed from: r */
    public static boolean m28830r(String str) {
        return Character.isDigit(str.charAt(0)) || String.valueOf(str.charAt(0)).equalsIgnoreCase(C3734b.f7400h);
    }

    /* renamed from: a */
    public static Double m28813a(Double d11, Double d12) {
        return Double.valueOf(new BigDecimal(Double.toString(d11.doubleValue())).add(new BigDecimal(Double.toString(d12.doubleValue()))).doubleValue());
    }

    /* renamed from: b */
    public static String m28814b() {
        return Character.toString('0');
    }

    /* renamed from: c */
    public static double m28815c(List<String> list) throws Exception {
        double dDoubleValue;
        Stack stack = new Stack();
        for (int i11 = 0; i11 < list.size(); i11++) {
            String str = list.get(i11);
            if (m28831s(str)) {
                double d11 = Double.parseDouble((String) stack.pop());
                double d12 = Double.parseDouble((String) stack.pop());
                char cCharAt = str.charAt(0);
                if (cCharAt == '*') {
                    dDoubleValue = m28836x(Double.valueOf(d12), Double.valueOf(d11)).doubleValue();
                } else if (cCharAt == '+') {
                    dDoubleValue = m28813a(Double.valueOf(d12), Double.valueOf(d11)).doubleValue();
                } else if (cCharAt != '-') {
                    dDoubleValue = 0.0d;
                    if (cCharAt == '/') {
                        if (d11 == 0.0d) {
                            throw new Exception();
                        }
                        dDoubleValue = m28818f(Double.valueOf(d12), Double.valueOf(d11)).doubleValue();
                    }
                } else {
                    dDoubleValue = m28838z(Double.valueOf(d12), Double.valueOf(d11));
                }
                stack.push(Double.toString(dDoubleValue));
            } else {
                stack.push(str);
            }
        }
        return Double.parseDouble((String) stack.pop());
    }

    /* renamed from: e */
    public static boolean m28817e(String str, String str2) {
        if ("*".equals(str) && ("/".equals(str2) || "*".equals(str2) || "+".equals(str2) || Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(str2))) {
            return true;
        }
        if ("/".equals(str) && ("/".equals(str2) || "*".equals(str2) || "+".equals(str2) || Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(str2))) {
            return true;
        }
        if ("+".equals(str) && ("+".equals(str2) || Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(str2))) {
            return true;
        }
        if (Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(str)) {
            return "+".equals(str2) || Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(str2);
        }
        return false;
    }

    /* renamed from: f */
    public static Double m28818f(Double d11, Double d12) {
        return m28819g(d11, d12, f24735b);
    }

    /* renamed from: h */
    public static List<String> m28820h(String str) {
        ArrayList arrayList = new ArrayList();
        if (m28829q(str)) {
            str = 0 + str;
        }
        if (m28827o(str)) {
            str = str + 0;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (Character.isDigit(str.charAt(i11)) || str.charAt(i11) == '.' || String.valueOf(str.charAt(i11)).equalsIgnoreCase(ExifInterface.LONGITUDE_EAST)) {
                sb2.append(str.charAt(i11));
            } else {
                if (!sb2.toString().equals("")) {
                    arrayList.add(sb2.toString());
                }
                arrayList.add(str.charAt(i11) + "");
                sb2 = new StringBuilder();
            }
        }
        if (!sb2.toString().equals("")) {
            if (m28829q(sb2.toString())) {
                arrayList.add("0" + sb2.toString());
                return arrayList;
            }
            arrayList.add(sb2.toString());
        }
        return arrayList;
    }

    /* renamed from: i */
    public static List<String> m28821i(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Stack stack = new Stack();
        for (int i11 = 0; i11 < list.size(); i11++) {
            String str = list.get(i11);
            if (m28831s(str)) {
                while (!stack.isEmpty() && m28817e((String) stack.peek(), str)) {
                    arrayList.add((String) stack.pop());
                }
                stack.push(str);
            } else {
                arrayList.add(str);
            }
        }
        while (!stack.isEmpty()) {
            arrayList.add((String) stack.pop());
        }
        return arrayList;
    }

    /* renamed from: s */
    public static boolean m28831s(String str) {
        return str.equals("+") || str.equals(Constants.ACCEPT_TIME_SEPARATOR_SERVER) || str.equals("*") || str.equals("/");
    }

    /* renamed from: t */
    public static boolean m28832t(String str) {
        return str.equals("+") || str.equals(Constants.ACCEPT_TIME_SEPARATOR_SERVER) || str.equals("*") || str.equals("/") || str.equals(C3734b.f7400h);
    }

    /* renamed from: x */
    public static Double m28836x(Double d11, Double d12) {
        return Double.valueOf(new BigDecimal(Double.toString(d11.doubleValue())).multiply(new BigDecimal(Double.toString(d12.doubleValue()))).doubleValue());
    }

    /* renamed from: y */
    public static double m28837y(double d11, int i11) {
        if (i11 >= 0) {
            return new BigDecimal(Double.toString(d11)).divide(new BigDecimal("1"), i11, RoundingMode.HALF_UP).doubleValue();
        }
        throw new IllegalArgumentException("The scale must be a positive integer or zero");
    }

    /* renamed from: z */
    public static double m28838z(Double d11, Double d12) {
        return new BigDecimal(Double.toString(d11.doubleValue())).subtract(new BigDecimal(Double.toString(d12.doubleValue()))).doubleValue();
    }

    /* renamed from: d */
    public static String m28816d(String str) throws Exception {
        List<String> listM28821i = m28821i(m28820h(str));
        Log.i(f24734a, listM28821i.toString());
        double dDoubleValue = new BigDecimal(m28815c(listM28821i)).doubleValue();
        if (dDoubleValue == Math.floor(dDoubleValue)) {
            return ((long) dDoubleValue) + "";
        }
        return String.valueOf(dDoubleValue);
    }

    /* renamed from: g */
    public static Double m28819g(Double d11, Double d12, Integer num) {
        if (num.intValue() >= 0) {
            return Double.valueOf(new BigDecimal(Double.toString(d11.doubleValue())).divide(new BigDecimal(Double.toString(d12.doubleValue())), num.intValue(), RoundingMode.HALF_UP).doubleValue());
        }
        throw new IllegalArgumentException("The scale must be a positive integer or zero");
    }

    /* renamed from: j */
    public static String m28822j(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.substring(str.length() - 1);
        }
        return "";
    }

    /* renamed from: k */
    public static boolean m28823k(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.contains("+") || str.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER) || str.contains("*") || str.contains("/")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: l */
    public static boolean m28824l(String str) {
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase(C3734b.f7400h)) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public static boolean m28825m(String str) {
        if (!TextUtils.isEmpty(str) && !str.equalsIgnoreCase("0") && !str.equalsIgnoreCase("+") && !str.equalsIgnoreCase(Constants.ACCEPT_TIME_SEPARATOR_SERVER) && !str.equalsIgnoreCase("*") && !str.equalsIgnoreCase("/")) {
            return false;
        }
        return true;
    }

    /* renamed from: n */
    public static boolean m28826n(String str) {
        List<String> listM28820h;
        if (!TextUtils.isEmpty(str) && (listM28820h = m28820h(str)) != null && !listM28820h.isEmpty()) {
            String str2 = listM28820h.get(listM28820h.size() - 1);
            if (!str2.equalsIgnoreCase(Constants.ACCEPT_TIME_SEPARATOR_SERVER) && !str2.equalsIgnoreCase("+") && !str2.equalsIgnoreCase("*") && !str2.equalsIgnoreCase("/") && str2.length() >= 15) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public static boolean m28827o(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (String.valueOf(str.charAt(str.length() - 1)).equalsIgnoreCase(Constants.ACCEPT_TIME_SEPARATOR_SERVER) || String.valueOf(str.charAt(str.length() - 1)).equalsIgnoreCase("+") || String.valueOf(str.charAt(str.length() - 1)).equalsIgnoreCase("*") || String.valueOf(str.charAt(str.length() - 1)).equalsIgnoreCase(C3734b.f7400h)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: p */
    public static boolean m28828p(String str) {
        int i11;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        List<String> listM28820h = m28820h(str);
        if (listM28820h != null && !listM28820h.isEmpty()) {
            i11 = 0;
            for (char c11 : listM28820h.get(listM28820h.size() - 1).toCharArray()) {
                if (String.valueOf(c11).equalsIgnoreCase(C3734b.f7400h)) {
                    i11++;
                }
            }
        } else {
            i11 = 0;
        }
        if (i11 < 1) {
            return false;
        }
        return true;
    }

    /* renamed from: q */
    public static boolean m28829q(String str) {
        if (TextUtils.isEmpty(str) || (!String.valueOf(str.charAt(0)).equalsIgnoreCase(Constants.ACCEPT_TIME_SEPARATOR_SERVER) && !String.valueOf(str.charAt(0)).equalsIgnoreCase("+") && !String.valueOf(str.charAt(0)).equalsIgnoreCase("*") && !String.valueOf(str.charAt(0)).equalsIgnoreCase("/") && !String.valueOf(str.charAt(0)).equalsIgnoreCase(C3734b.f7400h))) {
            return false;
        }
        return true;
    }

    /* renamed from: u */
    public static boolean m28833u(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase(str2) && m28832t(str) && m28832t(str2)) {
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public static boolean m28834v(String str, String str2) {
        if (!TextUtils.isEmpty(str) && m28831s(str) && m28831s(str2)) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public static boolean m28835w(String str) {
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("0")) {
            return true;
        }
        return false;
    }
}
