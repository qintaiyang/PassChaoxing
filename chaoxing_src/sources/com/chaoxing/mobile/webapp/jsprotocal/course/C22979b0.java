package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.chaoxing.fanya.aphone.p212ui.course.CoursePreparationListActivity;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_COURSE_SHARED_LIB")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22979b0 extends AbstractC22898a {

    /* renamed from: m */
    public static final int f84834m = 35208;

    /* renamed from: k */
    public String f84835k;

    /* renamed from: l */
    public String f84836l;

    /* renamed from: G */
    public void m92234G(String value) {
        try {
            if (C26117w.m106865q(value)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(value);
            this.f84835k = jSONObject.optString("courseId");
            this.f84836l = jSONObject.optString("courseName");
            int iOptInt = jSONObject.optInt(ResourceSelectorFragment.f79081U, 0);
            if (iOptInt != 0 && iOptInt != 1 && iOptInt != 2) {
                return;
            }
            Course course = new Course();
            course.f23564id = this.f84835k;
            course.name = this.f84836l;
            Intent intent = new Intent(this.f84530a, (Class<?>) CoursePreparationListActivity.class);
            intent.putExtra("course", (Parcelable) course);
            intent.putExtra(ResourceSelectorFragment.f79081U, iOptInt);
            m91904D(intent, f84834m);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C22979b0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 35208 && resultCode == -1) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("courseId", this.f84835k);
                jSONObject.put("courseName", this.f84836l);
                m91916q(jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92234G(value);
    }
}
