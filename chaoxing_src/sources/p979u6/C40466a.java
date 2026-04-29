package p979u6;

import android.util.Log;
import com.tencent.aai.exception.ClientException;
import com.tencent.aai.exception.ServerException;
import com.tencent.aai.listener.AudioRecognizeResultListener;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.model.AudioRecognizeResult;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40466a implements AudioRecognizeResultListener {

    /* renamed from: b */
    public static final String f147728b = "tencent_asr_result::";

    /* renamed from: a */
    public final C40475j f147729a;

    /* renamed from: a */
    public static String m164549a(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next().getValue());
        }
        return stringBuffer.toString();
    }

    @Override // com.tencent.aai.listener.AudioRecognizeResultListener
    public void onFailure(AudioRecognizeRequest request, final ClientException clientException, final ServerException serverException, String response) {
        int code;
        if (response != null) {
            Log.i(f147728b, "tencent asr onFailure response.. :" + response);
        }
        if (clientException != null) {
            code = clientException.getCode();
            Log.i(f147728b, "tencent asr onFailure client:" + clientException);
        } else {
            code = 0;
        }
        if (serverException != null) {
            Log.i(f147728b, "tencent asr onFailure server:" + serverException);
        }
        this.f147729a.m164564m(code);
    }

    @Override // com.tencent.aai.listener.AudioRecognizeResultListener
    public void onSegmentSuccess(AudioRecognizeRequest request, AudioRecognizeResult result, int seq) {
        Log.i(f147728b, "语音流on segment success,segment seq =" + seq + "voiceid =" + result.getVoiceId() + "result = " + result.getText() + "startTime =" + result.getStartTime() + "endTime = " + result.getEndTime());
        this.f147729a.m164559h().put(String.valueOf(seq), result.getText());
        String strM164549a = m164549a(this.f147729a.m164559h());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("语音流segment total msg=");
        sb2.append(strM164549a);
        Log.i(f147728b, sb2.toString());
    }

    @Override // com.tencent.aai.listener.AudioRecognizeResultListener
    public void onSliceSuccess(AudioRecognizeRequest request, AudioRecognizeResult result, int seq) {
        Log.i(f147728b, "分片on slice success,slice seq =" + seq + "voiceid =" + result.getVoiceId() + "result = " + result.getText() + "startTime =" + result.getStartTime() + "endTime = " + result.getEndTime());
        this.f147729a.m164559h().put(String.valueOf(seq), result.getText());
    }

    @Override // com.tencent.aai.listener.AudioRecognizeResultListener
    public void onSuccess(AudioRecognizeRequest request, String result) {
        Log.i(f147728b, "识别结束, onSuccess::result = " + result);
        if (this.f147729a.m164561j()) {
            this.f147729a.m164565n(m164549a(this.f147729a.m164559h()));
        }
    }

    public C40466a(C40475j tencentAsr) {
        this.f147729a = tencentAsr;
    }
}
