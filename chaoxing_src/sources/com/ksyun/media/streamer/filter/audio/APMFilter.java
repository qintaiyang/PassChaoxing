package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class APMFilter extends AudioFilterBase {

    /* renamed from: a */
    private APMWrapper f107481a = new APMWrapper();

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void attachTo(int i11, long j11, boolean z11) {
        this.f107481a.m114163a(i11, j11, z11);
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFrame doFilter(AudioBufFrame audioBufFrame) {
        ByteBuffer byteBufferM114162a = this.f107481a.m114162a(audioBufFrame.buf);
        return byteBufferM114162a == null ? audioBufFrame : new AudioBufFrame(this.f107481a.m114164b(), byteBufferM114162a, audioBufFrame.pts);
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFormat doFormatChanged(AudioBufFormat audioBufFormat) {
        if (audioBufFormat == null) {
            return null;
        }
        this.f107481a.m114158a(audioBufFormat.sampleRate, audioBufFormat.channels);
        return audioBufFormat;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void doRelease() {
        APMWrapper aPMWrapper = this.f107481a;
        if (aPMWrapper != null) {
            aPMWrapper.m114165c();
            this.f107481a = null;
        }
    }

    public int enableNs(boolean z11) {
        return this.f107481a.m114160a(z11);
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public long getNativeInstance() {
        return this.f107481a.m114161a();
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public int readNative(ByteBuffer byteBuffer, int i11) {
        return this.f107481a.m114159a(byteBuffer, i11);
    }

    public int setNsLevel(int i11) {
        return this.f107481a.m114157a(i11);
    }
}
