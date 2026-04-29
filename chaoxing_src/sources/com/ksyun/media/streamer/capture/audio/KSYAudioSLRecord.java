package com.ksyun.media.streamer.capture.audio;

import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYAudioSLRecord implements InterfaceC28329a {

    /* renamed from: a */
    private long f107014a;

    private native long _init(int i11, int i12, int i13);

    private native int _read(long j11, ByteBuffer byteBuffer, int i11);

    private native void _release(long j11);

    private native void _setEnableLatencyTest(long j11, boolean z11);

    private native void _setVolume(long j11, float f11);

    private native int _start(long j11);

    private native int _stop(long j11);

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public void mo113891a(float f11) {
        _setVolume(this.f107014a, f11);
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public int mo113889a() {
        return _start(this.f107014a);
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: b */
    public int mo113893b() {
        return _stop(this.f107014a);
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: c */
    public void mo113894c() {
        _release(this.f107014a);
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: d */
    public long mo113895d() {
        return this.f107014a;
    }

    static {
        LibraryLoader.load();
    }

    public KSYAudioSLRecord(int i11, int i12, int i13) {
        long j_init = _init(i11, i12, i13);
        this.f107014a = j_init;
        if (j_init != 0) {
        } else {
            throw new IllegalArgumentException("Create OpenGLES record failed!");
        }
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public int mo113890a(ByteBuffer byteBuffer, int i11) {
        int i_read = _read(this.f107014a, byteBuffer, i11);
        if (i_read > 0) {
            byteBuffer.limit(i_read);
            byteBuffer.rewind();
        }
        return i_read;
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public void mo113892a(boolean z11) {
        _setEnableLatencyTest(this.f107014a, z11);
    }
}
