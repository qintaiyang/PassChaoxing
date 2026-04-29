package com.unicom.online.account.kernel;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.FutureTask;

/* renamed from: com.unicom.online.account.kernel.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31530af {

    /* renamed from: f */
    private static C31530af f120984f;

    /* renamed from: d */
    private Network f120988d = null;

    /* renamed from: a */
    ConnectivityManager.NetworkCallback f120985a = null;

    /* renamed from: b */
    ConnectivityManager f120986b = null;

    /* renamed from: e */
    private List<a> f120989e = new ArrayList();

    /* renamed from: c */
    Timer f120987c = null;

    /* renamed from: com.unicom.online.account.kernel.af$a */
    public interface a {
        /* renamed from: a */
        void mo127344a(boolean z11, Object obj);
    }

    /* renamed from: b */
    public final synchronized void m127343b() {
        ConnectivityManager.NetworkCallback networkCallback;
        try {
            try {
                Timer timer = this.f120987c;
                if (timer != null) {
                    timer.cancel();
                    this.f120987c = null;
                }
                ConnectivityManager connectivityManager = this.f120986b;
                if (connectivityManager != null && (networkCallback = this.f120985a) != null) {
                    connectivityManager.unregisterNetworkCallback(networkCallback);
                }
                this.f120986b = null;
                this.f120985a = null;
                this.f120988d = null;
                this.f120989e.clear();
            } catch (Exception e11) {
                C31534aj.m127356a(e11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private C31530af() {
    }

    /* renamed from: a */
    public static C31530af m127336a() {
        if (f120984f == null) {
            synchronized (C31530af.class) {
                try {
                    if (f120984f == null) {
                        f120984f = new C31530af();
                    }
                } finally {
                }
            }
        }
        return f120984f;
    }

    @TargetApi(21)
    /* renamed from: b */
    private synchronized void m127340b(final Context context, final a aVar) {
        Network network = this.f120988d;
        if (network != null) {
            aVar.mo127344a(true, network);
            return;
        }
        m127337a(aVar);
        if (this.f120985a == null || this.f120989e.size() < 2) {
            new Thread(new FutureTask(new Runnable() { // from class: com.unicom.online.account.kernel.af.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public final void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    final C31530af c31530af = C31530af.this;
                    try {
                        try {
                            c31530af.f120986b = (ConnectivityManager) context.getSystemService("connectivity");
                            NetworkRequest.Builder builder = new NetworkRequest.Builder();
                            builder.addTransportType(0);
                            builder.addCapability(12);
                            NetworkRequest networkRequestBuild = builder.build();
                            c31530af.f120985a = new ConnectivityManager.NetworkCallback() { // from class: com.unicom.online.account.kernel.af.1
                                @Override // android.net.ConnectivityManager.NetworkCallback
                                public final void onAvailable(Network network2) {
                                    super.onAvailable(network2);
                                    C31534aj.m127357a("Network onAvailable");
                                    C31530af.this.f120988d = network2;
                                    C31530af.this.m127342a(true, network2);
                                    try {
                                        String extraInfo = C31530af.this.f120986b.getNetworkInfo(C31530af.this.f120988d).getExtraInfo();
                                        if (!TextUtils.isEmpty(extraInfo)) {
                                            C31535ak.m127377d(extraInfo);
                                        }
                                    } catch (Exception e11) {
                                        C31534aj.m127356a(e11);
                                    }
                                }

                                @Override // android.net.ConnectivityManager.NetworkCallback
                                public final void onLost(Network network2) {
                                    super.onLost(network2);
                                    C31534aj.m127357a("Network onLost");
                                    C31530af.this.m127343b();
                                }

                                @Override // android.net.ConnectivityManager.NetworkCallback
                                public final void onUnavailable() {
                                    super.onUnavailable();
                                    C31534aj.m127357a("Network onUnavailable");
                                    C31530af.this.m127342a(false, (Network) null);
                                    C31530af.this.m127343b();
                                }
                            };
                            int iM127382g = C31535ak.m127382g();
                            if (iM127382g > 1) {
                                iM127382g--;
                            }
                            int i11 = iM127382g * 1000;
                            Log.e("forceMobileConnection", Thread.currentThread().getName());
                            if (Build.VERSION.SDK_INT >= 26) {
                                c31530af.f120986b.requestNetwork(networkRequestBuild, c31530af.f120985a, i11);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            Timer timer = new Timer();
                            c31530af.f120987c = timer;
                            timer.schedule(new TimerTask() { // from class: com.unicom.online.account.kernel.af.2
                                @Override // java.util.TimerTask, java.lang.Runnable
                                public final void run() {
                                    C31530af.this.m127342a(false, (Network) null);
                                }
                            }, i11);
                            c31530af.f120986b.requestNetwork(networkRequestBuild, c31530af.f120985a);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } catch (Exception e11) {
                            C31534aj.m127356a(e11);
                            c31530af.m127342a(false, (Network) null);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    } catch (Exception e12) {
                        C31534aj.m127356a(e12);
                        c31530af.m127342a(false, (Network) null);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }, new C31539ao())).start();
        }
    }

    /* renamed from: a */
    public final void m127341a(Context context, a aVar) {
        m127340b(context, aVar);
    }

    /* renamed from: a */
    private synchronized void m127337a(a aVar) {
        try {
            this.f120989e.add(aVar);
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
        }
    }

    /* renamed from: a */
    public final synchronized void m127342a(boolean z11, Network network) {
        try {
            try {
                Timer timer = this.f120987c;
                if (timer != null) {
                    timer.cancel();
                    this.f120987c = null;
                }
                Iterator<a> it = this.f120989e.iterator();
                while (it.hasNext()) {
                    it.next().mo127344a(z11, network);
                }
                this.f120989e.clear();
            } catch (Exception e11) {
                C31534aj.m127356a(e11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
