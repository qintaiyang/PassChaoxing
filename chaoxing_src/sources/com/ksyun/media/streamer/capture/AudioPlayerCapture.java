package com.ksyun.media.streamer.capture;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.util.Log;
import com.ksyun.media.player.IMediaPlayer;
import com.ksyun.media.player.KSYMediaPlayer;
import com.ksyun.media.player.p329d.C28264d;
import com.ksyun.media.streamer.filter.audio.AudioFilterMgt;
import com.ksyun.media.streamer.filter.audio.AudioSLPlayer;
import com.ksyun.media.streamer.filter.audio.AudioSpeedFilter;
import com.ksyun.media.streamer.filter.audio.C28371b;
import com.ksyun.media.streamer.filter.audio.C28372c;
import com.ksyun.media.streamer.filter.audio.InterfaceC28373d;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.audio.C28423a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioPlayerCapture {
    public static final int AUDIO_PLAYER_TYPE_AUDIOTRACK = 0;
    public static final int AUDIO_PLAYER_TYPE_OPENSLES = 1;

    /* renamed from: a */
    private static final String f106826a = "AudioPlayerCapture";

    /* renamed from: b */
    private static final boolean f106827b = true;

    /* renamed from: c */
    private static final String f106828c = "assets://";

    /* renamed from: e */
    private AudioSpeedFilter f106833e;

    /* renamed from: f */
    private Context f106834f;

    /* renamed from: g */
    private KSYMediaPlayer f106835g;

    /* renamed from: h */
    private InterfaceC28373d f106836h;

    /* renamed from: i */
    private AudioBufFormat f106837i;

    /* renamed from: j */
    private ByteBuffer f106838j;

    /* renamed from: l */
    private boolean f106840l;

    /* renamed from: o */
    private boolean f106843o;

    /* renamed from: t */
    private PlayRanges f106848t;

    /* renamed from: u */
    private String f106849u;

    /* renamed from: v */
    private boolean f106850v;

    /* renamed from: w */
    private IMediaPlayer.OnPreparedListener f106851w;

    /* renamed from: x */
    private IMediaPlayer.OnCompletionListener f106852x;

    /* renamed from: y */
    private IMediaPlayer.OnErrorListener f106853y;

    /* renamed from: k */
    private int f106839k = 0;

    /* renamed from: m */
    private boolean f106841m = false;

    /* renamed from: n */
    private float f106842n = 1.0f;

    /* renamed from: p */
    private long f106844p = 0;

    /* renamed from: q */
    private float f106845q = 1.0f;

    /* renamed from: r */
    private long f106846r = 0;

    /* renamed from: s */
    private long f106847s = 0;

    /* renamed from: z */
    private IMediaPlayer.OnPreparedListener f106854z = new IMediaPlayer.OnPreparedListener() { // from class: com.ksyun.media.streamer.capture.AudioPlayerCapture.3
        @Override // com.ksyun.media.player.IMediaPlayer.OnPreparedListener
        public void onPrepared(IMediaPlayer iMediaPlayer) throws IllegalStateException {
            Log.d(AudioPlayerCapture.f106826a, C28264d.f106601aq);
            if (AudioPlayerCapture.this.f106851w != null) {
                AudioPlayerCapture.this.f106851w.onPrepared(iMediaPlayer);
            }
            AudioPlayerCapture.this.f106844p = iMediaPlayer.getDuration();
            AudioPlayerCapture.this.f106837i = null;
            AudioPlayerCapture.this.f106838j.clear();
            iMediaPlayer.start();
        }
    };

    /* renamed from: A */
    private IMediaPlayer.OnCompletionListener f106829A = new IMediaPlayer.OnCompletionListener() { // from class: com.ksyun.media.streamer.capture.AudioPlayerCapture.4
        @Override // com.ksyun.media.player.IMediaPlayer.OnCompletionListener
        public void onCompletion(IMediaPlayer iMediaPlayer) {
            Log.d(AudioPlayerCapture.f106826a, "onCompletion");
            if (!AudioPlayerCapture.this.f106850v) {
                AudioPlayerCapture.this.m113776a();
            }
            if (AudioPlayerCapture.this.f106852x != null) {
                AudioPlayerCapture.this.f106852x.onCompletion(iMediaPlayer);
            }
        }
    };

    /* renamed from: B */
    private IMediaPlayer.OnErrorListener f106830B = new IMediaPlayer.OnErrorListener() { // from class: com.ksyun.media.streamer.capture.AudioPlayerCapture.5
        @Override // com.ksyun.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer iMediaPlayer, int i11, int i12) {
            Log.d(AudioPlayerCapture.f106826a, "onError:" + i11 + "/" + i12);
            return AudioPlayerCapture.this.f106853y != null && AudioPlayerCapture.this.f106853y.onError(iMediaPlayer, i11, i12);
        }
    };

    /* renamed from: C */
    private KSYMediaPlayer.OnAudioPCMListener f106831C = new KSYMediaPlayer.OnAudioPCMListener() { // from class: com.ksyun.media.streamer.capture.AudioPlayerCapture.6
        @Override // com.ksyun.media.player.KSYMediaPlayer.OnAudioPCMListener
        public void onAudioPCMAvailable(IMediaPlayer iMediaPlayer, ByteBuffer byteBuffer, long j11, int i11, int i12, int i13) {
            if (byteBuffer == null) {
                return;
            }
            if (AudioPlayerCapture.this.f106840l) {
                AudioPlayerCapture.this.f106840l = false;
                if ((AudioPlayerCapture.this.f106839k == 1 && (AudioPlayerCapture.this.f106836h instanceof C28372c)) || (AudioPlayerCapture.this.f106839k == 0 && (AudioPlayerCapture.this.f106836h instanceof AudioSLPlayer))) {
                    if (AudioPlayerCapture.this.f106837i != null) {
                        AudioBufFrame audioBufFrame = new AudioBufFrame(AudioPlayerCapture.this.f106837i, null, 0L);
                        audioBufFrame.flags |= 65536;
                        AudioPlayerCapture.this.mSrcPin.onFrameAvailable(audioBufFrame);
                    }
                    InterfaceC28373d interfaceC28373d = AudioPlayerCapture.this.f106836h;
                    AudioPlayerCapture.this.f106836h = null;
                    interfaceC28373d.mo114219c();
                    interfaceC28373d.mo114222f();
                    if (AudioPlayerCapture.this.f106839k == 1) {
                        AudioPlayerCapture.this.f106836h = new AudioSLPlayer();
                    } else {
                        AudioPlayerCapture.this.f106836h = new C28372c();
                    }
                    AudioPlayerCapture.this.f106836h.mo114218b(AudioPlayerCapture.this.f106841m);
                    AudioPlayerCapture.this.f106837i = null;
                    AudioPlayerCapture.this.f106838j.clear();
                }
            }
            if (AudioPlayerCapture.this.f106837i == null) {
                AudioPlayerCapture.this.f106836h.mo114210a(i12, i11, C28423a.m114522a(AudioPlayerCapture.this.f106834f, i12), 40);
                AudioPlayerCapture.this.f106836h.mo114217b();
                AudioPlayerCapture.this.f106837i = new AudioBufFormat(i13, i12, i11);
                AudioPlayerCapture.this.f106832d.getSinkPin().onFormatChanged(AudioPlayerCapture.this.f106837i);
            }
            int iPosition = AudioPlayerCapture.this.f106838j.position() + byteBuffer.limit();
            if (AudioPlayerCapture.this.f106838j.capacity() < iPosition) {
                Log.d(AudioPlayerCapture.f106826a, "expand buffer to " + iPosition + " bytes");
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iPosition);
                byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
                byteBufferAllocateDirect.put(AudioPlayerCapture.this.f106838j);
                AudioPlayerCapture.this.f106838j = byteBufferAllocateDirect;
            }
            AudioPlayerCapture.this.f106838j.put(byteBuffer);
            if (AudioPlayerCapture.this.f106838j.position() >= i11 * 2048) {
                AudioPlayerCapture.this.f106838j.flip();
                AudioPlayerCapture.this.f106832d.getSinkPin().onFrameAvailable(new AudioBufFrame(AudioPlayerCapture.this.f106837i, AudioPlayerCapture.this.f106838j, j11));
                AudioPlayerCapture.this.f106838j.clear();
            }
        }
    };
    public SrcPin<AudioBufFrame> mSrcPin = new C28371b();

    /* renamed from: d */
    private AudioFilterMgt f106832d = new AudioFilterMgt();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PlayRanges {
        public long endTime;
        public long startTime;

        public PlayRanges() {
        }
    }

    public AudioFilterMgt getAudioFilterMgt() {
        return this.f106832d;
    }

    public long getFileDuration() {
        return this.f106844p;
    }

    public KSYMediaPlayer getMediaPlayer() {
        if (this.f106835g == null) {
            this.f106835g = new KSYMediaPlayer.Builder(this.f106834f).build();
            if (this.f106839k == 1) {
                this.f106836h = new AudioSLPlayer();
            } else {
                this.f106836h = new C28372c();
            }
            this.f106835g.setOnErrorListener(this.f106830B);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(8192);
            this.f106838j = byteBufferAllocateDirect;
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        }
        return this.f106835g;
    }

    public PlayRanges getPlayableRanges() {
        return this.f106848t;
    }

    public SrcPin<AudioBufFrame> getSrcPin() {
        return this.mSrcPin;
    }

    public float getVolume() {
        return this.f106842n;
    }

    public void pause() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106835g;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.pause();
            this.f106836h.mo114220d();
        }
    }

    public void restart() throws IllegalStateException, IOException {
        KSYMediaPlayer kSYMediaPlayer = this.f106835g;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.stop();
            this.f106835g.reset();
            this.f106835g.setOnPreparedListener(this.f106854z);
            this.f106835g.setOnCompletionListener(this.f106829A);
            this.f106835g.setOnAudioPCMAvailableListener(this.f106831C);
            this.f106835g.setLooping(this.f106850v);
            this.f106835g.shouldAutoPlay(false);
            this.f106835g.enableFastPlayMode(true);
            long j11 = this.f106846r;
            if (j11 >= 0) {
                long j12 = this.f106847s;
                if (j12 > j11) {
                    this.f106835g.setPlayableRanges(j11, j12);
                }
            }
            m113777a(this.f106849u);
            KSYMediaPlayer kSYMediaPlayer2 = this.f106835g;
            float f11 = this.f106842n;
            kSYMediaPlayer2.setVolume(f11, f11);
            this.f106836h.mo114218b(this.f106841m);
        }
    }

    public void resume() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106835g;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.start();
            this.f106836h.mo114221e();
        }
    }

    public void setAudioPlayerType(int i11) {
        this.f106840l = this.f106839k != i11;
        this.f106839k = i11;
    }

    public void setEnableFastPlay(boolean z11) {
        this.f106843o = z11;
    }

    public void setMute(boolean z11) {
        InterfaceC28373d interfaceC28373d = this.f106836h;
        if (interfaceC28373d != null) {
            interfaceC28373d.mo114218b(z11);
        }
        this.f106841m = z11;
    }

    public void setOnCompletionListener(IMediaPlayer.OnCompletionListener onCompletionListener) {
        this.f106852x = onCompletionListener;
    }

    public void setOnErrorListener(IMediaPlayer.OnErrorListener onErrorListener) {
        this.f106853y = onErrorListener;
    }

    public void setOnPreparedListener(IMediaPlayer.OnPreparedListener onPreparedListener) {
        this.f106851w = onPreparedListener;
    }

    public void setPlayableRanges(long j11, long j12) {
        this.f106846r = j11;
        this.f106847s = j12;
        if (this.f106848t == null) {
            this.f106848t = new PlayRanges();
        }
        PlayRanges playRanges = this.f106848t;
        playRanges.startTime = this.f106846r;
        playRanges.endTime = this.f106847s;
    }

    public void setSpeed(float f11) {
        this.f106845q = f11;
        this.f106833e.setSpeed(f11);
        if (this.f106845q == 1.0f) {
            this.f106832d.getSrcPin().disconnect(this.f106833e.getSinkPin(), false);
            return;
        }
        AudioBufFormat audioBufFormat = this.f106837i;
        if (audioBufFormat != null) {
            this.f106833e.config(audioBufFormat);
        }
        this.f106832d.getSrcPin().connect(this.f106833e.getSinkPin());
    }

    public void setVolume(float f11) {
        this.f106842n = f11;
        KSYMediaPlayer kSYMediaPlayer = this.f106835g;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setVolume(f11, f11);
        }
    }

    public void stop() throws IllegalStateException {
        if (this.f106835g != null) {
            Log.d(f106826a, "stop");
            this.f106835g.setOnAudioPCMAvailableListener(null);
            this.f106835g.stop();
            this.f106836h.mo114219c();
            m113776a();
        }
    }

    public AudioPlayerCapture(Context context) {
        this.f106834f = context;
        SinkPin<AudioBufFrame> sinkPin = new SinkPin<AudioBufFrame>() { // from class: com.ksyun.media.streamer.capture.AudioPlayerCapture.1

            /* renamed from: a */
            AudioBufFormat f106855a = null;

            @Override // com.ksyun.media.streamer.framework.SinkPin
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onFrameAvailable(AudioBufFrame audioBufFrame) {
                ByteBuffer byteBuffer = audioBufFrame.buf;
                if (byteBuffer == null || byteBuffer.limit() <= 0) {
                    return;
                }
                if (!AudioPlayerCapture.this.f106843o && AudioPlayerCapture.this.f106845q == 1.0f) {
                    AudioPlayerCapture.this.f106836h.mo114211a(audioBufFrame.buf);
                }
                AudioBufFrame audioBufFrame2 = new AudioBufFrame(audioBufFrame);
                audioBufFrame2.format = this.f106855a;
                AudioPlayerCapture.this.mSrcPin.onFrameAvailable(audioBufFrame2);
            }

            @Override // com.ksyun.media.streamer.framework.SinkPin
            public void onFormatChanged(Object obj) {
                AudioBufFormat audioBufFormat = new AudioBufFormat((AudioBufFormat) obj);
                this.f106855a = audioBufFormat;
                audioBufFormat.nativeModule = AudioPlayerCapture.this.f106836h.mo114214a();
                AudioPlayerCapture.this.mSrcPin.onFormatChanged(this.f106855a);
            }
        };
        SinkPin<AudioBufFrame> sinkPin2 = new SinkPin<AudioBufFrame>() { // from class: com.ksyun.media.streamer.capture.AudioPlayerCapture.2
            @Override // com.ksyun.media.streamer.framework.SinkPin
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onFrameAvailable(AudioBufFrame audioBufFrame) {
                ByteBuffer byteBuffer = audioBufFrame.buf;
                if (byteBuffer == null || byteBuffer.limit() <= 0 || AudioPlayerCapture.this.f106843o || AudioPlayerCapture.this.f106845q == 1.0f) {
                    return;
                }
                AudioPlayerCapture.this.f106836h.mo114211a(audioBufFrame.buf);
            }

            @Override // com.ksyun.media.streamer.framework.SinkPin
            public void onFormatChanged(Object obj) {
            }
        };
        AudioSpeedFilter audioSpeedFilter = new AudioSpeedFilter();
        this.f106833e = audioSpeedFilter;
        audioSpeedFilter.getSrcPin().connect(sinkPin2);
        this.f106832d.getSrcPin().connect(sinkPin);
    }

    public void release() throws IllegalStateException {
        stop();
        this.mSrcPin.disconnect(true);
        KSYMediaPlayer kSYMediaPlayer = this.f106835g;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.release();
            this.f106835g = null;
        }
        InterfaceC28373d interfaceC28373d = this.f106836h;
        if (interfaceC28373d != null) {
            interfaceC28373d.mo114222f();
            this.f106836h = null;
        }
        this.f106838j = null;
        this.f106833e.release();
    }

    public void start(String str, boolean z11) throws IOException {
        getMediaPlayer();
        this.f106835g.reset();
        this.f106835g.setOnPreparedListener(this.f106854z);
        this.f106835g.setOnCompletionListener(this.f106829A);
        this.f106835g.setOnAudioPCMAvailableListener(this.f106831C);
        this.f106850v = z11;
        this.f106835g.setLooping(z11);
        this.f106835g.shouldAutoPlay(false);
        this.f106835g.enableFastPlayMode(true);
        this.f106849u = str;
        long j11 = this.f106846r;
        if (j11 >= 0) {
            long j12 = this.f106847s;
            if (j12 > j11) {
                this.f106835g.setPlayableRanges(j11, j12);
            }
        }
        m113777a(this.f106849u);
        KSYMediaPlayer kSYMediaPlayer = this.f106835g;
        float f11 = this.f106842n;
        kSYMediaPlayer.setVolume(f11, f11);
        this.f106836h.mo114218b(this.f106841m);
        StatsLogReport.getInstance().updateFunctionPoint(StatsConstant.FUNCTION_BGM);
    }

    /* renamed from: a */
    private void m113777a(String str) throws IOException {
        try {
            if (str.startsWith(f106828c) && this.f106834f != null) {
                AssetFileDescriptor assetFileDescriptorOpenFd = this.f106834f.getAssets().openFd(str.substring(9));
                this.f106835g.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            } else {
                this.f106835g.setDataSource(str);
            }
            this.f106835g.prepareAsync();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113776a() {
        Log.d(f106826a, "sendEos");
        AudioBufFormat audioBufFormat = this.f106837i;
        if (audioBufFormat != null) {
            AudioBufFrame audioBufFrame = new AudioBufFrame(audioBufFormat, null, 0L);
            audioBufFrame.flags |= 65540;
            this.mSrcPin.onFrameAvailable(audioBufFrame);
        }
    }
}
