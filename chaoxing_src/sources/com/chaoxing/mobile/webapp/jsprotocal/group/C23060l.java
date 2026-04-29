package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_NETWORK_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23060l extends AbstractC22898a {

    /* renamed from: k */
    public Activity f85139k;

    /* renamed from: l */
    public a f85140l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.l$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
            NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
            if (networkInfo2 == null && networkInfo == null) {
                C23060l.this.m91916q("-1");
                return;
            }
            if (networkInfo2 != null && networkInfo2.isConnected()) {
                C23060l.this.m91916q("2");
            } else if (networkInfo == null || !networkInfo.isConnected()) {
                C23060l.this.m91916q("0");
            } else {
                C23060l.this.m91916q("1");
            }
        }
    }

    /* renamed from: H */
    private void m92541H() {
        this.f85140l = new a();
        this.f85139k.registerReceiver(this.f85140l, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        a aVar;
        Activity activity = this.f85139k;
        if (activity != null && (aVar = this.f85140l) != null) {
            activity.unregisterReceiver(aVar);
        }
        super.destory();
    }

    public C23060l(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85139k = activity;
    }

    /* renamed from: G */
    private void m92540G(String value) {
        C26117w.m106865q(value);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92540G(value);
        m92541H();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: o */
    public void mo91914o() {
        super.mo91914o();
    }
}
