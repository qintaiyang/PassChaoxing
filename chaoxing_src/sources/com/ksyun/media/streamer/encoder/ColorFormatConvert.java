package com.ksyun.media.streamer.encoder;

import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ColorFormatConvert {
    public static native int I420ToRGBA(ByteBuffer byteBuffer, int i11, int i12, int i13, ByteBuffer byteBuffer2);

    public static native int RGBAToBGR8(ByteBuffer byteBuffer, int i11, int i12, int i13, ByteBuffer byteBuffer2);

    public static native int RGBAToI420(ByteBuffer byteBuffer, int i11, int i12, int i13, ByteBuffer byteBuffer2);

    public static native int YUVAToI420(ByteBuffer byteBuffer, int i11, int i12, int i13, ByteBuffer byteBuffer2);

    static {
        LibraryLoader.load();
    }
}
