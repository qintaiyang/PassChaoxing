package com.chaoxing.fanya.common.model;

import com.chaoxing.aicore.request.CozeBaseRequester;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VideoTest extends BaseGearBean {
    private static final long serialVersionUID = 6978815009946354540L;
    public boolean answered;
    public String description;
    public int endTime;
    public String errorReportUrl;
    public String memberinfo;
    public ArrayList<Map<String, String>> options;
    public String questionType;
    public int resourceId;
    public int startTime;
    public String validationUrl;

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public void parseJsonData() {
        this.options = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = getJsonData().optJSONArray("options");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            HashMap map = new HashMap();
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
            String strOptString = jSONObjectOptJSONObject.optString("name");
            String strOptString2 = jSONObjectOptJSONObject.optString("description");
            String str = jSONObjectOptJSONObject.optBoolean("isRight") ? StudyStatistics.RIGHT : "wrong";
            map.put("name", strOptString);
            map.put("description", strOptString2);
            map.put(CozeBaseRequester.f17206q, str);
            map.put("questionType", this.questionType);
            this.options.add(map);
        }
    }
}
