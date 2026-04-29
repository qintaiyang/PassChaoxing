package com.ksyun.media.streamer.framework;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgPacket extends AVPacketBase {
    public VideoCodecFormat format;

    public ImgPacket(VideoCodecFormat videoCodecFormat, ByteBuffer byteBuffer, long j11, long j12, long j13) {
        super(j13);
        this.format = videoCodecFormat;
        this.buf = byteBuffer;
        this.pts = j11;
        this.dts = j12;
    }

    public ImgPacket(VideoCodecFormat videoCodecFormat, ByteBuffer byteBuffer, long j11, long j12) {
        this.format = videoCodecFormat;
        this.buf = byteBuffer;
        this.pts = j11;
        this.dts = j12;
    }

    public ImgPacket(ImgPacket imgPacket) {
        super(imgPacket);
        this.format = imgPacket.format;
        this.buf = imgPacket.buf;
        this.pts = imgPacket.pts;
        this.dts = imgPacket.dts;
        this.flags = imgPacket.flags;
    }
}
