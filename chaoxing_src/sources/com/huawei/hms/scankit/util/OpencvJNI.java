package com.huawei.hms.scankit.util;

import com.huawei.hms.scankit.p319p.C27695m1;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27746r3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class OpencvJNI {
    public static native byte[] QRCornerDetect(byte[] bArr, int i11, int i12, float[] fArr);

    public static native float[] QuadFitting(float[] fArr, int i11, float[] fArr2);

    public static native byte[] adaptiveBinary(byte[] bArr, int i11, int i12, int i13, boolean z11);

    public static native byte[] imageResize(byte[] bArr, int i11, int i12, int i13, int i14);

    public static native byte[] imageRotate(byte[] bArr, int i11, int i12, int i13, int i14, float f11, double d11);

    public static native float[] multiBarcodeDetect(byte[] bArr, int i11, int i12, int i13, boolean z11);

    public static native byte[] removeMoirePattern(byte[] bArr, int i11, int i12);

    public static native void setModel(byte[] bArr, int i11, byte[] bArr2, int i12, byte[] bArr3, int i13);

    public static native byte[] sharpen(byte[] bArr, int i11, int i12);

    public static void init() {
        C27718o4.m111794d("OpencvJNI", "init()");
        C27718o4.m111794d("OpencvJNI", "start load method");
        try {
            System.loadLibrary("scannative");
            C27746r3.f104630A = true;
        } catch (UnsatisfiedLinkError e11) {
            C27718o4.m111792b("OpencvJNI", e11.getMessage());
            C27695m1.m111659a(false);
        }
    }
}
