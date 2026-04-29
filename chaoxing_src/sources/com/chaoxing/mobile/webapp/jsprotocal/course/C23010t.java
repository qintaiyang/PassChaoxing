package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.mobile.fanya.C12262a;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ACTIVE_REPOSITORY")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23010t extends AbstractC22898a {

    /* renamed from: k */
    public static final int f84917k = 16528;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.t$a */
    public class a implements C12262a.a {
        public a() {
        }

        @Override // com.chaoxing.mobile.fanya.C12262a.a
        /* renamed from: a */
        public void mo36509a(List<ClassTask> chooseList) {
            C23010t.this.m92338J(chooseList);
        }
    }

    /* renamed from: H */
    public final void m92337H(String courseId, String classId, String extraInfo) {
        C12262a.m47289a(this.f84530a, courseId, classId, extraInfo, new a());
    }

    /* renamed from: J */
    public final void m92338J(List<ClassTask> chooseList) {
        if (chooseList == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(chooseList);
        try {
            String strM107913D = C41243d.m166798a().m107913D(arrayList);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("selectInfo", strM107913D);
            m91916q(jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23010t(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: I */
    private void m92336I(String value) {
        try {
            if (C26117w.m106867s(value)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(value);
            m92337H(jSONObject.optString("courseId"), jSONObject.optString("classId"), jSONObject.optString("extraInfo"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92336I(value);
    }
}
