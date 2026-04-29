package x861x;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUnderstanderListener;
import com.iflytek.cloud.UnderstanderResult;
import com.iflytek.msc.MSC;
import com.umeng.socialize.common.SocializeConstants;
import m90.C37700a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41330a {

    /* renamed from: b */
    public static C41330a f150149b;

    /* renamed from: a */
    public C41337h f150150a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.a$a */
    public class a implements RecognizerListener {

        /* renamed from: a */
        public final SpeechUnderstanderListener f150151a;

        public a(SpeechUnderstanderListener speechUnderstanderListener) {
            this.f150151a = speechUnderstanderListener;
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onBeginOfSpeech() {
            SpeechUnderstanderListener speechUnderstanderListener = this.f150151a;
            if (speechUnderstanderListener != null) {
                speechUnderstanderListener.onBeginOfSpeech();
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEndOfSpeech() {
            SpeechUnderstanderListener speechUnderstanderListener = this.f150151a;
            if (speechUnderstanderListener != null) {
                speechUnderstanderListener.onEndOfSpeech();
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError speechError) {
            SpeechUnderstanderListener speechUnderstanderListener = this.f150151a;
            if (speechUnderstanderListener == null || speechError == null) {
                return;
            }
            speechUnderstanderListener.onError(speechError);
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) {
            SpeechUnderstanderListener speechUnderstanderListener = this.f150151a;
            if (speechUnderstanderListener != null) {
                speechUnderstanderListener.onEvent(i11, i12, i13, bundle);
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onResult(RecognizerResult recognizerResult, boolean z11) {
            SpeechUnderstanderListener speechUnderstanderListener = this.f150151a;
            if (speechUnderstanderListener != null) {
                speechUnderstanderListener.onResult(new UnderstanderResult(recognizerResult.getResultString()));
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onVolumeChanged(int i11, byte[] bArr) {
            SpeechUnderstanderListener speechUnderstanderListener = this.f150151a;
            if (speechUnderstanderListener != null) {
                speechUnderstanderListener.onVolumeChanged(i11, bArr);
            }
        }
    }

    /* renamed from: a */
    public int m167263a(SpeechUnderstanderListener speechUnderstanderListener) {
        a aVar = new a(speechUnderstanderListener);
        if (TextUtils.isEmpty(this.f150150a.getParameter(SpeechConstant.ASR_SCH))) {
            this.f150150a.setParameter(SpeechConstant.ASR_SCH, "1");
        }
        if (TextUtils.isEmpty(this.f150150a.getParameter(SpeechConstant.NLP_VERSION))) {
            this.f150150a.setParameter(SpeechConstant.NLP_VERSION, MSC.isIflyVersion() ? SocializeConstants.PROTOCOL_VERSON : "2.0");
        }
        if (TextUtils.isEmpty(this.f150150a.getParameter(SpeechConstant.RESULT_TYPE))) {
            this.f150150a.setParameter(SpeechConstant.RESULT_TYPE, "json");
        }
        this.f150150a.startListening(aVar);
        return 0;
    }

    /* renamed from: b */
    public int m167264b(byte[] bArr, int i11, int i12) {
        return this.f150150a.writeAudio(bArr, i11, i12);
    }

    /* renamed from: c */
    public void m167265c(boolean z11) {
        this.f150150a.cancel(z11);
    }

    /* renamed from: d */
    public boolean m167266d() {
        boolean zDestroy = this.f150150a.destroy();
        if (zDestroy) {
            f150149b = null;
        }
        return zDestroy;
    }

    /* renamed from: e */
    public boolean m167267e(C37700a c37700a) {
        return this.f150150a.setParameter(c37700a);
    }

    /* renamed from: f */
    public boolean m167268f() {
        return this.f150150a.isListening();
    }

    /* renamed from: g */
    public void m167269g() {
        this.f150150a.stopListening();
    }

    public C41330a(Context context) {
        this.f150150a = null;
        this.f150150a = new C41337h(context);
    }
}
