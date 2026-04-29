package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.text.TextUtils;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.KnowledgeGraphActivity;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.TeacherKnowledgeGraphActivity;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_KNOWLEDGE_GRAPH_PAGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23009s extends AbstractC22898a {
    /* renamed from: G */
    public final void m92334G(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("courseId");
            String strOptString2 = jSONObject.optString("clazzId");
            String strOptString3 = jSONObject.optString("cpi");
            String strOptString4 = jSONObject.optString("topicId");
            String strOptString5 = jSONObject.optString(C14138b0.f48525g);
            String strOptString6 = jSONObject.optString("belongSchoolId");
            String strOptString7 = jSONObject.optString("courseName");
            String strOptString8 = jSONObject.optString("bbsId");
            String strOptString9 = jSONObject.optString("ut");
            if (strOptString9.equals("t")) {
                TeacherKnowledgeGraphActivity.m27333G5(new TeacherKnowledgeGraphActivity.Params(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString8, null, strOptString7, strOptString6), m91909j());
            } else if (strOptString9.equals("s")) {
                KnowledgeGraphActivity.m27260G5(new KnowledgeGraphActivity.Params(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString8, null, strOptString7, strOptString6), m91909j());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23009s(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        m92334G(value);
    }
}
