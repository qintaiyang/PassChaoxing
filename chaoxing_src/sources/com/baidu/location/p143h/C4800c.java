package com.baidu.location.p143h;

import java.util.ArrayList;

/* renamed from: com.baidu.location.h.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4800c {
    /* renamed from: a */
    public static int m13836a(ArrayList<ArrayList<Float>> arrayList) {
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ArrayList<Float> arrayList2 = arrayList.get(i12);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() > 0.0f) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: b */
    public static int m13837b(ArrayList<ArrayList<Float>> arrayList) {
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ArrayList<Float> arrayList2 = arrayList.get(i12);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() >= 15.0f) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: c */
    public static int m13838c(ArrayList<ArrayList<Float>> arrayList) {
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ArrayList<Float> arrayList2 = arrayList.get(i12);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() >= 20.0f) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: d */
    public static int m13839d(ArrayList<ArrayList<Float>> arrayList) {
        float fFloatValue = 0.0f;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ArrayList<Float> arrayList2 = arrayList.get(i11);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() > 0.0f) {
                fFloatValue += arrayList2.get(2).floatValue();
            }
        }
        return Math.round(fFloatValue);
    }

    /* renamed from: f */
    public static int m13841f(ArrayList<ArrayList<Float>> arrayList) {
        float fFloatValue = 0.0f;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ArrayList<Float> arrayList2 = arrayList.get(i11);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() > 0.0f) {
                fFloatValue += arrayList2.get(2).floatValue() * arrayList2.get(1).floatValue();
            }
        }
        return Math.round(fFloatValue);
    }

    /* renamed from: h */
    public static int m13843h(ArrayList<ArrayList<Float>> arrayList) {
        int i11;
        int[] iArr = new int[37];
        int i12 = 0;
        int i13 = 0;
        while (true) {
            try {
                if (i13 >= arrayList.size()) {
                    break;
                }
                ArrayList<Float> arrayList2 = arrayList.get(i13);
                if (arrayList2 != null && arrayList2.size() > 0 && arrayList2.get(0).floatValue() < 360.0d) {
                    int iCeil = (int) Math.ceil(arrayList2.get(0).floatValue() / 10.0f);
                    iArr[iCeil] = iArr[iCeil] + 1;
                }
                i13++;
            } catch (Exception unused) {
                return 0;
            }
        }
        for (i11 = 1; i11 <= 36; i11++) {
            if (iArr[i11] > 0) {
                i12++;
            }
        }
        return Math.round((i12 / 36.0f) * 1000.0f);
    }

    /* renamed from: e */
    public static int m13840e(ArrayList<ArrayList<Float>> arrayList) {
        return Math.round(m13839d(arrayList) / m13836a(arrayList));
    }

    /* renamed from: g */
    public static int m13842g(ArrayList<ArrayList<Float>> arrayList) {
        return Math.round(m13841f(arrayList) / m13836a(arrayList));
    }
}
