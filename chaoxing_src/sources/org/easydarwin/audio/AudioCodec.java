package org.easydarwin.audio;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class AudioCodec {
    public static native void close(long handle);

    public static native long create(int codec, int sample_rate, int channels, int sample_bit);

    public static native int decode(long handle, byte[] buffer, int offset, int length, byte[] pcm, int[] outLen);

    static {
        System.loadLibrary("proffmpeg");
        System.loadLibrary("AudioCodecer");
    }
}
