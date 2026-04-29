package com.chaoxing.mobile.course.persistence;

import ax.C2815a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ml.C37768e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11599t {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.t$a */
    public class a extends C2815a<List<Clazz>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.t$b */
    public class b extends C2815a<List<CourseAuthority>> {
        public b() {
        }
    }

    /* renamed from: a */
    public Data<Course> m44670a(String ss2) {
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        Data<Course> data = new Data<>();
        data.setResult(0);
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.has("error")) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(0);
                Course course = (Course) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), Course.class);
                if (C0117a.m582d(course.cpi)) {
                    course.cpi = C37768e.m155323q(C8104e.m30969l().m30979m()).m155333p(AccountManager.m97946E().m97969F().getUid(), course.f23564id);
                }
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("clazz");
                if (jSONObjectOptJSONObject != null) {
                    Collection<? extends Clazz> arrayList = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optString("data"), new a().m2969g());
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    ArrayList<Clazz> arrayList2 = new ArrayList<>();
                    course.clazzList = arrayList2;
                    arrayList2.addAll(arrayList);
                }
                data.setResult(1);
                data.setData(course);
            }
            return data;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return data;
        }
    }

    /* renamed from: b */
    public List<CourseAuthority> m44671b(String rawData) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    return (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new b().m2969g());
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public Result m44673d(String string) {
        Result result = new Result();
        result.setRawData(string);
        DataParser.parseResultStatus(C8104e.m30969l().m30979m(), result);
        return result;
    }

    /* renamed from: c */
    public CourseQrCode m44672c(String rawData) {
        if (C26117w.m106865q(rawData)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            return (CourseQrCode) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CourseQrCode.class);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
