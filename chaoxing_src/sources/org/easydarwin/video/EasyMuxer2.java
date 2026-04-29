package org.easydarwin.video;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EasyMuxer2 {
    public static final int AVMEDIA_TYPE_AUDIO = 1;
    public static final int AVMEDIA_TYPE_VIDEO = 0;
    public static final int VIDEO_TYPE_H264 = 0;
    public static final int VIDEO_TYPE_H265 = 1;
    private long ctx;

    public native void close();

    public native int create(String path, int videoType, int width, int height, byte[] extra, int sample, int channel);

    public native int writeFrame(int streamType, byte[] frame, int offset, int length, long timeStampMillis);

    static {
        System.loadLibrary("proffmpeg");
        System.loadLibrary("VideoCodecer");
    }
}
