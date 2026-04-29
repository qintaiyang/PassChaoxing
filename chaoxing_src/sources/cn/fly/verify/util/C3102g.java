package cn.fly.verify.util;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.SystemClock;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C2963DH;
import cn.fly.verify.C3118v;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.C3100e;
import com.alipay.sdk.app.PayTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: cn.fly.verify.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3102g {

    /* renamed from: d */
    private static List<Network> f5057d = new ArrayList();

    /* renamed from: e */
    private static List<ConnectivityManager.NetworkCallback> f5058e = new ArrayList();

    /* renamed from: b */
    private Network f5060b;

    /* renamed from: c */
    private ConnectivityManager.NetworkCallback f5061c;

    /* renamed from: f */
    private long f5062f = PayTask.f7964j;

    /* renamed from: a */
    public ConnectivityManager f5059a = (ConnectivityManager) C2963DH.SyncMtd.getSystemServiceSafe("connectivity");

    /* renamed from: d */
    public Network m5772d() throws Throwable {
        this.f5060b = null;
        if (C3100e.m5759m() >= 21) {
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            NetworkRequest networkRequestBuild = builder.build();
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: cn.fly.verify.util.g.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    C3102g.this.f5060b = network;
                    C3102g.f5057d.add(network);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                }
            };
            this.f5061c = networkCallback;
            f5058e.add(networkCallback);
            this.f5059a.requestNetwork(networkRequestBuild, this.f5061c);
            long j9 = 0;
            while (this.f5060b == null) {
                j9++;
                SystemClock.sleep(50L);
                if (j9 > this.f5062f / 50) {
                    throw new VerifyException(1, C3107l.m5790a("switch_timeout", "switch timeout"));
                }
            }
        }
        return this.f5060b;
    }

    /* renamed from: a */
    public void m5770a() {
        C3100e.m5743b(new C3100e.a<String>() { // from class: cn.fly.verify.util.g.1
            @Override // cn.fly.verify.util.C3100e.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(String str, Throwable th) {
                if ("wifi".equalsIgnoreCase(str) && C3107l.m5794a(FlySDK.getContext()) && C3100e.m5759m() >= 21) {
                    C3102g.this.m5771c();
                    C3118v.m5856a("switch net");
                }
            }
        });
    }

    /* renamed from: b */
    public static void m5768b() {
        if (C3100e.m5759m() >= 21 && f5058e.size() > 0) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) C2963DH.SyncMtd.getSystemServiceSafe("connectivity");
                Iterator<ConnectivityManager.NetworkCallback> it = f5058e.iterator();
                while (it.hasNext()) {
                    connectivityManager.unregisterNetworkCallback(it.next());
                }
                f5058e.clear();
                if (f5057d.size() > 0) {
                    f5057d.clear();
                }
            } catch (Throwable th) {
                C3118v.m5857a(th);
            }
            C3118v.m5856a("release");
        }
    }

    /* renamed from: c */
    public Network m5771c() {
        try {
            m5772d();
            return null;
        } catch (Throwable th) {
            C3118v.m5857a(th);
            return null;
        }
    }
}
