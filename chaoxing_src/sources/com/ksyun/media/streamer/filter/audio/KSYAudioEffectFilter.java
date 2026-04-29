package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYAudioEffectFilter extends AudioFilterBase {
    public static int AUDIO_EFFECT_TYPE_FEMALE = 10;
    public static int AUDIO_EFFECT_TYPE_HEROIC = 12;
    public static int AUDIO_EFFECT_TYPE_MALE = 11;
    public static int AUDIO_EFFECT_TYPE_PITCH = 9;
    public static int AUDIO_EFFECT_TYPE_ROBOT = 13;
    public static int AUDIO_PITCH_LEVEL_1 = -3;
    public static int AUDIO_PITCH_LEVEL_2 = -2;
    public static int AUDIO_PITCH_LEVEL_3 = -1;
    public static int AUDIO_PITCH_LEVEL_4 = 0;
    public static int AUDIO_PITCH_LEVEL_5 = 1;
    public static int AUDIO_PITCH_LEVEL_6 = 2;
    public static int AUDIO_PITCH_LEVEL_7 = 3;
    public static int Audio_EFFECT_TYPE_USER_DEFINE = 20;

    /* renamed from: a */
    private static final String f107565a = "KSYAudioEffectFilter";

    /* renamed from: b */
    private static final boolean f107566b = false;

    /* renamed from: c */
    private KSYAudioEffectWrapper f107567c;

    /* renamed from: d */
    private AudioBufFormat f107568d;

    /* renamed from: e */
    private int f107569e;

    /* renamed from: f */
    private int f107570f = AUDIO_PITCH_LEVEL_4;

    public void addEffect(String str, int i11, String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException("argv must not been null");
        }
        this.f107567c.m114228a(str, i11, strArr);
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void attachTo(int i11, long j11, boolean z11) {
        this.f107567c.m114226a(i11, j11, z11);
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFrame doFilter(AudioBufFrame audioBufFrame) {
        if (this.f107567c != null) {
            System.nanoTime();
            this.f107567c.m114229a(audioBufFrame.buf);
            System.nanoTime();
        }
        return audioBufFrame;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public AudioBufFormat doFormatChanged(AudioBufFormat audioBufFormat) {
        this.f107568d = audioBufFormat;
        this.f107567c.m114227a(audioBufFormat);
        this.f107567c.m114225a(this.f107569e);
        return audioBufFormat;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public void doRelease() {
        KSYAudioEffectWrapper kSYAudioEffectWrapper = this.f107567c;
        if (kSYAudioEffectWrapper != null) {
            kSYAudioEffectWrapper.m114230b();
            this.f107567c = null;
        }
    }

    public int getAudioEffectType() {
        return this.f107569e;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public long getNativeInstance() {
        return this.f107567c.m114232c();
    }

    public int getPitchLevel() {
        return this.f107570f;
    }

    @Override // com.ksyun.media.streamer.filter.audio.AudioFilterBase
    public int readNative(ByteBuffer byteBuffer, int i11) {
        return this.f107567c.m114223a(byteBuffer, i11);
    }

    public void removeEffects() {
        this.f107567c.m114224a();
    }

    public void setAudioEffectType(int i11) {
        this.f107569e = i11;
    }

    public void setPitchLevel(int i11) {
        this.f107569e = AUDIO_EFFECT_TYPE_PITCH;
        this.f107570f = i11;
        this.f107567c.m114231b(i11);
    }

    public KSYAudioEffectFilter(int i11) {
        this.f107569e = i11;
        this.f107567c = new KSYAudioEffectWrapper(i11);
    }
}
