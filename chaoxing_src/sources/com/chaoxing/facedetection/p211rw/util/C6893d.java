package com.chaoxing.facedetection.p211rw.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.reconova.facesdk.detect.bean.RwFaceRect;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.rw.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6893d {
    /* renamed from: e */
    public static void m25367e(byte[] bArr, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        while (i14 < i12) {
            int i15 = i14 * i11;
            i14++;
            for (int i16 = (i14 * i11) - 1; i15 < i16; i16--) {
                byte b11 = bArr[i15];
                bArr[i15] = bArr[i16];
                bArr[i16] = b11;
                i15++;
            }
        }
        int i17 = i11 * i12;
        while (i13 < i12 / 2) {
            int i18 = i13 * i11;
            i13++;
            for (int i19 = (i13 * i11) - 2; i18 < i19; i19 -= 2) {
                int i21 = i18 + i17;
                byte b12 = bArr[i21];
                int i22 = i19 + i17;
                bArr[i21] = bArr[i22];
                bArr[i22] = b12;
                int i23 = i21 + 1;
                byte b13 = bArr[i23];
                int i24 = i22 + 1;
                bArr[i23] = bArr[i24];
                bArr[i24] = b13;
                i18 += 2;
            }
        }
    }

    /* renamed from: g */
    public static byte[] m25369g(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[bArr.length];
        int i13 = i11 * i12;
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            for (int i16 = 0; i16 < i12; i16++) {
                bArr2[i14] = bArr[(((i11 * i16) + i11) - i15) - 1];
                i14++;
            }
        }
        for (int i17 = 0; i17 < i11; i17 += 2) {
            for (int i18 = 0; i18 < i12 / 2; i18++) {
                int i19 = (((i11 * i18) + i13) + i11) - i17;
                bArr2[i14] = bArr[i19 - 2];
                bArr2[i14 + 1] = bArr[i19 - 1];
                i14 += 2;
            }
        }
        return bArr2;
    }

    /* renamed from: h */
    public static byte[] m25370h(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[bArr.length];
        int i13 = i11 * i12;
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            for (int i16 = 0; i16 < i12; i16++) {
                bArr2[i14] = bArr[(((i12 - i16) - 1) * i11) + i15];
                i14++;
            }
        }
        for (int i17 = 0; i17 < i11; i17 += 2) {
            int i18 = 0;
            while (true) {
                if (i18 < i12 / 2) {
                    int i19 = (((r6 - i18) - 1) * i11) + i13 + i17;
                    bArr2[i14] = bArr[i19];
                    bArr2[i14 + 1] = bArr[i19 + 1];
                    i14 += 2;
                    i18++;
                }
            }
        }
        return bArr2;
    }

    /* renamed from: a */
    public static RectF[] m25363a(List<RwFaceRect> list, float f11) {
        if (list == null) {
            return null;
        }
        RectF[] rectFArr = new RectF[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            RwFaceRect rwFaceRect = list.get(i11);
            rectFArr[i11] = new RectF(rwFaceRect.left * f11, rwFaceRect.f152709top * f11, rwFaceRect.right * f11, rwFaceRect.bottom * f11);
        }
        return rectFArr;
    }

    /* renamed from: f */
    public static byte[] m25368f(byte[] bArr, int i11, int i12) {
        int i13 = i11 * i12;
        for (int i14 = 0; i14 < (i13 / 2) - 1; i14++) {
            byte b11 = bArr[i14];
            int i15 = (i13 - 1) - i14;
            bArr[i14] = bArr[i15];
            bArr[i15] = b11;
        }
        int i16 = i13 / 4;
        for (int i17 = 0; i17 < (i16 / 2) - 1; i17++) {
            int i18 = i17 * 2;
            int i19 = i18 + i13;
            byte b12 = bArr[i19];
            int i21 = ((i16 - i17) - 1) * 2;
            int i22 = i21 + i13;
            bArr[i19] = bArr[i22];
            bArr[i22] = b12;
            int i23 = i18 + 1 + i13;
            byte b13 = bArr[i23];
            int i24 = i21 + 1 + i13;
            bArr[i23] = bArr[i24];
            bArr[i24] = b13;
        }
        return bArr;
    }

    /* renamed from: i */
    public static byte[] m25371i(byte[] bArr, int i11, int i12, int i13) {
        return i13 != 90 ? i13 != 180 ? i13 != 270 ? bArr : m25369g(bArr, i11, i12) : m25368f(bArr, i11, i12) : m25370h(bArr, i11, i12);
    }

    /* renamed from: b */
    public static int m25364b(Context context, float f11) {
        return (int) Math.ceil(f11 * context.getResources().getDisplayMetrics().density);
    }

    /* renamed from: c */
    public static int m25365c(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* renamed from: d */
    public static int m25366d(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: j */
    public static Bitmap m25372j(Bitmap bitmap, float f11) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }
}
