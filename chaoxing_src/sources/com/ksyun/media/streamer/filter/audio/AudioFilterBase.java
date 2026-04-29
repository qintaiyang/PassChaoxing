package com.ksyun.media.streamer.filter.audio;

import android.util.Log;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AudioFilterBase {

    /* renamed from: a */
    private static final String f107520a = "AudioFilterBase";

    /* renamed from: b */
    private SinkPin<AudioBufFrame> f107521b = new C28368a();

    /* renamed from: c */
    private SrcPin<AudioBufFrame> f107522c = new C28371b();

    /* renamed from: d */
    private AudioBufFormat f107523d;

    /* renamed from: e */
    private AudioBufFormat f107524e;

    /* renamed from: f */
    private ByteBuffer f107525f;

    /* renamed from: g */
    private long f107526g;

    /* renamed from: h */
    private long f107527h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.filter.audio.AudioFilterBase$a */
    public class C28368a extends SinkPin<AudioBufFrame> {
        private C28368a() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(AudioBufFrame audioBufFrame) {
            AudioBufFormat audioBufFormat;
            AudioBufFrame audioBufFrameDoFilter;
            if (audioBufFrame == null || (audioBufFormat = audioBufFrame.format) == null) {
                return;
            }
            if (audioBufFormat.nativeModule == 0 || AudioFilterBase.this.getNativeInstance() == 0) {
                ByteBuffer byteBuffer = audioBufFrame.buf;
                if (byteBuffer != null) {
                    if (!byteBuffer.isDirect()) {
                        Log.e(AudioFilterBase.f107520a, "input frame must use direct ByteBuffer");
                    }
                    audioBufFrameDoFilter = AudioFilterBase.this.doFilter(audioBufFrame);
                } else {
                    audioBufFrameDoFilter = audioBufFrame;
                }
            } else {
                if (audioBufFrame.buf != null) {
                    AudioBufFormat audioBufFormat2 = audioBufFrame.format;
                    AudioFilterBase.this.f107526g += audioBufFrame.buf.limit();
                    int i11 = (int) (((((AudioFilterBase.this.f107526g / (audioBufFormat2.channels * 2)) * AudioFilterBase.this.f107524e.sampleRate) / audioBufFormat2.sampleRate) * (AudioFilterBase.this.f107524e.channels * 2)) - AudioFilterBase.this.f107527h);
                    AudioFilterBase.this.f107527h += i11;
                    ByteBuffer byteBuffer2 = audioBufFrame.buf;
                    if (byteBuffer2.capacity() < i11) {
                        if (AudioFilterBase.this.f107525f == null || AudioFilterBase.this.f107525f.capacity() < i11) {
                            AudioFilterBase.this.f107525f = ByteBuffer.allocateDirect(i11);
                            AudioFilterBase.this.f107525f.order(ByteOrder.nativeOrder());
                        }
                        byteBuffer2 = AudioFilterBase.this.f107525f;
                    }
                    int i12 = AudioFilterBase.this.readNative(byteBuffer2, i11);
                    if (i12 <= 0) {
                        Log.e(AudioFilterBase.f107520a, AudioFilterBase.this.getClass().getSimpleName() + " readNative failed ret=" + i12);
                    }
                    audioBufFrameDoFilter = new AudioBufFrame(audioBufFrame);
                    audioBufFrameDoFilter.format = AudioFilterBase.this.f107524e;
                    audioBufFrameDoFilter.buf = byteBuffer2;
                } else {
                    audioBufFrameDoFilter = audioBufFrame;
                }
                if ((audioBufFrame.flags & 65536) != 0) {
                    AudioFilterBase.this.attachTo(0, audioBufFrame.format.nativeModule, true);
                }
            }
            if (audioBufFrameDoFilter == null) {
                return;
            }
            if (audioBufFrameDoFilter == audioBufFrame) {
                audioBufFrameDoFilter = new AudioBufFrame(audioBufFrame);
                audioBufFrameDoFilter.format = AudioFilterBase.this.f107524e;
            }
            AudioFilterBase.this.f107522c.onFrameAvailable(audioBufFrameDoFilter);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onDisconnect(boolean z11) {
            if (z11) {
                AudioFilterBase.this.release();
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            if (obj == null) {
                return;
            }
            AudioFilterBase.this.f107523d = (AudioBufFormat) obj;
            Log.d(AudioFilterBase.f107520a, "doFormatChanged nativeModule=" + AudioFilterBase.this.f107523d.nativeModule);
            if (AudioFilterBase.this.f107523d.nativeModule == 0 || AudioFilterBase.this.getNativeInstance() == 0) {
                AudioFilterBase audioFilterBase = AudioFilterBase.this;
                audioFilterBase.f107524e = audioFilterBase.doFormatChanged(audioFilterBase.f107523d);
                if (AudioFilterBase.this.f107524e == null) {
                    return;
                }
                if (AudioFilterBase.this.f107524e == AudioFilterBase.this.f107523d) {
                    AudioFilterBase audioFilterBase2 = AudioFilterBase.this;
                    audioFilterBase2.f107524e = new AudioBufFormat(audioFilterBase2.f107523d);
                    AudioFilterBase.this.f107524e.nativeModule = 0L;
                }
            } else {
                AudioFilterBase audioFilterBase3 = AudioFilterBase.this;
                audioFilterBase3.attachTo(0, audioFilterBase3.f107523d.nativeModule, false);
                AudioBufFormat outFormat = AudioFilterBase.this.getOutFormat();
                if (outFormat == null) {
                    AudioFilterBase audioFilterBase4 = AudioFilterBase.this;
                    audioFilterBase4.f107524e = new AudioBufFormat(audioFilterBase4.f107523d);
                } else {
                    AudioFilterBase.this.f107524e = new AudioBufFormat(outFormat);
                }
                AudioFilterBase.this.f107524e.nativeModule = AudioFilterBase.this.getNativeInstance();
                AudioFilterBase.this.f107526g = 0L;
                AudioFilterBase.this.f107527h = 0L;
            }
            AudioFilterBase.this.f107522c.onFormatChanged(AudioFilterBase.this.f107524e);
        }
    }

    public abstract AudioBufFrame doFilter(AudioBufFrame audioBufFrame);

    public abstract AudioBufFormat doFormatChanged(AudioBufFormat audioBufFormat);

    public AudioBufFormat getOutFormat() {
        return null;
    }

    public int readNative(ByteBuffer byteBuffer, int i11) {
        return 0;
    }

    public long getNativeInstance() {
        return 0L;
    }

    public SinkPin<AudioBufFrame> getSinkPin() {
        return this.f107521b;
    }

    public SrcPin<AudioBufFrame> getSrcPin() {
        return this.f107522c;
    }

    public void release() {
        this.f107522c.disconnect(true);
        doRelease();
    }

    public void doRelease() {
    }

    public void attachTo(int i11, long j11, boolean z11) {
    }
}
