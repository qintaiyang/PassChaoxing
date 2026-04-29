package io.kvh.media.amr;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AmrDecoder {
    public static native void decode(long j11, byte[] bArr, short[] sArr);

    public static native void exit(long j11);

    public static native long init();

    static {
        System.loadLibrary("amr-codec");
    }
}
