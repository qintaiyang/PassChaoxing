package p1062wu;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5806l;
import com.chaoxing.aicore.persistent.message.C5807m;
import org.json.JSONException;
import org.json.JSONObject;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;
import p978u5.C40461t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wu.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41239d {
    /* renamed from: a */
    public static AbstractC40454m m166794a(String msgId, String json) {
        try {
            AiData aiData = (AiData) C41869a.m169301a(json, AiData.class);
            String answerType = aiData.getAnswerType();
            if (TextUtils.equals(answerType, C5807m.f17075d) || TextUtils.equals(answerType, "TEXT")) {
                aiData.setAnswer(m166795b(aiData.getAnswer()));
            }
            AbstractC40454m abstractC40454mMo19380b = C5806l.m19378c().mo19380b(null, msgId, aiData);
            if (TextUtils.isEmpty(answerType) && (abstractC40454mMo19380b instanceof C40461t)) {
                ((C40461t) abstractC40454mMo19380b).m164531w0().setAnswer(m166795b(aiData.getAnswer()));
            }
            if (abstractC40454mMo19380b != null) {
                abstractC40454mMo19380b.m164465c0(AiPlatform.cx_chat);
            }
            return abstractC40454mMo19380b;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m166795b(String answer) {
        try {
            return new JSONObject(answer).optString("responseText");
        } catch (JSONException unused) {
            return answer;
        }
    }
}
