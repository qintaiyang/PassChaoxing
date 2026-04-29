package com.tencent.aai;

import android.content.Context;
import com.tencent.aai.auth.AbsCredentialProvider;
import com.tencent.aai.auth.LocalCredentialProvider;
import com.tencent.aai.listener.AudioRecognizeResultListener;
import com.tencent.aai.listener.AudioRecognizeStateListener;
import com.tencent.aai.log.AAILogger;
import com.tencent.aai.model.AudioRecognizeConfiguration;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.task.net.networktime.C30303a;
import com.tencent.aai.task.net.networktime.C30305c;
import com.tencent.aai.task.net.networktime.InterfaceC30304b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AAIClient {
    public static int SELECT_MODE = 0;
    private static final String TAG = "AAIClient";
    private final C30284a aaiImpl;
    private Context context;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.AAIClient$a */
    public class C30283a implements InterfaceC30304b {
        public C30283a() {
        }

        @Override // com.tencent.aai.task.net.networktime.InterfaceC30304b
        /* renamed from: a */
        public void mo122603a(long j11) {
            long jCurrentTimeMillis = 0;
            if (j11 != 0) {
                jCurrentTimeMillis = j11 - (System.currentTimeMillis() / 1000);
                AAILogger.m122611d("ServiceTime", "onServiceTime: diffTime=" + jCurrentTimeMillis);
            }
            C30305c.m122754c().m122756a(jCurrentTimeMillis);
        }
    }

    public AAIClient(Context context, int i11, int i12, String str, AbsCredentialProvider absCredentialProvider) {
        this.context = context.getApplicationContext();
        this.aaiImpl = new C30284a(i11, i12, str, null, null, absCredentialProvider);
        initServiceTime();
    }

    public AAIClient(Context context, int i11, int i12, String str, String str2, AbsCredentialProvider absCredentialProvider) {
        this.context = context.getApplicationContext();
        this.aaiImpl = new C30284a(i11, i12, str, str2, null, absCredentialProvider);
        initServiceTime();
    }

    public boolean cancelAudioRecognize() {
        return this.aaiImpl.m122605a();
    }

    public void release() {
        this.aaiImpl.m122606b();
    }

    public void startAudioRecognize(AudioRecognizeRequest audioRecognizeRequest, AudioRecognizeResultListener audioRecognizeResultListener, AudioRecognizeStateListener audioRecognizeStateListener, AudioRecognizeConfiguration audioRecognizeConfiguration) {
        this.aaiImpl.m122604a(audioRecognizeRequest, audioRecognizeResultListener, audioRecognizeStateListener, audioRecognizeConfiguration);
    }

    public boolean stopAudioRecognize() {
        return this.aaiImpl.m122607c();
    }

    public AAIClient(Context context, int i11, int i12, String str, String str2, String str3) {
        this.context = context.getApplicationContext();
        this.aaiImpl = new C30284a(i11, i12, str, str2, str3, new LocalCredentialProvider(str2));
        initServiceTime();
    }

    private void initServiceTime() {
        if (C30305c.m122754c().m122755a() == -1) {
            C30305c.m122754c().m122756a(0L);
            C30303a c30303a = new C30303a();
            c30303a.m122752a(new C30283a());
            c30303a.m122753b();
        }
    }

    public AAIClient(Context context, int i11, int i12, String str, String str2, String str3, AbsCredentialProvider absCredentialProvider) {
        this.context = context.getApplicationContext();
        this.aaiImpl = new C30284a(i11, i12, str, str2, str3, absCredentialProvider);
        initServiceTime();
    }

    public AAIClient(Context context, int i11, String str, AbsCredentialProvider absCredentialProvider) {
        this(context, i11, 0, str, absCredentialProvider);
    }
}
