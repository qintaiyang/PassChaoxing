package com.ksyun.media.streamer.framework;

import com.ksyun.media.streamer.util.FrameBufferCache;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVBufFrame extends AVFrameBase {

    /* renamed from: a */
    private FrameBufferCache f107833a;
    public ByteBuffer buf;

    public AVBufFrame() {
        this.f107833a = null;
    }

    @Override // com.ksyun.media.streamer.framework.AVFrameBase
    public synchronized void ref() {
        if (isRefCounted()) {
            this.f107833a.ref(this.buf);
        }
    }

    @Override // com.ksyun.media.streamer.framework.AVFrameBase
    public synchronized void unref() {
        if (isRefCounted()) {
            this.f107833a.unref(this.buf);
        }
    }

    @Override // com.ksyun.media.streamer.framework.AVFrameBase
    public boolean isRefCounted() {
        return (this.f107833a == null || this.buf == null) ? false : true;
    }

    public AVBufFrame(FrameBufferCache frameBufferCache) {
        this.f107833a = frameBufferCache;
    }

    public AVBufFrame(AVBufFrame aVBufFrame) {
        if (aVBufFrame.isRefCounted()) {
            FrameBufferCache frameBufferCache = aVBufFrame.f107833a;
            this.f107833a = frameBufferCache;
            frameBufferCache.ref(aVBufFrame.buf);
        }
    }
}
