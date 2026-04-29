package anetwork.channel.aidl.adapter;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC2734b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ServiceConnectionC2732j implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("anet.RemoteGetter", "[onServiceConnected]ANet_Service start success. ANet run with service mode", null, new Object[0]);
        }
        synchronized (C2731i.class) {
            try {
                C2731i.f2520a = InterfaceC2734b.a.m2705g(iBinder);
                if (C2731i.f2523d != null) {
                    C2731i.f2523d.countDown();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C2731i.f2521b = false;
        C2731i.f2522c = false;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("anet.RemoteGetter", "ANet_Service Disconnected", null, new Object[0]);
        }
        C2731i.f2520a = null;
        C2731i.f2522c = false;
        if (C2731i.f2523d != null) {
            C2731i.f2523d.countDown();
        }
    }
}
