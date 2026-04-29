package org.easydarwin.easyscreenlive.screen_live.base;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class EasyVideoSource {
    public static final int SOURCE_TYPE_CAMERA = 0;
    public static final int SOURCE_TYPE_SCREEN = 1;
    public int SOURCE_TYPE;
    public EasyVideoStreamCallback easyVideoStreamCallback;

    public abstract int init(String mimeType, int w11, int h11, int fps, int bitRate, EasyVideoStreamCallback cb2);

    public abstract int startStream();

    public abstract int stopStream();

    public abstract int uninit();
}
