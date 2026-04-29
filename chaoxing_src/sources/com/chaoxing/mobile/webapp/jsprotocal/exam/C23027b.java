package com.chaoxing.mobile.webapp.jsprotocal.exam;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.hyphenate.EMConnectionListener;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMLoginExtensionInfo;
import org.json.JSONException;
import org.json.JSONObject;
import p638hy.C33718c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_HYPHENATE_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23027b extends AbstractC22898a {

    /* renamed from: k */
    public int f85047k;

    /* renamed from: l */
    public EMConnectionListener f85048l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.b$a */
    public class a implements EMConnectionListener {
        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onLogout(int i11) {
            C33718c.m136562a(this, i11);
        }

        public a() {
        }

        @Override // com.hyphenate.EMConnectionListener
        public void onConnected() {
            C23027b.this.m92466I(1);
        }

        @Override // com.hyphenate.EMConnectionListener
        public void onDisconnected(int errorCode) {
            C23027b.this.m92466I(0);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onLogout(int i11, EMLoginExtensionInfo eMLoginExtensionInfo) {
            C33718c.m136563b(this, i11, eMLoginExtensionInfo);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onLogout(int i11, String str) {
            C33718c.m136564c(this, i11, str);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onOfflineMessageSyncFinish() {
            C33718c.m136565d(this);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onOfflineMessageSyncStart() {
            C33718c.m136566e(this);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onTokenExpired() {
            C33718c.m136567f(this);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onTokenWillExpire() {
            C33718c.m136568g(this);
        }
    }

    /* renamed from: H */
    public final void m92465H(String value) {
        try {
            int iOptInt = new JSONObject(value).optInt("enable", 0);
            this.f85047k = iOptInt;
            if (iOptInt == 1) {
                EMClient.getInstance().addConnectionListener(this.f85048l);
            } else {
                EMClient.getInstance().removeConnectionListener(this.f85048l);
            }
            if (EMClient.getInstance().isConnected()) {
                m92466I(1);
            } else {
                m92466I(0);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: I */
    public final void m92466I(int connectStatus) {
        if (this.f85047k == 1) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("connectStatus", connectStatus);
                m91916q(jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    public C23027b(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85047k = -1;
        this.f85048l = new a();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        EMClient.getInstance().removeConnectionListener(this.f85048l);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92465H(value);
    }
}
