package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioSpeedFilter extends AudioFilterBase {

    /* renamed from: a */
    private AVFilterWrapper f107564a;

    public void config(AudioBufFormat audioBufFormat) {
        this.f107564a.m114168a(audioBufFormat);
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFrame doFilter(AudioBufFrame audioBufFrame) {
        ByteBuffer byteBuffer = audioBufFrame.buf;
        if (byteBuffer == null) {
            return audioBufFrame;
        }
        this.f107564a.m114169a(byteBuffer, audioBufFrame.pts);
        return null;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void doRelease() {
        AVFilterWrapper aVFilterWrapper = this.f107564a;
        if (aVFilterWrapper != null) {
            aVFilterWrapper.m114171c();
            this.f107564a = null;
        }
    }

    public void setSpeed(float f11) {
        this.f107564a.m114167a(f11);
    }

    public void start() {
        this.f107564a.m114166a();
    }

    public void stop() {
        this.f107564a.m114170b();
    }

    public AudioSpeedFilter() {
        AVFilterWrapper aVFilterWrapper = new AVFilterWrapper();
        this.f107564a = aVFilterWrapper;
        aVFilterWrapper.f107496a = getSrcPin();
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFormat doFormatChanged(AudioBufFormat audioBufFormat) {
        config(audioBufFormat);
        return audioBufFormat;
    }
}
