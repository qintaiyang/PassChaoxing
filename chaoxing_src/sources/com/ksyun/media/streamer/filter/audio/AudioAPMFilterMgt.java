package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.PinAdapter;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioAPMFilterMgt {
    public static final int AUDIO_NS_LEVEL_0 = 0;
    public static final int AUDIO_NS_LEVEL_1 = 1;
    public static final int AUDIO_NS_LEVEL_2 = 2;
    public static final int AUDIO_NS_LEVEL_3 = 3;

    /* renamed from: a */
    private static final String f107505a = "AudioAPMFilterMgt";

    /* renamed from: b */
    private static final int f107506b = 8000;

    /* renamed from: c */
    private static final int f107507c = 16000;

    /* renamed from: d */
    private static final int f107508d = 32000;

    /* renamed from: e */
    private static final int f107509e = 44100;

    /* renamed from: f */
    private static final int f107510f = 48000;

    /* renamed from: k */
    private APMFilter f107515k;

    /* renamed from: l */
    private AudioBufFormat f107516l;

    /* renamed from: m */
    private boolean f107517m = false;

    /* renamed from: n */
    private int f107518n = 1;

    /* renamed from: g */
    private SinkPin<AudioBufFrame> f107511g = new C28366a();

    /* renamed from: h */
    private SrcPin<AudioBufFrame> f107512h = new C28371b();

    /* renamed from: i */
    private PinAdapter<AudioBufFrame> f107513i = new C28370a();

    /* renamed from: j */
    private AudioResampleFilter f107514j = new AudioResampleFilter();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.filter.audio.AudioAPMFilterMgt$a */
    public class C28366a extends SinkPin<AudioBufFrame> {
        private C28366a() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(AudioBufFrame audioBufFrame) {
            AudioAPMFilterMgt.this.f107512h.onFrameAvailable(audioBufFrame);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onDisconnect(boolean z11) {
            if (z11) {
                AudioAPMFilterMgt.this.release();
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            if (obj == null) {
                return;
            }
            AudioBufFormat audioBufFormat = (AudioBufFormat) obj;
            int i11 = audioBufFormat.sampleRate;
            if (i11 == 8000 || i11 == 16000 || i11 == 32000 || i11 == 48000) {
                AudioAPMFilterMgt.this.f107516l = new AudioBufFormat(1, i11, audioBufFormat.channels);
            } else {
                AudioAPMFilterMgt.this.f107516l = new AudioBufFormat(1, 48000, audioBufFormat.channels);
            }
            AudioAPMFilterMgt.this.f107514j.setOutFormat(AudioAPMFilterMgt.this.f107516l);
            AudioAPMFilterMgt.this.f107512h.onFormatChanged(obj);
        }
    }

    /* renamed from: a */
    public void m114176a() {
    }

    public boolean getNSState() {
        return this.f107517m;
    }

    public SinkPin<AudioBufFrame> getSinkPin() {
        return this.f107511g;
    }

    public SrcPin<AudioBufFrame> getSrcPin() {
        return this.f107513i.mSrcPin;
    }

    public void release() {
        this.f107512h.disconnect(true);
        m114176a();
    }

    public void setAudioNSLevel(int i11) {
        this.f107518n = i11;
        this.f107515k.setNsLevel(i11);
    }

    public void setEnableAudioNS(boolean z11) {
        if (this.f107517m == z11) {
            return;
        }
        this.f107517m = z11;
        this.f107515k.enableNs(z11);
    }

    public AudioAPMFilterMgt() {
        APMFilter aPMFilter = new APMFilter();
        this.f107515k = aPMFilter;
        aPMFilter.enableNs(this.f107517m);
        this.f107515k.setNsLevel(this.f107518n);
        this.f107512h.connect(this.f107514j.getSinkPin());
        this.f107514j.getSrcPin().connect(this.f107515k.getSinkPin());
        this.f107515k.getSrcPin().connect(this.f107513i.mSinkPin);
    }
}
