package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.framework.AVConst;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class KSYAudioEffectWrapper {

    /* renamed from: a */
    private AudioBufFormat f107571a;

    /* renamed from: b */
    private long f107572b;

    private native void attachTo(long j11, int i11, long j12, boolean z11);

    private native void native_add_effect(long j11, String str, int i11, EffectOption[] effectOptionArr);

    private native long native_init();

    private native void native_process(long j11, ByteBuffer byteBuffer, int i11);

    private native void native_quit(long j11);

    private native int native_read(long j11, ByteBuffer byteBuffer, int i11);

    private native void native_remove_effects(long j11);

    private native void native_set_audio_format(long j11, int i11, int i12, int i13);

    private native void native_set_effect_type(long j11, int i11);

    private native void native_set_pitch_level(long j11, int i11);

    /* renamed from: a */
    public void m114227a(AudioBufFormat audioBufFormat) {
        this.f107571a = audioBufFormat;
        native_set_audio_format(this.f107572b, AVConst.getBytesPerSample(audioBufFormat.sampleFormat) * 8, audioBufFormat.sampleRate, audioBufFormat.channels);
    }

    /* renamed from: b */
    public void m114231b(int i11) {
        native_set_pitch_level(this.f107572b, i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class EffectOption {
        String option;

        public EffectOption(String str) {
            this.option = str;
        }
    }

    /* renamed from: b */
    public void m114230b() {
        native_quit(this.f107572b);
    }

    /* renamed from: c */
    public long m114232c() {
        return this.f107572b;
    }

    static {
        LibraryLoader.load();
    }

    public KSYAudioEffectWrapper(int i11) {
        this.f107572b = 0L;
        long jNative_init = native_init();
        this.f107572b = jNative_init;
        native_set_effect_type(jNative_init, i11);
    }

    /* renamed from: a */
    public void m114225a(int i11) {
        native_set_effect_type(this.f107572b, i11);
    }

    /* renamed from: a */
    public void m114228a(String str, int i11, String[] strArr) {
        EffectOption[] effectOptionArr = new EffectOption[strArr.length];
        for (int i12 = 0; i12 < strArr.length; i12++) {
            effectOptionArr[i12] = new EffectOption(strArr[i12]);
        }
        native_add_effect(this.f107572b, str, i11, effectOptionArr);
    }

    /* renamed from: a */
    public void m114224a() {
        native_remove_effects(this.f107572b);
    }

    /* renamed from: a */
    public void m114229a(ByteBuffer byteBuffer) {
        if (byteBuffer == null || byteBuffer.limit() <= 0) {
            return;
        }
        native_process(this.f107572b, byteBuffer, byteBuffer.limit());
    }

    /* renamed from: a */
    public void m114226a(int i11, long j11, boolean z11) {
        attachTo(this.f107572b, i11, j11, z11);
    }

    /* renamed from: a */
    public int m114223a(ByteBuffer byteBuffer, int i11) {
        int iNative_read = native_read(this.f107572b, byteBuffer, i11);
        if (iNative_read >= 0) {
            byteBuffer.rewind();
            byteBuffer.limit(iNative_read);
        }
        return iNative_read;
    }
}
