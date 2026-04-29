package com.ksyun.media.streamer.filter.audio;

import android.util.Log;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.util.LibraryLoader;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioMixer {

    /* renamed from: a */
    private static final String f107534a = "AudioMixer";

    /* renamed from: b */
    private static final int f107535b = 8;

    /* renamed from: c */
    private static final boolean f107536c = false;

    /* renamed from: d */
    private static final int f107537d = 0;

    /* renamed from: g */
    private long f107540g;

    /* renamed from: l */
    private boolean f107545l;

    /* renamed from: m */
    private boolean f107546m;

    /* renamed from: n */
    private AudioBufFormat[] f107547n;

    /* renamed from: o */
    private AudioBufFormat f107548o;

    /* renamed from: h */
    private int f107541h = 0;

    /* renamed from: e */
    private List<SinkPin<AudioBufFrame>> f107538e = new LinkedList();

    /* renamed from: f */
    private SrcPin<AudioBufFrame> f107539f = new C28371b();

    /* renamed from: j */
    private float f107543j = 1.0f;

    /* renamed from: k */
    private float f107544k = 1.0f;

    /* renamed from: i */
    private float[][] f107542i = (float[][]) Array.newInstance((Class<?>) Float.TYPE, getSinkPinNum(), 2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.filter.audio.AudioMixer$a */
    public class C28369a extends SinkPin<AudioBufFrame> {

        /* renamed from: b */
        private int f107550b;

        public C28369a(int i11) {
            this.f107550b = i11;
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(AudioBufFrame audioBufFrame) {
            AudioMixer.this.m114193a(this.f107550b, audioBufFrame);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            AudioMixer.this.m114192a(this.f107550b, (AudioBufFormat) obj);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onDisconnect(boolean z11) {
            super.onDisconnect(z11);
            AudioMixer.this.m114194a(this.f107550b, z11);
        }
    }

    private native void _attachTo(long j11, int i11, long j12, boolean z11);

    private native int _config(long j11, int i11, int i12, int i13, int i14, int i15);

    private native void _destroy(long j11, int i11);

    private native long _init();

    private native int _process(long j11, int i11, ByteBuffer byteBuffer, int i12);

    private native int _read(long j11, ByteBuffer byteBuffer, int i11);

    private native void _release(long j11);

    private native void _setBlockingMode(long j11, boolean z11);

    private native void _setInputVolume(long j11, int i11, float f11);

    private native void _setInputVolume(long j11, int i11, float f11, float f12);

    private native void _setMainIdx(long j11, int i11);

    private native void _setMute(long j11, boolean z11);

    private native void _setOutputVolume(long j11, float f11);

    private native void _setOutputVolume(long j11, float f11, float f12);

    /* renamed from: a */
    private void m114191a() {
        this.f107539f.disconnect(true);
        this.f107538e.clear();
        long j11 = this.f107540g;
        if (j11 != 0) {
            _release(j11);
            this.f107540g = 0L;
        }
    }

    public void clearBuffer() {
    }

    public int getEmptySinkPin() {
        for (int i11 = 0; i11 < getSinkPinNum(); i11++) {
            if (!this.f107538e.get(i11).isConnected()) {
                return i11;
            }
        }
        return -1;
    }

    public float getInputVolume(int i11) {
        float[][] fArr = this.f107542i;
        if (i11 < fArr.length) {
            return fArr[i11][0];
        }
        return 0.0f;
    }

    public float getOutputVolume() {
        return this.f107543j;
    }

    public synchronized void release() {
        m114191a();
    }

    public void setInputVolume(int i11, float f11) {
        setInputVolume(i11, f11, f11);
    }

    public void setOutputVolume(float f11) {
        setOutputVolume(f11, f11);
    }

    public void clearBuffer(int i11) {
    }

    public boolean getBlockingMode() {
        return this.f107546m;
    }

    public boolean getMute() {
        return this.f107545l;
    }

    public float getOutputVolume(boolean z11) {
        return z11 ? this.f107543j : this.f107544k;
    }

    public SinkPin<AudioBufFrame> getSinkPin(int i11) {
        if (this.f107538e.size() > i11) {
            return this.f107538e.get(i11);
        }
        return null;
    }

    public int getSinkPinNum() {
        return 8;
    }

    public SrcPin<AudioBufFrame> getSrcPin() {
        return this.f107539f;
    }

    public void setBlockingMode(boolean z11) {
        this.f107546m = z11;
        _setBlockingMode(this.f107540g, z11);
    }

    public void setInputVolume(int i11, float f11, float f12) {
        float[][] fArr = this.f107542i;
        if (i11 < fArr.length) {
            float[] fArr2 = fArr[i11];
            fArr2[0] = f11;
            fArr2[1] = f12;
            _setInputVolume(this.f107540g, i11, f11, f12);
        }
    }

    public final void setMainSinkPinIndex(int i11) {
        this.f107541h = i11;
        _setMainIdx(this.f107540g, i11);
    }

    public void setMute(boolean z11) {
        this.f107545l = z11;
        _setMute(this.f107540g, z11);
    }

    public void setOutputVolume(float f11, float f12) {
        this.f107543j = f11;
        this.f107544k = f12;
        _setOutputVolume(this.f107540g, f11, f12);
    }

    static {
        LibraryLoader.load();
    }

    public AudioMixer() {
        this.f107540g = 0L;
        for (int i11 = 0; i11 < getSinkPinNum(); i11++) {
            this.f107538e.add(new C28369a(i11));
            float[] fArr = this.f107542i[i11];
            fArr[0] = 1.0f;
            fArr[1] = 1.0f;
        }
        this.f107547n = new AudioBufFormat[getSinkPinNum()];
        this.f107540g = _init();
    }

    public float getInputVolume(int i11, boolean z11) {
        float[][] fArr = this.f107542i;
        if (i11 >= fArr.length) {
            return 0.0f;
        }
        if (z11) {
            return fArr[i11][0];
        }
        return fArr[i11][1];
    }

    /* renamed from: a */
    public synchronized void m114194a(int i11, boolean z11) {
        try {
            long j11 = this.f107540g;
            if (j11 != 0) {
                _destroy(j11, i11);
            }
            if (i11 == this.f107541h && z11) {
                m114191a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized void m114192a(int i11, AudioBufFormat audioBufFormat) {
        if (audioBufFormat == null) {
            return;
        }
        try {
            this.f107547n[i11] = audioBufFormat;
            Log.d(f107534a, "doFormatChanged " + i11 + " nativeModule=" + audioBufFormat.nativeModule);
            long j11 = audioBufFormat.nativeModule;
            if (j11 != 0) {
                _attachTo(this.f107540g, i11, j11, false);
            } else {
                _config(this.f107540g, i11, audioBufFormat.sampleRate, audioBufFormat.channels, 1024, 300);
            }
            if (i11 == this.f107541h) {
                AudioBufFormat audioBufFormat2 = new AudioBufFormat(audioBufFormat.sampleFormat, audioBufFormat.sampleRate, audioBufFormat.channels);
                this.f107548o = audioBufFormat2;
                if (audioBufFormat.nativeModule != 0) {
                    audioBufFormat2.nativeModule = this.f107540g;
                }
                this.f107539f.onFormatChanged(audioBufFormat2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public void m114193a(int i11, AudioBufFrame audioBufFrame) {
        int i_read;
        if ((audioBufFrame.flags & 65536) != 0) {
            long j11 = audioBufFrame.format.nativeModule;
            if (j11 != 0) {
                _attachTo(this.f107540g, i11, j11, true);
            }
            long j12 = this.f107540g;
            if (j12 != 0) {
                _destroy(j12, i11);
            }
        }
        if ((audioBufFrame.flags & 4) != 0) {
            long j13 = this.f107540g;
            if (j13 != 0) {
                _destroy(j13, i11);
            }
        }
        ByteBuffer byteBuffer = audioBufFrame.buf;
        if (byteBuffer != null && audioBufFrame.format.nativeModule == 0) {
            long j14 = this.f107540g;
            if (j14 != 0) {
                _process(j14, i11, byteBuffer, byteBuffer.limit());
            }
        }
        if (i11 == this.f107541h) {
            ByteBuffer byteBuffer2 = audioBufFrame.buf;
            if (byteBuffer2 != null && audioBufFrame.format.nativeModule != 0 && (i_read = _read(this.f107540g, byteBuffer2, byteBuffer2.limit())) <= 0) {
                Log.e(f107534a, "readNative failed ret=" + i_read);
            }
            AudioBufFrame audioBufFrame2 = new AudioBufFrame(audioBufFrame);
            audioBufFrame2.format = this.f107548o;
            this.f107539f.onFrameAvailable(audioBufFrame2);
        }
    }
}
