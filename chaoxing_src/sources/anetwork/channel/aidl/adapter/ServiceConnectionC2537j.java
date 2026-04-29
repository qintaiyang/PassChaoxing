package anetwork.channel.aidl.adapter;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC2539b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ServiceConnectionC2537j implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.RemoteGetter", "[onServiceConnected]ANet_Service start success. ANet run with service mode", null, new Object[0]);
        }
        synchronized (C2536i.class) {
            try {
                C2536i.f1790a = InterfaceC2539b.a.m1769g(iBinder);
                if (C2536i.f1793d != null) {
                    C2536i.f1793d.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C2536i.f1791b = false;
        C2536i.f1792c = false;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.RemoteGetter", "ANet_Service Disconnected", null, new Object[0]);
        }
        C2536i.f1790a = null;
        C2536i.f1792c = false;
        if (C2536i.f1793d != null) {
            C2536i.f1793d.countDown();
        }
    }
}
