package com.huawei.hms.scankit.p319p;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.i5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27659i5 {

    /* renamed from: a */
    private static final int[][] f104302a = {new int[]{1, 1, 1, 1, 1, 1, 1, 0}, new int[]{1, 0, 0, 0, 0, 0, 1, 0}, new int[]{1, 0, 1, 1, 1, 0, 1, 0}, new int[]{1, 0, 1, 1, 1, 0, 1, 0}, new int[]{1, 0, 1, 1, 1, 0, 1, 0}, new int[]{1, 0, 0, 0, 0, 0, 1, 0}, new int[]{1, 1, 1, 1, 1, 1, 1, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0}};

    /* renamed from: b */
    private static final int[][] f104303b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: a */
    public static C27751s m111493a(C27751s c27751s, C27751s c27751s2, int i11, double[][] dArr) {
        int i12;
        if (i11 == 21) {
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                for (int i15 = 0; i15 < i11; i15++) {
                    if (i15 >= 8 || i14 >= 8) {
                        int i16 = i11 - 8;
                        if (i15 < i16 || i14 >= 8) {
                            if (i15 >= 8 || i14 < i16) {
                                double[] dArrM111495a = m111495a((float) dArr[0][i13], (float) dArr[1][i13]);
                                if (c27751s2.m111980b(Math.round((float) dArrM111495a[0]), Math.round((float) dArrM111495a[1]))) {
                                    c27751s.m111982c(i15, i14);
                                }
                                i13++;
                            } else if (f104302a[i15][(i11 - 1) - i14] == 1) {
                                c27751s.m111982c(i15, i14);
                            }
                        } else if (f104302a[i14][(i11 - 1) - i15] == 1) {
                            c27751s.m111982c(i15, i14);
                        }
                    } else if (f104302a[i14][i15] == 1) {
                        c27751s.m111982c(i15, i14);
                    }
                }
            }
        } else {
            int i17 = 0;
            for (int i18 = 0; i18 < i11; i18++) {
                for (int i19 = 0; i19 < i11; i19++) {
                    if (i19 >= 8 || i18 >= 8) {
                        int i21 = i11 - 8;
                        if (i19 < i21 || i18 >= 8) {
                            if (i19 >= 8 || i18 < i21) {
                                int i22 = i11 - 9;
                                if (i19 < i22 || i19 >= i11 - 4 || i18 < i22 || i18 >= i12) {
                                    double[] dArrM111495a2 = m111495a((float) dArr[0][i17], (float) dArr[1][i17]);
                                    if (c27751s2.m111980b(Math.round((float) dArrM111495a2[0]), Math.round((float) dArrM111495a2[1]))) {
                                        c27751s.m111982c(i19, i18);
                                    }
                                    i17++;
                                } else {
                                    int i23 = -i22;
                                    if (f104303b[i23 + i18][i23 + i19] == 1) {
                                        c27751s.m111982c(i19, i18);
                                    }
                                }
                            } else if (f104302a[i19][(i11 - 1) - i18] == 1) {
                                c27751s.m111982c(i19, i18);
                            }
                        } else if (f104302a[i18][(i11 - 1) - i19] == 1) {
                            c27751s.m111982c(i19, i18);
                        }
                    } else if (f104302a[i18][i19] == 1) {
                        c27751s.m111982c(i19, i18);
                    }
                }
            }
        }
        return c27751s;
    }

    /* renamed from: a */
    public static double[][] m111497a(double d11, double[] dArr, String str) {
        int iM111492a = m111492a(str);
        String[] strArrSplit = str.split(";");
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, 2, iM111492a);
        int i11 = 0;
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            double[] dArrM111496a = m111496a(strArrSplit[i12].split(","));
            for (int i13 = 0; i13 < dArrM111496a.length; i13++) {
                int i14 = i12 / 2;
                dArr2[0][i11] = d11 - (dArr[i14] * Math.cos(dArrM111496a[i13]));
                dArr2[1][i11] = d11 - (dArr[i14] * Math.sin(dArrM111496a[i13]));
                i11++;
            }
        }
        return dArr2;
    }

    /* renamed from: a */
    private static double[] m111495a(float f11, float f12) {
        double[] dArr = {0.0d, 0.0d};
        dArr[0] = f11;
        dArr[1] = f12;
        return dArr;
    }

    /* renamed from: a */
    public static StringBuffer m111494a(double[] dArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (double d11 : dArr) {
            stringBuffer.append(d11);
            stringBuffer.append(",");
        }
        stringBuffer.append(";");
        return stringBuffer;
    }

    /* renamed from: a */
    private static double[] m111496a(String[] strArr) {
        int length = strArr.length;
        double[] dArr = new double[length];
        for (int i11 = 0; i11 < length; i11++) {
            dArr[i11] = Double.valueOf(strArr[i11]).doubleValue();
        }
        return dArr;
    }

    /* renamed from: a */
    private static int m111492a(String str) {
        int length = 0;
        for (String str2 : str.split(";")) {
            length += str2.split(",").length;
        }
        return length;
    }
}
