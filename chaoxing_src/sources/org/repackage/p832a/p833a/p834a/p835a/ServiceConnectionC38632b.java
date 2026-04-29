package org.repackage.p832a.p833a.p834a.p835a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import org.repackage.p832a.p833a.p834a.InterfaceC38630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.repackage.a.a.a.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class ServiceConnectionC38632b implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ C38633c f141359a;

    public ServiceConnectionC38632b(C38633c c38633c) {
        this.f141359a = c38633c;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f141359a.f141360a = InterfaceC38630a.a.m158175a(iBinder);
        synchronized (this.f141359a.f141363d) {
            this.f141359a.f141363d.notify();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f141359a.f141360a = null;
    }
}
