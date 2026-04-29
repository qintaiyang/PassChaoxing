package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.fanya.p229ui.HomeworkStudentsActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_TEACHER_OPEN_COMPLETE_PROCESS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23004o extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("courseid");
            String strOptString2 = jSONObject.optString("clazzid");
            String strOptString3 = jSONObject.optString("knowledgeid");
            String strOptString4 = jSONObject.optString("jobid");
            int iOptInt = jSONObject.optInt("totalstu");
            Intent intent = new Intent(this.f84530a, (Class<?>) HomeworkStudentsActivity.class);
            intent.putExtra("courseid", strOptString);
            intent.putExtra("clazzid", strOptString2);
            intent.putExtra("knowledgeid", strOptString3);
            intent.putExtra("jobid", strOptString4);
            intent.putExtra("students", iOptInt);
            this.f84530a.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23004o(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
