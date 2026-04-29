package com.ksyun.media.streamer.framework;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioPacket extends AVPacketBase {
    public AudioCodecFormat format;

    public AudioPacket(AudioCodecFormat audioCodecFormat, ByteBuffer byteBuffer, long j11, long j12) {
        super(j12);
        this.format = audioCodecFormat;
        this.buf = byteBuffer;
        this.pts = j11;
        this.dts = j11;
    }

    public AudioPacket(AudioCodecFormat audioCodecFormat, ByteBuffer byteBuffer, long j11) {
        this.format = audioCodecFormat;
        this.buf = byteBuffer;
        this.pts = j11;
        this.dts = j11;
    }

    public AudioPacket(AudioPacket audioPacket) {
        super(audioPacket);
        this.format = audioPacket.format;
        this.buf = audioPacket.buf;
        this.pts = audioPacket.pts;
        this.dts = audioPacket.dts;
        this.flags = audioPacket.flags;
    }
}
