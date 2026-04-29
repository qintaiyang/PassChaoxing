package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.mobile.course.p225ui.NewTeacherClassGroupManagerActivity;
import com.chaoxing.mobile.fanya.p229ui.TeacherClassManagerActivity;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CLASSMANAGER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23012v extends AbstractC22898a {
    public C23012v(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106867s(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("courseId");
            String strOptString2 = jSONObject.optString("classId");
            String strOptString3 = jSONObject.optString("classManagerTitle");
            if (jSONObject.optInt(ResourceSelectorFragment.f79081U, 0) == 1) {
                NewTeacherClassGroupManagerActivity.m45421T6(this.f84530a, strOptString2, strOptString, strOptString3, null, 0);
            } else {
                TeacherClassManagerActivity.m50357v7(this.f84530a, strOptString2, strOptString, strOptString3, 0);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
