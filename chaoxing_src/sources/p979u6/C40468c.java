package p979u6;

import android.util.Log;
import com.tencent.aai.listener.AudioRecognizeStateListener;
import com.tencent.aai.model.AudioRecognizeRequest;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u6.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40468c implements AudioRecognizeStateListener {

    /* renamed from: d */
    public static final String f147732d = "tencent_asr_state::";

    /* renamed from: a */
    public float f147733a = Float.MAX_VALUE;

    /* renamed from: b */
    public float f147734b = Float.MIN_VALUE;

    /* renamed from: c */
    public final C40475j f147735c;

    /* renamed from: a */
    public static /* synthetic */ void m164550a(C40468c c40468c, float f11) {
        if (f11 > c40468c.f147734b) {
            c40468c.f147734b = f11;
        }
        if (f11 < c40468c.f147733a) {
            c40468c.f147733a = f11;
        }
        if (c40468c.f147733a == Float.MAX_VALUE || c40468c.f147734b == Float.MIN_VALUE) {
            return;
        }
        c40468c.f147735c.m164566o((int) f11);
    }

    @Override // com.tencent.aai.listener.AudioRecognizeStateListener
    public void onSilentDetectTimeOut() {
        Log.d(f147732d, "onSilentDetectTimeOut: ");
    }

    @Override // com.tencent.aai.listener.AudioRecognizeStateListener
    public void onStartRecord(AudioRecognizeRequest request) {
        Log.i(f147732d, "onStartRecord..");
        this.f147735c.m164568q(true);
        this.f147733a = Float.MAX_VALUE;
        this.f147734b = Float.MIN_VALUE;
    }

    @Override // com.tencent.aai.listener.AudioRecognizeStateListener
    public void onStopRecord(AudioRecognizeRequest request) {
        Log.i(f147732d, "onStopRecord..");
        this.f147735c.m164568q(false);
    }

    @Override // com.tencent.aai.listener.AudioRecognizeStateListener
    public void onVoiceDb(final float volumeDb) {
        this.f147735c.m164562k().post(new Runnable() { // from class: u6.b
            @Override // java.lang.Runnable
            public final void run() {
                C40468c.m164550a(this.f147730a, volumeDb);
            }
        });
    }

    public C40468c(C40475j tencentAsr) {
        this.f147735c = tencentAsr;
    }

    @Override // com.tencent.aai.listener.AudioRecognizeStateListener
    public void onNextAudioData(final short[] audioDatas, final int readBufferLength) {
    }

    @Override // com.tencent.aai.listener.AudioRecognizeStateListener
    public void onVoiceVolume(AudioRecognizeRequest request, final int volume) {
    }
}
