package com.ksyun.media.streamer.decoder;

import com.ksyun.media.streamer.decoder.AVDecoderWrapper;
import com.ksyun.media.streamer.framework.ImgBufFormat;
import com.ksyun.media.streamer.framework.ImgBufFrame;
import com.ksyun.media.streamer.framework.ImgPacket;
import com.ksyun.media.streamer.framework.VideoCodecFormat;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVCodecVideoDecoder extends Decoder<ImgPacket, ImgBufFrame> implements AVDecoderWrapper.InterfaceC28338a {

    /* renamed from: g */
    private static final String f107107g = "AVCodecVideoDecoder";

    /* renamed from: h */
    private AVDecoderWrapper f107108h;

    /* renamed from: i */
    private VideoCodecFormat f107109i;

    /* renamed from: j */
    private ImgBufFormat f107110j;

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a */
    public void mo113969a(Object obj) {
        this.f107109i = (VideoCodecFormat) obj;
        AVDecoderWrapper aVDecoderWrapper = new AVDecoderWrapper();
        this.f107108h = aVDecoderWrapper;
        aVDecoderWrapper.m113976a(this);
        VideoCodecFormat videoCodecFormat = this.f107109i;
        ImgBufFormat imgBufFormat = new ImgBufFormat(3, videoCodecFormat.width, videoCodecFormat.height, videoCodecFormat.orientation);
        this.f107110j = imgBufFormat;
        this.mSrcPin.onFormatChanged(imgBufFormat);
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: b */
    public void mo113970b() {
        this.f107108h.m113975a();
        this.f107108h.m113978b();
        this.f107108h = null;
        onDecoded(null, 0L, 0L, 4);
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: c */
    public void mo113971c() {
        this.f107108h.m113974a(null, 0L, 0, 0L);
    }

    @Override // com.ksyun.media.streamer.decoder.AVDecoderWrapper.InterfaceC28338a
    public void onDecoded(ByteBuffer byteBuffer, long j11, long j12, int i11) {
        ImgBufFrame imgBufFrame = new ImgBufFrame(this.f107110j, byteBuffer, j12);
        imgBufFrame.flags = i11;
        this.mSrcPin.onFrameAvailable(imgBufFrame);
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a */
    public int mo113966a() {
        VideoCodecFormat videoCodecFormat = this.f107109i;
        if (videoCodecFormat == null) {
            return -1;
        }
        long j11 = videoCodecFormat.avCodecParPtr;
        if (j11 != 0) {
            return this.f107108h.m113977b(j11);
        }
        return -1;
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int mo113967a(ImgPacket imgPacket) {
        if (imgPacket.buf != null && imgPacket.getAvPacketOpaque() != 0) {
            return this.f107108h.m113974a(imgPacket.buf, imgPacket.pts, imgPacket.flags, imgPacket.getAvPacketOpaque());
        }
        if ((imgPacket.flags & 4) == 0) {
            return 0;
        }
        flush();
        stop();
        return 0;
    }
}
