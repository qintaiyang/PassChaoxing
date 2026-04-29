package io.agora.base.internal.video;

import io.agora.base.VideoFrame;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.video.VideoDecoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class VideoDecoderWrapper {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnDecodedFrame(long j11, VideoFrame videoFrame, Integer num, Integer num2, int i11, int i12, CodecSpecificInfo codecSpecificInfo);

    @CalledByNative
    public static VideoDecoder.Callback createDecoderCallback(final long j11) {
        return new VideoDecoder.Callback() { // from class: io.agora.base.internal.video.VideoDecoderWrapper.1
            @Override // io.agora.base.internal.video.VideoDecoder.Callback
            public void onDecodedFrame(VideoFrame videoFrame, Integer num, Integer num2, int i11, int i12, CodecSpecificInfo codecSpecificInfo) {
                VideoDecoderWrapper.nativeOnDecodedFrame(j11, videoFrame, num, num2, i11, i12, codecSpecificInfo);
            }
        };
    }
}
