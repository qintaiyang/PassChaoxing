package com.chaoxing.mobile.course.persistence;

import ax.C2815a;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11587l {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.l$a */
    public class a extends C2815a<List<CourseAuthority>> {
        public a() {
        }
    }

    /* renamed from: e */
    public void m44567e(Result result) {
        try {
            SimpleData simpleData = (SimpleData) C41243d.m166798a().m107935r(result.getRawData(), SimpleData.class);
            if (simpleData != null) {
                if (simpleData.getResult() == 1) {
                    result.setStatus(1);
                    result.setMessage(simpleData.getMsg());
                } else {
                    result.setStatus(0);
                    result.setMessage(simpleData.getErrorMsg());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(e11.getMessage());
        }
    }

    /* renamed from: c */
    public List<CourseAuthority> m44565c(String rawData) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    return (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new a().m2969g());
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m44563a(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106867s(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            boolean zOptBoolean = jSONObject.optBoolean("status");
            String strOptString = jSONObject.optString("msg");
            result.setStatus(zOptBoolean ? 1 : 0);
            result.setMessage(strOptString);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m44564b(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106867s(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            result.setStatus(iOptInt);
            if (iOptInt == 1) {
                result.setData(Integer.valueOf(jSONObject.optInt("data")));
            } else {
                result.setMessage(jSONObject.optString("errorMsg"));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public void m44566d(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            int iOptInt2 = jSONObject.optJSONObject("data").optInt("activityTranMode");
            if (iOptInt == 1) {
                result.setStatus(1);
                result.setMessage(strOptString);
                result.setData(Integer.valueOf(iOptInt2));
            } else {
                String strOptString2 = jSONObject.optString("errorMsg");
                result.setStatus(0);
                result.setMessage(strOptString2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
