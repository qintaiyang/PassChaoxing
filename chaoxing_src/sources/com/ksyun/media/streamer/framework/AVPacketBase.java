package com.ksyun.media.streamer.framework;

import com.ksyun.media.streamer.util.AVPacketUtil;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVPacketBase extends AVFrameBase {

    /* renamed from: a */
    private long f107834a;

    /* renamed from: b */
    private int f107835b;
    public ByteBuffer buf;
    public long dts;

    public AVPacketBase(long j11) {
        this.f107834a = 0L;
        this.f107835b = 0;
        if (j11 != 0) {
            this.f107834a = j11;
            this.f107835b = 1;
        }
    }

    public long getAvPacketOpaque() {
        return this.f107834a;
    }

    @Override // com.ksyun.media.streamer.framework.AVFrameBase
    public boolean isRefCounted() {
        return this.f107834a != 0;
    }

    @Override // com.ksyun.media.streamer.framework.AVFrameBase
    public void ref() {
        if (this.f107834a != 0) {
            this.f107835b++;
        }
    }

    @Override // com.ksyun.media.streamer.framework.AVFrameBase
    public void unref() {
        int i11;
        long j11 = this.f107834a;
        if (j11 == 0 || (i11 = this.f107835b) <= 0) {
            return;
        }
        int i12 = i11 - 1;
        this.f107835b = i12;
        if (i12 == 0) {
            AVPacketUtil.free(j11);
            this.f107834a = 0L;
        }
    }

    public AVPacketBase(AVPacketBase aVPacketBase) {
        this.f107834a = 0L;
        this.f107835b = 0;
        long j11 = aVPacketBase.f107834a;
        if (j11 != 0) {
            this.f107834a = AVPacketUtil.clone(j11);
            this.f107835b = 1;
        }
    }

    public AVPacketBase() {
        this.f107834a = 0L;
        this.f107835b = 0;
    }
}
