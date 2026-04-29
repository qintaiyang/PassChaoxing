package com.chaoxing.libhtmleditor.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NetworkHelper {

    /* renamed from: a */
    public Context f26119a;

    /* renamed from: b */
    public NetWorkChangeReceiver f26120b;

    /* renamed from: c */
    public InterfaceC8035a f26121c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class NetWorkChangeReceiver extends BroadcastReceiver {
        public NetWorkChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
            NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
            if (networkInfo2 != null && networkInfo2.isConnected()) {
                NetworkHelper.this.m30652b(1);
            } else if (networkInfo == null || !networkInfo.isConnected()) {
                NetworkHelper.this.m30652b(0);
            } else {
                NetworkHelper.this.m30652b(2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.utils.NetworkHelper$a */
    public interface InterfaceC8035a {
        /* renamed from: a */
        void mo30656a(int i11);
    }

    /* renamed from: b */
    public final void m30652b(int i11) {
        InterfaceC8035a interfaceC8035a = this.f26121c;
        if (interfaceC8035a != null) {
            interfaceC8035a.mo30656a(i11);
        }
    }

    /* renamed from: c */
    public void m30653c() {
        if (this.f26120b == null) {
            this.f26120b = new NetWorkChangeReceiver();
            this.f26119a.registerReceiver(this.f26120b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    /* renamed from: d */
    public void m30654d(InterfaceC8035a interfaceC8035a) {
        this.f26121c = interfaceC8035a;
    }

    /* renamed from: e */
    public void m30655e() {
        NetWorkChangeReceiver netWorkChangeReceiver = this.f26120b;
        if (netWorkChangeReceiver != null) {
            this.f26119a.unregisterReceiver(netWorkChangeReceiver);
            this.f26120b = null;
        }
    }

    public NetworkHelper(Context context) {
        this.f26119a = context;
    }
}
