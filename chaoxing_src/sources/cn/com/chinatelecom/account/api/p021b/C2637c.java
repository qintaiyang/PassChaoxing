package cn.com.chinatelecom.account.api.p021b;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import anet.channel.util.HttpConstant;
import cn.com.chinatelecom.account.api.C2629a;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.InetAddress;

/* renamed from: cn.com.chinatelecom.account.api.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2637c {

    /* renamed from: a */
    private static final String f2131a = "c";

    /* renamed from: b */
    private static Handler f2132b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private boolean f2133c;

    /* renamed from: d */
    private Context f2134d;

    /* renamed from: e */
    private ConnectivityManager.NetworkCallback f2135e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public int m2123c(String str) {
        try {
            Class<?> cls = Class.forName("android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f2134d.getSystemService("connectivity");
            int iCompareTo = connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED);
            Class<?> cls2 = Integer.TYPE;
            if (iCompareTo != 0) {
                cls.getMethod("startUsingNetworkFeature", cls2, String.class).invoke(connectivityManager, 0, "enableHIPRI");
                for (int i2 = 0; i2 < 5; i2++) {
                    try {
                        if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                            break;
                        }
                        Thread.sleep(500L);
                    } catch (Throwable th) {
                        C2629a.m2077a(f2131a, "STMN_V4", th);
                    }
                }
            }
            boolean zBooleanValue = ((Boolean) cls.getMethod("requestRouteToHost", cls2, cls2).invoke(connectivityManager, 5, Integer.valueOf(m2117a(m2120b(str))))).booleanValue();
            C2629a.m2076a(f2131a, "STMN_V4 ：" + zBooleanValue);
            return zBooleanValue ? 0 : -2;
        } catch (Throwable th2) {
            C2629a.m2077a(f2131a, "STMN_V4_T", th2);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized boolean m2125d() {
        return this.f2133c;
    }

    /* renamed from: a */
    public static int m2117a(String str) {
        try {
            byte[] address = InetAddress.getByName(str).getAddress();
            return (address[0] & 255) | ((address[3] & 255) << 24) | ((address[2] & 255) << 16) | ((address[1] & 255) << 8);
        } catch (Throwable th) {
            C2629a.m2077a(f2131a, "When InetAddress.getByName(),throws exception", th);
            return -1;
        }
    }

    /* renamed from: b */
    public static String m2120b(String str) {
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
    public synchronized void m2124c() {
        this.f2133c = true;
    }

    public C2637c(Context context) {
        this.f2134d = context;
    }

    /* renamed from: b */
    private void m2121b(final InterfaceC2636b interfaceC2636b) {
        f2132b.postDelayed(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.c.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C2637c.this.m2125d() && interfaceC2636b != null) {
                    C2637c.this.m2124c();
                    interfaceC2636b.mo2113a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 2500L);
    }

    @TargetApi(21)
    /* renamed from: a */
    public void m2126a() {
        try {
            if (this.f2135e != null) {
                ((ConnectivityManager) this.f2134d.getSystemService("connectivity")).unregisterNetworkCallback(this.f2135e);
                this.f2135e = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    public void m2127a(final InterfaceC2636b interfaceC2636b) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            m2121b(interfaceC2636b);
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f2134d.getSystemService("connectivity");
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            NetworkRequest networkRequestBuild = builder.build();
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: cn.com.chinatelecom.account.api.b.c.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    if (C2637c.this.m2125d() || interfaceC2636b == null) {
                        return;
                    }
                    C2637c.this.m2124c();
                    interfaceC2636b.mo2115a(network, System.currentTimeMillis() - jCurrentTimeMillis);
                }
            };
            this.f2135e = networkCallback;
            connectivityManager.requestNetwork(networkRequestBuild, networkCallback);
        } catch (Throwable unused) {
            if (m2125d() || interfaceC2636b == null) {
                return;
            }
            interfaceC2636b.mo2114a(System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }

    /* renamed from: a */
    public void m2128a(final InterfaceC2636b interfaceC2636b, final String str) {
        new C2638d().m2129a(new AbstractRunnableC2639e() { // from class: cn.com.chinatelecom.account.api.b.c.3
            @Override // cn.com.chinatelecom.account.api.p021b.AbstractRunnableC2639e
            public void runTask() {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                int iM2123c = C2637c.this.m2123c(str);
                if (iM2123c == 0) {
                    interfaceC2636b.mo2115a(null, System.currentTimeMillis() - jCurrentTimeMillis);
                } else if (iM2123c == -1) {
                    C2637c.f2132b.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.c.3.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            interfaceC2636b.mo2114a(System.currentTimeMillis() - jCurrentTimeMillis);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                } else {
                    C2637c.f2132b.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.c.3.2
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            interfaceC2636b.mo2113a();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            }
        });
    }
}
