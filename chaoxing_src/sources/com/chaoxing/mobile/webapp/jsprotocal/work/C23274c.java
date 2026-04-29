package com.chaoxing.mobile.webapp.jsprotocal.work;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.office.attendance.statistics.AttendanceStatisticsActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ATTENDANCE_STATISTICS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.work.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23274c extends AbstractC22898a {

    /* renamed from: k */
    public Activity f85845k;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        Intent intent = new Intent(this.f85845k, (Class<?>) AttendanceStatisticsActivity.class);
        intent.addFlags(268435456);
        this.f85845k.startActivity(intent);
    }

    public C23274c(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85845k = activity;
    }
}
