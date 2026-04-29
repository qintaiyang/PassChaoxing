package com.ksyun.media.streamer.decoder;

import com.ksyun.media.streamer.decoder.AVDecoderWrapper;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.AudioCodecFormat;
import com.ksyun.media.streamer.framework.AudioPacket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVCodecAudioDecoder extends Decoder<AudioPacket, AudioBufFrame> implements AVDecoderWrapper.InterfaceC28338a {

    /* renamed from: g */
    private static final String f107103g = "AVCodecAudioDecoder";

    /* renamed from: h */
    private AVDecoderWrapper f107104h;

    /* renamed from: i */
    private AudioCodecFormat f107105i;

    /* renamed from: j */
    private AudioBufFormat f107106j;

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a */
    public int mo113966a() {
        AudioCodecFormat audioCodecFormat = this.f107105i;
        if (audioCodecFormat == null) {
            return -1;
        }
        long j11 = audioCodecFormat.avCodecParPtr;
        if (j11 != 0) {
            return this.f107104h.m113973a(j11);
        }
        return -1;
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: b */
    public void mo113970b() {
        this.f107104h.m113975a();
        this.f107104h.m113978b();
        this.f107104h = null;
        onDecoded(null, 0L, 0L, 4);
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: c */
    public void mo113971c() {
        this.f107104h.m113974a(null, 0L, 0, 0L);
    }

    @Override // com.ksyun.media.streamer.decoder.AVDecoderWrapper.InterfaceC28338a
    public void onDecoded(ByteBuffer byteBuffer, long j11, long j12, int i11) {
        if (byteBuffer != null) {
            byteBuffer.order(ByteOrder.nativeOrder());
        }
        AudioBufFrame audioBufFrame = new AudioBufFrame(this.f107106j, byteBuffer, j12);
        audioBufFrame.flags = i11;
        this.mSrcPin.onFrameAvailable(audioBufFrame);
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a */
    public void mo113969a(Object obj) {
        AVDecoderWrapper aVDecoderWrapper = new AVDecoderWrapper();
        this.f107104h = aVDecoderWrapper;
        aVDecoderWrapper.m113976a(this);
        AudioCodecFormat audioCodecFormat = (AudioCodecFormat) obj;
        this.f107105i = audioCodecFormat;
        AudioBufFormat audioBufFormat = new AudioBufFormat(audioCodecFormat.sampleFmt, audioCodecFormat.sampleRate, audioCodecFormat.channels);
        this.f107106j = audioBufFormat;
        this.mSrcPin.onFormatChanged(audioBufFormat);
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int mo113967a(AudioPacket audioPacket) {
        AVDecoderWrapper aVDecoderWrapper;
        if (audioPacket.buf != null && audioPacket.pts != 0 && audioPacket.getAvPacketOpaque() != 0 && (aVDecoderWrapper = this.f107104h) != null) {
            return aVDecoderWrapper.m113974a(audioPacket.buf, audioPacket.pts, audioPacket.flags, audioPacket.getAvPacketOpaque());
        }
        int i11 = audioPacket.flags;
        if ((i11 & 4) != 0) {
            flush();
            stop();
            return 0;
        }
        if ((i11 & 32) == 0) {
            return 0;
        }
        flush();
        onDecoded(null, 0L, 0L, 32);
        return 0;
    }
}
