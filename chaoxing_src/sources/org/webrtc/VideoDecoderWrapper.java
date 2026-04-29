package org.webrtc;

import org.webrtc.VideoDecoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class VideoDecoderWrapper {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnDecodedFrame(long j11, VideoFrame videoFrame, Integer num, Integer num2);

    public static VideoDecoder.Callback createDecoderCallback(final long j11) {
        return new VideoDecoder.Callback() { // from class: org.webrtc.u0
            @Override // org.webrtc.VideoDecoder.Callback
            public final void onDecodedFrame(VideoFrame videoFrame, Integer num, Integer num2) {
                VideoDecoderWrapper.nativeOnDecodedFrame(j11, videoFrame, num, num2);
            }
        };
    }
}
