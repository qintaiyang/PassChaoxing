package cn.fly.verify.util;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.SystemClock;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C3479DH;
import cn.fly.verify.C3634v;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.C3616e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: cn.fly.verify.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3618g {

    /* renamed from: d */
    private static List<Network> f6764d = new ArrayList();

    /* renamed from: e */
    private static List<ConnectivityManager.NetworkCallback> f6765e = new ArrayList();

    /* renamed from: b */
    private Network f6767b;

    /* renamed from: c */
    private ConnectivityManager.NetworkCallback f6768c;

    /* renamed from: f */
    private long f6769f = 3000;

    /* renamed from: a */
    public ConnectivityManager f6766a = (ConnectivityManager) C3479DH.SyncMtd.getSystemServiceSafe("connectivity");

    /* renamed from: d */
    public Network m9063d() throws Throwable {
        this.f6767b = null;
        if (C3616e.m9050m() >= 21) {
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            NetworkRequest networkRequestBuild = builder.build();
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: cn.fly.verify.util.g.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    C3618g.this.f6767b = network;
                    C3618g.f6764d.add(network);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                }
            };
            this.f6768c = networkCallback;
            f6765e.add(networkCallback);
            this.f6766a.requestNetwork(networkRequestBuild, this.f6768c);
            long j11 = 0;
            while (this.f6767b == null) {
                j11++;
                SystemClock.sleep(50L);
                if (j11 > this.f6769f / 50) {
                    throw new VerifyException(1, C3623l.m9081a("switch_timeout", "switch timeout"));
                }
            }
        }
        return this.f6767b;
    }

    /* renamed from: a */
    public void m9061a() {
        C3616e.m9034b(new C3616e.a<String>() { // from class: cn.fly.verify.util.g.1
            @Override // cn.fly.verify.util.C3616e.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(String str, Throwable th2) {
                if ("wifi".equalsIgnoreCase(str) && C3623l.m9085a(FlySDK.getContext()) && C3616e.m9050m() >= 21) {
                    C3618g.this.m9062c();
                    C3634v.m9147a("switch net");
                }
            }
        });
    }

    /* renamed from: b */
    public static void m9059b() {
        if (C3616e.m9050m() >= 21 && f6765e.size() > 0) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) C3479DH.SyncMtd.getSystemServiceSafe("connectivity");
                Iterator<ConnectivityManager.NetworkCallback> it = f6765e.iterator();
                while (it.hasNext()) {
                    connectivityManager.unregisterNetworkCallback(it.next());
                }
                f6765e.clear();
                if (f6764d.size() > 0) {
                    f6764d.clear();
                }
            } catch (Throwable th2) {
                C3634v.m9148a(th2);
            }
            C3634v.m9147a("release");
        }
    }

    /* renamed from: c */
    public Network m9062c() {
        try {
            m9063d();
            return null;
        } catch (Throwable th2) {
            C3634v.m9148a(th2);
            return null;
        }
    }
}
