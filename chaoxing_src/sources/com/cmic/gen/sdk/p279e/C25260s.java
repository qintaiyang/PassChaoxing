package com.cmic.gen.sdk.p279e;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25260s {

    /* renamed from: a */
    private static C25260s f95959a;

    /* renamed from: b */
    private ConnectivityManager f95960b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.cmic.gen.sdk.e.s$a */
    public interface a {
        /* renamed from: a */
        void mo103035a(Network network, ConnectivityManager.NetworkCallback networkCallback);
    }

    /* renamed from: a */
    public static C25260s m103270a(Context context) {
        if (f95959a == null) {
            synchronized (C25260s.class) {
                try {
                    if (f95959a == null) {
                        f95959a = new C25260s(context);
                    }
                } finally {
                }
            }
        }
        return f95959a;
    }

    private C25260s(Context context) {
        try {
            this.f95960b = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    public synchronized void m103272a(final a aVar) {
        if (this.f95960b == null) {
            C25244c.m103186a("WifiNetworkUtils", "mConnectivityManager 为空");
            aVar.mo103035a(null, null);
            return;
        }
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(0).build();
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.cmic.gen.sdk.e.s.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                try {
                    if (C25260s.this.f95960b.getNetworkCapabilities(network).hasTransport(0)) {
                        aVar.mo103035a(network, this);
                    } else {
                        C25244c.m103186a("WifiNetworkUtils", "切换失败，未开启数据网络");
                        aVar.mo103035a(null, this);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    aVar.mo103035a(null, this);
                }
            }
        };
        try {
            this.f95960b.requestNetwork(networkRequestBuild, networkCallback);
        } catch (Exception e11) {
            e11.printStackTrace();
            aVar.mo103035a(null, networkCallback);
        }
    }

    /* renamed from: a */
    public void m103271a(ConnectivityManager.NetworkCallback networkCallback) {
        if (this.f95960b == null || networkCallback == null) {
            return;
        }
        try {
            C25244c.m103188b("WifiNetworkUtils", "unregisterNetworkCallback");
            this.f95960b.unregisterNetworkCallback(networkCallback);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
