package com.chaoxing.android.cxcamera;

import android.graphics.Matrix;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxcamera.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6214l {
    /* renamed from: a */
    public static int m22513a(int i11, boolean z11) {
        if (i11 == 0 && !z11) {
            return 1;
        }
        if (i11 == 0 && z11) {
            return 2;
        }
        if (i11 == 180 && !z11) {
            return 3;
        }
        if (i11 == 180 && z11) {
            return 4;
        }
        if (i11 == 270 && z11) {
            return 7;
        }
        if (i11 == 90 && !z11) {
            return 6;
        }
        if (i11 == 90 && z11) {
            return 5;
        }
        if (i11 == 270 && z11) {
            return 8;
        }
        return (i11 != 270 || z11) ? 0 : 7;
    }

    /* renamed from: b */
    public static Matrix m22514b(int i11) {
        Matrix matrix = new Matrix();
        switch (i11) {
            case 2:
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.postRotate(180.0f);
                break;
            case 4:
                matrix.postScale(1.0f, -1.0f);
                break;
            case 5:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(270.0f);
                break;
            case 6:
                matrix.postRotate(90.0f);
                break;
            case 7:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(90.0f);
                break;
            case 8:
                matrix.postRotate(270.0f);
                break;
        }
        return matrix;
    }
}
