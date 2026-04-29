package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectorActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_LESSON_CHOOSECHPATER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22993i0 extends AbstractC22898a {

    /* renamed from: k */
    public static final int f84864k = 4660;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.i0$a */
    public class a implements C13188j0.a {
        public a() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            JSONObject jSONObject;
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject = new JSONObject();
                jSONObject2.put("id", course.f23564id);
                jSONObject2.put("imageurl", course.imageurl);
                jSONObject2.put("name", course.name);
                JSONArray jSONArray = new JSONArray();
                if (chapterList != null && !chapterList.isEmpty()) {
                    Iterator<Knowledge> it = chapterList.iterator();
                    while (it.hasNext()) {
                        Knowledge next = it.next();
                        JSONObject jSONObject3 = new JSONObject();
                        String strM164724W0 = C40492a.m164724W0("", course.f23564id, next.f23564id, 0, 1, "false", "");
                        jSONObject3.put("id", next.f23564id);
                        jSONObject3.put("name", next.name);
                        jSONObject3.put("label", next.label);
                        jSONObject3.put("url", strM164724W0);
                        jSONArray.put(jSONObject3);
                    }
                }
                jSONObject2.put("chapterList", jSONArray);
                jSONObject.put("selectInfo", jSONObject2.toString());
            } catch (JSONException e11) {
                e = e11;
            }
            try {
                C22993i0.this.m91917r("CLIENT_LESSON_CHOOSECHPATER", jSONObject.toString());
            } catch (JSONException e12) {
                e = e12;
                e.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("courseId", "");
            String strOptString2 = jSONObject.optString("courseTitle");
            Course course = new Course();
            course.f23564id = strOptString;
            course.name = strOptString2;
            CourseChapterSelectorActivity.m49261i5(this.f84530a, course);
            C13188j0.m50812b().m50816e(new a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C22993i0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
