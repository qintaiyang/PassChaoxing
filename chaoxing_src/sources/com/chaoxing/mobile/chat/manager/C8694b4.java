package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libspeechrecognizer.C8179c;
import com.chaoxing.mobile.common.C10880b;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechRecognizer;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.b4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8694b4 extends C10880b {

    /* renamed from: c */
    public static C8694b4 f28494c;

    /* renamed from: b */
    public SpeechRecognizer f28495b;

    /* renamed from: a */
    public static C8694b4 m32973a(Context mContext) {
        if (f28494c == null) {
            f28494c = new C8694b4(mContext.getApplicationContext());
        }
        return f28494c;
    }

    /* renamed from: e */
    public void m32977e() {
        SpeechRecognizer speechRecognizer = this.f28495b;
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
        }
    }

    public C8694b4(Context mContext) {
        super(mContext);
    }

    /* renamed from: b */
    public void m32974b(Context context, String audioPath, RecognizerListener listener) {
        C8179c.m31363a(context.getApplicationContext());
        SpeechRecognizer speechRecognizerCreateRecognizer = SpeechRecognizer.createRecognizer(context, null);
        this.f28495b = speechRecognizerCreateRecognizer;
        speechRecognizerCreateRecognizer.setParameter(SpeechConstant.CLOUD_GRAMMAR, null);
        this.f28495b.setParameter("subject", null);
        this.f28495b.setParameter(SpeechConstant.RESULT_TYPE, "plain");
        this.f28495b.setParameter(SpeechConstant.ENGINE_TYPE, "cloud");
        this.f28495b.setParameter("language", "zh_cn");
        this.f28495b.setParameter(SpeechConstant.ACCENT, "mandarin");
        this.f28495b.setParameter(SpeechConstant.VAD_BOS, "60000");
        this.f28495b.setParameter(SpeechConstant.VAD_EOS, "60000");
        this.f28495b.setParameter(SpeechConstant.ASR_PTT, "1");
        this.f28495b.setParameter(SpeechConstant.AUDIO_SOURCE, "-2");
        this.f28495b.setParameter(SpeechConstant.ASR_SOURCE_PATH, audioPath);
        this.f28495b.setParameter("sample_rate", "8000");
        this.f28495b.setParameter(SpeechConstant.ASR_DWA, "1");
        this.f28495b.startListening(listener);
    }

    /* renamed from: c */
    public void m32975c(Context context, String audioPath, RecognizerListener listener) {
        C8179c.m31363a(context.getApplicationContext());
        SpeechRecognizer speechRecognizerCreateRecognizer = SpeechRecognizer.createRecognizer(context, null);
        this.f28495b = speechRecognizerCreateRecognizer;
        speechRecognizerCreateRecognizer.setParameter(SpeechConstant.CLOUD_GRAMMAR, null);
        this.f28495b.setParameter("subject", null);
        this.f28495b.setParameter(SpeechConstant.RESULT_TYPE, "plain");
        this.f28495b.setParameter(SpeechConstant.ENGINE_TYPE, "cloud");
        this.f28495b.setParameter("language", "zh_cn");
        this.f28495b.setParameter(SpeechConstant.ACCENT, "mandarin");
        this.f28495b.setParameter(SpeechConstant.VAD_BOS, "60000");
        this.f28495b.setParameter(SpeechConstant.VAD_EOS, "60000");
        this.f28495b.setParameter(SpeechConstant.ASR_PTT, "1");
        this.f28495b.setParameter("sample_rate", "8000");
        this.f28495b.setParameter(SpeechConstant.ASR_DWA, "1");
        this.f28495b.setParameter(SpeechConstant.AUDIO_SOURCE, "-1");
        if (this.f28495b.startListening(listener) != 0) {
            C6335d.m22919d().m23008u().mo22911w("TAG", "mIat.startListening fail...");
            return;
        }
        File file = new File(audioPath + ".pcm");
        if (file.isFile() && file.length() > 0) {
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    byte[] bArr = new byte[1280];
                    while (fileInputStream.available() > 0) {
                        this.f28495b.writeAudio(bArr, 0, fileInputStream.read(bArr));
                    }
                    this.f28495b.stopListening();
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22907e("TAG", "writeAudio ex=" + e11);
                    this.f28495b.cancel();
                }
                file.delete();
                return;
            } catch (Throwable th2) {
                file.delete();
                throw th2;
            }
        }
        this.f28495b.stopListening();
    }

    /* renamed from: d */
    public void m32976d(Context context, List<byte[]> audioData, RecognizerListener listener) {
        C8179c.m31363a(context.getApplicationContext());
        SpeechRecognizer speechRecognizerCreateRecognizer = SpeechRecognizer.createRecognizer(context, null);
        this.f28495b = speechRecognizerCreateRecognizer;
        speechRecognizerCreateRecognizer.setParameter(SpeechConstant.CLOUD_GRAMMAR, null);
        this.f28495b.setParameter("subject", null);
        this.f28495b.setParameter(SpeechConstant.RESULT_TYPE, "plain");
        this.f28495b.setParameter(SpeechConstant.ENGINE_TYPE, "cloud");
        this.f28495b.setParameter("language", "zh_cn");
        this.f28495b.setParameter(SpeechConstant.ACCENT, "mandarin");
        this.f28495b.setParameter(SpeechConstant.VAD_BOS, "60000");
        this.f28495b.setParameter(SpeechConstant.VAD_EOS, "60000");
        this.f28495b.setParameter(SpeechConstant.ASR_PTT, "1");
        this.f28495b.setParameter("sample_rate", "16000");
        this.f28495b.setParameter(SpeechConstant.ASR_DWA, "1");
        this.f28495b.setParameter(SpeechConstant.AUDIO_SOURCE, "-1");
        if (this.f28495b.startListening(listener) != 0) {
            C6335d.m22919d().m23008u().mo22911w("TAG", "mIat.startListening fail...");
            return;
        }
        if (audioData != null && audioData.size() > 0) {
            try {
                for (byte[] bArr : audioData) {
                    this.f28495b.writeAudio(bArr, 0, bArr.length);
                }
                this.f28495b.stopListening();
                return;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e("TAG", "writeAudio ex=" + e11);
                this.f28495b.cancel();
                return;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f28495b.stopListening();
    }
}
