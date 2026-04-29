package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C23017d.f84936i)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23133a extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85337k = 35216;

    /* renamed from: G */
    public final void m92675G(String json) {
        try {
            new JSONObject(json).optInt("maxSelectLimitCount");
            Intent intent = new Intent(this.f84530a, (Class<?>) MyChatGroupsActivity.class);
            intent.putExtra(C10883e.f36843a, C10883e.f36879s);
            intent.putExtra("choiceModel", true);
            m91904D(intent, f85337k);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H */
    public void m92676H(ArrayList<ConversationInfo> listChatGroup) {
        if (listChatGroup == null) {
            return;
        }
        try {
            String strM107913D = C41243d.m166798a().m107913D(listChatGroup);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("selectInfo", strM107913D);
            m91916q(jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23133a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        int size;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 35216 && resultCode == -1 && data != null) {
            ArrayList<ConversationInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra == null) {
                size = 0;
            } else {
                size = parcelableArrayListExtra.size();
            }
            if (size > 10) {
                C6518a.m23606k(this.f84530a, "选择群聊数最多为10").m23623s();
            } else {
                m92676H(parcelableArrayListExtra);
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m92675G(value);
    }
}
