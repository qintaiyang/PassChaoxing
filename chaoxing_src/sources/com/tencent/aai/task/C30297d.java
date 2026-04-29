package com.tencent.aai.task;

import android.os.Process;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.aai.audio.data.PcmAudioDataSource;
import com.tencent.aai.exception.ClientException;
import com.tencent.aai.exception.ClientExceptionType;
import com.tencent.aai.log.AAILogger;
import com.tencent.aai.task.listener.AudioRecognizeBufferListener;
import com.tencent.aai.task.listener.AudioRecognizerListener;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.aai.task.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30297d {

    /* renamed from: o */
    public static final String f115308o = "com.tencent.aai.task.d";

    /* renamed from: a */
    public final DecimalFormatSymbols f115309a;

    /* renamed from: b */
    public final DecimalFormat f115310b;

    /* renamed from: c */
    public volatile boolean f115311c;

    /* renamed from: d */
    public int f115312d;

    /* renamed from: e */
    public int f115313e;

    /* renamed from: f */
    public long f115314f;

    /* renamed from: g */
    public boolean f115315g;

    /* renamed from: h */
    public boolean f115316h;

    /* renamed from: i */
    public int f115317i;

    /* renamed from: j */
    public AudioRecognizeBufferListener f115318j;

    /* renamed from: k */
    public c f115319k;

    /* renamed from: l */
    public PcmAudioDataSource f115320l;

    /* renamed from: m */
    public AudioRecognizerListener f115321m;

    /* renamed from: n */
    public boolean f115322n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.d$b */
    public static class b {

        /* renamed from: a */
        public int f115323a = 5000;

        /* renamed from: b */
        public int f115324b = 40;

        /* renamed from: c */
        public boolean f115325c = true;

        /* renamed from: d */
        public boolean f115326d = true;

        /* renamed from: e */
        public int f115327e = 16000;

        /* renamed from: f */
        public int f115328f = 40;

        /* renamed from: g */
        public PcmAudioDataSource f115329g;

        /* renamed from: a */
        public b m122705a(int i11) {
            this.f115323a = i11;
            return this;
        }

        /* renamed from: b */
        public b m122709b(int i11) {
            this.f115324b = i11;
            return this;
        }

        /* renamed from: a */
        public C30297d m122708a() {
            return new C30297d(this.f115323a, this.f115324b, this.f115325c, this.f115327e, this.f115328f, this.f115329g, this.f115326d);
        }

        /* renamed from: b */
        public b m122710b(boolean z11) {
            this.f115325c = z11;
            return this;
        }

        /* renamed from: c */
        public b m122711c(int i11) {
            this.f115328f = i11;
            return this;
        }

        /* renamed from: a */
        public b m122706a(PcmAudioDataSource pcmAudioDataSource) {
            this.f115329g = pcmAudioDataSource;
            return this;
        }

        /* renamed from: a */
        public b m122707a(boolean z11) {
            this.f115326d = z11;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.aai.task.d$c */
    public class c implements Runnable {

        /* renamed from: a */
        public volatile boolean f115330a;

        /* renamed from: b */
        public final /* synthetic */ C30297d f115331b;
        public transient NBSRunnableInspect nbsHandler;

        public c(C30297d c30297d) {
            this.nbsHandler = new NBSRunnableInspect();
            this.f115331b = c30297d;
            this.f115330a = false;
        }

        /* renamed from: a */
        public final float m122712a(short[] sArr, int i11) {
            if (sArr != null && i11 > 0 && i11 <= sArr.length) {
                long j11 = 0;
                for (short s11 : sArr) {
                    j11 += s11 * s11;
                }
                double dLog10 = Math.log10(j11 / i11) * 10.0d;
                if (dLog10 < 0.0d) {
                    return 0.0f;
                }
                String str = this.f115331b.f115310b.format(dLog10);
                try {
                    return Float.parseFloat(str);
                } catch (NumberFormatException e11) {
                    AAILogger.m122612e(C30297d.f115308o, "formatted value is " + str + ",parse float exception: " + Log.getStackTraceString(e11));
                }
            }
            return 0.0f;
        }

        /* renamed from: b */
        public final int m122717b(short[] sArr, int i11) {
            if (i11 <= 0 || i11 > sArr.length) {
                return 0;
            }
            long j11 = 0;
            for (int i12 = 0; i12 < i11; i12++) {
                short s11 = sArr[i12];
                j11 += s11 * s11;
            }
            double dLog10 = Math.log10(j11 / i11) * 10.0d;
            return (int) (dLog10 <= 40.0d ? 0.0d : dLog10 - 40.0d);
        }

        /* renamed from: c */
        public final void m122719c(short[] sArr, int i11) {
            if (this.f115331b.f115321m != null) {
                this.f115331b.f115321m.audioDatas(sArr, i11);
            }
        }

        /* renamed from: d */
        public void m122721d() {
            this.f115330a = true;
            AAILogger.m122613i(C30297d.f115308o, "AaiAudioRecord runnable is ready to stop.");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(C30297d c30297d, a aVar) {
            this(c30297d);
            this.nbsHandler = new NBSRunnableInspect();
        }

        /* renamed from: a */
        public final void m122716a(ClientException clientException) {
            AAILogger.m122611d(C30297d.f115308o, "handle on error.");
            if (this.f115331b.f115321m != null) {
                this.f115331b.f115321m.onError(clientException);
            }
        }

        /* renamed from: b */
        public final void m122718b() {
            AAILogger.m122613i(C30297d.f115308o, "handle on recording");
            if (this.f115331b.f115321m != null) {
                this.f115331b.f115321m.onStart();
            }
        }

        /* renamed from: c */
        public boolean m122720c() {
            try {
                this.f115331b.f115320l.start();
                m122718b();
                AAILogger.m122613i(C30297d.f115308o, "AudioRecord start success.");
                return true;
            } catch (ClientException e11) {
                m122716a(new ClientException(e11.getCode(), e11.getMessage()));
                AAILogger.m122612e(C30297d.f115308o, "AudioRecord start failed." + Log.getStackTraceString(e11));
                return false;
            } catch (Exception e12) {
                AAILogger.m122612e(C30297d.f115308o, "AudioRecord start failed.->" + Log.getStackTraceString(e12));
                return false;
            }
        }

        /* renamed from: a */
        public final void m122713a() {
            AAILogger.m122613i(C30297d.f115308o, "handle on finish.");
            if (this.f115331b.f115321m != null) {
                this.f115331b.f115321m.onFinish();
            }
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException, SecurityException, IllegalArgumentException {
            String str;
            String str2;
            short s11;
            NBSRunnableInstrumentation.preRunMethod(this);
            Process.setThreadPriority(-19);
            int i11 = this.f115331b.f115317i;
            short[] sArr = new short[i11];
            if (!m122720c()) {
                str = C30297d.f115308o;
                str2 = "audio record thread init or start failed..";
            } else {
                int i12 = this.f115331b.f115317i;
                short[] sArr2 = new short[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    if (i13 % 2 == 0) {
                        s11 = 5;
                    } else {
                        s11 = -5;
                    }
                    sArr2[i13] = s11;
                }
                int iMax = Math.max(this.f115331b.f115312d - this.f115331b.f115317i, 0);
                while (!this.f115330a) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i14 = this.f115331b.f115320l.read(sArr, i11);
                    long jCurrentTimeMillis2 = this.f115331b.f115314f - (System.currentTimeMillis() - jCurrentTimeMillis);
                    if (jCurrentTimeMillis2 > 0 && jCurrentTimeMillis2 <= this.f115331b.f115314f) {
                        try {
                            Thread.sleep(jCurrentTimeMillis2);
                        } catch (InterruptedException e11) {
                            AAILogger.m122613i(C30297d.f115308o, "unexpected error:" + Log.getStackTraceString(e11));
                        }
                    }
                    AAILogger.m122613i(C30297d.f115308o, "pcmAudioDataSource read Length = " + i14);
                    if (this.f115331b.f115322n) {
                        m122719c(Arrays.copyOf(sArr, i11), i14);
                    }
                    if (i14 <= -1) {
                        this.f115330a = true;
                    } else if (i14 == 0) {
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException e12) {
                            AAILogger.m122613i(C30297d.f115308o, "unexpected error:" + Log.getStackTraceString(e12));
                        }
                    } else {
                        AAILogger.m122611d(C30297d.f115308o, "read audio data size = " + i14);
                        AAILogger.m122611d(C30297d.f115308o, "volumeCallbackControl = " + iMax + "minVolumeCallbackTimeInShort = " + this.f115331b.f115312d);
                        iMax += i14;
                        if (iMax >= this.f115331b.f115312d) {
                            m122715a(m122717b(sArr, i14));
                            m122714a(m122712a(sArr, i14));
                            iMax -= this.f115331b.f115312d;
                        }
                        if (!this.f115330a && this.f115331b.f115318j != null) {
                            this.f115331b.f115318j.onSliceComplete(new AudioPcmData(Arrays.copyOf(sArr, i14)));
                        }
                    }
                }
                try {
                    this.f115331b.f115320l.stop();
                } catch (IllegalStateException e13) {
                    AAILogger.m122612e(C30297d.f115308o, "AudioRecord stop failed." + Log.getStackTraceString(e13));
                }
                m122713a();
                str = C30297d.f115308o;
                str2 = "AaiAudioRecord runnable is finished.";
            }
            AAILogger.m122613i(str, str2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: a */
        public final void m122714a(float f11) {
            if (this.f115331b.f115321m == null || f11 == 0.0f) {
                return;
            }
            this.f115331b.f115321m.onVoiceDb(f11);
        }

        /* renamed from: a */
        public final void m122715a(int i11) {
            AAILogger.m122611d(C30297d.f115308o, "on volume callback..");
            if (this.f115331b.f115321m != null) {
                this.f115331b.f115321m.onVolume(i11);
            }
        }
    }

    /* renamed from: b */
    public int m122700b() {
        return this.f115313e;
    }

    /* renamed from: c */
    public boolean m122701c() {
        return this.f115315g;
    }

    /* renamed from: d */
    public boolean m122702d() {
        return this.f115316h;
    }

    /* renamed from: e */
    public void m122703e() throws ClientException {
        String str = f115308o;
        AAILogger.m122613i(str, "AaiAudioRecord is starting.");
        if (this.f115311c) {
            throw new ClientException(ClientExceptionType.AUDIO_RECOGNIZE_THREAD_START_FAILED);
        }
        if (this.f115320l == null) {
            AAILogger.m122613i(str, "Audio source data is null");
            throw new ClientException(ClientExceptionType.AUDIO_SOURCE_DATA_NULL);
        }
        try {
            this.f115311c = true;
            new Thread(this.f115319k).start();
            AAILogger.m122613i(str, "AaiAudioRecord runnable is starting.");
        } catch (IllegalStateException unused) {
            AAILogger.m122613i(f115308o, "AaiAudioRecord start failed.");
            this.f115319k = null;
            throw new ClientException(ClientExceptionType.AUDIO_RECOGNIZE_THREAD_START_FAILED);
        }
    }

    /* renamed from: f */
    public void m122704f() {
        if (this.f115319k == null) {
            AAILogger.m122613i(f115308o, "stop failed : recording thread is not exit.");
        } else {
            AAILogger.m122613i(f115308o, "AaiAudioRecord is ready to stop.");
            this.f115319k.m122721d();
        }
    }

    public C30297d(int i11, int i12, boolean z11, int i13, int i14, PcmAudioDataSource pcmAudioDataSource, boolean z12) {
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        this.f115309a = decimalFormatSymbols;
        this.f115310b = new DecimalFormat("#.##", decimalFormatSymbols);
        this.f115311c = false;
        this.f115314f = 0L;
        this.f115316h = true;
        if (i13 > 0) {
            this.f115313e = i11;
            this.f115312d = i12 * (i13 / 1000);
            this.f115315g = z11;
            this.f115316h = z12;
            this.f115314f = i14;
            this.f115317i = (i13 * i14) / 1000;
            this.f115322n = pcmAudioDataSource.isSetSaveAudioRecordFiles();
            this.f115320l = pcmAudioDataSource;
            this.f115319k = new c(this, null);
            return;
        }
        throw new IllegalArgumentException("Invalid sample rate");
    }

    /* renamed from: a */
    public void m122698a(AudioRecognizeBufferListener audioRecognizeBufferListener) {
        this.f115318j = audioRecognizeBufferListener;
    }

    /* renamed from: a */
    public void m122699a(AudioRecognizerListener audioRecognizerListener) {
        this.f115321m = audioRecognizerListener;
    }
}
