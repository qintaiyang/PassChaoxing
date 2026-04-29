package cn.com.chinatelecom.account.api.p069b;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import anet.channel.util.HttpConstant;
import cn.com.chinatelecom.account.api.C3225a;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.InetAddress;

/* renamed from: cn.com.chinatelecom.account.api.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3233c {

    /* renamed from: a */
    private static final String f4074a = "c";

    /* renamed from: b */
    private static Handler f4075b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private boolean f4076c;

    /* renamed from: d */
    private Context f4077d;

    /* renamed from: e */
    private ConnectivityManager.NetworkCallback f4078e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public int m5719c(String str) {
        try {
            Class<?> cls = Class.forName("android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f4077d.getSystemService("connectivity");
            int iCompareTo = connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED);
            Class<?> cls2 = Integer.TYPE;
            if (iCompareTo != 0) {
                cls.getMethod("startUsingNetworkFeature", cls2, String.class).invoke(connectivityManager, 0, "enableHIPRI");
                for (int i11 = 0; i11 < 5; i11++) {
                    try {
                        if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                            break;
                        }
                        Thread.sleep(500L);
                    } catch (Throwable th2) {
                        C3225a.m5673a(f4074a, "STMN_V4", th2);
                    }
                }
            }
            boolean zBooleanValue = ((Boolean) cls.getMethod("requestRouteToHost", cls2, cls2).invoke(connectivityManager, 5, Integer.valueOf(m5713a(m5716b(str))))).booleanValue();
            C3225a.m5672a(f4074a, "STMN_V4 ：" + zBooleanValue);
            return zBooleanValue ? 0 : -2;
        } catch (Throwable th3) {
            C3225a.m5673a(f4074a, "STMN_V4_T", th3);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized boolean m5721d() {
        return this.f4076c;
    }

    /* renamed from: a */
    public static int m5713a(String str) {
        try {
            byte[] address = InetAddress.getByName(str).getAddress();
            return (address[0] & 255) | ((address[3] & 255) << 24) | ((address[2] & 255) << 16) | ((address[1] & 255) << 8);
        } catch (Throwable th2) {
            C3225a.m5673a(f4074a, "When InetAddress.getByName(),throws exception", th2);
            return -1;
        }
    }

    /* renamed from: b */
    public static String m5716b(String str) {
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
    public synchronized void m5720c() {
        this.f4076c = true;
    }

    public C3233c(Context context) {
        this.f4077d = context;
    }

    /* renamed from: b */
    private void m5717b(final InterfaceC3232b interfaceC3232b) {
        f4075b.postDelayed(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.c.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C3233c.this.m5721d() && interfaceC3232b != null) {
                    C3233c.this.m5720c();
                    interfaceC3232b.mo5709a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 2500L);
    }

    @TargetApi(21)
    /* renamed from: a */
    public void m5722a() {
        try {
            if (this.f4078e != null) {
                ((ConnectivityManager) this.f4077d.getSystemService("connectivity")).unregisterNetworkCallback(this.f4078e);
                this.f4078e = null;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    public void m5723a(final InterfaceC3232b interfaceC3232b) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            m5717b(interfaceC3232b);
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f4077d.getSystemService("connectivity");
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            NetworkRequest networkRequestBuild = builder.build();
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: cn.com.chinatelecom.account.api.b.c.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    if (C3233c.this.m5721d() || interfaceC3232b == null) {
                        return;
                    }
                    C3233c.this.m5720c();
                    interfaceC3232b.mo5711a(network, System.currentTimeMillis() - jCurrentTimeMillis);
                }
            };
            this.f4078e = networkCallback;
            connectivityManager.requestNetwork(networkRequestBuild, networkCallback);
        } catch (Throwable unused) {
            if (m5721d() || interfaceC3232b == null) {
                return;
            }
            interfaceC3232b.mo5710a(System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }

    /* renamed from: a */
    public void m5724a(final InterfaceC3232b interfaceC3232b, final String str) {
        new C3234d().m5725a(new AbstractRunnableC3235e() { // from class: cn.com.chinatelecom.account.api.b.c.3
            @Override // cn.com.chinatelecom.account.api.p069b.AbstractRunnableC3235e
            public void runTask() {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                int iM5719c = C3233c.this.m5719c(str);
                if (iM5719c == 0) {
                    interfaceC3232b.mo5711a(null, System.currentTimeMillis() - jCurrentTimeMillis);
                } else if (iM5719c == -1) {
                    C3233c.f4075b.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.c.3.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            interfaceC3232b.mo5710a(System.currentTimeMillis() - jCurrentTimeMillis);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                } else {
                    C3233c.f4075b.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.c.3.2
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            interfaceC3232b.mo5709a();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            }
        });
    }
}
