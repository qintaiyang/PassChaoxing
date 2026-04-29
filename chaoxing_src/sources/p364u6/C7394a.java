package p364u6;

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
public class C7394a implements AudioRecognizeResultListener {

    /* renamed from: b */
    public static final String f23029b = "tencent_asr_result::";

    /* renamed from: a */
    public final C7403j f23030a;

    /* renamed from: a */
    public static String m24763a(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next().getValue());
        }
        return stringBuffer.toString();
    }

    public void onFailure(AudioRecognizeRequest request, final ClientException clientException, final ServerException serverException, String response) {
        int code;
        if (response != null) {
            Log.i(f23029b, "tencent asr onFailure response.. :" + response);
        }
        if (clientException != null) {
            code = clientException.getCode();
            Log.i(f23029b, "tencent asr onFailure client:" + clientException);
        } else {
            code = 0;
        }
        if (serverException != null) {
            Log.i(f23029b, "tencent asr onFailure server:" + serverException);
        }
        this.f23030a.m24778m(code);
    }

    public void onSegmentSuccess(AudioRecognizeRequest request, AudioRecognizeResult result, int seq) {
        Log.i(f23029b, "语音流on segment success,segment seq =" + seq + "voiceid =" + result.getVoiceId() + "result = " + result.getText() + "startTime =" + result.getStartTime() + "endTime = " + result.getEndTime());
        this.f23030a.m24773h().put(String.valueOf(seq), result.getText());
        String strM24763a = m24763a(this.f23030a.m24773h());
        StringBuilder sb = new StringBuilder();
        sb.append("语音流segment total msg=");
        sb.append(strM24763a);
        Log.i(f23029b, sb.toString());
    }

    public void onSliceSuccess(AudioRecognizeRequest request, AudioRecognizeResult result, int seq) {
        Log.i(f23029b, "分片on slice success,slice seq =" + seq + "voiceid =" + result.getVoiceId() + "result = " + result.getText() + "startTime =" + result.getStartTime() + "endTime = " + result.getEndTime());
        this.f23030a.m24773h().put(String.valueOf(seq), result.getText());
    }

    public void onSuccess(AudioRecognizeRequest request, String result) {
        Log.i(f23029b, "识别结束, onSuccess::result = " + result);
        if (this.f23030a.m24775j()) {
            this.f23030a.m24779n(m24763a(this.f23030a.m24773h()));
        }
    }

    public C7394a(C7403j tencentAsr) {
        this.f23030a = tencentAsr;
    }
}
