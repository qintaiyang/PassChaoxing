package com.chaoxing.facedetection.p211rw.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CameraYuvUtil {
    public static native synchronized void argbToNV21(byte[] bArr, int i11, int i12, byte[] bArr2);

    public static native synchronized void compressNV21(byte[] bArr, int i11, int i12, byte[] bArr2, int i13, int i14, int i15, boolean z11);

    public static native synchronized void compressNV21ToARGB(byte[] bArr, int i11, int i12, byte[] bArr2, int i13, int i14, int i15, boolean z11);

    public static native synchronized void nv21ToARGB(byte[] bArr, int i11, int i12, byte[] bArr2);

    public static native synchronized void nv21ToARGB(byte[] bArr, int i11, int i12, byte[] bArr2, int i13, boolean z11);

    static {
        System.loadLibrary("CameraYuvUtil");
        System.loadLibrary("cx_face_yuv");
    }
}
