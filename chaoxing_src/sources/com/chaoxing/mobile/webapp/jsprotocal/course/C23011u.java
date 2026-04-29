package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.p229ui.ClassTopicDiscussionActivity;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_DISCUSS_TASK")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23011u extends AbstractC22898a {
    /* renamed from: G */
    public final void m92340G(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt(CreateCourseActivity.f78417G, 0);
            JSONObject jSONObject2 = new JSONObject(jSONObject.optJSONObject("data").toString());
            String strOptString = jSONObject2.optString("courseId");
            String strOptString2 = jSONObject2.optString("classId");
            String strOptString3 = jSONObject2.optString("activeId", "");
            String strOptString4 = jSONObject2.optString("extraInfo");
            String strM93663e = C23365x.m93659c().m93663e(this.f84531b);
            Intent intent = new Intent(this.f84530a, (Class<?>) ClassTopicDiscussionActivity.class);
            Bundle bundle = new Bundle();
            Course course = new Course();
            course.f23564id = strOptString;
            Clazz clazz = new Clazz();
            clazz.f23564id = strOptString2;
            if (!C26117w.m106852d("0", strOptString3)) {
                ClassTask classTask = new ClassTask();
                classTask.setAid(strOptString3);
                bundle.putParcelable("editClassTask", classTask);
            }
            bundle.putParcelable("course", course);
            bundle.putString("extraInfo", strOptString4);
            bundle.putParcelable("curClazz", clazz);
            bundle.putInt("from", iOptInt);
            bundle.putString("webId", strM93663e);
            intent.putExtras(bundle);
            this.f84530a.startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23011u(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: H */
    private void m92339H(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m92340G(value);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92339H(value);
    }
}
