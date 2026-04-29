package com.huawei.hms.scankit.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LoadOpencvJNIUtil {
    private static final String TAG = "LoadOpencvJNIUtil";

    public static byte[] QRCornerDetect(byte[] bArr, int i11, int i12, float[] fArr) {
        if (bArr != null) {
            return OpencvJNI.QRCornerDetect(bArr, i11, i12, fArr);
        }
        return null;
    }

    public static float[] QuadFitting(float[] fArr, int i11, float[] fArr2) {
        if (fArr2 != null) {
            return OpencvJNI.QuadFitting(fArr, i11, fArr2);
        }
        return null;
    }

    public static byte[] adaptivebinary(byte[] bArr, int i11, int i12, int i13, boolean z11) {
        if (bArr == null || i11 < i13 || i12 < i13) {
            return null;
        }
        return OpencvJNI.adaptiveBinary(bArr, i11, i12, i13, z11);
    }

    public static byte[] imageResize(byte[] bArr, int i11, int i12, int i13, int i14) {
        if (bArr != null) {
            return OpencvJNI.imageResize(bArr, i11, i12, i13, i14);
        }
        return null;
    }

    public static byte[] imageRotate(byte[] bArr, int i11, int i12, int i13, int i14, float f11, double d11) {
        if (bArr != null) {
            return OpencvJNI.imageRotate(bArr, i11, i12, i13, i14, f11, d11);
        }
        return null;
    }

    public static float[] multiBarcodeDetect(byte[] bArr, int i11, int i12, int i13, boolean z11) {
        if (bArr != null) {
            return OpencvJNI.multiBarcodeDetect(bArr, i11, i12, i13, z11);
        }
        return null;
    }

    public static byte[] removeMoirePattern(byte[] bArr, int i11, int i12) {
        if (bArr != null) {
            return OpencvJNI.removeMoirePattern(bArr, i11, i12);
        }
        return null;
    }

    public static void setModel(byte[] bArr, int i11, byte[] bArr2, int i12, byte[] bArr3, int i13) {
        if (bArr != null) {
            OpencvJNI.setModel(bArr, i11, bArr2, i12, bArr3, i13);
        }
    }

    public static byte[] sharpen(byte[] bArr, int i11, int i12) {
        if (bArr != null) {
            return OpencvJNI.sharpen(bArr, i11, i12);
        }
        return null;
    }
}
