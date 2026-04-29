package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_IM_ADD_PERSON_TO_GROUP")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23139g extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.g$a */
    public class a extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ Context f85359a;

        /* renamed from: b */
        public final /* synthetic */ String f85360b;

        public a(final Context val$context, final String val$groupId) {
            this.f85359a = val$context;
            this.f85360b = val$groupId;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C23139g.this.f84533d == null || C23139g.this.m91909j() == null || C23139g.this.m91909j().isFinishing()) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() == 1) {
                Intent intent = new Intent(this.f85359a, (Class<?>) ChattingActivity.class);
                intent.addFlags(268435456);
                intent.putExtra("imGroupName", this.f85360b);
                this.f85359a.startActivity(intent);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("result", tData.getResult());
                jSONObject.put("errorMsg", tData.getErrorMsg());
                C23139g.this.f84533d.m106555y(C23139g.this.f84532c, jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws Exception {
        try {
            String strOptString = new JSONObject(value).optString("groupId");
            if (C26117w.m106867s(strOptString)) {
                throw new Exception("groupId is null");
            }
            new C8709e2(this.f84530a, new SelPersonInfo(), new a(this.f84530a.getApplicationContext(), strOptString)).m33064B(strOptString);
        } catch (Exception e11) {
            e11.printStackTrace();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("result", 0);
                this.f84533d.m106555y(this.f84532c, jSONObject.toString());
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
    }

    public C23139g(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
