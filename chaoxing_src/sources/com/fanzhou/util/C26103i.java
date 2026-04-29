package com.fanzhou.util;

import java.math.BigDecimal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26103i {

    /* renamed from: a */
    public static final int f100217a = 2;

    /* renamed from: e */
    public static String m106634e(String v12, String v22) {
        return m106635f(v12, v22, 2);
    }

    /* renamed from: g */
    public static BigDecimal m106636g(BigDecimal v12, BigDecimal v22) {
        return v12.divide(v22, 2, 4);
    }

    /* renamed from: t */
    public static int m106649t(String s11) {
        return m106650u(s11, 0);
    }

    /* renamed from: b */
    public static BigDecimal m106631b(BigDecimal v12, BigDecimal v22) {
        if (v12 == null) {
            v12 = BigDecimal.ZERO;
        }
        if (v22 == null) {
            v22 = BigDecimal.ZERO;
        }
        return v12.add(v22);
    }

    /* renamed from: c */
    public static String m106632c(String... valList) {
        return (valList == null || valList.length == 0) ? "0" : m106634e(m106653x("0", valList), String.valueOf(valList.length));
    }

    /* renamed from: d */
    public static BigDecimal m106633d(BigDecimal... valList) {
        return (valList == null || valList.length == 0) ? BigDecimal.ZERO : m106636g(m106654y(BigDecimal.ZERO, valList), new BigDecimal(valList.length));
    }

    /* renamed from: f */
    public static String m106635f(String v12, String v22, Integer scale) {
        if (v12 == null) {
            return "0";
        }
        if (v22 == null) {
            v22 = "1";
        }
        return String.valueOf(m106637h(new BigDecimal(v12.trim()), new BigDecimal(v22.trim()), scale));
    }

    /* renamed from: h */
    public static BigDecimal m106637h(BigDecimal v12, BigDecimal v22, Integer scale) {
        if (v12 == null) {
            return BigDecimal.ZERO;
        }
        if (v22 == null) {
            v22 = BigDecimal.ONE;
        }
        if (v22.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("除数不能为0");
        }
        if (scale.intValue() >= 0) {
            return v12.divide(v22, scale.intValue(), 4);
        }
        throw new IllegalArgumentException("精确度不能小于0");
    }

    /* renamed from: i */
    public static boolean m106638i(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: k */
    public static BigDecimal m106640k(BigDecimal v12, BigDecimal... valList) {
        if (valList != null && valList.length != 0) {
            for (BigDecimal bigDecimal : valList) {
                if (bigDecimal != null && bigDecimal.compareTo(v12) > 0) {
                    v12 = bigDecimal;
                }
            }
        }
        return v12;
    }

    /* renamed from: l */
    public static String m106641l(String... valList) {
        if (valList == null || valList.length == 0) {
            return null;
        }
        return m106639j(valList[0], valList);
    }

    /* renamed from: m */
    public static BigDecimal m106642m(BigDecimal... valList) {
        if (valList == null || valList.length == 0) {
            return null;
        }
        return m106640k(valList[0], valList);
    }

    /* renamed from: o */
    public static BigDecimal m106644o(BigDecimal v12, BigDecimal... valList) {
        if (valList != null && valList.length != 0) {
            for (BigDecimal bigDecimal : valList) {
                if (bigDecimal != null && bigDecimal.compareTo(v12) < 0) {
                    v12 = bigDecimal;
                }
            }
        }
        return v12;
    }

    /* renamed from: p */
    public static String m106645p(String... valList) {
        if (valList == null || valList.length == 0) {
            return null;
        }
        return m106643n(valList[0], valList);
    }

    /* renamed from: q */
    public static BigDecimal m106646q(BigDecimal... valList) {
        if (valList == null || valList.length == 0) {
            return null;
        }
        return m106644o(valList[0], valList);
    }

    /* renamed from: s */
    public static BigDecimal m106648s(BigDecimal v12, BigDecimal v22) {
        if (v12 == null) {
            v12 = BigDecimal.ONE;
        }
        if (v22 == null) {
            v22 = BigDecimal.ONE;
        }
        return v12.multiply(v22);
    }

    /* renamed from: w */
    public static BigDecimal m106652w(BigDecimal v12, BigDecimal v22) {
        if (v12 == null) {
            v12 = BigDecimal.ZERO;
        }
        if (v22 == null) {
            v22 = BigDecimal.ZERO;
        }
        return v12.subtract(v22);
    }

    /* renamed from: y */
    public static BigDecimal m106654y(BigDecimal v12, BigDecimal... valList) {
        if (v12 == null) {
            v12 = BigDecimal.ZERO;
        }
        if (valList != null && valList.length != 0) {
            for (BigDecimal bigDecimal : valList) {
                if (bigDecimal != null) {
                    v12 = v12.add(bigDecimal);
                }
            }
        }
        return v12;
    }

    /* renamed from: a */
    public static String m106630a(String v12, String v22) {
        if (m106638i(v12)) {
            v12 = "0";
        }
        if (m106638i(v22)) {
            v22 = "0";
        }
        return String.valueOf(m106631b(new BigDecimal(v12.trim()), new BigDecimal(v22.trim())));
    }

    /* renamed from: j */
    public static String m106639j(String v12, String... valList) {
        if (m106638i(v12)) {
            return null;
        }
        if (valList != null && valList.length != 0) {
            BigDecimal bigDecimal = new BigDecimal(v12.trim());
            for (String str : valList) {
                if (!m106638i(str) && new BigDecimal(str).compareTo(bigDecimal) > 0) {
                    bigDecimal = new BigDecimal(str);
                }
            }
            return String.valueOf(bigDecimal);
        }
        return v12;
    }

    /* renamed from: n */
    public static String m106643n(String v12, String... valList) {
        if (m106638i(v12)) {
            return null;
        }
        if (valList != null && valList.length != 0) {
            BigDecimal bigDecimal = new BigDecimal(v12.trim());
            for (String str : valList) {
                if (!m106638i(str) && new BigDecimal(str).compareTo(bigDecimal) < 0) {
                    bigDecimal = new BigDecimal(str);
                }
            }
            return String.valueOf(bigDecimal);
        }
        return v12;
    }

    /* renamed from: r */
    public static String m106647r(String v12, String v22) {
        if (m106638i(v12)) {
            v12 = "1";
        }
        if (m106638i(v22)) {
            v22 = "1";
        }
        return String.valueOf(m106648s(new BigDecimal(v12.trim()), new BigDecimal(v22.trim())));
    }

    /* renamed from: u */
    public static int m106650u(String s11, int defaultValue) {
        try {
            return Integer.valueOf(s11).intValue();
        } catch (Exception unused) {
            return defaultValue;
        }
    }

    /* renamed from: v */
    public static String m106651v(String v12, String v22) {
        if (m106638i(v12)) {
            v12 = "0";
        }
        if (m106638i(v22)) {
            v22 = "0";
        }
        return String.valueOf(m106652w(new BigDecimal(v12.trim()), new BigDecimal(v22.trim())));
    }

    /* renamed from: x */
    public static String m106653x(String v12, String... valList) {
        if (m106638i(v12)) {
            v12 = "0";
        }
        if (valList != null && valList.length != 0) {
            BigDecimal bigDecimal = new BigDecimal(v12.trim());
            for (String str : valList) {
                if (!m106638i(str)) {
                    bigDecimal = m106631b(bigDecimal, new BigDecimal(str.trim()));
                }
            }
            return String.valueOf(bigDecimal);
        }
        return v12;
    }
}
