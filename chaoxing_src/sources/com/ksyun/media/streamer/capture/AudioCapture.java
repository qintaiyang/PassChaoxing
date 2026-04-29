package com.ksyun.media.streamer.capture;

import android.content.Context;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.ksyun.media.streamer.capture.audio.C28330b;
import com.ksyun.media.streamer.capture.audio.C28331c;
import com.ksyun.media.streamer.capture.audio.InterfaceC28329a;
import com.ksyun.media.streamer.capture.audio.KSYAudioSLRecord;
import com.ksyun.media.streamer.filter.audio.C28371b;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.kit.OnAudioRawDataListener;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.audio.C28423a;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioCapture {
    public static final int AUDIO_CAPTURE_TYPE_AUDIORECORDER = 1;
    public static final int AUDIO_CAPTURE_TYPE_DUMMY = 3;
    public static final int AUDIO_CAPTURE_TYPE_OPENSLES = 2;
    public static final int AUDIO_ERROR_UNKNOWN = -2005;
    public static final int AUDIO_START_FAILED = -2003;
    public static final int STATE_IDLE = 0;
    public static final int STATE_INITIALIZED = 1;
    public static final int STATE_RECORDING = 2;

    /* renamed from: a */
    private static final String f106806a = "AudioCapture";

    /* renamed from: b */
    private static final boolean f106807b = false;

    /* renamed from: c */
    private int f106808c;

    /* renamed from: d */
    private int f106809d;

    /* renamed from: g */
    private Context f106812g;

    /* renamed from: h */
    private InterfaceC28329a f106813h;

    /* renamed from: i */
    private Thread f106814i;

    /* renamed from: l */
    private boolean f106817l;

    /* renamed from: m */
    private volatile boolean f106818m;

    /* renamed from: n */
    private OnAudioCaptureListener f106819n;

    /* renamed from: o */
    private OnAudioRawDataListener f106820o;

    /* renamed from: p */
    private short[] f106821p;

    /* renamed from: e */
    private int f106810e = 1;

    /* renamed from: f */
    private float f106811f = 1.0f;
    public SrcPin<AudioBufFrame> mSrcPin = new C28371b();

    /* renamed from: j */
    private Handler f106815j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    private int f106816k = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnAudioCaptureListener {
        void onError(int i11);

        void onStatusChanged(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.capture.AudioCapture$a */
    public class C28297a extends Thread {
        private C28297a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            int i11;
            int minBufferSize;
            Process.setThreadPriority(-19);
            try {
                int i12 = AudioCapture.this.f106810e;
                if (i12 == 2) {
                    int iM114522a = C28423a.m114522a(AudioCapture.this.f106812g, AudioCapture.this.f106808c);
                    int i13 = iM114522a;
                    while (i13 < (AudioCapture.this.f106808c * 20) / 1000) {
                        i13 += iM114522a;
                    }
                    AudioCapture.this.f106813h = new KSYAudioSLRecord(AudioCapture.this.f106808c, AudioCapture.this.f106809d, iM114522a);
                    i11 = iM114522a;
                    minBufferSize = i13;
                } else if (i12 != 3) {
                    minBufferSize = AudioRecord.getMinBufferSize(AudioCapture.this.f106808c, AudioCapture.this.f106809d == 1 ? 16 : 12, 2) / (AudioCapture.this.f106809d * 2);
                    AudioCapture audioCapture = AudioCapture.this;
                    audioCapture.f106813h = new C28331c(audioCapture.f106808c, AudioCapture.this.f106809d, minBufferSize);
                    i11 = minBufferSize;
                } else {
                    int i14 = (AudioCapture.this.f106808c * 10) / 1000;
                    AudioCapture audioCapture2 = AudioCapture.this;
                    audioCapture2.f106813h = new C28330b(audioCapture2.f106808c, AudioCapture.this.f106809d, i14);
                    i11 = i14;
                    minBufferSize = i14 * 2;
                }
                AudioCapture.this.m113755a(1);
                int i15 = minBufferSize * AudioCapture.this.f106809d * 2;
                Log.i(AudioCapture.f106806a, "atomSize:" + i11);
                Log.i(AudioCapture.f106806a, "readSize:" + i15);
                Log.i(AudioCapture.f106806a, "sampleRate:" + AudioCapture.this.f106808c);
                Log.i(AudioCapture.f106806a, "channels:" + AudioCapture.this.f106809d);
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i15);
                byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
                AudioBufFormat audioBufFormat = new AudioBufFormat(1, AudioCapture.this.f106808c, AudioCapture.this.f106809d);
                if (AudioCapture.this.f106808c == C28423a.m114521a(AudioCapture.this.f106812g)) {
                    audioBufFormat.nativeModule = AudioCapture.this.f106813h.mo113895d();
                }
                AudioCapture.this.mSrcPin.onFormatChanged(audioBufFormat);
                AudioCapture.this.f106813h.mo113892a(AudioCapture.this.f106817l);
                AudioCapture.this.f106813h.mo113891a(AudioCapture.this.f106811f);
                if (AudioCapture.this.f106813h.mo113889a() != 0) {
                    Log.e(AudioCapture.f106806a, "start recording failed!");
                    AudioCapture.this.m113759b(-2003);
                    AudioCapture.this.f106813h.mo113894c();
                    AudioCapture.this.m113755a(0);
                    return;
                }
                AudioCapture.this.m113755a(2);
                while (true) {
                    if (!AudioCapture.this.f106818m) {
                        int iMo113890a = AudioCapture.this.f106813h.mo113890a(byteBufferAllocateDirect, i15);
                        if (AudioCapture.this.f106818m) {
                            break;
                        }
                        if (iMo113890a > 0) {
                            long jNanoTime = ((System.nanoTime() / 1000) - (((iMo113890a / 2) / AudioCapture.this.f106809d) / AudioCapture.this.f106808c)) / 1000;
                            if (AudioCapture.this.f106820o != null) {
                                int iLimit = byteBufferAllocateDirect.limit() / 2;
                                if (AudioCapture.this.f106821p == null || AudioCapture.this.f106821p.length < iLimit) {
                                    AudioCapture.this.f106821p = new short[iLimit];
                                }
                                ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect.asShortBuffer();
                                shortBufferAsShortBuffer.get(AudioCapture.this.f106821p, 0, iLimit);
                                short[] sArrOnAudioRawData = AudioCapture.this.f106820o.OnAudioRawData(AudioCapture.this.f106821p, iLimit, AudioCapture.this.f106808c, AudioCapture.this.f106809d);
                                shortBufferAsShortBuffer.clear();
                                shortBufferAsShortBuffer.put(sArrOnAudioRawData, 0, iLimit);
                                shortBufferAsShortBuffer.rewind();
                            }
                            AudioCapture.this.mSrcPin.onFrameAvailable(new AudioBufFrame(audioBufFormat, byteBufferAllocateDirect, jNanoTime));
                        } else if (iMo113890a < 0) {
                            Log.e(AudioCapture.f106806a, "read error: " + iMo113890a);
                            AudioCapture.this.m113759b(-2005);
                            break;
                        }
                    } else {
                        break;
                    }
                }
                AudioBufFrame audioBufFrame = new AudioBufFrame(audioBufFormat, null, 0L);
                audioBufFrame.flags |= 65536;
                AudioCapture.this.mSrcPin.onFrameAvailable(audioBufFrame);
                AudioCapture.this.f106813h.mo113893b();
                AudioCapture.this.m113755a(1);
                InterfaceC28329a interfaceC28329a = AudioCapture.this.f106813h;
                AudioCapture.this.f106813h = null;
                interfaceC28329a.mo113894c();
                AudioCapture.this.m113755a(0);
            } catch (Exception e11) {
                e11.printStackTrace();
                AudioCapture.this.m113759b(-2003);
            }
        }
    }

    public int getChannels() {
        return this.f106809d;
    }

    public boolean getEnableLatencyTest() {
        return this.f106817l;
    }

    public int getSampleRate() {
        return this.f106808c;
    }

    public SrcPin<AudioBufFrame> getSrcPin() {
        return this.mSrcPin;
    }

    public float getVolume() {
        return this.f106811f;
    }

    public boolean isRecordingState() {
        return this.f106814i != null;
    }

    public void setAudioCaptureListener(OnAudioCaptureListener onAudioCaptureListener) {
        this.f106819n = onAudioCaptureListener;
    }

    public void setChannels(int i11) {
        this.f106809d = i11;
    }

    public void setEnableLatencyTest(boolean z11) {
        this.f106817l = z11;
        InterfaceC28329a interfaceC28329a = this.f106813h;
        if (interfaceC28329a != null) {
            interfaceC28329a.mo113892a(z11);
        }
    }

    @Deprecated
    public void setOnAudioRawDataListener(OnAudioRawDataListener onAudioRawDataListener) {
        this.f106820o = onAudioRawDataListener;
    }

    public void setSampleRate(int i11) {
        this.f106808c = i11;
    }

    public void setVolume(float f11) {
        this.f106811f = f11;
        InterfaceC28329a interfaceC28329a = this.f106813h;
        if (interfaceC28329a != null) {
            interfaceC28329a.mo113891a(f11);
        }
    }

    public void start() {
        if (this.f106814i == null) {
            Log.d(f106806a, "start");
            this.f106818m = false;
            C28297a c28297a = new C28297a();
            this.f106814i = c28297a;
            c28297a.start();
        }
    }

    public void stop() {
        if (this.f106814i != null) {
            Log.d(f106806a, "stop");
            this.f106818m = true;
            this.f106814i.interrupt();
            try {
                this.f106814i.join();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            } finally {
                this.f106814i = null;
            }
        }
    }

    public AudioCapture(Context context) {
        this.f106808c = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.f106809d = 1;
        this.f106812g = context;
        this.f106808c = C28423a.m114521a(context);
        this.f106809d = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m113759b(final int i11) {
        this.f106815j.post(new Runnable() { // from class: com.ksyun.media.streamer.capture.AudioCapture.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                StatsLogReport.getInstance().reportError(i11, 1);
                if (AudioCapture.this.f106819n != null) {
                    AudioCapture.this.f106819n.onError(i11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void release() {
        stop();
        this.f106821p = null;
        this.f106815j.removeCallbacksAndMessages(null);
        this.f106815j = null;
        this.mSrcPin.disconnect(true);
    }

    public void setAudioCaptureType(int i11) {
        if (isRecordingState() && this.f106810e != i11) {
            Log.d(f106806a, "switch audio capture type from " + this.f106810e + " to " + i11);
            stop();
            start();
        }
        this.f106810e = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113755a(int i11) {
        this.f106816k = i11;
        this.f106815j.post(new Runnable() { // from class: com.ksyun.media.streamer.capture.AudioCapture.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (AudioCapture.this.f106819n != null) {
                    AudioCapture.this.f106819n.onStatusChanged(AudioCapture.this.f106816k);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
