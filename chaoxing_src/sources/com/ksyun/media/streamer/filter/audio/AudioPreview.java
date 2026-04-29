package com.ksyun.media.streamer.filter.audio;

import android.content.Context;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.audio.C28423a;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioPreview extends AudioFilterBase {

    /* renamed from: a */
    private static final String f107551a = "AudioPreview";

    /* renamed from: b */
    private Context f107552b;

    /* renamed from: c */
    private AudioSLPlayer f107553c = new AudioSLPlayer();

    /* renamed from: d */
    private boolean f107554d;

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void attachTo(int i11, long j11, boolean z11) {
        this.f107553c.m114215a(i11, j11, z11);
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFrame doFilter(AudioBufFrame audioBufFrame) {
        this.f107553c.m114213a(audioBufFrame.buf, !this.f107554d);
        return audioBufFrame;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFormat doFormatChanged(AudioBufFormat audioBufFormat) {
        this.f107553c.mo114210a(audioBufFormat.sampleRate, audioBufFormat.channels, C28423a.m114522a(this.f107552b, audioBufFormat.sampleRate), 200);
        return audioBufFormat;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void doRelease() {
        this.f107553c.mo114219c();
        this.f107553c.mo114222f();
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public long getNativeInstance() {
        return this.f107553c.mo114214a();
    }

    public void pause() {
        this.f107553c.mo114220d();
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public int readNative(ByteBuffer byteBuffer, int i11) {
        return this.f107553c.m114212a(byteBuffer, i11);
    }

    public void resume() {
        this.f107553c.mo114221e();
    }

    public void setBlockingMode(boolean z11) {
        this.f107554d = z11;
    }

    public void setMute(boolean z11) {
        this.f107553c.mo114218b(z11);
    }

    public void start() {
        this.f107553c.mo114217b();
        StatsLogReport.getInstance().updateFunctionPoint(StatsConstant.FUNCTION_AUDIOPREVIEW);
    }

    public void stop() {
        this.f107553c.mo114219c();
    }

    public AudioPreview(Context context) {
        this.f107552b = context;
    }
}
