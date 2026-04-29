package com.ksyun.media.streamer.framework;

import com.ksyun.media.streamer.util.FrameBufferCache;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioBufFrame extends AVBufFrame {
    public AudioBufFormat format;

    public AudioBufFrame(AudioBufFormat audioBufFormat, FrameBufferCache frameBufferCache, ByteBuffer byteBuffer, long j11) {
        super(frameBufferCache);
        this.format = audioBufFormat;
        this.buf = byteBuffer;
        this.pts = j11;
        this.flags = 0;
    }

    public AudioBufFrame(AudioBufFormat audioBufFormat, ByteBuffer byteBuffer, long j11) {
        this.format = audioBufFormat;
        this.buf = byteBuffer;
        this.pts = j11;
        this.flags = 0;
    }

    public AudioBufFrame(AudioBufFrame audioBufFrame) {
        super(audioBufFrame);
        this.format = audioBufFrame.format;
        this.buf = audioBufFrame.buf;
        this.pts = audioBufFrame.pts;
        this.flags = audioBufFrame.flags;
    }
}
