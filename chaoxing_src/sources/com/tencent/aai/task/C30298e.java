package com.tencent.aai.task;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.tencent.aai.AAIClient;
import com.tencent.aai.audio.data.PcmAudioDataSource;
import com.tencent.aai.auth.AbsCredentialProvider;
import com.tencent.aai.exception.ClientException;
import com.tencent.aai.exception.ClientExceptionType;
import com.tencent.aai.listener.AudioRecognizeResultListener;
import com.tencent.aai.listener.AudioRecognizeStateListener;
import com.tencent.aai.model.AudioRecognizeConfiguration;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.task.C30297d;
import com.tencent.aai.task.C30298e;
import com.tencent.aai.task.config.C30295a;
import com.tencent.aai.task.config.C30296b;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.tencent.aai.task.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30298e {

    /* renamed from: h */
    public static volatile int f115332h;

    /* renamed from: a */
    public RunnableC30293b f115333a;

    /* renamed from: b */
    public ExecutorService f115334b;

    /* renamed from: c */
    public volatile OkHttpClient f115335c;

    /* renamed from: d */
    public C30294c f115336d;

    /* renamed from: e */
    public final AbsCredentialProvider f115337e;

    /* renamed from: f */
    public C30296b f115338f;

    /* renamed from: g */
    public C30295a f115339g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.e$a */
    public class a implements HostnameVerifier {
        public a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify("asr.cloud.tencent.com", sSLSession);
        }
    }

    /* renamed from: a */
    public boolean m122724a() {
        synchronized (this) {
            try {
                if (AAIClient.SELECT_MODE == 0) {
                    C30294c c30294c = this.f115336d;
                    if (c30294c != null) {
                        c30294c.m122676b();
                        this.f115336d = null;
                        return true;
                    }
                    return false;
                }
                RunnableC30293b runnableC30293b = this.f115333a;
                if (runnableC30293b != null) {
                    runnableC30293b.m122652d();
                    this.f115333a = null;
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public boolean m122727d() {
        synchronized (this) {
            try {
                if (AAIClient.SELECT_MODE == 0) {
                    C30294c c30294c = this.f115336d;
                    if (c30294c != null) {
                        c30294c.m122678d();
                        this.f115336d = null;
                        return true;
                    }
                    return false;
                }
                RunnableC30293b runnableC30293b = this.f115333a;
                if (runnableC30293b != null) {
                    runnableC30293b.m122659k();
                    this.f115333a = null;
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m122722a(Future future, AudioRecognizeResultListener audioRecognizeResultListener, AudioRecognizeRequest audioRecognizeRequest) throws ExecutionException, InterruptedException {
        ClientException clientException;
        try {
            future.get();
        } catch (InterruptedException e11) {
            Thread.currentThread().interrupt();
            clientException = new ClientException(ClientExceptionType.WEBSOCKET_NETWORK_FAILED, e11.getMessage());
            audioRecognizeResultListener.onFailure(audioRecognizeRequest, clientException, null, null);
        } catch (ExecutionException e12) {
            clientException = new ClientException(ClientExceptionType.WEBSOCKET_NETWORK_FAILED, e12.getCause().getMessage());
            audioRecognizeResultListener.onFailure(audioRecognizeRequest, clientException, null, null);
        }
    }

    /* renamed from: b */
    public final OkHttpClient m122725b() {
        OkHttpClient okHttpClient;
        synchronized (C30298e.class) {
            try {
                f115332h++;
                if (this.f115335c == null) {
                    OkHttpClient.Builder builderHostnameVerifier = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(true).cache(null).hostnameVerifier(new a());
                    long jM122684a = this.f115339g.m122684a();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    builderHostnameVerifier.connectTimeout(jM122684a, timeUnit).readTimeout(this.f115339g.m122685b(), timeUnit).writeTimeout(this.f115339g.m122685b(), timeUnit);
                    this.f115335c = NBSOkHttp3Instrumentation.builderInit(builderHostnameVerifier);
                }
                okHttpClient = this.f115335c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return okHttpClient;
    }

    /* renamed from: c */
    public void m122726c() {
        if (AAIClient.SELECT_MODE == 0) {
            m122724a();
            return;
        }
        synchronized (this) {
            m122724a();
            this.f115334b.shutdownNow();
        }
        synchronized (C30298e.class) {
            try {
                f115332h--;
                if (this.f115335c != null && f115332h < 1) {
                    this.f115335c = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C30298e(C30296b c30296b, C30295a c30295a, AbsCredentialProvider absCredentialProvider) {
        this.f115338f = c30296b;
        this.f115339g = c30295a;
        this.f115337e = absCredentialProvider;
        if (AAIClient.SELECT_MODE == 1) {
            this.f115335c = m122725b();
            this.f115334b = Executors.newSingleThreadExecutor();
        }
    }

    /* renamed from: a */
    public void m122723a(final AudioRecognizeRequest audioRecognizeRequest, final AudioRecognizeResultListener audioRecognizeResultListener, AudioRecognizeStateListener audioRecognizeStateListener, AudioRecognizeConfiguration audioRecognizeConfiguration) {
        ClientException clientException;
        synchronized (this) {
            try {
                if (audioRecognizeRequest == null) {
                    clientException = new ClientException(ClientExceptionType.AUDIO_RECOGNIZE_REQUEST_NULL);
                } else {
                    PcmAudioDataSource pcmAudioDataSource = audioRecognizeRequest.getPcmAudioDataSource();
                    if (pcmAudioDataSource == null) {
                        clientException = new ClientException(ClientExceptionType.AUDIO_SOURCE_DATA_NULL);
                    } else {
                        C30297d c30297dM122708a = new C30297d.b().m122705a(audioRecognizeConfiguration.getAudioFlowSilenceTimeOut()).m122709b(audioRecognizeConfiguration.getMinVolumeCallbackTime()).m122710b(audioRecognizeConfiguration.getSilentDetectTimeOut()).m122711c(audioRecognizeConfiguration.getSliceTime()).m122707a(audioRecognizeConfiguration.isSilentDetectTimeOutAutoStop()).m122706a(pcmAudioDataSource).m122708a();
                        if (AAIClient.SELECT_MODE == 0) {
                            C30294c c30294c = new C30294c(audioRecognizeRequest, audioRecognizeConfiguration, c30297dM122708a, this.f115338f, this.f115339g, this.f115337e);
                            this.f115336d = c30294c;
                            c30294c.m122674a(audioRecognizeResultListener);
                            this.f115336d.m122675a(audioRecognizeStateListener);
                            this.f115336d.m122677c();
                        } else {
                            RunnableC30293b runnableC30293b = new RunnableC30293b(audioRecognizeRequest, audioRecognizeConfiguration, c30297dM122708a, this.f115338f, this.f115335c, this.f115337e);
                            this.f115333a = runnableC30293b;
                            runnableC30293b.m122647a(audioRecognizeResultListener);
                            this.f115333a.m122648a(audioRecognizeStateListener);
                            if (this.f115334b.isShutdown()) {
                                audioRecognizeResultListener.onFailure(audioRecognizeRequest, new ClientException(ClientExceptionType.AUDIO_RECORD_INIT_FAILED), null, null);
                            } else {
                                final Future<?> futureSubmit = this.f115334b.submit(this.f115333a);
                                this.f115334b.submit(new Runnable() { // from class: r20.a
                                    @Override // java.lang.Runnable
                                    public final void run() throws ExecutionException, InterruptedException {
                                        C30298e.m122722a(futureSubmit, audioRecognizeResultListener, audioRecognizeRequest);
                                    }
                                });
                            }
                        }
                    }
                }
                audioRecognizeResultListener.onFailure(audioRecognizeRequest, clientException, null, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
