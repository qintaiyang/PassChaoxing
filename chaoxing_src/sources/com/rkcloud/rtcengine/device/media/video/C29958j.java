package com.rkcloud.rtcengine.device.media.video;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29958j implements InterfaceC29957i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.j$a */
    public static class a implements InterfaceC29955h {

        /* renamed from: a */
        public final MediaCodec f113763a;

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public void configure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i11) {
            this.f113763a.configure(mediaFormat, surface, mediaCrypto, i11);
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public Surface createInputSurface() {
            return this.f113763a.createInputSurface();
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public int dequeueInputBuffer(long j11) {
            return this.f113763a.dequeueInputBuffer(j11);
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public int dequeueOutputBuffer(MediaCodec.BufferInfo bufferInfo, long j11) {
            return this.f113763a.dequeueOutputBuffer(bufferInfo, j11);
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public ByteBuffer[] getInputBuffers() {
            return this.f113763a.getInputBuffers();
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public ByteBuffer[] getOutputBuffers() {
            return this.f113763a.getOutputBuffers();
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public MediaFormat getOutputFormat() {
            return this.f113763a.getOutputFormat();
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public void queueInputBuffer(int i11, int i12, int i13, long j11, int i14) throws MediaCodec.CryptoException {
            this.f113763a.queueInputBuffer(i11, i12, i13, j11, i14);
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public void release() {
            this.f113763a.release();
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public void releaseOutputBuffer(int i11, boolean z11) {
            this.f113763a.releaseOutputBuffer(i11, z11);
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public void setParameters(Bundle bundle) {
            this.f113763a.setParameters(bundle);
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public void start() {
            this.f113763a.start();
        }

        @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29955h
        public void stop() {
            this.f113763a.stop();
        }

        public a(MediaCodec mediaCodec) {
            this.f113763a = mediaCodec;
        }
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29957i
    public InterfaceC29955h createByCodecName(String str) {
        return new a(MediaCodec.createByCodecName(str));
    }
}
