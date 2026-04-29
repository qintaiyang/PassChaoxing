package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.group.p230ui.ContainerFragmentActivity;
import com.chaoxing.mobile.resource.ResourceActivity;
import com.chaoxing.mobile.resource.p246ui.HisSubscripeDataFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ABOUTUSER_COLLECTION")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23170l extends AbstractC22898a {
    /* renamed from: G */
    public final void m92953G(Activity mActivity, String realName, String puid) {
        Intent intent = new Intent(mActivity, (Class<?>) ContainerFragmentActivity.class);
        intent.putExtra("class", HisSubscripeDataFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putString("name", realName);
        bundle.putString("commonTitle", "收藏");
        bundle.putString("puid", puid);
        intent.putExtra("data", bundle);
        mActivity.startActivity(intent);
    }

    /* renamed from: H */
    public final void m92954H(Activity mActivity) {
        Intent intent = new Intent(mActivity, (Class<?>) ResourceActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowBackBtn", true);
        intent.putExtra("args", bundle);
        mActivity.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("puid");
            String strOptString = jSONObject.optString("realname");
            jSONObject.optInt("sex");
            if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), iOptInt + "")) {
                m92954H(this.f84530a);
                return;
            }
            if (iOptInt <= 0) {
                return;
            }
            m92953G(this.f84530a, strOptString, iOptInt + "");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23170l(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
