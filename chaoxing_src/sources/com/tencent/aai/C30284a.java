package com.tencent.aai;

import com.tencent.aai.asr.C30285a;
import com.tencent.aai.auth.AbsCredentialProvider;
import com.tencent.aai.config.ClientConfiguration;
import com.tencent.aai.listener.AudioRecognizeResultListener;
import com.tencent.aai.listener.AudioRecognizeStateListener;
import com.tencent.aai.model.AudioRecognizeConfiguration;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.task.C30298e;
import com.tencent.aai.task.config.C30295a;
import com.tencent.aai.task.config.C30296b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.aai.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30284a {

    /* renamed from: a */
    public final C30298e f115237a;

    /* renamed from: a */
    public boolean m122605a() {
        return this.f115237a.m122724a();
    }

    /* renamed from: a */
    public void m122604a(AudioRecognizeRequest audioRecognizeRequest, AudioRecognizeResultListener audioRecognizeResultListener, AudioRecognizeStateListener audioRecognizeStateListener, AudioRecognizeConfiguration audioRecognizeConfiguration) {
        if (audioRecognizeConfiguration == null) {
            audioRecognizeConfiguration = new AudioRecognizeConfiguration.Builder().build();
        }
        this.f115237a.m122723a(audioRecognizeRequest, audioRecognizeResultListener, audioRecognizeStateListener, audioRecognizeConfiguration);
    }

    /* renamed from: c */
    public boolean m122607c() {
        return this.f115237a.m122727d();
    }

    public C30284a(int i11, int i12, String str, String str2, String str3, AbsCredentialProvider absCredentialProvider) {
        C30296b c30296b = new C30296b(i11, i12, str, str2, str3);
        C30285a.m122608a();
        this.f115237a = new C30298e(c30296b, new C30295a(ClientConfiguration.getAudioRecognizeConnectTimeout(), ClientConfiguration.getAudioRecognizeReadTimeout(), ClientConfiguration.getAudioRecognizeWriteTimeout()), absCredentialProvider);
    }

    /* renamed from: b */
    public void m122606b() {
        C30285a.m122609b();
        this.f115237a.m122726c();
    }
}
