package com.chaoxing.aicore.persistent.message.revert;

import android.text.TextUtils;
import com.alipay.sdk.widget.C3978d;
import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p363u5.AbstractC7384m;
import p363u5.C7379h;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5289e extends AbstractC5300p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.revert.e$a */
    public class a extends ax.a<List<FindAgent>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.revert.e$b */
    public class b extends ax.a<List<StudentAffairsRobot>> {
    }

    /* renamed from: d */
    public static List<FindAgent> m16201d(String json) {
        try {
            return (List) C7905a.m26114b(json, new a().g());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static List<AiGuideQuestion> m16202e(String json) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(json);
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(C3978d.f8041v);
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
    public static List<StudentAffairsRobot> m16203f(String json) {
        try {
            return (List) C7905a.m26114b(json, new b().g());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: a */
    public boolean mo16199a(MessageType messageType) {
        return messageType == MessageType.GUIDE;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: c */
    public AbstractC7384m mo16200c(AiMessageCache messageCache) throws Exception {
        JSONObject jSONObject = new JSONObject(messageCache.getMsg());
        int iOptInt = jSONObject.optInt("guide_type", 0);
        String strOptString = jSONObject.optString("desc");
        String strOptString2 = jSONObject.optString("questions");
        String strOptString3 = jSONObject.optString("fid");
        String strOptString4 = jSONObject.optString("robots");
        String strOptString5 = jSONObject.optString("practiceAgents");
        List<AiGuideQuestion> listM16202e = !TextUtils.isEmpty(strOptString2) ? m16202e(strOptString2) : null;
        List<StudentAffairsRobot> listM16203f = !TextUtils.isEmpty(strOptString4) ? m16203f(strOptString4) : null;
        List<FindAgent> listM16201d = TextUtils.isEmpty(strOptString5) ? null : m16201d(strOptString5);
        C7379h c7379hM16124d = C5281m.m16124d(messageCache.getMsg_id());
        c7379hM16124d.m24635G0(iOptInt);
        c7379hM16124d.m24633E0(strOptString);
        c7379hM16124d.m24637I0(listM16202e);
        c7379hM16124d.m24634F0(strOptString3);
        c7379hM16124d.m24638J0(listM16203f);
        c7379hM16124d.m24636H0(listM16201d);
        return c7379hM16124d;
    }
}
