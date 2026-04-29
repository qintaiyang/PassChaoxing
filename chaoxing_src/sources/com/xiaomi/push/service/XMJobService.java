package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C31975dz;
import com.xiaomi.push.C32097j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class XMJobService extends Service {

    /* renamed from: a */
    static Service f123836a;

    /* renamed from: a */
    private IBinder f123837a = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(21)
    /* renamed from: com.xiaomi.push.service.XMJobService$a */
    public static class JobServiceC32110a extends JobService {

        /* renamed from: a */
        Binder f123838a;

        /* renamed from: a */
        private Handler f123839a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.xiaomi.push.service.XMJobService$a$a */
        public static class a extends Handler {

            /* renamed from: a */
            JobService f123840a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(JobService jobService) {
                super(jobService.getMainLooper());
                this.f123840a = jobService;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (message.what == 1) {
                    JobParameters jobParameters = (JobParameters) message.obj;
                    AbstractC31818b.m128227a("Job finished " + jobParameters.getJobId());
                    this.f123840a.jobFinished(jobParameters, false);
                    if (jobParameters.getJobId() == 1) {
                        C31975dz.m129462a(false);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            AbstractC31818b.m128227a("Job started " + jobParameters.getJobId());
            Intent intent = new Intent(this, (Class<?>) XMPushService.class);
            intent.setAction("com.xiaomi.push.timer");
            intent.setPackage(getPackageName());
            startService(intent);
            if (this.f123839a == null) {
                this.f123839a = new a(this);
            }
            Handler handler = this.f123839a;
            handler.sendMessage(Message.obtain(handler, 1, jobParameters));
            return true;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            AbstractC31818b.m128227a("Job stop " + jobParameters.getJobId());
            return false;
        }

        public JobServiceC32110a(Service service) {
            this.f123838a = null;
            this.f123838a = (Binder) C31891aw.m128703a((Object) this, "onBind", new Intent());
            C31891aw.m128703a((Object) this, "attachBaseContext", service);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder iBinder = this.f123837a;
        return iBinder != null ? iBinder : new Binder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f123837a = new JobServiceC32110a(this).f123838a;
        f123836a = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f123836a = null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        int iOnStartCommand = super.onStartCommand(intent, i11, i12);
        if (C32097j.m130562a((Context) this)) {
            return iOnStartCommand;
        }
        return 2;
    }
}
