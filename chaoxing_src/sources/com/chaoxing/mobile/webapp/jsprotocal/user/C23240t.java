package com.chaoxing.mobile.webapp.jsprotocal.user;

import ae.C0133a;
import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_USERINFO")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23240t extends AbstractC22898a {
    public C23240t(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public void m93144G(String value) {
        m91916q(C0133a.m642g(AccountManager.m97946E().m97971G()));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93144G(value);
    }
}
