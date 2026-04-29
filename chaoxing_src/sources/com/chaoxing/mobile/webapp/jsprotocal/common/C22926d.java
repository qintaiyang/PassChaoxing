package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CAN_PAY")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22926d extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        WebClient webClient;
        if (!C39327a.f143035m || (webClient = this.f84533d) == null) {
            return;
        }
        webClient.m106555y(this.f84532c, "1");
    }

    public C22926d(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84532c = "CLIENT_CAN_PAY";
    }
}
