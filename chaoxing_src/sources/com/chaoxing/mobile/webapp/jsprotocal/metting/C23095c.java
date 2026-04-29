package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CLOSE_KETANGFEEDBACK")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23095c extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        this.f84530a.finish();
    }

    public C23095c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
