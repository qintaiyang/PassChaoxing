package uk;

import com.chaoxing.mobile.opencourse.OpenCourseRecommendInfo;
import com.fanzhou.document.NamedInfo;
import com.fanzhou.util.C26107m;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40542a {
    /* renamed from: c */
    public static void m164942c(C35200b pageInfo, JSONObject json) {
        pageInfo.m139993e(json.optInt("allCount"));
        pageInfo.m139994f(json.optInt("page"));
        pageInfo.m139995g(json.optInt("pageSize"));
        pageInfo.m139996h(json.optInt("pageCount"));
    }

    /* renamed from: a */
    public static C35200b m164940a(String url, List<NamedInfo> cataInfos) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return null;
        }
        C35200b c35200b = new C35200b();
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            if (jSONObject.optInt("result", 0) == 1) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("msg");
                m164942c(c35200b, jSONObject2);
                JSONArray jSONArray = jSONObject2.getJSONArray("list");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        NamedInfo namedInfo = new NamedInfo();
                        namedInfo.setName(jSONObjectOptJSONObject.optString("catename"));
                        namedInfo.setId(jSONObjectOptJSONObject.optInt("cataId"));
                        cataInfos.add(namedInfo);
                    }
                }
            }
            return c35200b;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return c35200b;
        }
    }

    /* renamed from: b */
    public static C35200b m164941b(String url, List<OpenCourseRecommendInfo> recommendInfos) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return null;
        }
        C35200b c35200b = new C35200b();
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            if (jSONObject.optInt("result", 0) == 1) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("msg");
                m164942c(c35200b, jSONObject2);
                JSONArray jSONArray = jSONObject2.getJSONArray("list");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        OpenCourseRecommendInfo openCourseRecommendInfo = new OpenCourseRecommendInfo();
                        openCourseRecommendInfo.setCollege(jSONObjectOptJSONObject.optString("college"));
                        openCourseRecommendInfo.setKeyword(jSONObjectOptJSONObject.optString("keyword"));
                        openCourseRecommendInfo.setLecturer(jSONObjectOptJSONObject.optString("lecturer"));
                        openCourseRecommendInfo.setLecturerCover(jSONObjectOptJSONObject.optString("lecturercover"));
                        openCourseRecommendInfo.setPeriod(jSONObjectOptJSONObject.optInt("period"));
                        openCourseRecommendInfo.setPosition(jSONObjectOptJSONObject.optString("position"));
                        openCourseRecommendInfo.setSearchtag(jSONObjectOptJSONObject.optString("searchtag"));
                        openCourseRecommendInfo.setSort(jSONObjectOptJSONObject.optString("sort"));
                        openCourseRecommendInfo.setSource(jSONObjectOptJSONObject.optString("source"));
                        openCourseRecommendInfo.setSummary(jSONObjectOptJSONObject.optString("summary"));
                        openCourseRecommendInfo.setVideobigcover(jSONObjectOptJSONObject.optString("videobigcover"));
                        openCourseRecommendInfo.setVideocover(jSONObjectOptJSONObject.optString("videocover"));
                        openCourseRecommendInfo.setVideoid(jSONObjectOptJSONObject.optInt("videoid"));
                        openCourseRecommendInfo.setVideoname(jSONObjectOptJSONObject.optString("videoname"));
                        openCourseRecommendInfo.setInstructors(jSONObjectOptJSONObject.optString("instructors"));
                        recommendInfos.add(openCourseRecommendInfo);
                    }
                }
            }
            return c35200b;
        } catch (Exception e11) {
            e11.printStackTrace();
            return c35200b;
        }
    }
}
