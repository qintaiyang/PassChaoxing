package com.ksyun.media.streamer.filter.audio;

import android.media.AudioTrack;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.filter.audio.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28372c implements InterfaceC28373d {

    /* renamed from: a */
    private AudioTrack f107573a;

    /* renamed from: b */
    private short[] f107574b;

    /* renamed from: c */
    private boolean f107575c;

    /* renamed from: d */
    private boolean f107576d;

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: a */
    public long mo114214a() {
        return 0L;
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: b */
    public synchronized void mo114218b(boolean z11) {
        try {
            AudioTrack audioTrack = this.f107573a;
            if (audioTrack != null) {
                float f11 = z11 ? 0.0f : 1.0f;
                audioTrack.setStereoVolume(f11, f11);
            }
            this.f107575c = z11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: c */
    public synchronized int mo114219c() {
        try {
            AudioTrack audioTrack = this.f107573a;
            if (audioTrack != null) {
                audioTrack.stop();
            }
            this.f107576d = false;
            this.f107574b = null;
        } catch (Throwable th2) {
            throw th2;
        }
        return 0;
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: f */
    public synchronized void mo114222f() {
        try {
            AudioTrack audioTrack = this.f107573a;
            if (audioTrack != null) {
                audioTrack.release();
                this.f107573a = null;
            }
            this.f107574b = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: a */
    public synchronized int mo114210a(int i11, int i12, int i13, int i14) {
        try {
            AudioTrack audioTrack = this.f107573a;
            if (audioTrack != null) {
                audioTrack.release();
            }
            int i15 = i12 == 1 ? 4 : 12;
            AudioTrack audioTrack2 = new AudioTrack(3, i11, i15, 2, AudioTrack.getMinBufferSize(i11, i15, 2), 1);
            this.f107573a = audioTrack2;
            if (this.f107575c) {
                audioTrack2.setStereoVolume(0.0f, 0.0f);
            }
            if (this.f107576d) {
                this.f107573a.play();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return 0;
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: d */
    public int mo114220d() throws IllegalStateException {
        AudioTrack audioTrack = this.f107573a;
        if (audioTrack == null) {
            return 0;
        }
        audioTrack.pause();
        return 0;
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: e */
    public int mo114221e() throws IllegalStateException {
        AudioTrack audioTrack = this.f107573a;
        if (audioTrack == null) {
            return 0;
        }
        audioTrack.play();
        return 0;
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: b */
    public synchronized int mo114217b() {
        try {
            AudioTrack audioTrack = this.f107573a;
            if (audioTrack != null) {
                audioTrack.play();
            }
            this.f107576d = true;
        } catch (Throwable th2) {
            throw th2;
        }
        return 0;
    }

    @Override // com.ksyun.media.streamer.filter.audio.InterfaceC28373d
    /* renamed from: a */
    public synchronized int mo114211a(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            try {
                if (this.f107573a != null) {
                    int iLimit = byteBuffer.limit() / 2;
                    short[] sArr = this.f107574b;
                    if (sArr == null || sArr.length < iLimit) {
                        this.f107574b = new short[iLimit];
                    }
                    byteBuffer.asShortBuffer().get(this.f107574b, 0, iLimit);
                    return this.f107573a.write(this.f107574b, 0, iLimit);
                }
            } finally {
            }
        }
        return 0;
    }
}
