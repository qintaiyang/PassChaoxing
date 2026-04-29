package cn.fly.mcl.tcp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.commons.C3320ac;
import cn.fly.commons.C3391r;
import cn.fly.mcl.p082b.C3405a;
import cn.fly.mcl.p083c.C3408b;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.UIHandler;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.mcl.tcp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3412b {

    /* renamed from: a */
    private static volatile C3412b f5270a;

    /* renamed from: d */
    private ScheduledExecutorService f5273d;

    /* renamed from: e */
    private ScheduledFuture f5274e;

    /* renamed from: c */
    private int f5272c = -1;

    /* renamed from: b */
    private Context f5271b = FlySDK.getContext();

    /* renamed from: cn.fly.mcl.tcp.b$3, reason: invalid class name */
    public class AnonymousClass3 extends BroadcastReceiver {
        public AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, final Intent intent) {
            try {
                C3320ac.f4787a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.b.3.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                                C3479DH.requester(context).checkNetworkAvailableForce(true).request(new C3479DH.DHResponder() { // from class: cn.fly.mcl.tcp.b.3.1.1
                                    @Override // cn.fly.tools.utils.C3479DH.DHResponder
                                    public void onResponse(C3479DH.DHResponse dHResponse) {
                                        C3412b.this.m7093a(dHResponse.checkNetworkAvailableForce(new int[0]));
                                    }
                                });
                            }
                        } catch (Throwable th2) {
                            C3408b.m7063a().m7066a(th2);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            } catch (Throwable th2) {
                C3408b.m7063a().m7066a(th2);
            }
        }
    }

    /* renamed from: c */
    public boolean m7096c() {
        boolean zCancel = false;
        try {
            ScheduledFuture scheduledFuture = this.f5274e;
            if (scheduledFuture == null) {
                return false;
            }
            zCancel = scheduledFuture.cancel(true);
            C3408b.m7063a().m7067b("TP HB cancel: " + zCancel);
            return zCancel;
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            return zCancel;
        }
    }

    /* renamed from: d */
    private BroadcastReceiver m7094d() {
        return new AnonymousClass3();
    }

    private C3412b() {
        C3391r.m6913a(m7094d(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f5273d = Executors.newSingleThreadScheduledExecutor();
    }

    /* renamed from: a */
    public static C3412b m7089a() {
        if (f5270a == null) {
            synchronized (C3412b.class) {
                try {
                    if (f5270a == null) {
                        f5270a = new C3412b();
                    }
                } finally {
                }
            }
        }
        return f5270a;
    }

    /* renamed from: b */
    public void m7095b() {
        try {
            m7096c();
            this.f5274e = this.f5273d.scheduleWithFixedDelay(new Runnable() { // from class: cn.fly.mcl.tcp.b.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (!C3418h.m7130b().m7165c() || !C3418h.m7130b().m7158a(2000, 0)) {
                        C3412b.this.m7092a(new AbstractC3519d<Void>() { // from class: cn.fly.mcl.tcp.b.1.1
                            @Override // cn.fly.tools.utils.AbstractC3519d
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo6292a(Void r12) {
                            }
                        });
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } else {
                        C3408b.m7063a().m7067b("TP HB tcp send ping success");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }, 0L, C3418h.m7130b().f5305e, TimeUnit.SECONDS);
        } catch (Throwable th2) {
            C3408b.m7063a().m7065a("TP HB timer error", th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7093a(boolean z11) {
        C3408b.m7063a().m7067b("TP HB onNetworkChanged. avail: " + z11 + ", last: " + this.f5272c);
        int i11 = this.f5272c;
        if (i11 == -1) {
            this.f5272c = i11 + 1;
        } else if (z11) {
            if (C3418h.m7130b().m7165c()) {
                C3408b.m7063a().m7067b("TP HB tcp status: true");
            } else {
                UIHandler.sendEmptyMessageDelayed(0, 200L, new Handler.Callback() { // from class: cn.fly.mcl.tcp.b.2
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        C3405a.f5232a.execute(new Runnable() { // from class: cn.fly.mcl.tcp.b.2.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    if (!C3418h.m7130b().m7165c()) {
                                        if (!C3418h.m7130b().m7166d()) {
                                            C3418h.m7130b().m7168f();
                                        }
                                        C3408b.m7063a().m7067b("TP HB reg tcp");
                                        C3418h.m7130b().m7154a(new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.tcp.b.2.1.1
                                            @Override // cn.fly.tools.utils.AbstractC3519d
                                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                            public void mo6292a(Boolean bool) {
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
    public void m7092a(final AbstractC3519d<Void> abstractC3519d) {
        if (!C3418h.m7130b().m7166d()) {
            C3418h.m7130b().m7168f();
        }
        C3418h.m7130b().m7154a(new AbstractC3519d<Boolean>() { // from class: cn.fly.mcl.tcp.b.4
            @Override // cn.fly.tools.utils.AbstractC3519d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo6292a(Boolean bool) {
                AbstractC3519d abstractC3519d2 = abstractC3519d;
                if (abstractC3519d2 != null) {
                    abstractC3519d2.mo6292a(null);
                }
            }
        });
    }
}
