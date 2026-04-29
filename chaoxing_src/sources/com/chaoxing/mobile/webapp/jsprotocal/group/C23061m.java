package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.FragmentContainerActivity;
import com.chaoxing.mobile.login.personalInfo.AddedGroupFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.taobao.accs.common.Constants;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ABOUTUSER_GROUPS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23061m extends AbstractC22898a {
    /* renamed from: G */
    public final void m92542G(Activity mActivity, int addedGroupCount, String title, Account userInfo) {
        Intent intent = new Intent(mActivity, (Class<?>) FragmentContainerActivity.class);
        intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, AddedGroupFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putParcelable(Constants.KEY_USER_ID, userInfo);
        bundle.putInt("addedGroupCount", addedGroupCount);
        bundle.putString("title", title);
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
            String puid = AccountManager.m97946E().m97969F().getPuid();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iOptInt);
            sb2.append("");
            String string = C26117w.m106852d(puid, sb2.toString()) ? this.f84530a.getString(C8207R.string.something_xuexitong_myAddedGroup) : iOptInt2 == 0 ? this.f84530a.getString(C8207R.string.something_xuexitong_herAddedGroup) : iOptInt2 == 1 ? this.f84530a.getString(C8207R.string.something_xuexitong_hisAddedGroup) : this.f84530a.getString(C8207R.string.something_xuexitong_taAddedGroup);
            Account account = new Account();
            account.setPuid(iOptInt + "");
            account.setName(strOptString);
            account.setSex(iOptInt2);
            m92542G(this.f84530a, 0, string, account);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23061m(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
