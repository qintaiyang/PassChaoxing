package com.chaoxing.mobile.mobileoa.schedule;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17250b {

    /* renamed from: a */
    public static char[] f61633a = {19968, 20108, 19977, 22235, 20116, 20845, 19971, 20843, 20061};

    /* renamed from: b */
    public static char[] f61634b = {21313, 30334, 21315, 19975, 20159};

    /* renamed from: c */
    public static String f61635c = "零一二三四五六七八九十百千万亿";

    /* renamed from: b */
    public static int m66776b(String chineseNum) {
        boolean z11;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1;
        for (int i14 = 0; i14 < chineseNum.length(); i14++) {
            char cCharAt = chineseNum.charAt(i14);
            int i15 = 0;
            while (true) {
                char[] cArr = f61633a;
                if (i15 >= cArr.length) {
                    z11 = true;
                    break;
                }
                if (cCharAt == cArr[i15]) {
                    if (i12 != 0) {
                        i11 += i13;
                        i12 = 0;
                    }
                    i13 = i15 + 1;
                    z11 = false;
                } else {
                    i15++;
                }
            }
            if (z11) {
                int i16 = 0;
                while (true) {
                    char[] cArr2 = f61634b;
                    if (i16 >= cArr2.length) {
                        break;
                    }
                    if (cCharAt == cArr2[i16]) {
                        if (i16 == 0) {
                            i13 *= 10;
                        } else if (i16 == 1) {
                            i13 *= 100;
                        } else if (i16 == 2) {
                            i13 *= 1000;
                        } else if (i16 == 3) {
                            i13 *= 10000;
                        } else if (i16 == 4) {
                            i13 *= 100000000;
                        }
                        i12++;
                    }
                    i16++;
                }
            }
            if (i14 == chineseNum.length() - 1) {
                i11 += i13;
            }
        }
        return i11;
    }

    /* renamed from: d */
    public static boolean m66778d(String str) {
        return str.matches("[0-9]+");
    }

    /* renamed from: a */
    public static String m66775a(int intInput) {
        String str;
        String strValueOf = String.valueOf(intInput);
        if (strValueOf.length() == 1) {
            if (intInput != 0) {
                return "" + f61633a[intInput - 1];
            }
        } else {
            if (strValueOf.length() == 2) {
                if (strValueOf.substring(0, 1).equals("1")) {
                    str = "" + C17268t.f61805k;
                    if (intInput % 10 == 0) {
                        return str;
                    }
                } else {
                    str = "" + f61633a[(intInput / 10) - 1] + C17268t.f61805k;
                }
                return str + m66775a(intInput % 10);
            }
            if (strValueOf.length() == 3) {
                String str2 = "" + f61633a[(intInput / 100) - 1] + "百";
                int i11 = intInput % 100;
                if (String.valueOf(i11).length() < 2) {
                    if (i11 == 0) {
                        return str2;
                    }
                    str2 = str2 + C17268t.f61795a;
                }
                return str2 + m66775a(i11);
            }
            if (strValueOf.length() == 4) {
                String str3 = "" + f61633a[(intInput / 1000) - 1] + "千";
                int i12 = intInput % 1000;
                if (String.valueOf(i12).length() < 3) {
                    if (i12 == 0) {
                        return str3;
                    }
                    str3 = str3 + C17268t.f61795a;
                }
                return str3 + m66775a(i12);
            }
            if (strValueOf.length() == 5) {
                String str4 = "" + f61633a[(intInput / 10000) - 1] + "万";
                int i13 = intInput % 10000;
                if (String.valueOf(i13).length() < 4) {
                    if (i13 == 0) {
                        return str4;
                    }
                    str4 = str4 + C17268t.f61795a;
                }
                return str4 + m66775a(i13);
            }
        }
        return "";
    }

    /* renamed from: c */
    public static boolean m66777c(String chineseStr) {
        for (char c11 : chineseStr.toCharArray()) {
            if (!f61635c.contains(String.valueOf(c11))) {
                return false;
            }
        }
        return true;
    }
}
