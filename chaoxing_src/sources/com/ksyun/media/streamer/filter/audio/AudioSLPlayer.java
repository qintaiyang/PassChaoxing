package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioSLPlayer implements InterfaceC28373d {

    /* renamed from: a */
    private static final String f107562a = "AudioSLPlayer";

    /* renamed from: b */
    private long f107563b = _init();

    private native void _attachTo(long j11, int i11, long j12, boolean z11);

    private native int _config(long j11, int i11, int i12, int i13, int i14);

    private native long _init();

    private native int _pause(long j11);

    private native int _read(long j11, ByteBuffer byteBuffer, int i11);

    private native void _release(long j11);

    private native int _resume(long j11);

    private native void _setMute(long j11, boolean z11);

    private native void _setTuneLatency(long j11, boolean z11);

    private native int _start(long j11);

    private native int _stop(long j11);

    private native int _write(long j11, ByteBuffer byteBuffer, int i11, boolean z11);

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: a */
    public long mo114214a() {
        return this.f107563b;
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: b */
    public void mo114218b(boolean z11) {
        _setMute(this.f107563b, z11);
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: a */
    public int mo114210a(int i11, int i12, int i13, int i14) {
        return _config(this.f107563b, i11, i12, i13, i14);
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: b */
    public int mo114217b() {
        return _start(this.f107563b);
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: c */
    public int mo114219c() {
        return _stop(this.f107563b);
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: d */
    public int mo114220d() {
        return _pause(this.f107563b);
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: e */
    public int mo114221e() {
        return _resume(this.f107563b);
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: f */
    public void mo114222f() {
        _release(this.f107563b);
    }

    static {
        LibraryLoader.load();
    }

    /* renamed from: a */
    public void m114215a(int i11, long j11, boolean z11) {
        _attachTo(this.f107563b, i11, j11, z11);
    }

    /* renamed from: a */
    public void m114216a(boolean z11) {
        _setTuneLatency(this.f107563b, z11);
    }

    /* renamed from: a */
    public int m114212a(ByteBuffer byteBuffer, int i11) {
        int i_read = _read(this.f107563b, byteBuffer, i11);
        if (i_read >= 0) {
            byteBuffer.rewind();
            byteBuffer.limit(i_read);
        }
        return i_read;
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: a */
    public int mo114211a(ByteBuffer byteBuffer) {
        return m114213a(byteBuffer, false);
    }

    /* renamed from: a */
    public int m114213a(ByteBuffer byteBuffer, boolean z11) {
        return _write(this.f107563b, byteBuffer, byteBuffer.limit(), z11);
    }
}
