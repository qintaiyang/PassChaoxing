package com.chaoxing.mobile.resource;

import com.chaoxing.mobile.resource.flower.SubFlowerData;
import com.fanzhou.util.C26117w;
import java.util.List;
import ml.C37777n;
import ml.C37778o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21267t {
    /* renamed from: f */
    public static int m83999f(String jsonString, List<Resource> resources) {
        return m84000g(jsonString, resources, null);
    }

    /* renamed from: a */
    public static void m83994a(List<String> resourceKeys, String jsonStr, List<SubFlowerData> flowerDatas) {
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            for (int i11 = 0; i11 < resourceKeys.size(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(resourceKeys.get(i11));
                if (jSONObjectOptJSONObject != null) {
                    SubFlowerData subFlowerData = new SubFlowerData();
                    subFlowerData.setKey(resourceKeys.get(i11));
                    subFlowerData.setPraiseCount(jSONObjectOptJSONObject.optInt(C37777n.f139416o));
                    subFlowerData.setReadCount(jSONObjectOptJSONObject.optInt(C37777n.f139418q));
                    subFlowerData.setSubCount(jSONObjectOptJSONObject.optInt(C37777n.f139415n));
                    subFlowerData.setTopicCount(jSONObjectOptJSONObject.optInt("topicCount"));
                    flowerDatas.add(subFlowerData);
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static Resource m83995b(String jsonStr) {
        try {
            return m83997d(new JSONObject(jsonStr));
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static Resource m83996c(String jsonStr) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(jsonStr);
        } catch (Exception e11) {
            e11.printStackTrace();
            jSONObject = null;
        }
        return m83997d(jSONObject);
    }

    /* renamed from: d */
    public static Resource m83997d(JSONObject object) {
        if (object == null) {
            return null;
        }
        Resource resource = new Resource();
        resource.setCataid(object.optString("cataid"));
        resource.setCataName(object.optString("cataName"));
        resource.setContent(object.optJSONObject("content").toString());
        resource.setKey(object.optString("key"));
        resource.setTopsign(object.optInt("topsign"));
        resource.setCfid(object.optLong("cfid", -1L));
        resource.setSubscriberCnt(object.optInt("subscriberCnt"));
        resource.setPraiseCnt(object.optInt("praiseCnt"));
        resource.setId(object.optString("id"));
        resource.setExtInfo(object.optString("extInfo"));
        return resource;
    }

    /* renamed from: e */
    public static void m83998e(List<Resource> resources, JSONArray array) {
        if (array == null || array.length() <= 0) {
            return;
        }
        for (int i11 = 0; i11 < array.length(); i11++) {
            try {
                Resource resourceM83997d = m83997d(array.getJSONObject(i11));
                if (resourceM83997d != null) {
                    resources.add(resourceM83997d);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public static int m84000g(String jsonString, List<Resource> resources, List<ResControl> resControls) {
        int i11 = 0;
        if (C26117w.m106867s(jsonString)) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            int iOptInt = jSONObject.optInt("result");
            if (iOptInt == 1) {
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("customFolderList");
                    if (resources != null && jSONArrayOptJSONArray != null) {
                        for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                            if (jSONObjectOptJSONObject != null) {
                                resources.add(m83997d(jSONObjectOptJSONObject));
                            }
                        }
                    }
                    m83998e(resources, jSONObject.optJSONArray("topsignChannelList"));
                    m83998e(resources, jSONObject.optJSONArray("fixChannelList"));
                    m83998e(resources, jSONObject.optJSONArray("channelList"));
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("cataChannelList");
                    if (resControls != null && jSONArrayOptJSONArray2 != null) {
                        while (i11 < jSONArrayOptJSONArray2.length()) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i11);
                            ResControl resControl = new ResControl();
                            resControl.setAccountKey(jSONObjectOptJSONObject2.optString(C37778o.f139430l));
                            resControl.setAvailable(jSONObjectOptJSONObject2.optInt("available"));
                            resControl.setCataName(jSONObjectOptJSONObject2.optString("cataName"));
                            resControl.setCataid(jSONObjectOptJSONObject2.optString("cataid"));
                            resControl.setLoginId(jSONObjectOptJSONObject2.optInt("loginId"));
                            resControl.setLoginUrl(jSONObjectOptJSONObject2.optString("loginUrl"));
                            resControl.setNeedLogin(jSONObjectOptJSONObject2.optInt("needLogin"));
                            resControl.setOtherConfig(jSONObjectOptJSONObject2.optString("otherConfig"));
                            resControl.setUsable(jSONObjectOptJSONObject2.optString("usable"));
                            resControls.add(resControl);
                            i11++;
                        }
                    }
                } catch (JSONException e11) {
                    e = e11;
                    i11 = iOptInt;
                    e.printStackTrace();
                    return i11;
                }
            }
            return iOptInt;
        } catch (JSONException e12) {
            e = e12;
        }
    }
}
