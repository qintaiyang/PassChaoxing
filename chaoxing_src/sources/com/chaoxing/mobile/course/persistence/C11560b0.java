package com.chaoxing.mobile.course.persistence;

import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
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
/* renamed from: com.chaoxing.mobile.course.persistence.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11560b0 {
    /* renamed from: c */
    public void m44318c(Result result) {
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
    public final List<Resource> m44316a(List<Resource> courses) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : courses) {
            if (resource != null) {
                Object contents = resource.getContents();
                if ((contents instanceof Course) && ((Course) contents).roletype == 1) {
                    arrayList.add(resource);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public Result m44317b(String rawData, int mode) {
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
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channelList");
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    Resource resourceM83997d = C21267t.m83997d(jSONArrayOptJSONArray.optJSONObject(i11));
                    resourceM83997d.setOwner(AccountManager.m97946E().m97969F().getUid());
                    arrayList.add(resourceM83997d);
                }
            }
            if (mode == 26929) {
                result.setData(m44316a(arrayList));
                return result;
            }
            result.setData(arrayList);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }
}
