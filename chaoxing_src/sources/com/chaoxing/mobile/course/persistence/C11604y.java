package com.chaoxing.mobile.course.persistence;

import ax.C2815a;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26117w;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11604y {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.y$a */
    public class a extends C2815a<List<Resource>> {
        public a() {
        }
    }

    /* renamed from: b */
    public void m44705b(Result result) {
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

    /* renamed from: a */
    public Result m44704a(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        try {
            if (C26117w.m106867s(rawData)) {
                return result;
            }
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") != 1) {
                result.setStatus(1);
                result.setMessage(jSONObject.optString("errorMsg"));
                return result;
            }
            String strOptString = jSONObject.optString("msg");
            result.setStatus(1);
            result.setMessage(strOptString);
            result.setData((List) C40262a.m163449b(jSONObject.optJSONObject("data").optJSONArray("coursedata").toString(), new a().m2969g()));
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }
}
