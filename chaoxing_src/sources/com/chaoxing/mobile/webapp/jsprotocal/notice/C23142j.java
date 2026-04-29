package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CHAT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23142j extends AbstractC22898a {
    public C23142j(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    private void m92702G(String jsonChatInfo) {
        if (!C26117w.m106865q(jsonChatInfo)) {
            try {
                JSONObject jSONObject = new JSONObject(jsonChatInfo);
                String strOptString = jSONObject.optString("groupId");
                String strOptString2 = jSONObject.optString("personId");
                Intent intent = new Intent(m91909j(), (Class<?>) ChattingActivity.class);
                if (!C26117w.m106867s(strOptString)) {
                    intent.putExtra("imGroupName", strOptString);
                } else if (!C26117w.m106867s(strOptString2)) {
                    intent.putExtra("imUsername", strOptString2);
                } else {
                    return;
                }
                m91909j().startActivity(intent);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92702G(value);
    }
}
