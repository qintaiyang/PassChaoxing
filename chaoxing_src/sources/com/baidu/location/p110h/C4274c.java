package com.baidu.location.p110h;

import java.util.ArrayList;

/* renamed from: com.baidu.location.h.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4274c {
    /* renamed from: a */
    public static int m10555a(ArrayList<ArrayList<Float>> arrayList) {
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ArrayList<Float> arrayList2 = arrayList.get(i10);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() > 0.0f) {
                i9++;
            }
        }
        return i9;
    }

    /* renamed from: b */
    public static int m10556b(ArrayList<ArrayList<Float>> arrayList) {
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ArrayList<Float> arrayList2 = arrayList.get(i10);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() >= 15.0f) {
                i9++;
            }
        }
        return i9;
    }

    /* renamed from: c */
    public static int m10557c(ArrayList<ArrayList<Float>> arrayList) {
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ArrayList<Float> arrayList2 = arrayList.get(i10);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() >= 20.0f) {
                i9++;
            }
        }
        return i9;
    }

    /* renamed from: d */
    public static int m10558d(ArrayList<ArrayList<Float>> arrayList) {
        float fFloatValue = 0.0f;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            ArrayList<Float> arrayList2 = arrayList.get(i9);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() > 0.0f) {
                fFloatValue += arrayList2.get(2).floatValue();
            }
        }
        return Math.round(fFloatValue);
    }

    /* renamed from: f */
    public static int m10560f(ArrayList<ArrayList<Float>> arrayList) {
        float fFloatValue = 0.0f;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            ArrayList<Float> arrayList2 = arrayList.get(i9);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() > 0.0f) {
                fFloatValue += arrayList2.get(2).floatValue() * arrayList2.get(1).floatValue();
            }
        }
        return Math.round(fFloatValue);
    }

    /* renamed from: h */
    public static int m10562h(ArrayList<ArrayList<Float>> arrayList) {
        int i9;
        int[] iArr = new int[37];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                if (i11 >= arrayList.size()) {
                    break;
                }
                ArrayList<Float> arrayList2 = arrayList.get(i11);
                if (arrayList2 != null && arrayList2.size() > 0 && arrayList2.get(0).floatValue() < 360.0d) {
                    int iCeil = (int) Math.ceil(arrayList2.get(0).floatValue() / 10.0f);
                    iArr[iCeil] = iArr[iCeil] + 1;
                }
                i11++;
            } catch (Exception unused) {
                return 0;
            }
        }
        for (i9 = 1; i9 <= 36; i9++) {
            if (iArr[i9] > 0) {
                i10++;
            }
        }
        return Math.round((i10 / 36.0f) * 1000.0f);
    }

    /* renamed from: e */
    public static int m10559e(ArrayList<ArrayList<Float>> arrayList) {
        return Math.round(m10558d(arrayList) / m10555a(arrayList));
    }

    /* renamed from: g */
    public static int m10561g(ArrayList<ArrayList<Float>> arrayList) {
        return Math.round(m10560f(arrayList) / m10555a(arrayList));
    }
}
