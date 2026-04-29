package cn.fly.mcl.tcp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.commons.C2721ac;
import cn.fly.commons.C2792r;
import cn.fly.mcl.p034b.C2806a;
import cn.fly.mcl.p035c.C2809b;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.UIHandler;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.mcl.tcp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2813b {

    /* renamed from: a */
    private static volatile C2813b f3321a;

    /* renamed from: d */
    private ScheduledExecutorService f3324d;

    /* renamed from: e */
    private ScheduledFuture f3325e;

    /* renamed from: c */
    private int f3323c = -1;

    /* renamed from: b */
    private Context f3322b = FlySDK.getContext();

    /* renamed from: cn.fly.mcl.tcp.b$3, reason: invalid class name */
    public class AnonymousClass3 extends BroadcastReceiver {
        public AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, final Intent intent) {
            try {
                C2721ac.f2838a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.b.3.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                                DH.requester(context).checkNetworkAvailableForce(true).request(new DH.DHResponder() { // from class: cn.fly.mcl.tcp.b.3.1.1
                                    public void onResponse(DH.DHResponse dHResponse) {
                                        C2813b.this.m3564a(dHResponse.checkNetworkAvailableForce(new int[0]));
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            C2809b.m3533a().m3536a(th);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            } catch (Throwable th) {
                C2809b.m3533a().m3536a(th);
            }
        }
    }

    /* renamed from: c */
    public boolean m3567c() {
        boolean zCancel = false;
        try {
            ScheduledFuture scheduledFuture = this.f3325e;
            if (scheduledFuture == null) {
                return false;
            }
            zCancel = scheduledFuture.cancel(true);
            C2809b.m3533a().m3537b("TP HB cancel: " + zCancel);
            return zCancel;
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
            return zCancel;
        }
    }

    /* renamed from: d */
    private BroadcastReceiver m3565d() {
        return new AnonymousClass3();
    }

    private C2813b() {
        C2792r.m3350a(m3565d(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f3324d = Executors.newSingleThreadScheduledExecutor();
    }

    /* renamed from: a */
    public static C2813b m3560a() {
        if (f3321a == null) {
            synchronized (C2813b.class) {
                try {
                    if (f3321a == null) {
                        f3321a = new C2813b();
                    }
                } finally {
                }
            }
        }
        return f3321a;
    }

    /* renamed from: b */
    public void m3566b() {
        try {
            m3567c();
            this.f3325e = this.f3324d.scheduleWithFixedDelay(new Runnable() { // from class: cn.fly.mcl.tcp.b.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (!C2819h.m3607b().m3642c() || !C2819h.m3607b().m3635a(2000, 0)) {
                        C2813b.this.m3563a(new cn.fly.tools.utils.d<Void>() { // from class: cn.fly.mcl.tcp.b.1.1
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public void m3568a(Void r1) {
                            }
                        });
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } else {
                        C2809b.m3533a().m3537b("TP HB tcp send ping success");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }, 0L, C2819h.m3607b().f3356e, TimeUnit.SECONDS);
        } catch (Throwable th) {
            C2809b.m3533a().m3535a("TP HB timer error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3564a(boolean z) {
        C2809b.m3533a().m3537b("TP HB onNetworkChanged. avail: " + z + ", last: " + this.f3323c);
        int i2 = this.f3323c;
        if (i2 == -1) {
            this.f3323c = i2 + 1;
        } else if (z) {
            if (C2819h.m3607b().m3642c()) {
                C2809b.m3533a().m3537b("TP HB tcp status: true");
            } else {
                UIHandler.sendEmptyMessageDelayed(0, 200L, new Handler.Callback() { // from class: cn.fly.mcl.tcp.b.2
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        C2806a.f3283a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.b.2.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    if (!C2819h.m3607b().m3642c()) {
                                        if (!C2819h.m3607b().m3643d()) {
                                            C2819h.m3607b().m3645f();
                                        }
                                        C2809b.m3533a().m3537b("TP HB reg tcp");
                                        C2819h.m3607b().m3631a(new cn.fly.tools.utils.d<Boolean>() { // from class: cn.fly.mcl.tcp.b.2.1.1
                                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                            public void m3571a(Boolean bool) {
                                            }
                                        });
                                    }
                                } catch (Throwable unused) {
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                        return false;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3563a(final cn.fly.tools.utils.d<Void> dVar) {
        if (!C2819h.m3607b().m3643d()) {
            C2819h.m3607b().m3645f();
        }
        C2819h.m3607b().m3631a(new cn.fly.tools.utils.d<Boolean>() { // from class: cn.fly.mcl.tcp.b.4
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void m3573a(Boolean bool) {
                cn.fly.tools.utils.d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.a((Object) null);
                }
            }
        });
    }
}
