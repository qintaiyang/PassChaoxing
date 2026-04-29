package io.agora.base.internal.video;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class MediaCodecWrapperFactoryImpl implements MediaCodecWrapperFactory {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MediaCodecWrapperImpl implements MediaCodecWrapper {
        private final MediaCodec mediaCodec;

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public void configure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i11) {
            this.mediaCodec.configure(mediaFormat, surface, mediaCrypto, i11);
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        @TargetApi(18)
        public Surface createInputSurface() {
            return this.mediaCodec.createInputSurface();
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public int dequeueInputBuffer(long j11) {
            return this.mediaCodec.dequeueInputBuffer(j11);
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public int dequeueOutputBuffer(MediaCodec.BufferInfo bufferInfo, long j11) {
            return this.mediaCodec.dequeueOutputBuffer(bufferInfo, j11);
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public void flush() {
            this.mediaCodec.flush();
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        @Nullable
        public MediaCodecInfo.CodecCapabilities getCodecInfo(String str) {
            MediaCodecInfo codecInfo = this.mediaCodec.getCodecInfo();
            if (codecInfo != null) {
                return codecInfo.getCapabilitiesForType(str);
            }
            return null;
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public ByteBuffer[] getInputBuffers() {
            return this.mediaCodec.getInputBuffers();
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public ByteBuffer[] getOutputBuffers() {
            return this.mediaCodec.getOutputBuffers();
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public MediaFormat getOutputFormat() {
            return this.mediaCodec.getOutputFormat();
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public void queueInputBuffer(int i11, int i12, int i13, long j11, int i14) throws MediaCodec.CryptoException {
            this.mediaCodec.queueInputBuffer(i11, i12, i13, j11, i14);
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public void release() {
            this.mediaCodec.release();
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public void releaseOutputBuffer(int i11, boolean z11) {
            this.mediaCodec.releaseOutputBuffer(i11, z11);
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        @TargetApi(19)
        public void setParameters(Bundle bundle) {
            this.mediaCodec.setParameters(bundle);
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public void start() {
            this.mediaCodec.start();
        }

        @Override // io.agora.base.internal.video.MediaCodecWrapper
        public void stop() {
            this.mediaCodec.stop();
        }

        public MediaCodecWrapperImpl(MediaCodec mediaCodec) {
            this.mediaCodec = mediaCodec;
        }
    }

    @Override // io.agora.base.internal.video.MediaCodecWrapperFactory
    public MediaCodecWrapper createByCodecName(String str) throws IOException {
        return new MediaCodecWrapperImpl(MediaCodec.createByCodecName(str));
    }
}
