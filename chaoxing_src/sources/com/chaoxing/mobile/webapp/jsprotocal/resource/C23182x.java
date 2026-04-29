package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import com.chaoxing.mobile.recent.C20742j;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SYNC_RECENT_USE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23182x extends AbstractC22898a {
    public C23182x(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m92988G() {
        C20742j.m82062g().m82069l(this.f84530a);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92988G();
    }
}
