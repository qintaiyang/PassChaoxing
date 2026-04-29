package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.group.p230ui.ContainerFragmentActivity;
import com.chaoxing.mobile.resource.p246ui.HisSubscripeDataFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.taobao.accs.common.Constants;
import org.json.JSONObject;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_USER_SUBSCRIBES")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23174p extends AbstractC22898a {
    /* renamed from: G */
    public final void m92956G(String uid, String name) {
        Intent intent = new Intent(this.f84530a, (Class<?>) ContainerFragmentActivity.class);
        intent.putExtra("class", HisSubscripeDataFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putString("uid", uid);
        bundle.putString("name", name);
        intent.putExtra("data", bundle);
        this.f84530a.startActivity(intent);
    }

    public C23174p(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(value).optJSONObject(Constants.KEY_USER_ID);
            m92956G(jSONObjectOptJSONObject.optString("uid"), jSONObjectOptJSONObject.optString(C40304w.f146832l));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
