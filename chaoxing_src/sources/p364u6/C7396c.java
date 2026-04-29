package p364u6;

import android.util.Log;
import com.tencent.aai.listener.AudioRecognizeStateListener;
import com.tencent.aai.model.AudioRecognizeRequest;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u6.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7396c implements AudioRecognizeStateListener {

    /* renamed from: d */
    public static final String f23033d = "tencent_asr_state::";

    /* renamed from: a */
    public float f23034a = Float.MAX_VALUE;

    /* renamed from: b */
    public float f23035b = Float.MIN_VALUE;

    /* renamed from: c */
    public final C7403j f23036c;

    /* renamed from: a */
    public static /* synthetic */ void m24764a(C7396c c7396c, float f10) {
        if (f10 > c7396c.f23035b) {
            c7396c.f23035b = f10;
        }
        if (f10 < c7396c.f23034a) {
            c7396c.f23034a = f10;
        }
        if (c7396c.f23034a == Float.MAX_VALUE || c7396c.f23035b == Float.MIN_VALUE) {
            return;
        }
        c7396c.f23036c.m24780o((int) f10);
    }

    public void onSilentDetectTimeOut() {
        Log.d(f23033d, "onSilentDetectTimeOut: ");
    }

    public void onStartRecord(AudioRecognizeRequest request) {
        Log.i(f23033d, "onStartRecord..");
        this.f23036c.m24782q(true);
        this.f23034a = Float.MAX_VALUE;
        this.f23035b = Float.MIN_VALUE;
    }

    public void onStopRecord(AudioRecognizeRequest request) {
        Log.i(f23033d, "onStopRecord..");
        this.f23036c.m24782q(false);
    }

    public void onVoiceDb(final float volumeDb) {
        this.f23036c.m24776k().post(new Runnable() { // from class: u6.b
            @Override // java.lang.Runnable
            public final void run() {
                C7396c.m24764a(this.f23031a, volumeDb);
            }
        });
    }

    public C7396c(C7403j tencentAsr) {
        this.f23036c = tencentAsr;
    }

    public void onNextAudioData(final short[] audioDatas, final int readBufferLength) {
    }

    public void onVoiceVolume(AudioRecognizeRequest request, final int volume) {
    }
}
