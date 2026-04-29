package com.xiaomi.push;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31975dz;
import com.xiaomi.push.service.XMJobService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(21)
/* renamed from: com.xiaomi.push.eb */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31978eb implements C31975dz.a {

    /* renamed from: a */
    JobScheduler f122490a;

    /* renamed from: a */
    Context f122491a;

    /* renamed from: a */
    private boolean f122492a = false;

    /* renamed from: a */
    public void m129474a(long j11) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f122491a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j11);
        builder.setOverrideDeadline(j11);
        builder.setRequiredNetworkType(1);
        AbstractC31818b.m128239c("schedule Job = " + builder.build().getId() + " in " + j11);
        this.f122490a.schedule(builder.build());
    }

    public C31978eb(Context context) {
        this.f122491a = context;
        this.f122490a = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.xiaomi.push.C31975dz.a
    /* renamed from: a */
    public void mo129465a(boolean z11) {
        if (z11 || this.f122492a) {
            long jM129682b = C32010fg.m129682b();
            if (z11) {
                mo129464a();
                jM129682b -= SystemClock.elapsedRealtime() % jM129682b;
            }
            this.f122492a = true;
            m129474a(jM129682b);
        }
    }

    @Override // com.xiaomi.push.C31975dz.a
    /* renamed from: a */
    public void mo129464a() {
        this.f122492a = false;
        this.f122490a.cancel(1);
    }

    @Override // com.xiaomi.push.C31975dz.a
    /* renamed from: a */
    public boolean mo129466a() {
        return this.f122492a;
    }
}
