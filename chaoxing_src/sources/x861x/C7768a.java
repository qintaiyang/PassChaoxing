package x861x;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUnderstanderListener;
import com.iflytek.cloud.UnderstanderResult;
import com.iflytek.msc.MSC;
import m90.C6252a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7768a {

    /* renamed from: b */
    public static C7768a f23901b;

    /* renamed from: a */
    public C7775h f23902a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.a$a */
    public class a implements RecognizerListener {

        /* renamed from: a */
        public final SpeechUnderstanderListener f23903a;

        public a(SpeechUnderstanderListener speechUnderstanderListener) {
            this.f23903a = speechUnderstanderListener;
        }

        public void onBeginOfSpeech() {
            SpeechUnderstanderListener speechUnderstanderListener = this.f23903a;
            if (speechUnderstanderListener != null) {
                speechUnderstanderListener.onBeginOfSpeech();
            }
        }

        public void onEndOfSpeech() {
            SpeechUnderstanderListener speechUnderstanderListener = this.f23903a;
            if (speechUnderstanderListener != null) {
                speechUnderstanderListener.onEndOfSpeech();
            }
        }

        public void onError(SpeechError speechError) {
            SpeechUnderstanderListener speechUnderstanderListener = this.f23903a;
            if (speechUnderstanderListener == null || speechError == null) {
                return;
            }
            speechUnderstanderListener.onError(speechError);
        }

        public void onEvent(int i9, int i10, int i11, Bundle bundle) {
            SpeechUnderstanderListener speechUnderstanderListener = this.f23903a;
            if (speechUnderstanderListener != null) {
                speechUnderstanderListener.onEvent(i9, i10, i11, bundle);
            }
        }

        public void onResult(RecognizerResult recognizerResult, boolean z9) {
            SpeechUnderstanderListener speechUnderstanderListener = this.f23903a;
            if (speechUnderstanderListener != null) {
                speechUnderstanderListener.onResult(new UnderstanderResult(recognizerResult.getResultString()));
            }
        }

        public void onVolumeChanged(int i9, byte[] bArr) {
            SpeechUnderstanderListener speechUnderstanderListener = this.f23903a;
            if (speechUnderstanderListener != null) {
                speechUnderstanderListener.onVolumeChanged(i9, bArr);
            }
        }
    }

    /* renamed from: a */
    public int m25501a(SpeechUnderstanderListener speechUnderstanderListener) {
        a aVar = new a(speechUnderstanderListener);
        if (TextUtils.isEmpty(this.f23902a.getParameter("asr_sch"))) {
            this.f23902a.setParameter("asr_sch", "1");
        }
        if (TextUtils.isEmpty(this.f23902a.getParameter("nlp_version"))) {
            this.f23902a.setParameter("nlp_version", MSC.isIflyVersion() ? "3.0" : "2.0");
        }
        if (TextUtils.isEmpty(this.f23902a.getParameter("result_type"))) {
            this.f23902a.setParameter("result_type", "json");
        }
        this.f23902a.startListening(aVar);
        return 0;
    }

    /* renamed from: b */
    public int m25502b(byte[] bArr, int i9, int i10) {
        return this.f23902a.writeAudio(bArr, i9, i10);
    }

    /* renamed from: c */
    public void m25503c(boolean z9) {
        this.f23902a.cancel(z9);
    }

    /* renamed from: d */
    public boolean m25504d() {
        boolean zDestroy = this.f23902a.destroy();
        if (zDestroy) {
            f23901b = null;
        }
        return zDestroy;
    }

    /* renamed from: e */
    public boolean m25505e(C6252a c6252a) {
        return this.f23902a.setParameter(c6252a);
    }

    /* renamed from: f */
    public boolean m25506f() {
        return this.f23902a.isListening();
    }

    /* renamed from: g */
    public void m25507g() {
        this.f23902a.stopListening();
    }

    public C7768a(Context context) {
        this.f23902a = null;
        this.f23902a = new C7775h(context);
    }
}
