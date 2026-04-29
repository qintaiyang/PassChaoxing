package com.chaoxing.mobile.webapp.jsprotocal.course;

import ae.C0133a;
import android.app.Activity;
import android.content.Intent;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCurriculumCourseActivity;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.course.bean.Curriculum;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import org.json.JSONObject;
import p921rh.C39569b;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_STU_CURRICULUM_DETAIL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22981c0 extends AbstractC22898a {

    /* renamed from: k */
    public static final int f84843k = 61185;

    public C22981c0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (data != null && data.getBooleanExtra("curriculumChanged", false)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("typeflag", C23252g.f85771x);
                jSONObject.put(C39569b.a.f143600m, new JSONObject());
                m91917r("CLIENT_WEB_EXTRAINFO", jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        Curriculum curriculum;
        if (!C33960f.m137127c(value) && (curriculum = (Curriculum) C0133a.m637b(value, Curriculum.class)) != null) {
            if (curriculum.getIsMirror() == 1) {
                if (!C26117w.m106852d("0", curriculum.getFid()) && !C26117w.m106865q(curriculum.getFid())) {
                    C8528c.m32296c(curriculum.getFid());
                } else {
                    C8528c.m32295b();
                }
            } else {
                C40267b.m163477b(null, null, null, null, null, null);
            }
            Intent intent = new Intent(this.f84530a, (Class<?>) StudentCurriculumCourseActivity.class);
            intent.putExtra("curriculum", curriculum);
            m91910k().startActivityForResult(intent, 61185);
        }
    }
}
