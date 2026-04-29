package com.chaoxing.mobile.resource.persistence;

import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.SubscribePublicCnt;
import com.chaoxing.mobile.resource.bean.RecommendResourceList;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26119y;
import com.google.gson.JsonSyntaxException;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.persistence.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21241g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.persistence.g$a */
    public class a extends C2815a<List<Resource>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.persistence.g$b */
    public class b extends C2815a<List<SubscribePublicCnt>> {
    }

    /* renamed from: a */
    public static Result<RecommendResourceList> m83882a(String ss2) {
        Result<RecommendResourceList> result = new Result<>();
        if (C33960f.m137127c(ss2)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.optInt("result") != 1) {
                result.setStatus(0);
                result.setMessage(jSONObject.optString("errorMsg"));
                return result;
            }
            result.setStatus(1);
            RecommendResourceList recommendResourceList = new RecommendResourceList();
            recommendResourceList.setPage(jSONObject.optInt("cpage"));
            recommendResourceList.setCount(jSONObject.optInt("count"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channelList");
            if (jSONArrayOptJSONArray != null) {
                recommendResourceList.setResourceList((List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new a().m2969g()));
            }
            if (recommendResourceList.getResourceList() == null) {
                recommendResourceList.setResourceList(new ArrayList());
            }
            result.setData(recommendResourceList);
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: b */
    public static Result<Resource> m83883b(String ss2) {
        Result<Resource> result = new Result<>();
        if (!C33960f.m137127c(ss2)) {
            try {
                JSONObject jSONObject = new JSONObject(ss2);
                if (jSONObject.optInt("result") == 1) {
                    result.setStatus(1);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                    if (jSONObjectOptJSONObject == null) {
                        return result;
                    }
                    result.setData(C21081a0.m83146f(jSONObjectOptJSONObject.toString()));
                    return result;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        result.setMessage("操作失败");
        return result;
    }

    /* renamed from: c */
    public static Result<List<SubscribePublicCnt>> m83884c(String ss2) {
        List<SubscribePublicCnt> list;
        Result<List<SubscribePublicCnt>> result = new Result<>();
        if (!C33960f.m137127c(ss2)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("msg");
                if (jSONArrayOptJSONArray != null && (list = (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new b().m2969g())) != null) {
                    result.setStatus(1);
                    result.setData(list);
                    return result;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: d */
    public static Result<Resource> m83885d(TMsg<Resource> data) {
        Result<Resource> result = new Result<>();
        if (data != null) {
            if (data.getResult() == 1) {
                if (data.getMsg() != null) {
                    result.setStatus(1);
                    result.setData(data.getMsg());
                    return result;
                }
                result.setStatus(0);
                result.setMessage(C26119y.m106895L(C8104e.m30969l().m30979m(), new JsonSyntaxException("")));
                return result;
            }
            result.setStatus(0);
            result.setMessage(data.getErrorMsg());
        }
        return result;
    }
}
