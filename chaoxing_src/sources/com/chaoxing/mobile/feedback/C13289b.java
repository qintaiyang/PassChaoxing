package com.chaoxing.mobile.feedback;

import com.chaoxing.android.log.C6335d;
import com.fanzhou.util.C26107m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.feedback.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13289b {

    /* renamed from: a */
    public static final String f45686a = "b";

    /* renamed from: a */
    public static List<FeedbackMessage> m51187a(String msgUrl, boolean isLogin) throws Exception {
        JSONArray jSONArray;
        String strM106675h = isLogin ? C26107m.m106675h(msgUrl) : C26107m.m106675h(msgUrl);
        C6335d.m22919d().mo22905d(f45686a, "feedback message str : " + strM106675h);
        if (strM106675h == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(strM106675h);
        if (!jSONObject.has("msg") || (jSONArray = jSONObject.getJSONArray("msg")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject2 = (JSONObject) jSONArray.opt(i11);
            if (jSONObject2 != null) {
                FeedbackMessage feedbackMessage = new FeedbackMessage();
                if (jSONObject2.has("id")) {
                    feedbackMessage.setId(jSONObject2.getInt("id"));
                }
                if (jSONObject2.has("type")) {
                    feedbackMessage.setMessageType(jSONObject2.getInt("type"));
                }
                if (jSONObject2.has("content")) {
                    feedbackMessage.setContent(jSONObject2.getString("content"));
                }
                if (jSONObject2.has("image")) {
                    feedbackMessage.setImageUrl(jSONObject2.getString("image"));
                }
                if (jSONObject2.has("imageName")) {
                    feedbackMessage.setImageName(jSONObject2.getString("imageName"));
                }
                if (jSONObject2.has("inserttime")) {
                    feedbackMessage.setTime(jSONObject2.getLong("inserttime"));
                }
                if (feedbackMessage.getImageUrl() == null || feedbackMessage.getImageUrl().trim().equals("")) {
                    feedbackMessage.setMediaType(1);
                } else {
                    feedbackMessage.setMediaType(0);
                }
                arrayList.add(feedbackMessage);
            }
        }
        return arrayList;
    }
}
