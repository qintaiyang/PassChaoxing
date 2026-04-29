package com.chaoxing.mobile.webapp.jsprotocal.subject;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivity;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_RESCOMMENT_EDIT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23216g extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85660k = 1;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (value == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("TopicId");
            String strOptString2 = jSONObject.optString("groupid");
            String strOptString3 = jSONObject.optString("Groupbbsid");
            String strOptString4 = jSONObject.optString("uuid");
            Group group = new Group();
            group.setBbsid(strOptString3);
            group.setId(strOptString2);
            Intent intent = new Intent(this.f84530a, (Class<?>) CreateTopicActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("topicId", strOptString);
            bundle.putString("uuid", strOptString4);
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
            bundle.putInt("from", C10883e.f36886v0);
            intent.putExtra("args", bundle);
            m91910k().startActivityForResult(intent, 1);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23216g(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1) {
            this.f84533d.m106554x("CLIENT_REFRESH_EVENT");
        }
    }
}
