package com.chaoxing.mobile.webapp.jsprotocal.login;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.study.account.OtherLoginActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OTHERS_LOGIN")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23077e extends AbstractC22898a {
    /* renamed from: G */
    public final void m92572G() {
        m91909j().startActivity(new Intent(m91909j(), (Class<?>) OtherLoginActivity.class));
    }

    public C23077e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (AccountManager.m97946E().m98013d0()) {
            C6518a.m23606k(m91909j(), "你当前已经登陆").m23623s();
        } else {
            m92572G();
        }
    }
}
