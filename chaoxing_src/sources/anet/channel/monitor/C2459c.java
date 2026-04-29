package anet.channel.monitor;

import anet.channel.status.NetworkStatusHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.monitor.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2459c implements NetworkStatusHelper.INetworkStatusChangeListener {

    /* renamed from: a */
    final /* synthetic */ C2458b f1436a;

    public C2459c(C2458b c2458b) {
        this.f1436a = c2458b;
    }

    @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
    public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
        this.f1436a.f1434n.m1540a();
        C2458b.f1426f = 0L;
        this.f1436a.m1537d();
    }
}
