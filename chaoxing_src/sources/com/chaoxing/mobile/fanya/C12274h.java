package com.chaoxing.mobile.fanya;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseActivity;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseKnowledgeActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.fanya.p229ui.TeacherCourseActivity;
import com.fanzhou.util.C26115u;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12274h {
    /* renamed from: b */
    public static void m47382b(Context context, String json) {
        m47383c(context, json, false);
    }

    /* renamed from: a */
    public static void m47381a(Context context, String json) {
        int iIndexOf;
        int iIndexOf2;
        Clazz clazz = new Clazz();
        Course course = new Course();
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("classid");
            String strOptString2 = jSONObject.optString("courseid");
            String strOptString3 = jSONObject.optString("bbsid");
            String strOptString4 = jSONObject.optString("coursename");
            String strOptString5 = jSONObject.optString("teacherfactor");
            String strOptString6 = jSONObject.optString("imageUrl");
            clazz.f23564id = strOptString;
            if (!C26115u.m106829l(strOptString) && (iIndexOf2 = strOptString.indexOf("_fy_")) > -1) {
                clazz.f23564id = strOptString.substring(iIndexOf2 + 4);
            }
            clazz.bbsid = strOptString3;
            course.f23564id = strOptString2;
            if (!C26115u.m106829l(strOptString2) && (iIndexOf = strOptString2.indexOf("_fy_")) > -1) {
                course.f23564id = strOptString2.substring(iIndexOf + 4);
            }
            int iOptInt = jSONObject.optInt("isMirror", 0);
            course.isMirror = iOptInt;
            if (iOptInt != 1) {
                C40267b.m163477b(null, null, null, null, null, null);
            }
            course.name = strOptString4;
            course.imageurl = strOptString6;
            course.teacherfactor = strOptString5;
            clazz.course = course;
            Intent intent = new Intent(context, (Class<?>) StudentCourseActivity.class);
            intent.putExtra("clazz", (Serializable) clazz);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m47383c(Context context, String json, boolean isKnowledge) {
        int iIndexOf;
        Course course = new Course();
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("courseid");
            String strOptString2 = jSONObject.optString("coursename");
            String strOptString3 = jSONObject.optString("teacherfactor");
            String strOptString4 = jSONObject.optString("imageUrl");
            course.f23564id = strOptString;
            if (!C26115u.m106829l(strOptString) && (iIndexOf = strOptString.indexOf("_fy_")) > -1) {
                course.f23564id = strOptString.substring(iIndexOf + 4);
            }
            int iOptInt = jSONObject.optInt("isMirror", 0);
            course.isMirror = iOptInt;
            if (iOptInt != 1) {
                C40267b.m163477b(null, null, null, null, null, null);
            }
            course.name = strOptString2;
            course.imageurl = strOptString4;
            course.teacherfactor = strOptString3;
            Intent intent = isKnowledge ? new Intent(context, (Class<?>) TeacherCourseKnowledgeActivity.class) : new Intent(context, (Class<?>) TeacherCourseActivity.class);
            C12265d.m47318b().m47322e("course", course);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
