package p1054wl;

import android.content.Context;
import com.chaoxing.libspeechrecognizer.C8179c;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechRecognizer;
import com.tencent.connect.common.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41213a {

    /* renamed from: a */
    public static SpeechRecognizer f149643a;

    /* renamed from: a */
    public static void m166626a() {
        SpeechRecognizer speechRecognizer = f149643a;
        if (speechRecognizer != null) {
            speechRecognizer.cancel();
        }
    }

    /* renamed from: b */
    public static void m166627b() {
        SpeechRecognizer speechRecognizer = f149643a;
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
            f149643a.cancel();
            f149643a.destroy();
            f149643a = null;
        }
    }

    /* renamed from: d */
    public static void m166629d() {
        SpeechRecognizer speechRecognizer = f149643a;
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
        }
    }

    public C41213a() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: c */
    public static void m166628c(Context context, RecognizerListener listener) {
        C8179c.m31363a(context.getApplicationContext());
        if (f149643a == null) {
            f149643a = SpeechRecognizer.createRecognizer(context.getApplicationContext(), null);
        }
        SpeechRecognizer speechRecognizer = f149643a;
        if (speechRecognizer != null) {
            speechRecognizer.setParameter(SpeechConstant.CLOUD_GRAMMAR, null);
            f149643a.setParameter("subject", null);
            f149643a.setParameter(SpeechConstant.RESULT_TYPE, "plain");
            f149643a.setParameter(SpeechConstant.ENGINE_TYPE, "cloud");
            f149643a.setParameter("language", "zh_cn");
            f149643a.setParameter(SpeechConstant.ACCENT, "mandarin");
            f149643a.setParameter(SpeechConstant.VAD_BOS, "4000");
            f149643a.setParameter(SpeechConstant.VAD_EOS, Constants.DEFAULT_UIN);
            f149643a.setParameter(SpeechConstant.ASR_PTT, "0");
            f149643a.startListening(listener);
        }
    }
}
