package org.repackage.p301a.p302a.p303a.p304a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import org.repackage.p301a.p302a.p303a.InterfaceC6378a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.repackage.a.a.a.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class ServiceConnectionC6380b implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ C6381c f19572a;

    public ServiceConnectionC6380b(C6381c c6381c) {
        this.f19572a = c6381c;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f19572a.f19573a = InterfaceC6378a.a.m21187a(iBinder);
        synchronized (this.f19572a.f19576d) {
            this.f19572a.f19576d.notify();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f19572a.f19573a = null;
    }
}
