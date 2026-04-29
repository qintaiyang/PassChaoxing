package org.easydarwin.p830sw;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JNIUtil {
    public static native void argb2yuv(byte[] argb, byte[] yuv, int width, int height, int mode);

    private static native void callMethod(String methodName, Object[] returnValue, Object... params);

    public static native void yuvConvert(byte[] data, int width, int height, int mode);

    public static native void yuvConvert2(ByteBuffer buffer, int width, int height, int mode);

    static {
        System.loadLibrary("yuv_android");
    }

    public static void rotateMatrix(byte[] data, int offset, int width, int height, int degree) {
        callMethod("RotateByteMatrix", null, data, Integer.valueOf(offset), Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(degree));
    }

    public static void rotateShortMatrix(byte[] data, int offset, int width, int height, int degree) {
        callMethod("RotateShortMatrix", null, data, Integer.valueOf(offset), Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(degree));
    }
}
