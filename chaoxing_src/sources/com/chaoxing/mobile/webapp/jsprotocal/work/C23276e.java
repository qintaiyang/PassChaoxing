package com.chaoxing.mobile.webapp.jsprotocal.work;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.mobileoa.schedule.ScheduleListActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_SCHEDULE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.work.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23276e extends AbstractC22898a {
    public C23276e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        C24204b.m98704Z();
        this.f84530a.startActivity(new Intent(this.f84530a, (Class<?>) ScheduleListActivity.class));
    }
}
