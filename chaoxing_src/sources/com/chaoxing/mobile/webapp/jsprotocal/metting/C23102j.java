package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.conferencesw.OnlineCourseVirtureBackGroundActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CXMEETING_SET_VIRTUALVIEW")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23102j extends AbstractC22898a {

    /* renamed from: k */
    public final int f85255k;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        Intent intent = new Intent(m91909j(), (Class<?>) OnlineCourseVirtureBackGroundActivity.class);
        intent.addFlags(131072);
        m91904D(intent, 1011);
    }

    public C23102j(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85255k = 1011;
    }
}
