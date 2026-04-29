package com.baidu.mapsdkplatform.comjni.tools;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JNITools {
    public static native boolean CoordinateEncryptEx(float f11, float f12, String str, Object obj);

    public static native boolean CoordinateEncryptMc(float f11, float f12, Object obj);

    public static native void GetDistanceByMC(Object obj);

    public static native String GetToken();

    public static native boolean TransGeoStr2ComplexPt(Object obj);

    public static native boolean TransGeoStr2Pt(Object obj);

    public static native void TransNodeStr2Pt(Object obj);

    public static native double[] baiduToGcj(double d11, double d12);

    public static native byte[] decryptPNKD(byte[] bArr);

    public static native double[] gcjToBaidu(double d11, double d12);

    public static native String getAESSaltKey(String str);

    public static native String getAESViKey(String str);

    public static native String getProjectionPt(String str);

    public static native int initClass(Object obj, int i11);

    public static native void openLogEnable(boolean z11, int i11);

    public static native double[] wgsToBaidu(double d11, double d12);
}
