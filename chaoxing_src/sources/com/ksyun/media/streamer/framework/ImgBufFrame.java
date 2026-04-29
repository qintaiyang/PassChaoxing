package com.ksyun.media.streamer.framework;

import com.ksyun.media.streamer.util.FrameBufferCache;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBufFrame extends AVBufFrame {
    public ImgBufFormat format;

    public ImgBufFrame(ImgBufFormat imgBufFormat, FrameBufferCache frameBufferCache, ByteBuffer byteBuffer, long j11) {
        super(frameBufferCache);
        this.format = imgBufFormat;
        this.buf = byteBuffer;
        this.pts = j11;
        this.flags = 0;
    }

    public ImgBufFrame(ImgBufFormat imgBufFormat, ByteBuffer byteBuffer, long j11) {
        this.format = imgBufFormat;
        this.buf = byteBuffer;
        this.pts = j11;
        this.flags = 0;
    }

    public ImgBufFrame(ImgBufFrame imgBufFrame) {
        super(imgBufFrame);
        this.format = imgBufFrame.format;
        this.buf = imgBufFrame.buf;
        this.pts = imgBufFrame.pts;
        this.flags = imgBufFrame.flags;
    }

    private ImgBufFrame() {
        this.format = null;
        this.buf = null;
        this.pts = 0L;
        this.flags = 0;
    }
}
