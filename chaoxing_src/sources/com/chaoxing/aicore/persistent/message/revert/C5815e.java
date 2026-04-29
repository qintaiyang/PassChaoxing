package com.chaoxing.aicore.persistent.message.revert;

import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;
import p978u5.C40449h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5815e extends AbstractC5826p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.revert.e$a */
    public class a extends C2815a<List<FindAgent>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.revert.e$b */
    public class b extends C2815a<List<StudentAffairsRobot>> {
    }

    /* renamed from: d */
    public static List<FindAgent> m19461d(String json) {
        try {
            return (List) C41869a.m169302b(json, new a().m2969g());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static List<AiGuideQuestion> m19462e(String json) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(json);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("title");
                    if (TextUtils.isEmpty(strOptString)) {
                        strOptString = jSONObjectOptJSONObject.optString("question");
                    }
                    String strOptString2 = jSONObjectOptJSONObject.optString("id");
                    AiGuideQuestion aiGuideQuestion = new AiGuideQuestion();
                    aiGuideQuestion.setId(strOptString2);
                    aiGuideQuestion.setTitle(strOptString);
                    arrayList.add(aiGuideQuestion);
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    /* renamed from: f */
    public static List<StudentAffairsRobot> m19463f(String json) {
        try {
            return (List) C41869a.m169302b(json, new b().m2969g());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: a */
    public boolean mo19459a(MessageType messageType) {
        return messageType == MessageType.GUIDE;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: c */
    public AbstractC40454m mo19460c(AiMessageCache messageCache) throws Exception {
        JSONObject jSONObject = new JSONObject(messageCache.getMsg());
        int iOptInt = jSONObject.optInt("guide_type", 0);
        String strOptString = jSONObject.optString(SocialConstants.PARAM_APP_DESC);
        String strOptString2 = jSONObject.optString("questions");
        String strOptString3 = jSONObject.optString("fid");
        String strOptString4 = jSONObject.optString("robots");
        String strOptString5 = jSONObject.optString("practiceAgents");
        List<AiGuideQuestion> listM19462e = !TextUtils.isEmpty(strOptString2) ? m19462e(strOptString2) : null;
        List<StudentAffairsRobot> listM19463f = !TextUtils.isEmpty(strOptString4) ? m19463f(strOptString4) : null;
        List<FindAgent> listM19461d = TextUtils.isEmpty(strOptString5) ? null : m19461d(strOptString5);
        C40449h c40449hM19384d = C5807m.m19384d(messageCache.getMsg_id());
        c40449hM19384d.m164413G0(iOptInt);
        c40449hM19384d.m164411E0(strOptString);
        c40449hM19384d.m164415I0(listM19462e);
        c40449hM19384d.m164412F0(strOptString3);
        c40449hM19384d.m164416J0(listM19463f);
        c40449hM19384d.m164414H0(listM19461d);
        return c40449hM19384d;
    }
}
