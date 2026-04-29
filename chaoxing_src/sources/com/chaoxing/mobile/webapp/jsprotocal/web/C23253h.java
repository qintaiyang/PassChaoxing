package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_EXIT_ALL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23253h extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        Intent intent = new Intent(this.f84530a, (Class<?>) MainTabActivity.class);
        intent.setFlags(67108864);
        intent.addFlags(536870912);
        this.f84530a.startActivity(intent);
    }

    public C23253h(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
