package org.easydarwin.rtspservice;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JniLibYuv {
    public static final int I420_TO_NV12 = 2;
    public static final int I420_TO_YV12 = 1;
    public static final int I420_TO_YV21 = 3;

    public static native void argbtoi420(byte[] src_argb, byte[] dst_I420, int width, int height);

    public static native void convertToArgb(byte[] src_frame, int src_size, byte[] dst_argb, int dst_stride_argb, int crop_x, int crop_y, int src_width, int src_height, int crop_width, int crop_height, int rotation, int format);

    public static native void convertToI420(byte[] src_frame, int src_size, byte[] dst_y, int dst_stride_y, byte[] dst_u, int dst_stride_u, byte[] dst_v, int dst_stride_v, int crop_x, int crop_y, int src_width, int src_height, int crop_width, int crop_height, int rotation, int format);

    public static native void yuvConvert(byte[] srcdata, byte[] dstData, int width, int height, int mode);

    public static native void yuvI420ToNV21(byte[] i420Src, byte[] nv21Src, int width, int height);

    static {
        System.loadLibrary("yuv_shared");
        System.loadLibrary("jni_libyuv");
    }
}
