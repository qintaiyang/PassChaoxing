package com.baidu.mapapi.map;

import android.graphics.Color;
import com.baidu.platform.comapi.util.C5236d;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Gradient {

    /* renamed from: a */
    private final int f12611a;

    /* renamed from: b */
    private final int[] f12612b;

    /* renamed from: c */
    private final float[] f12613c;

    /* renamed from: d */
    float[] f12614d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.Gradient$b */
    public class C4850b {

        /* renamed from: a */
        private final int f12615a;

        /* renamed from: b */
        private final int f12616b;

        /* renamed from: c */
        private final float f12617c;

        private C4850b(int i11, int i12, float f11) {
            this.f12615a = i11;
            this.f12616b = i12;
            this.f12617c = f11;
        }
    }

    public Gradient(int[] iArr, float[] fArr) {
        this(iArr, fArr, 1000);
    }

    /* renamed from: a */
    private HashMap<Integer, C4850b> m14348a() {
        HashMap<Integer, C4850b> map = new HashMap<>();
        if (this.f12613c[0] != 0.0f) {
            map.put(0, new C4850b(Color.argb(0, Color.red(this.f12612b[0]), Color.green(this.f12612b[0]), Color.blue(this.f12612b[0])), this.f12612b[0], this.f12611a * this.f12613c[0]));
        }
        for (int i11 = 1; i11 < this.f12612b.length; i11++) {
            int i12 = i11 - 1;
            Integer numValueOf = Integer.valueOf((int) (this.f12611a * this.f12613c[i12]));
            int[] iArr = this.f12612b;
            int i13 = iArr[i12];
            int i14 = iArr[i11];
            float f11 = this.f12611a;
            float[] fArr = this.f12613c;
            map.put(numValueOf, new C4850b(i13, i14, f11 * (fArr[i11] - fArr[i12])));
        }
        float[] fArr2 = this.f12613c;
        if (fArr2[fArr2.length - 1] != 1.0f) {
            int length = fArr2.length - 1;
            Integer numValueOf2 = Integer.valueOf((int) (this.f12611a * fArr2[length]));
            int i15 = this.f12612b[length];
            map.put(numValueOf2, new C4850b(i15, i15, this.f12611a * (1.0f - this.f12613c[length])));
        }
        return map;
    }

    private Gradient(int[] iArr, float[] fArr, int i11) {
        int[] iArrM16561a = C5236d.m16561a(iArr);
        if (iArrM16561a == null || fArr == null) {
            throw new IllegalArgumentException("BDMapSDKException: colors and startPoints should not be null");
        }
        if (iArrM16561a.length != fArr.length) {
            throw new IllegalArgumentException("BDMapSDKException: colors and startPoints should be same length");
        }
        if (iArrM16561a.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: No colors have been defined");
        }
        for (int i12 = 1; i12 < fArr.length; i12++) {
            if (fArr[i12] <= fArr[i12 - 1]) {
                throw new IllegalArgumentException("BDMapSDKException: startPoints should be in increasing order");
            }
        }
        this.f12611a = i11;
        int[] iArr2 = new int[iArrM16561a.length];
        this.f12612b = iArr2;
        float[] fArr2 = new float[fArr.length];
        this.f12613c = fArr2;
        System.arraycopy(iArrM16561a, 0, iArr2, 0, iArrM16561a.length);
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
    }

    /* renamed from: b */
    public float[] m14350b() {
        float[] fArr = this.f12614d;
        if (fArr != null) {
            return fArr;
        }
        this.f12614d = new float[this.f12611a];
        int i11 = 0;
        while (i11 < this.f12611a) {
            int i12 = i11 + 1;
            this.f12614d[i11] = i12 * 0.001f;
            i11 = i12;
        }
        return this.f12614d;
    }

    public int[] getColors() {
        return this.f12612b;
    }

    public float[] getStartPoints() {
        return this.f12613c;
    }

    /* renamed from: a */
    public int[] m14349a(double d11) {
        HashMap<Integer, C4850b> mapM14348a = m14348a();
        int[] iArr = new int[this.f12611a];
        C4850b c4850b = mapM14348a.get(0);
        int i11 = 0;
        for (int i12 = 0; i12 < this.f12611a; i12++) {
            if (mapM14348a.containsKey(Integer.valueOf(i12))) {
                c4850b = mapM14348a.get(Integer.valueOf(i12));
                i11 = i12;
            }
            iArr[i12] = m14347a(c4850b.f12615a, c4850b.f12616b, (i12 - i11) / c4850b.f12617c);
        }
        if (d11 != 1.0d) {
            for (int i13 = 0; i13 < this.f12611a; i13++) {
                int i14 = iArr[i13];
                iArr[i13] = Color.argb((int) (Color.alpha(i14) * d11), Color.red(i14), Color.green(i14), Color.blue(i14));
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private static int m14347a(int i11, int i12, float f11) {
        int iAlpha = (int) (((Color.alpha(i12) - Color.alpha(i11)) * f11) + Color.alpha(i11));
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i11), Color.green(i11), Color.blue(i11), fArr);
        float[] fArr2 = new float[3];
        Color.RGBToHSV(Color.red(i12), Color.green(i12), Color.blue(i12), fArr2);
        float f12 = fArr[0];
        float f13 = fArr2[0];
        if (f12 - f13 > 180.0f) {
            fArr2[0] = f13 + 360.0f;
        } else if (f13 - f12 > 180.0f) {
            fArr[0] = f12 + 360.0f;
        }
        float[] fArr3 = new float[3];
        for (int i13 = 0; i13 < 3; i13++) {
            float f14 = fArr2[i13];
            float f15 = fArr[i13];
            fArr3[i13] = ((f14 - f15) * f11) + f15;
        }
        return Color.HSVToColor(iAlpha, fArr3);
    }
}
