package com.unicom.xiaowo.account.shield.p479e;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31584c {

    /* renamed from: f */
    private static C31584c f121172f;

    /* renamed from: d */
    private List<a> f121176d;

    /* renamed from: a */
    private Network f121173a = null;

    /* renamed from: b */
    private ConnectivityManager.NetworkCallback f121174b = null;

    /* renamed from: c */
    private ConnectivityManager f121175c = null;

    /* renamed from: e */
    private Timer f121177e = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.unicom.xiaowo.account.shield.e.c$a */
    public interface a {
        /* renamed from: a */
        void mo127523a(boolean z11, Network network);
    }

    /* renamed from: b */
    public synchronized void m127555b() {
        ConnectivityManager.NetworkCallback networkCallback;
        try {
            try {
                Timer timer = this.f121177e;
                if (timer != null) {
                    timer.cancel();
                    this.f121177e = null;
                }
                ConnectivityManager connectivityManager = this.f121175c;
                if (connectivityManager != null && (networkCallback = this.f121174b) != null) {
                    connectivityManager.unregisterNetworkCallback(networkCallback);
                }
                this.f121175c = null;
                this.f121174b = null;
                this.f121173a = null;
                this.f121176d.clear();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private C31584c() {
        this.f121176d = null;
        this.f121176d = new ArrayList();
    }

    /* renamed from: a */
    public static C31584c m127548a() {
        if (f121172f == null) {
            synchronized (C31584c.class) {
                try {
                    if (f121172f == null) {
                        f121172f = new C31584c();
                    }
                } finally {
                }
            }
        }
        return f121172f;
    }

    /* renamed from: a */
    public void m127554a(Context context, String str, a aVar) {
        m127549a(context, aVar);
    }

    @TargetApi(21)
    /* renamed from: a */
    private synchronized void m127549a(Context context, a aVar) {
        Network network = this.f121173a;
        if (network != null) {
            aVar.mo127523a(true, network);
            return;
        }
        m127550a(aVar);
        if (this.f121174b == null || this.f121176d.size() < 2) {
            try {
                this.f121175c = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addTransportType(0);
                builder.addCapability(12);
                NetworkRequest networkRequestBuild = builder.build();
                this.f121174b = new ConnectivityManager.NetworkCallback() { // from class: com.unicom.xiaowo.account.shield.e.c.1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onAvailable(Network network2) {
                        super.onAvailable(network2);
                        C31588g.m127560a("Network onAvailable");
                        C31584c.this.f121173a = network2;
                        C31584c.this.m127552a(true, network2);
                        try {
                            NetworkInfo networkInfo = C31584c.this.f121175c.getNetworkInfo(C31584c.this.f121173a);
                            String extraInfo = networkInfo.getExtraInfo();
                            C31588g.m127560a("APN:" + networkInfo.toString());
                            if (!TextUtils.isEmpty(extraInfo)) {
                                C31589h.m127572d(extraInfo);
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLost(Network network2) {
                        super.onLost(network2);
                        C31588g.m127560a("Network onLost");
                        C31584c.this.m127555b();
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onUnavailable() {
                        super.onUnavailable();
                        C31588g.m127560a("Network onUnavailable");
                        C31584c.this.m127552a(false, (Network) null);
                        C31584c.this.m127555b();
                    }
                };
                int i11 = 3000;
                if (C31589h.m127575f() < 3000) {
                    i11 = 2000;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    this.f121175c.requestNetwork(networkRequestBuild, this.f121174b, i11);
                } else {
                    Timer timer = new Timer();
                    this.f121177e = timer;
                    timer.schedule(new TimerTask() { // from class: com.unicom.xiaowo.account.shield.e.c.2
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            C31584c.this.m127552a(false, (Network) null);
                        }
                    }, i11);
                    this.f121175c.requestNetwork(networkRequestBuild, this.f121174b);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                m127552a(false, (Network) null);
            }
        }
    }

    /* renamed from: a */
    private synchronized void m127550a(a aVar) {
        try {
            this.f121176d.add(aVar);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m127552a(boolean z11, Network network) {
        try {
            try {
                Timer timer = this.f121177e;
                if (timer != null) {
                    timer.cancel();
                    this.f121177e = null;
                }
                Iterator<a> it = this.f121176d.iterator();
                while (it.hasNext()) {
                    it.next().mo127523a(z11, network);
                }
                this.f121176d.clear();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
