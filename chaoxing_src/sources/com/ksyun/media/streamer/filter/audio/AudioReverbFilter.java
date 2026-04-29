package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioReverbFilter extends AudioFilterBase {
    public static int AUDIO_REVERB_LEVEL_1 = 1;
    public static int AUDIO_REVERB_LEVEL_2 = 2;
    public static int AUDIO_REVERB_LEVEL_3 = 3;
    public static int AUDIO_REVERB_LEVEL_4 = 4;
    public static int AUDIO_REVERB_LEVEL_5 = 5;

    /* renamed from: a */
    private int f107558a = AUDIO_REVERB_LEVEL_3;

    /* renamed from: b */
    private boolean f107559b = false;

    /* renamed from: c */
    private AudioReverbWrap f107560c = new AudioReverbWrap();

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void doRelease() {
        this.f107559b = false;
        AudioReverbWrap audioReverbWrap = this.f107560c;
        if (audioReverbWrap != null) {
            audioReverbWrap.m114209b();
            this.f107560c = null;
        }
    }

    public void setTakeEffect(boolean z11) {
        this.f107559b = true;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void attachTo(int i11, long j11, boolean z11) {
        this.f107560c.m114208a(i11, j11, z11);
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFrame doFilter(AudioBufFrame audioBufFrame) {
        this.f107560c.m114203a(audioBufFrame.buf);
        return audioBufFrame;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFormat doFormatChanged(AudioBufFormat audioBufFormat) {
        this.f107560c.m114207a(audioBufFormat.sampleRate, audioBufFormat.channels);
        this.f107560c.m114206a(this.f107558a);
        return audioBufFormat;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public long getNativeInstance() {
        return this.f107560c.m114205a();
    }

    public int getReverbType() {
        return this.f107558a;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public int readNative(ByteBuffer byteBuffer, int i11) {
        return this.f107560c.m114204a(byteBuffer, i11);
    }

    public void setReverbLevel(int i11) {
        if (i11 != this.f107558a) {
            this.f107558a = i11;
            this.f107560c.m114206a(i11);
            if (this.f107559b) {
                StatsLogReport.getInstance().updateAudioFilterType(getClass().getSimpleName(), String.valueOf(this.f107558a));
            }
        }
    }
}
