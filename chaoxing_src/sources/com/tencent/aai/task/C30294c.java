package com.tencent.aai.task;

import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.aai.auth.AbsCredentialProvider;
import com.tencent.aai.exception.ClientException;
import com.tencent.aai.exception.ClientExceptionType;
import com.tencent.aai.exception.ServerException;
import com.tencent.aai.listener.AudioRecognizeResultListener;
import com.tencent.aai.listener.AudioRecognizeStateListener;
import com.tencent.aai.log.AAILogger;
import com.tencent.aai.model.AudioRecognizeConfiguration;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.model.AudioRecognizeResult;
import com.tencent.aai.task.C30299f;
import com.tencent.aai.task.config.C30295a;
import com.tencent.aai.task.config.C30296b;
import com.tencent.aai.task.listener.AudioRecognizeBufferListener;
import com.tencent.aai.task.listener.AudioRecognizerListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.aai.task.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30294c {

    /* renamed from: r */
    public static final String f115278r = "com.tencent.aai.task.c";

    /* renamed from: a */
    public final AudioRecognizeRequest f115279a;

    /* renamed from: b */
    public final AudioRecognizeConfiguration f115280b;

    /* renamed from: c */
    public final C30297d f115281c;

    /* renamed from: d */
    public C30299f f115282d;

    /* renamed from: e */
    public AudioRecognizeResultListener f115283e;

    /* renamed from: f */
    public AudioRecognizeStateListener f115284f;

    /* renamed from: g */
    public boolean f115285g;

    /* renamed from: h */
    public final AtomicBoolean f115286h;

    /* renamed from: i */
    public final AtomicBoolean f115287i;

    /* renamed from: j */
    public long f115288j;

    /* renamed from: k */
    public long f115289k;

    /* renamed from: l */
    public final AtomicBoolean f115290l;

    /* renamed from: m */
    public Thread f115291m;

    /* renamed from: n */
    public C30299f.c f115292n = new a();

    /* renamed from: o */
    public AudioRecognizeBufferListener f115293o = new b();

    /* renamed from: p */
    public AudioRecognizerListener f115294p = new c();

    /* renamed from: q */
    public Runnable f115295q = new d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.c$a */
    public class a implements C30299f.c {
        @Override // com.tencent.aai.task.C30299f.c
        /* renamed from: a */
        public void mo122681a(String str) {
            if (C30294c.this.f115283e != null) {
                C30294c.this.f115283e.onSuccess(C30294c.this.f115279a, str);
            }
        }

        public a() {
        }

        @Override // com.tencent.aai.task.C30299f.c
        /* renamed from: a */
        public void mo122680a(AudioRecognizeResult audioRecognizeResult) {
            C30294c.this.f115289k = System.currentTimeMillis();
            if (C30294c.this.f115283e == null) {
                return;
            }
            C30294c.this.f115283e.onSliceSuccess(C30294c.this.f115279a, audioRecognizeResult, audioRecognizeResult.getSeq());
            if (audioRecognizeResult.getSliceType() == 2) {
                C30294c.this.f115283e.onSegmentSuccess(C30294c.this.f115279a, audioRecognizeResult, audioRecognizeResult.getSeq());
            }
            if (audioRecognizeResult.getSliceType() != 2) {
                TextUtils.isEmpty(audioRecognizeResult.getText());
            }
        }

        @Override // com.tencent.aai.task.C30299f.c
        /* renamed from: b */
        public void mo122683b() {
            if (C30294c.this.f115284f != null) {
                C30294c.this.f115284f.onStopRecord(C30294c.this.f115279a);
            }
        }

        @Override // com.tencent.aai.task.C30299f.c
        public void onFailure(AudioRecognizeRequest audioRecognizeRequest, ClientException clientException, ServerException serverException, String str) throws InterruptedException {
            C30294c.this.f115283e.onFailure(audioRecognizeRequest, clientException, serverException, str);
            C30294c.this.m122676b();
        }

        @Override // com.tencent.aai.task.C30299f.c
        /* renamed from: a */
        public void mo122679a() {
            C30294c.this.f115289k = System.currentTimeMillis();
            C30294c.this.f115285g = true;
            if (C30294c.this.f115284f != null) {
                C30294c.this.f115284f.onStartRecord(C30294c.this.f115279a);
            }
        }

        @Override // com.tencent.aai.task.C30299f.c
        /* renamed from: a */
        public void mo122682a(boolean z11) {
            C30294c c30294c;
            long jCurrentTimeMillis = 0;
            if (!z11) {
                c30294c = C30294c.this;
            } else {
                if (C30294c.this.f115288j != 0) {
                    return;
                }
                c30294c = C30294c.this;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            c30294c.f115288j = jCurrentTimeMillis;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.c$b */
    public class b implements AudioRecognizeBufferListener {
        public b() {
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizeBufferListener
        public boolean onSliceComplete(AudioPcmData audioPcmData) {
            C30294c.this.f115282d.m122737b(new C30292a(0, audioPcmData));
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.c$c */
    public class c implements AudioRecognizerListener {
        public c() {
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void audioDatas(short[] sArr, int i11) {
            if (C30294c.this.f115284f != null) {
                C30294c.this.f115284f.onNextAudioData(sArr, i11);
            }
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void onVoiceDb(float f11) {
            if (C30294c.this.f115284f != null) {
                C30294c.this.f115284f.onVoiceDb(f11);
            }
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void onVolume(int i11) {
            if (C30294c.this.f115284f != null) {
                C30294c.this.f115284f.onVoiceVolume(C30294c.this.f115279a, i11);
            }
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void onError(ClientException clientException) {
            AAILogger.m122612e(C30294c.f115278r, "start error:" + Log.getStackTraceString(clientException));
            if (C30294c.this.f115283e != null) {
                C30294c.this.f115283e.onFailure(C30294c.this.f115279a, clientException, null, null);
            }
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void onFinish() {
            AAILogger.m122611d(C30294c.f115278r, "start finish");
            if (C30294c.this.f115284f != null && C30294c.this.f115287i.get()) {
                C30294c.this.f115284f.onStopRecord(C30294c.this.f115279a);
            }
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void onStart() {
            AAILogger.m122611d(C30294c.f115278r, "start record");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.aai.task.c$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            while (C30294c.this.f115290l.get() && !Thread.interrupted()) {
                try {
                    AAILogger.m122611d(C30294c.f115278r, "静音检测开关=== " + C30294c.this.f115281c.m122701c());
                    if (System.currentTimeMillis() - C30294c.this.f115288j > C30294c.this.f115281c.m122700b() && C30294c.this.f115288j > 0) {
                        if (C30294c.this.f115284f != null) {
                            C30294c.this.f115284f.onSilentDetectTimeOut();
                        }
                        if (!C30294c.this.f115281c.m122702d()) {
                            C30294c.this.f115288j = 0L;
                            C30294c.this.f115289k = System.currentTimeMillis();
                        } else {
                            C30294c.this.m122678d();
                        }
                    } else if (System.currentTimeMillis() - C30294c.this.f115289k > C30294c.this.f115281c.m122700b() && C30294c.this.f115289k > 0) {
                        if (C30294c.this.f115284f != null) {
                            C30294c.this.f115284f.onSilentDetectTimeOut();
                        }
                        if (!C30294c.this.f115281c.m122702d()) {
                            C30294c.this.f115288j = 0L;
                            C30294c.this.f115289k = System.currentTimeMillis();
                        } else {
                            C30294c.this.m122678d();
                        }
                    }
                } catch (Exception unused) {
                    AAILogger.m122611d(C30294c.f115278r, "calculateSilentThread interrupted");
                    Thread.currentThread().interrupt();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: c */
    public int m122677c() {
        AAILogger.m122611d(f115278r, "start AudioRecognizeTask");
        this.f115281c.m122699a(this.f115294p);
        this.f115281c.m122698a(this.f115293o);
        try {
            this.f115281c.m122703e();
            this.f115279a.setVoice_format(this.f115280b.isCompress() ? 10 : 1);
            this.f115282d.m122733a(this.f115279a);
            return 0;
        } catch (ClientException e11) {
            AAILogger.m122612e(f115278r, "start record error:" + Log.getStackTraceString(e11));
            AudioRecognizeResultListener audioRecognizeResultListener = this.f115283e;
            AudioRecognizeRequest audioRecognizeRequest = this.f115279a;
            ClientExceptionType clientExceptionType = ClientExceptionType.AUDIO_RECORD_START_FAILED;
            audioRecognizeResultListener.onFailure(audioRecognizeRequest, new ClientException(clientExceptionType, "AudioRecord start failed"), null, null);
            return clientExceptionType.code;
        }
    }

    /* renamed from: d */
    public void m122678d() throws InterruptedException {
        C30299f c30299f;
        this.f115290l.set(false);
        Thread thread = this.f115291m;
        if (thread != null && thread.isAlive()) {
            this.f115291m.interrupt();
            try {
                this.f115291m.join(100L);
            } catch (InterruptedException e11) {
                AAILogger.m122612e(f115278r, "stop calculateSilentThread error: " + e11.getMessage());
                Thread.currentThread().interrupt();
            }
        }
        if (this.f115286h.compareAndSet(false, true)) {
            try {
                this.f115281c.m122704f();
            } finally {
                if (this.f115285g && (c30299f = this.f115282d) != null) {
                    c30299f.m122739d();
                }
            }
        }
    }

    public C30294c(AudioRecognizeRequest audioRecognizeRequest, AudioRecognizeConfiguration audioRecognizeConfiguration, C30297d c30297d, C30296b c30296b, C30295a c30295a, AbsCredentialProvider absCredentialProvider) {
        AAILogger.m122611d(f115278r, "init AudioRecognizeTask");
        this.f115279a = audioRecognizeRequest;
        this.f115280b = audioRecognizeConfiguration;
        this.f115281c = c30297d;
        C30299f c30299f = new C30299f(c30296b, c30295a, audioRecognizeConfiguration, absCredentialProvider);
        this.f115282d = c30299f;
        c30299f.m122735a(this.f115292n);
        this.f115286h = new AtomicBoolean(false);
        this.f115287i = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f115290l = atomicBoolean;
        if (c30297d.m122701c()) {
            atomicBoolean.set(true);
            Thread thread = new Thread(this.f115295q);
            this.f115291m = thread;
            thread.start();
        }
    }

    /* renamed from: b */
    public void m122676b() throws InterruptedException {
        this.f115290l.set(false);
        Thread thread = this.f115291m;
        if (thread != null && thread.isAlive()) {
            this.f115291m.interrupt();
            try {
                this.f115291m.join(100L);
            } catch (InterruptedException e11) {
                AAILogger.m122612e(f115278r, "stop calculateSilentThread error: " + e11.getMessage());
                Thread.currentThread().interrupt();
            }
        }
        this.f115287i.set(true);
        this.f115281c.m122704f();
        if (this.f115286h.get()) {
            return;
        }
        this.f115286h.set(true);
        C30299f c30299f = this.f115282d;
        if (c30299f != null) {
            c30299f.m122740e();
        }
    }

    /* renamed from: a */
    public void m122674a(AudioRecognizeResultListener audioRecognizeResultListener) {
        this.f115283e = audioRecognizeResultListener;
    }

    /* renamed from: a */
    public void m122675a(AudioRecognizeStateListener audioRecognizeStateListener) {
        this.f115284f = audioRecognizeStateListener;
    }
}
