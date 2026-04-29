package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioResample {

    /* renamed from: a */
    private long f107555a = _init();

    public AudioResample() {
    }

    private native void _attachTo(long j11, int i11, long j12, boolean z11);

    private native int _config(long j11, int i11, int i12, int i13);

    private native long _init();

    private native int _read(long j11, ByteBuffer byteBuffer, int i11);

    private native void _release(long j11);

    private native ByteBuffer _resample(long j11, ByteBuffer byteBuffer, int i11);

    private native void _setOutputFormat(long j11, int i11, int i12);

    /* renamed from: a */
    public long m114198a() {
        return this.f107555a;
    }

    /* renamed from: a */
    public void m114200a(int i11, int i12) {
        _setOutputFormat(this.f107555a, i11, i12);
    }

    /* renamed from: b */
    public void m114202b() {
        _release(this.f107555a);
    }

    static {
        LibraryLoader.load();
    }

    public AudioResample(AudioBufFormat audioBufFormat, AudioBufFormat audioBufFormat2) {
        m114200a(audioBufFormat2.sampleRate, audioBufFormat2.channels);
        m114196a(audioBufFormat.sampleFormat, audioBufFormat.sampleRate, audioBufFormat.channels);
    }

    /* renamed from: a */
    public int m114196a(int i11, int i12, int i13) {
        return _config(this.f107555a, i11, i12, i13);
    }

    /* renamed from: a */
    public void m114201a(int i11, long j11, boolean z11) {
        _attachTo(this.f107555a, i11, j11, z11);
    }

    /* renamed from: a */
    public int m114197a(ByteBuffer byteBuffer, int i11) {
        int i_read = _read(this.f107555a, byteBuffer, i11);
        if (i_read >= 0) {
            byteBuffer.rewind();
            byteBuffer.limit(i_read);
        }
        return i_read;
    }

    /* renamed from: a */
    public ByteBuffer m114199a(ByteBuffer byteBuffer) {
        if (byteBuffer == null || byteBuffer.limit() == 0) {
            return null;
        }
        return _resample(this.f107555a, byteBuffer, byteBuffer.limit());
    }
}
