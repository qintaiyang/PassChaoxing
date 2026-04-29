package cn.fly.mcl.tcp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.commons.C2804ac;
import cn.fly.commons.C2875r;
import cn.fly.mcl.p049b.C2889a;
import cn.fly.mcl.p050c.C2892b;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.UIHandler;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.mcl.tcp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2896b {

    /* renamed from: a */
    private static volatile C2896b f3563a;

    /* renamed from: d */
    private ScheduledExecutorService f3566d;

    /* renamed from: e */
    private ScheduledFuture f3567e;

    /* renamed from: c */
    private int f3565c = -1;

    /* renamed from: b */
    private Context f3564b = FlySDK.getContext();

    /* renamed from: cn.fly.mcl.tcp.b$3, reason: invalid class name */
    public class AnonymousClass3 extends BroadcastReceiver {
        public AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, final Intent intent) {
            try {
                C2804ac.f3080a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.b.3.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                                C2963DH.requester(context).checkNetworkAvailableForce(true).request(new C2963DH.DHResponder() { // from class: cn.fly.mcl.tcp.b.3.1.1
                                    @Override // cn.fly.tools.utils.C2963DH.DHResponder
                                    public void onResponse(C2963DH.DHResponse dHResponse) {
                                        C2896b.this.m3802a(dHResponse.checkNetworkAvailableForce(new int[0]));
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            C2892b.m3772a().m3775a(th);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            } catch (Throwable th) {
                C2892b.m3772a().m3775a(th);
            }
        }
    }

    /* renamed from: c */
    public boolean m3805c() {
        boolean zCancel = false;
        try {
            ScheduledFuture scheduledFuture = this.f3567e;
            if (scheduledFuture == null) {
                return false;
            }
            zCancel = scheduledFuture.cancel(true);
            C2892b.m3772a().m3776b("TP HB cancel: " + zCancel);
            return zCancel;
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
            return zCancel;
        }
    }

    /* renamed from: d */
    private BroadcastReceiver m3803d() {
        return new AnonymousClass3();
    }

    private C2896b() {
        C2875r.m3622a(m3803d(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f3566d = Executors.newSingleThreadScheduledExecutor();
    }

    /* renamed from: a */
    public static C2896b m3798a() {
        if (f3563a == null) {
            synchronized (C2896b.class) {
                try {
                    if (f3563a == null) {
                        f3563a = new C2896b();
                    }
                } finally {
                }
            }
        }
        return f3563a;
    }

    /* renamed from: b */
    public void m3804b() {
        try {
            m3805c();
            this.f3567e = this.f3566d.scheduleWithFixedDelay(new Runnable() { // from class: cn.fly.mcl.tcp.b.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (!C2902h.m3839b().m3874c() || !C2902h.m3839b().m3867a(2000, 0)) {
                        C2896b.this.m3801a(new AbstractC3003d<Void>() { // from class: cn.fly.mcl.tcp.b.1.1
                            @Override // cn.fly.tools.utils.AbstractC3003d
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo3001a(Void r12) {
                            }
                        });
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } else {
                        C2892b.m3772a().m3776b("TP HB tcp send ping success");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }, 0L, C2902h.m3839b().f3598e, TimeUnit.SECONDS);
        } catch (Throwable th) {
            C2892b.m3772a().m3774a("TP HB timer error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3802a(boolean z9) {
        C2892b.m3772a().m3776b("TP HB onNetworkChanged. avail: " + z9 + ", last: " + this.f3565c);
        int i9 = this.f3565c;
        if (i9 == -1) {
            this.f3565c = i9 + 1;
        } else if (z9) {
            if (C2902h.m3839b().m3874c()) {
                C2892b.m3772a().m3776b("TP HB tcp status: true");
            } else {
                UIHandler.sendEmptyMessageDelayed(0, 200L, new Handler.Callback() { // from class: cn.fly.mcl.tcp.b.2
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        C2889a.f3525a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.b.2.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    if (!C2902h.m3839b().m3874c()) {
                                        if (!C2902h.m3839b().m3875d()) {
                                            C2902h.m3839b().m3877f();
                                        }
                                        C2892b.m3772a().m3776b("TP HB reg tcp");
                                        C2902h.m3839b().m3863a(new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.tcp.b.2.1.1
                                            @Override // cn.fly.tools.utils.AbstractC3003d
                                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                            public void mo3001a(Boolean bool) {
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
    public void m3801a(final AbstractC3003d<Void> abstractC3003d) {
        if (!C2902h.m3839b().m3875d()) {
            C2902h.m3839b().m3877f();
        }
        C2902h.m3839b().m3863a(new AbstractC3003d<Boolean>() { // from class: cn.fly.mcl.tcp.b.4
            @Override // cn.fly.tools.utils.AbstractC3003d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo3001a(Boolean bool) {
                AbstractC3003d abstractC3003d2 = abstractC3003d;
                if (abstractC3003d2 != null) {
                    abstractC3003d2.mo3001a(null);
                }
            }
        });
    }
}
