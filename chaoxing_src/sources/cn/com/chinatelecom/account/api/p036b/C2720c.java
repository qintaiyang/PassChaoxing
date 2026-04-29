package cn.com.chinatelecom.account.api.p036b;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import anet.channel.util.HttpConstant;
import cn.com.chinatelecom.account.api.C2712a;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.InetAddress;

/* renamed from: cn.com.chinatelecom.account.api.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2720c {

    /* renamed from: a */
    private static final String f2373a = "c";

    /* renamed from: b */
    private static Handler f2374b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private boolean f2375c;

    /* renamed from: d */
    private Context f2376d;

    /* renamed from: e */
    private ConnectivityManager.NetworkCallback f2377e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public int m2428c(String str) {
        try {
            Class<?> cls = Class.forName("android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f2376d.getSystemService("connectivity");
            int iCompareTo = connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED);
            Class<?> cls2 = Integer.TYPE;
            if (iCompareTo != 0) {
                cls.getMethod("startUsingNetworkFeature", cls2, String.class).invoke(connectivityManager, 0, "enableHIPRI");
                for (int i9 = 0; i9 < 5; i9++) {
                    try {
                        if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                            break;
                        }
                        Thread.sleep(500L);
                    } catch (Throwable th) {
                        C2712a.m2382a(f2373a, "STMN_V4", th);
                    }
                }
            }
            boolean zBooleanValue = ((Boolean) cls.getMethod("requestRouteToHost", cls2, cls2).invoke(connectivityManager, 5, Integer.valueOf(m2422a(m2425b(str))))).booleanValue();
            C2712a.m2381a(f2373a, "STMN_V4 ：" + zBooleanValue);
            return zBooleanValue ? 0 : -2;
        } catch (Throwable th2) {
            C2712a.m2382a(f2373a, "STMN_V4_T", th2);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized boolean m2430d() {
        return this.f2375c;
    }

    /* renamed from: a */
    public static int m2422a(String str) {
        try {
            byte[] address = InetAddress.getByName(str).getAddress();
            return (address[0] & 255) | ((address[3] & 255) << 24) | ((address[2] & 255) << 16) | ((address[1] & 255) << 8);
        } catch (Throwable th) {
            C2712a.m2382a(f2373a, "When InetAddress.getByName(),throws exception", th);
            return -1;
        }
    }

    /* renamed from: b */
    public static String m2425b(String str) {
        int iIndexOf = str.indexOf(HttpConstant.SCHEME_SPLIT);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf + 3);
        }
        int iIndexOf2 = str.indexOf(58);
        if (iIndexOf2 >= 0) {
            str = str.substring(0, iIndexOf2);
        }
        int iIndexOf3 = str.indexOf(47);
        if (iIndexOf3 >= 0) {
            str = str.substring(0, iIndexOf3);
        }
        int iIndexOf4 = str.indexOf(63);
        return iIndexOf4 >= 0 ? str.substring(0, iIndexOf4) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized void m2429c() {
        this.f2375c = true;
    }

    public C2720c(Context context) {
        this.f2376d = context;
    }

    /* renamed from: b */
    private void m2426b(final InterfaceC2719b interfaceC2719b) {
        f2374b.postDelayed(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.c.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C2720c.this.m2430d() && interfaceC2719b != null) {
                    C2720c.this.m2429c();
                    interfaceC2719b.mo2418a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 2500L);
    }

    @TargetApi(21)
    /* renamed from: a */
    public void m2431a() {
        try {
            if (this.f2377e != null) {
                ((ConnectivityManager) this.f2376d.getSystemService("connectivity")).unregisterNetworkCallback(this.f2377e);
                this.f2377e = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    public void m2432a(final InterfaceC2719b interfaceC2719b) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            m2426b(interfaceC2719b);
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f2376d.getSystemService("connectivity");
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            NetworkRequest networkRequestBuild = builder.build();
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: cn.com.chinatelecom.account.api.b.c.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    if (C2720c.this.m2430d() || interfaceC2719b == null) {
                        return;
                    }
                    C2720c.this.m2429c();
                    interfaceC2719b.mo2420a(network, System.currentTimeMillis() - jCurrentTimeMillis);
                }
            };
            this.f2377e = networkCallback;
            connectivityManager.requestNetwork(networkRequestBuild, networkCallback);
        } catch (Throwable unused) {
            if (m2430d() || interfaceC2719b == null) {
                return;
            }
            interfaceC2719b.mo2419a(System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }

    /* renamed from: a */
    public void m2433a(final InterfaceC2719b interfaceC2719b, final String str) {
        new C2721d().m2434a(new AbstractRunnableC2722e() { // from class: cn.com.chinatelecom.account.api.b.c.3
            @Override // cn.com.chinatelecom.account.api.p036b.AbstractRunnableC2722e
            public void runTask() {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                int iM2428c = C2720c.this.m2428c(str);
                if (iM2428c == 0) {
                    interfaceC2719b.mo2420a(null, System.currentTimeMillis() - jCurrentTimeMillis);
                } else if (iM2428c == -1) {
                    C2720c.f2374b.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.c.3.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            interfaceC2719b.mo2419a(System.currentTimeMillis() - jCurrentTimeMillis);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                } else {
                    C2720c.f2374b.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.c.3.2
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            interfaceC2719b.mo2418a();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            }
        });
    }
}
