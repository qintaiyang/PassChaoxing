package p1054wl;

import android.content.Context;
import com.chaoxing.libspeechrecognizer.C8179c;
import com.iflytek.cloud.InitListener;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechSynthesizer;
import com.iflytek.cloud.SynthesizerListener;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wl.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41215c {

    /* renamed from: a */
    public static SpeechSynthesizer f149644a;

    /* renamed from: a */
    public static void m166632a() {
        SpeechSynthesizer speechSynthesizer = f149644a;
        if (speechSynthesizer != null) {
            speechSynthesizer.stopSpeaking();
            f149644a.destroy();
            f149644a = null;
        }
    }

    /* renamed from: c */
    public static void m166634c(String s11, SynthesizerListener synthesizerListener) {
        SpeechSynthesizer speechSynthesizer = f149644a;
        if (speechSynthesizer != null) {
            speechSynthesizer.startSpeaking(s11, synthesizerListener);
        }
    }

    /* renamed from: d */
    public static void m166635d() {
        SpeechSynthesizer speechSynthesizer = f149644a;
        if (speechSynthesizer != null) {
            speechSynthesizer.stopSpeaking();
        }
    }

    public C41215c() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public static void m166633b(Context context, InitListener listener) {
        C8179c.m31363a(context.getApplicationContext());
        if (f149644a == null) {
            f149644a = SpeechSynthesizer.createSynthesizer(context, listener);
        }
        SpeechSynthesizer speechSynthesizer = f149644a;
        if (speechSynthesizer != null) {
            speechSynthesizer.setParameter("params", null);
            f149644a.setParameter(SpeechConstant.ENGINE_TYPE, "cloud");
            f149644a.setParameter(SpeechConstant.VOICE_NAME, "xiaoyan");
            f149644a.setParameter(SpeechConstant.SPEED, "70");
            f149644a.setParameter(SpeechConstant.PITCH, "50");
            f149644a.setParameter(SpeechConstant.VOLUME, "50");
            f149644a.setParameter("stream_type", "3");
            f149644a.setParameter(SpeechConstant.KEY_REQUEST_FOCUS, C40111a.f146200j);
        }
    }
}
