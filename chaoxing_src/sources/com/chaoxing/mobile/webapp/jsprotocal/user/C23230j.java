package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.p267ui.PersonAttentionActivity;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ABOUTUSER_FOCUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23230j extends AbstractC22898a {
    /* renamed from: G */
    public final void m93122G(Activity mActivity, Boolean isCurrentUser, Account userInfo) {
        Intent intent = new Intent(mActivity, (Class<?>) PersonAttentionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCurrentUser", isCurrentUser.booleanValue());
        bundle.putParcelable("user", userInfo);
        bundle.putInt("attentionType", 1);
        intent.putExtras(bundle);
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
            int iOptInt2 = jSONObject.optInt("sex");
            boolean zM106852d = C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), iOptInt + "");
            Account account = new Account();
            account.setPuid(iOptInt + "");
            account.setName(strOptString);
            account.setSex(iOptInt2);
            m93122G(this.f84530a, Boolean.valueOf(zM106852d), account);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23230j(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
