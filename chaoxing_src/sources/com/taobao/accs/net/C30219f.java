package com.taobao.accs.net;

import android.annotation.SuppressLint;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.taobao.accs.internal.AccsJobService;
import com.umeng.analytics.pro.C30841k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.net.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30219f extends AbstractC30220g {

    /* renamed from: c */
    private JobScheduler f114967c;

    @Override // com.taobao.accs.net.AbstractC30220g
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void mo122396a(int i11) {
        if (this.f114967c == null) {
            this.f114967c = (JobScheduler) this.f114970a.getSystemService("jobscheduler");
        }
        this.f114967c.cancel(C30841k.f118476b);
        long j11 = i11 * 1000;
        this.f114967c.schedule(new JobInfo.Builder(C30841k.f118476b, new ComponentName(this.f114970a.getPackageName(), AccsJobService.class.getName())).setMinimumLatency(j11).setOverrideDeadline(j11).setRequiredNetworkType(1).build());
    }

    public C30219f(Context context) {
        super(context);
    }
}
