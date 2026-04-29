package com.ksyun.media.streamer.filter.audio;

import androidx.annotation.NonNull;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioResampleFilter extends AudioFilterBase {

    /* renamed from: a */
    private AudioResample f107556a = new AudioResample();

    /* renamed from: b */
    private AudioBufFormat f107557b;

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void attachTo(int i11, long j11, boolean z11) {
        this.f107556a.m114201a(i11, j11, z11);
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFrame doFilter(AudioBufFrame audioBufFrame) {
        ByteBuffer byteBuffer = audioBufFrame.buf;
        if (byteBuffer == null) {
            return audioBufFrame;
        }
        return new AudioBufFrame(this.f107557b, this.f107556a.m114199a(byteBuffer), audioBufFrame.pts);
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFormat doFormatChanged(AudioBufFormat audioBufFormat) {
        if (this.f107557b == null) {
            throw new IllegalArgumentException("you must call setOutFormat first");
        }
        this.f107556a.m114196a(audioBufFormat.sampleFormat, audioBufFormat.sampleRate, audioBufFormat.channels);
        return this.f107557b;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void doRelease() {
        AudioResample audioResample = this.f107556a;
        if (audioResample != null) {
            audioResample.m114202b();
            this.f107556a = null;
        }
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public long getNativeInstance() {
        return this.f107556a.m114198a();
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFormat getOutFormat() {
        return this.f107557b;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public int readNative(ByteBuffer byteBuffer, int i11) {
        return this.f107556a.m114197a(byteBuffer, i11);
    }

    public void setOutFormat(@NonNull AudioBufFormat audioBufFormat) {
        this.f107557b = audioBufFormat;
        this.f107556a.m114200a(audioBufFormat.sampleRate, audioBufFormat.channels);
    }
}
