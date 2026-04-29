package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import jo.C35171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_APP_CONFIG")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22923c extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m91917r("CLIENT_APP_CONFIG", C22775j0.m91367f(this.f84530a.getApplicationContext(), C35171a.f132791c, ""));
    }

    public C22923c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
