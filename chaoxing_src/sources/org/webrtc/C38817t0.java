package org.webrtc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.webrtc.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final /* synthetic */ class C38817t0 {
    /* renamed from: c */
    public static VideoCodecInfo[] m158575c(VideoDecoderFactory videoDecoderFactory) {
        return new VideoCodecInfo[0];
    }

    @Deprecated
    /* renamed from: a */
    public static VideoDecoder m158573a(VideoDecoderFactory videoDecoderFactory, String str) {
        throw new UnsupportedOperationException("Deprecated and not implemented.");
    }

    /* renamed from: b */
    public static VideoDecoder m158574b(VideoDecoderFactory videoDecoderFactory, VideoCodecInfo videoCodecInfo) {
        return videoDecoderFactory.createDecoder(videoCodecInfo.getName());
    }
}
