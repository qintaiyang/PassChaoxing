package com.chaoxing.libspeechrecognizer;

import android.content.Context;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechRecognizer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8186j {

    /* renamed from: b */
    public static C8186j f26626b = new C8186j();

    /* renamed from: a */
    public SpeechRecognizer f26627a;

    /* renamed from: a */
    public static C8186j m31385a() {
        return f26626b;
    }

    /* renamed from: d */
    public void m31388d() {
        SpeechRecognizer speechRecognizer = this.f26627a;
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
        }
    }

    /* renamed from: e */
    public void m31389e(byte[] bArr) {
        SpeechRecognizer speechRecognizer = this.f26627a;
        if (speechRecognizer == null || bArr == null) {
            return;
        }
        speechRecognizer.writeAudio(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public final void m31386b(Context context, RecognizerListener recognizerListener) {
        C8179c.m31363a(context.getApplicationContext());
        SpeechRecognizer speechRecognizerCreateRecognizer = SpeechRecognizer.createRecognizer(context, null);
        this.f26627a = speechRecognizerCreateRecognizer;
        speechRecognizerCreateRecognizer.setParameter(SpeechConstant.CLOUD_GRAMMAR, null);
        this.f26627a.setParameter("subject", null);
        this.f26627a.setParameter(SpeechConstant.RESULT_TYPE, "plain");
        this.f26627a.setParameter(SpeechConstant.ENGINE_TYPE, "cloud");
        this.f26627a.setParameter("language", "zh_cn");
        this.f26627a.setParameter(SpeechConstant.ACCENT, "mandarin");
        this.f26627a.setParameter(SpeechConstant.VAD_BOS, "60000");
        this.f26627a.setParameter(SpeechConstant.VAD_EOS, "60000");
        this.f26627a.setParameter(SpeechConstant.ASR_PTT, "1");
        this.f26627a.setParameter(SpeechConstant.AUDIO_SOURCE, "-1");
        this.f26627a.setParameter("sample_rate", "8000");
        this.f26627a.setParameter(SpeechConstant.ASR_DWA, "1");
        this.f26627a.startListening(recognizerListener);
    }

    /* renamed from: c */
    public void m31387c(Context context, RecognizerListener recognizerListener) {
        m31386b(context, recognizerListener);
    }
}
